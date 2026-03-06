-- ============================================
-- Ocean View Resort - Stored Procedures & Triggers
-- ============================================
-- HOW TO RUN IN HeidiSQL:
--   1. Click the delimiter dropdown (next to Execute button)
--   2. Change delimiter from ";" to "$$"
--   3. Select all text in this file and click Execute (F9)
--   4. Change delimiter back to ";"
-- ============================================

USE oceanview$$

CREATE PROCEDURE generate_reservation_number(OUT res_number VARCHAR(20))
BEGIN
    DECLARE next_id INT;
    SELECT IFNULL(MAX(reservation_id), 0) + 1 INTO next_id FROM reservations;
    SET res_number = CONCAT('RES', LPAD(next_id, 5, '0'));
END$$

CREATE PROCEDURE calculate_bill(
    IN p_reservation_id INT,
    IN p_additional_charges DECIMAL(10,2),
    IN p_generated_by INT
)
BEGIN
    DECLARE v_nights INT;
    DECLARE v_rate DECIMAL(10,2);
    DECLARE v_room_charges DECIMAL(10,2);
    DECLARE v_tax DECIMAL(10,2);
    DECLARE v_total DECIMAL(10,2);

    SELECT DATEDIFF(r.check_out_date, r.check_in_date), rt.rate_per_night
    INTO v_nights, v_rate
    FROM reservations r
    JOIN rooms rm ON r.room_id = rm.room_id
    JOIN room_types rt ON rm.type_id = rt.type_id
    WHERE r.reservation_id = p_reservation_id;

    IF v_nights <= 0 THEN SET v_nights = 1; END IF;

    SET v_room_charges = v_nights * v_rate;
    SET v_tax = (v_room_charges + p_additional_charges) * 0.10;
    SET v_total = v_room_charges + p_additional_charges + v_tax;

    INSERT INTO bills (reservation_id, total_nights, rate_per_night, room_charges,
                       additional_charges, tax_amount, total_amount, generated_by)
    VALUES (p_reservation_id, v_nights, v_rate, v_room_charges,
            p_additional_charges, v_tax, v_total, p_generated_by);
END$$

CREATE TRIGGER trg_reservation_status_change
AFTER UPDATE ON reservations
FOR EACH ROW
BEGIN
    IF NEW.status = 'checked_in' AND OLD.status != 'checked_in' THEN
        UPDATE rooms SET status = 'occupied' WHERE room_id = NEW.room_id;
    END IF;
    IF NEW.status = 'checked_out' AND OLD.status != 'checked_out' THEN
        UPDATE rooms SET status = 'available' WHERE room_id = NEW.room_id;
    END IF;
    IF NEW.status = 'cancelled' AND OLD.status != 'cancelled' THEN
        UPDATE rooms SET status = 'available' WHERE room_id = NEW.room_id;
    END IF;
END$$


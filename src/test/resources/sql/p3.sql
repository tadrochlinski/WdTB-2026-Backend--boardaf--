INSERT INTO rental
(rental_code, board_game_id, customer_profile_id,
 rented_on, due_on, returned, customer_name, customer_email)
VALUES
('RENT-P3-001', 1, 1, '2026-11-20', '2026-11-25',
 true, 'Jan Kowalski', 'jan@example.com'),
('RENT-P3-002', 1, 2, '2026-11-26', '2026-12-06',
 false, 'Anna Nowak', 'anna@example.com'),
('RENT-P3-003', 2, 3, '2026-11-20', '2026-11-30',
 false, 'Piotr Zielinski', 'piotr@example.com');

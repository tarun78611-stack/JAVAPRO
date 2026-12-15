-- ============================================================
-- SAMPLE DATA: student_performance_tracker
-- SAFE SEED SCRIPT: Uses INSERT IGNORE to strictly preserve existing data
-- ============================================================

USE student_performance_tracker;

-- Insert Subjects (if not already present)
INSERT IGNORE INTO subjects (subject_code, subject_name, max_marks, pass_marks, credits) VALUES
('25CSE0202', 'Programming in Java', 100.0, 40.0, 4),
('25CSE0201', 'Data Structures & Algorithms', 100.0, 40.0, 4),
('25CSE0203', 'Database Management Systems', 100.0, 40.0, 3),
('25CSE0204', 'Operating Systems', 100.0, 40.0, 3),
('25CSE0205', 'Computer Networks', 100.0, 40.0, 3);

-- Insert Students (if not already present)
INSERT IGNORE INTO students (roll_number, full_name, email, phone_number, course, semester, section) VALUES
('2310990001', 'Aarav Sharma', 'aarav.sharma@chitkara.edu.in', '9876543210', 'B.E. CSE', 3, 'CSE-A'),
('2310990002', 'Diya Patel', 'diya.patel@chitkara.edu.in', '9876543211', 'B.E. CSE', 3, 'CSE-A'),
('2310990003', 'Rohan Gupta', 'rohan.gupta@chitkara.edu.in', '9876543212', 'B.E. CSE', 3, 'CSE-B'),
('2310990004', 'Ananya Singh', 'ananya.singh@chitkara.edu.in', '9876543213', 'B.E. CSE', 3, 'CSE-B'),
('2310990005', 'Kabir Verma', 'kabir.verma@chitkara.edu.in', '9876543214', 'B.E. CSE', 3, 'CSE-C'),
('2310990006', 'Isha Mehra', 'isha.mehra@chitkara.edu.in', '9876543215', 'B.E. CSE', 3, 'CSE-C'),
('2310990007', 'Vikram Malhotra', 'vikram.m@chitkara.edu.in', '9876543216', 'B.E. CSE', 3, 'CSE-A'),
('2310990008', 'Sneha Kapoor', 'sneha.k@chitkara.edu.in', '9876543217', 'B.E. CSE', 3, 'CSE-B');

-- Enroll Students in Subjects (if not already enrolled)
INSERT IGNORE INTO student_subjects (student_id, subject_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5),
(2, 1), (2, 2), (2, 3), (2, 4), (2, 5),
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5),
(4, 1), (4, 2), (4, 3), (4, 4), (4, 5),
(5, 1), (5, 2), (5, 3), (5, 4), (5, 5),
(6, 1), (6, 2), (6, 3), (6, 4), (6, 5),
(7, 1), (7, 2), (7, 3), (7, 4), (7, 5),
(8, 1), (8, 2), (8, 3), (8, 4), (8, 5);

-- Insert Marks (if not already present)
INSERT IGNORE INTO marks (student_id, subject_id, marks_obtained, grade) VALUES
(1, 1, 95.0, 'A+'), (1, 2, 92.0, 'A+'), (1, 3, 90.0, 'A+'), (1, 4, 88.0, 'A'), (1, 5, 94.0, 'A+'),
(2, 1, 89.0, 'A'), (2, 2, 87.0, 'A'), (2, 3, 85.0, 'A'), (2, 4, 84.0, 'A'), (2, 5, 91.0, 'A+'),
(3, 1, 78.0, 'B+'), (3, 2, 82.0, 'A'), (3, 3, 76.0, 'B+'), (3, 4, 74.0, 'B'), (3, 5, 79.0, 'B+'),
(4, 1, 68.0, 'B'), (4, 2, 70.0, 'B+'), (4, 3, 65.0, 'B'), (4, 4, 62.0, 'C'), (4, 5, 71.0, 'B+'),
(5, 1, 91.0, 'A+'), (5, 2, 89.0, 'A'), (5, 3, 93.0, 'A+'), (5, 4, 87.0, 'A'), (5, 5, 90.0, 'A+'),
(6, 1, 58.0, 'C'), (6, 2, 60.0, 'C'), (6, 3, 52.0, 'D'), (6, 4, 48.0, 'D'), (6, 5, 55.0, 'C'),
(7, 1, 42.0, 'D'), (7, 2, 35.0, 'F'), (7, 3, 45.0, 'D'), (7, 4, 50.0, 'C'), (7, 5, 40.0, 'D'),
(8, 1, 84.0, 'A'), (8, 2, 86.0, 'A'), (8, 3, 81.0, 'A'), (8, 4, 83.0, 'A'), (8, 5, 85.0, 'A');

-- Insert Attendance (if not already present)
INSERT IGNORE INTO attendance (student_id, total_classes, attended_classes, attendance_percentage) VALUES
(1, 60, 57, 95.00),
(2, 60, 54, 90.00),
(3, 60, 48, 80.00),
(4, 60, 45, 75.00),
(5, 60, 58, 96.67),
(6, 60, 41, 68.33),
(7, 60, 36, 60.00),
(8, 60, 52, 86.67);

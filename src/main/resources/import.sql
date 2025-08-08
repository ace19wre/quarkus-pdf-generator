-- Assume you have added the 'day' column as VARCHAR(20):
-- ALTER TABLE Period ADD COLUMN day VARCHAR(20);

-- Insert 3 TimeTable records
INSERT INTO TimeTable (id, year, description, division) VALUES
                                                            (1, '2022', 'First Year - Division A', 'D1'),
                                                            (2, '2022', 'First Year - Division B', 'D2'),
                                                            (3, '2022', 'Second Year - Division A', 'D3');

-- ===== Periods for TimeTable 1 (id=1) =====
INSERT INTO Period (id, subject, teacher, time, room, day, timetable_id) VALUES
                                                                             (1, 'Mathematics', 'Alice Johnson', '08:00-09:00', '101', 'MONDAY', 1),
                                                                             (2, 'Physics', 'Bob Smith', '09:00-10:00', '102', 'TUESDAY', 1),
                                                                             (3, 'Chemistry', 'Clara Lee', '10:00-11:00', '103', 'WEDNESDAY', 1),
                                                                             (4, 'Biology', 'David Wilson', '11:00-12:00', '104', 'THURSDAY', 1),
                                                                             (5, 'English Literature', 'Emma Davis', '12:00-13:00', '105', 'FRIDAY', 1),
                                                                             (6, 'History', 'Frank Moore', '13:00-14:00', '106', 'MONDAY', 1),
                                                                             (7, 'Geography', 'Grace Taylor', '14:00-15:00', '107', 'TUESDAY', 1),
                                                                             (8, 'Computer Science', 'Henry Anderson', '15:00-16:00', '108', 'WEDNESDAY', 1),
                                                                             (9, 'Physical Education', 'Isabella Thomas', '16:00-17:00', 'Gym', 'THURSDAY', 1),
                                                                             (10, 'Art', 'Jack Martinez', '17:00-18:00', '109', 'FRIDAY', 1),
                                                                             (11, 'Philosophy', 'Karen Scott', '08:00-09:00', '110', 'MONDAY', 1),
                                                                             (12, 'Sociology', 'Larry Evans', '09:00-10:00', '111', 'TUESDAY', 1),
                                                                             (13, 'Economics', 'Monica Harris', '10:00-11:00', '112', 'WEDNESDAY', 1),
                                                                             (14, 'Psychology', 'Nathan Young', '11:00-12:00', '113', 'THURSDAY', 1),
                                                                             (15, 'Drama', 'Olivia King', '12:00-13:00', '114', 'FRIDAY', 1),
                                                                             (16, 'Programming', 'Paul Adams', '13:00-14:00', '115', 'MONDAY', 1),
                                                                             (17, 'Yoga', 'Quinn Baker', '14:00-15:00', '116', 'TUESDAY', 1),
                                                                             (18, 'Painting', 'Rachel Clark', '15:00-16:00', '117', 'WEDNESDAY', 1),
                                                                             (19, 'Philosophy', 'Steve Wright', '16:00-17:00', '118', 'THURSDAY', 1),
                                                                             (20, 'Sociology', 'Tina Martin', '17:00-18:00', '119', 'FRIDAY', 1);

-- ===== Periods for TimeTable 2 (id=2) =====
INSERT INTO Period (id, subject, teacher, time, room, day, timetable_id) VALUES
                                                                             (21, 'Mathematics', 'Paul Adams', '08:00-09:00', '101', 'MONDAY', 2),
                                                                             (22, 'Physics', 'Quinn Baker', '09:00-10:00', '102', 'TUESDAY', 2),
                                                                             (23, 'Chemistry', 'Rachel Clark', '10:00-11:00', '103', 'WEDNESDAY', 2),
                                                                             (24, 'Biology', 'Steve Wright', '11:00-12:00', '104', 'THURSDAY', 2),
                                                                             (25, 'English Literature', 'Tina Martin', '12:00-13:00', '105', 'FRIDAY', 2),
                                                                             (26, 'History', 'Uma Nelson', '13:00-14:00', '106', 'MONDAY', 2),
                                                                             (27, 'Geography', 'Victor Perez', '14:00-15:00', '107', 'TUESDAY', 2),
                                                                             (28, 'Computer Science', 'Wendy Robinson', '15:00-16:00', '108', 'WEDNESDAY', 2),
                                                                             (29, 'Physical Education', 'Xavier Walker', '16:00-17:00', 'Gym', 'THURSDAY', 2),
                                                                             (30, 'Art', 'Yvonne Hall', '17:00-18:00', '109', 'FRIDAY', 2),
                                                                             (31, 'Philosophy', 'Zack Green', '08:00-09:00', '110', 'MONDAY', 2),
                                                                             (32, 'Sociology', 'Amy King', '09:00-10:00', '111', 'TUESDAY', 2),
                                                                             (33, 'Economics', 'Ben Lee', '10:00-11:00', '112', 'WEDNESDAY', 2),
                                                                             (34, 'Psychology', 'Cara Mitchell', '11:00-12:00', '113', 'THURSDAY', 2),
                                                                             (35, 'Drama', 'DerekNeil', '12:00-13:00', '114', 'FRIDAY', 2),
                                                                             (36, 'Programming', 'Ella Parker', '13:00-14:00', '115', 'MONDAY', 2),
                                                                             (37, 'Yoga', 'Felix Quinn', '14:00-15:00', '116', 'TUESDAY', 2),
                                                                             (38, 'Painting', 'Gina Ross', '15:00-16:00', '117', 'WEDNESDAY', 2),
                                                                             (39, 'Philosophy', 'Harry Stone', '16:00-17:00', '118', 'THURSDAY', 2),
                                                                             (40, 'Sociology', 'Ivy Turner', '17:00-18:00', '119', 'FRIDAY', 2);

-- ===== Periods for TimeTable 3 (id=3) =====
INSERT INTO Period (id, subject, teacher, time, room, day, timetable_id) VALUES
                                                                             (41, 'Mathematics', 'Ella Parker', '08:00-09:00', '101', 'MONDAY', 3),
                                                                             (42, 'Physics', 'Felix Quinn', '09:00-10:00', '102', 'TUESDAY', 3),
                                                                             (43, 'Chemistry', 'Gina Ross', '10:00-11:00', '103', 'WEDNESDAY', 3),
                                                                             (44, 'Biology', 'Harry Stone', '11:00-12:00', '104', 'THURSDAY', 3),
                                                                             (45, 'English Literature', 'Ivy Turner', '12:00-13:00', '105', 'FRIDAY', 3),
                                                                             (46, 'History', 'Jason Underwood', '13:00-14:00', '106', 'MONDAY', 3),
                                                                             (47, 'Geography', 'Kelly Valentine', '14:00-15:00', '107', 'TUESDAY', 3),
                                                                             (48, 'Computer Science', 'Luke Walker', '15:00-16:00', '108', 'WEDNESDAY', 3),
                                                                             (49, 'Physical Education', 'Megan Young', '16:00-17:00', 'Gym', 'THURSDAY', 3),
                                                                             (50, 'Art', 'Nate Zimmerman', '17:00-18:00', '109', 'FRIDAY', 3),
                                                                             (51, 'Philosophy', 'Olivia Zhang', '08:00-09:00', '110', 'MONDAY', 3),
                                                                             (52, 'Sociology', 'Peter Allen', '09:00-10:00', '111', 'TUESDAY', 3),
                                                                             (53, 'Economics', 'Quincy Barnes', '10:00-11:00', '112', 'WEDNESDAY', 3),
                                                                             (54, 'Psychology', 'Rita Cooper', '11:00-12:00', '113', 'THURSDAY', 3),
                                                                             (55, 'Drama', 'Sam Douglas', '12:00-13:00', '114', 'FRIDAY', 3),
                                                                             (56, 'Programming', 'Tara Ellis', '13:00-14:00', '115', 'MONDAY', 3),
                                                                             (57, 'Yoga', 'Ulysses Ford', '14:00-15:00', '116', 'TUESDAY', 3),
                                                                             (58, 'Painting', 'Vera Grant', '15:00-16:00', '117', 'WEDNESDAY', 3),
                                                                             (59, 'Philosophy', 'Walt Harris', '16:00-17:00', '118', 'THURSDAY', 3),
                                                                             (60, 'Sociology', 'Xena Ivy', '17:00-18:00', '119', 'FRIDAY', 3);

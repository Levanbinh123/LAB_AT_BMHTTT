CREATE USER IF NOT EXISTS 'lab1_user'@'localhost' IDENTIFIED BY 'LabUser@2026';
GRANT SELECT, INSERT ON LAB1_MaHoaCoDien.history TO 'lab1_user'@'localhost';

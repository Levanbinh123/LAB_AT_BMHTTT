USE LAB1_MaHoaCoDien;
SELECT * FROM history ORDER BY id DESC LIMIT 20;
SELECT COUNT(*) AS so_ban_ghi FROM history;
SELECT algorithm, COUNT(*) AS so_lan FROM history GROUP BY algorithm ORDER BY so_lan DESC;

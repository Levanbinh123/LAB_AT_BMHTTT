USE LAB3_MaHoaKhoaCongKhai;
SELECT * FROM History ORDER BY Id DESC LIMIT 30;
SELECT Algorithm,Operation,COUNT(*) AS SoLan FROM History GROUP BY Algorithm,Operation;

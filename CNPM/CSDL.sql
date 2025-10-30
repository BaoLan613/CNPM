SELECT * FROM qlmonan.monan;

INSERT INTO monan (id, so_ban, ten_mon, so_luong, ghi_chu, trang_thai) VALUES
(6, 1, 'Gà rán', 2, 'Ít dầu', 'Chờ làm'),
(7, 2, 'Cơm chiên hải sản', 1, 'Không hành', 'Đang làm'),
(8, 3, 'Bún bò Huế', 3, 'Thêm rau sống', 'Hoàn thành'),
(9, 4, 'Phở bò tái', 2, 'Ít nước', 'Chờ làm'),
(10, 5, 'Mì xào bò', 1, 'Không cay', 'Đang làm'),
(11, 1, 'Lẩu thái', 1, 'Thêm tôm', 'Hoàn thành'),
(12, 2, 'Cơm tấm sườn', 2, 'Thêm mỡ hành', 'Chờ làm'),
(13, 3, 'Bánh mì ốp la', 3, 'Ít tương ớt', 'Đang làm'),
(14, 4, 'Hủ tiếu nam vang', 1, 'Không hành', 'Hoàn thành'),
(15, 5, 'Bún chả Hà Nội', 2, 'Thêm đồ chua', 'Chờ làm');

update monan
set trang_thai = 'Đang làm'
where id = 3

delete from monan
where id =3

package DAO;

import GUI.thongbao;

public class DAO_DoiMK {

    public static void doiMatKhau(String tenUser, String passMoi) {
        String sql = "UPDATE [dbo].[user] "
                   + "SET [password] = N'" + passMoi + "' "
                   + "WHERE tenuser = N'" + tenUser + "'";

        int kq = connection.executeUpdate(sql);

        if (kq > 0) {
            thongbao.thongbao("Đổi mật khẩu thành công", "Thông báo");
        } else {
            thongbao.thongbao("Đổi mật khẩu thất bại", "Thông báo");
        }
    }
}

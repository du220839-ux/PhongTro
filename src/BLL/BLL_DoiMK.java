package BLL;

import GUI.thongbao;

public class BLL_DoiMK {

    public static boolean DoiMK(String passcu, String passmoi, String nhailaipass) {

        if (BLL_dangnhap.userLogin.getTendangnhap() == null) {
            thongbao.thongbao("Bạn chưa đăng nhập", "Thông báo");
            return false;
        }

        String mk = BLL_dangnhap.userLogin.getMk();

        if (!passcu.equals(mk)) {
            thongbao.thongbao("Mật khẩu cũ sai", "Thông báo");
            return false;
        }

        if (!passmoi.equals(nhailaipass)) {
            thongbao.thongbao("Nhập lại mật khẩu sai", "Thông báo");
            return false;
        }

        if (passmoi.length() < 6) {
            thongbao.thongbao("Mật khẩu phải ≥ 6 ký tự", "Thông báo");
            return false;
        }

        DAO.DAO_DoiMK.doiMatKhau(
            BLL_dangnhap.userLogin.getTendangnhap(),
            passmoi
        );

        thongbao.thongbao("Đổi mật khẩu thành công", "Thông báo");
        return true;
    }
}

package BLL;

import DAO.DAO_phieuthue;
import DTO.DTO_phieuthue;

public class BLL_phieuthue {

    public boolean themPhieuThue(DTO_phieuthue pt) {
        // Có thể kiểm tra dữ liệu ở đây
        if (pt.getTenKH().isEmpty()) return false;
        if (pt.getSdt().isEmpty()) return false;

        return DAO_phieuthue.them(pt);
    }
}

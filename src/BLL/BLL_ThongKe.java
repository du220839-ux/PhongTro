package BLL;

import DAO.DAO_ThongKe;
import DTO.DTO_ThongKe;

public class BLL_ThongKe {

    private final DAO_ThongKe dao = new DAO_ThongKe();

    public DTO_ThongKe getThongKe() {
        return dao.layThongKe();
    }
}

package GUI;


import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ChuyenDoi  {
//chuyển đổi từ string->date

    private static final Logger LOGGER = Logger.getLogger(ChuyenDoi.class.getName());

    static DateFormat df = new SimpleDateFormat("dd/mm/yy");

    public static Date GetDate(String ngay) {
        try {
            return df.parse(ngay);
        } catch (ParseException ex) {
            LOGGER.log(Level.FINE, "Lỗi chuyển đổi ngày");
        }
        return null;
    }

    //chuyển đổi từ date->string

    public static String GetDate2(Date date) {
        return df.format(date);
    }
//chuyển đổi định dạng số double -> string
    public static String DinhDangSo(double so){
    return NumberFormat.getNumberInstance().format(so);
    }
    //chuyển từ string-> double
    public static double ChuyenSangSo( String chuSo){
        try {
            return NumberFormat.getNumberInstance().parse(chuSo).doubleValue();
        } catch (ParseException ex) {
            LOGGER.log(Level.FINE, "Lỗi chuyển đổi số");
            return 0;
        }
    }
}


import java.io.FileNotFoundException;

public class database {
    public static DSNhanVien dsNV = new DSNhanVien();
    public static DSKhachHang dsKH = new DSKhachHang();
    public static DSNCC dsNCC = new DSNCC();
    public static DSPNH dsPNH = new DSPNH();
    public static DSHoaDon dsHD = new DSHoaDon();
    public static DSCTHD dsCTHD = new DSCTHD();
    public static DSSG dsGiay = new DSSG();

    public static void docTatCa() throws FileNotFoundException {
        dsNV.docFileTxt("nhanvien.txt");
        dsKH.docFileTxt("khachhang.txt");
        dsNCC.docFile("nhacungcap.txt");
        dsGiay.docFile("giay.txt");
        dsPNH.docFile("phieunhaphang.txt", "chitietphieunhaphang.txt");
        dsHD.docFile("hoadon.txt");
        dsCTHD.docFile("chitiethoadon.txt");
    }

    public static void ghiTatCa() throws FileNotFoundException {
        dsNV.ghiFileTxt("nhanvien.txt");
        dsKH.ghiFileTxt("khachhang.txt");
        dsNCC.ghiFile("nhacungcap.txt");
        dsGiay.ghiFile("giay.txt");
        dsPNH.ghiFile("phieunhaphang.txt", "chitietphieunhaphang.txt");
        dsHD.ghiFile("hoadon.txt");
        dsCTHD.ghiFile("chitiethoadon.txt");
    }
}

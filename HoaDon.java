
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Scanner;

public class HoaDon {

    private String maHD;
    private String maNV;
    private String ngayLapHD;
    private double tongTien;
    private String maKH;
    private DSCTHD dscthd;

    public HoaDon() {
        this.maHD = "";
        this.maNV = "";
        this.ngayLapHD = "";
        this.tongTien = 0.0;
        this.maKH = "";
        this.dscthd = new DSCTHD();
    }

    public HoaDon(String maHD, String maNV, String ngayLapHD, double tongTien, String maKH) {
        this.maHD = maHD;
        this.maNV = maNV;
        this.ngayLapHD = ngayLapHD;
        this.tongTien = tongTien;
        this.maKH = maKH;
        this.dscthd = new DSCTHD();
    }

    public HoaDon(HoaDon hd) {
        this.maHD = hd.maHD;
        this.maNV = hd.maNV;
        this.ngayLapHD = hd.ngayLapHD;
        this.tongTien = hd.tongTien;
        this.maKH = hd.maKH;
        this.dscthd = new DSCTHD(hd.dscthd.getN(), hd.dscthd.getDscthd());
    }

    public void nhap(String[] dsMaHD, String[] maNV, String[] maKH, String[] danhSachMaGiay, Giay[] danhSachGiay) {
        Scanner sc = new Scanner(System.in);
        boolean hopLe = false;

        do {
            System.out.print("Nhap ma hoa don: ");
            this.maHD = sc.nextLine();

            if (Arrays.asList(dsMaHD).contains(this.maHD)) {
                System.out.println(">> Ma hoa don da ton tai! Vui long nhap lai!");
                hopLe = false;
            } else {
                hopLe = true;
            }
        } while (!hopLe);

        do {
            System.out.print("Nhap ma nhan vien: ");
            this.maNV = sc.nextLine();

            if (Arrays.asList(maNV).contains(this.maNV)) {
                hopLe = true;
            } else {
                System.out.println(">> Ma nhan vien khong ton tai! Vui long nhap lai!");
                hopLe = false;
            }
        } while (!hopLe);

        do {
            System.out.print("Nhap ma khach hang: ");
            this.maKH = sc.nextLine();

            if (Arrays.asList(maKH).contains(this.maKH)) {
                hopLe = true;
            } else {
                System.out.println(">> Ma khach hang khong ton tai! Vui long nhap lai!");
                hopLe = false;
            }
        } while (!hopLe);

        System.out.print("Nhap ngay lap (dd/MM/yyyy): ");
        this.ngayLapHD = sc.nextLine();

        System.out.println("=== NHAP CHI TIET HOA DON ===");
        dscthd.nhap(this.maHD, danhSachMaGiay, danhSachGiay);
        this.tongTien = dscthd.tinhTongTien();
    }

    public void xuat() {
        System.out.println("Ma hoa don    : " + maHD);
        System.out.println("Ma nhan vien  : " + maNV);
        System.out.println("Ma khach hang : " + maKH);
        System.out.println("Ngay lap      : " + ngayLapHD);
        System.out.println("Tong tien     : " + tongTien);
        dscthd.xuat(maHD);
    }

    public void xuatKoChiTiet() {
        System.out.printf("| %-10s | %-10s | %-12s | %-15s | %-15.2f |\n",
                maHD, maNV, maKH, ngayLapHD, tongTien);
    }

    public static HoaDon fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) {
            return null;
        }
        try {
            String maHD = parts[0].trim();
            String maNV = parts[1].trim();
            String maKH = parts[2].trim();
            String ngayLapHD = parts[3].trim();
            double tongTien = Double.parseDouble(parts[4].trim());
            HoaDon hd = new HoaDon(maHD, maNV, ngayLapHD, tongTien, maKH);
            return hd;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String toFileString() {
        return String.format("%s|%s|%s|%s|%.2f", maHD, maNV, maKH, ngayLapHD, tongTien);
    }

    public LocalDate getNgayLapLocalDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            return LocalDate.parse(this.ngayLapHD, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public String getMaHD() {
        return maHD;
    }

    public String getMaNV() {
        return maNV;
    }

    public String getMaKH() {
        return maKH;
    }

    public String getNgayLapHD() {
        return ngayLapHD;
    }

    public double getTongTien() {
        return tongTien;
    }

    public DSCTHD getDSCTHD() {
        return dscthd;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public void setNgayLapHD(String ngayLapHD) {
        this.ngayLapHD = ngayLapHD;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }
}

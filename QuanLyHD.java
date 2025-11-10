import java.util.Scanner;

public class QuanLyHD {

    public static void Menu() {
        Scanner sc = new Scanner(System.in);
        int choice;
        DSHoaDon danhSachHoaDon = database.dsHD;
        DSCTHD danhSachCTHD = database.dsCTHD;
        String[] maNV = layDanhSachMaNhanVienHopLe();
        String[] maKH = layDanhSachMaKhachHangHopLe();
        String[] maGiay = layDanhSachMaGiayHopLe();
        Giay[] danhSachGiay = layDanhSachGiay();
        double[] donGia = layDanhSachDonGia();
        int[] soLuongTon = layDanhSachSoLuongTon();

        do {
            System.out.println("\n=========================================");
            System.out.println("||        MENU QUAN LY HOA DON         ||");
            System.out.println("=========================================");
            System.out.println("|| 1. Quan ly Danh Sach Hoa Don        ||");
            System.out.println("|| 2. Quan ly Danh Sach Chi Tiet HD    ||");
            System.out.println("|| 0. Thoat                            ||");
            System.out.println("=========================================");
            System.out.print("Nhap lua chon cua ban: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Lua chon khong hop le, vui long nhap so.");
                sc.nextLine();
                choice = -1;
            }

            switch (choice) {
                case 1:
                    menuHoaDon(danhSachHoaDon, danhSachCTHD, maNV, maKH, maGiay, danhSachGiay);
                    break;
                case 2:
                    menuCTHD(danhSachHoaDon,danhSachCTHD, maGiay, donGia, soLuongTon);
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);
    }

    public static void menuHoaDon(DSHoaDon ds, DSCTHD dsCTHD, String[] maNV, String[] maKH, String[] maGiay, Giay[] danhSachGiay) {
        Scanner sc = new Scanner(System.in);
        int choice;
        String[] dsMaHD = layDanhSachMaHDHienTai(ds);
        CTHD[] danhSachCTHD = dsCTHD.getDscthd();

        do {
            System.out.println("\n--- Quan ly Danh Sach Hoa Don ---");
            System.out.println("1. Them 1 Hoa Don");
            System.out.println("2. Them K Hoa Don");
            System.out.println("3. Xuat danh sach Hoa Don (Man hinh)");
            System.out.println("4. Xoa Hoa Don");
            System.out.println("5. Sua Hoa Don");
            System.out.println("6. Tim kiem Hoa Don");
            System.out.println("7. Thong ke tong thu theo Nhan Vien");
            System.out.println("8. Thong ke tong thu theo Khach hang");
            System.out.println("9. Thong ke tong thu theo Quy");
            System.out.println("0. Quay lai Menu chinh");
            System.out.print("Nhap lua chon: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Lua chon khong hop le, vui long nhap so.");
                sc.nextLine();
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    ds.them(dsMaHD, maNV, maKH, maGiay, danhSachGiay);
                    dsMaHD = layDanhSachMaHDHienTai(ds);
                    break;
                case 2:
                    ds.themKphantu(dsMaHD, maNV, maKH, maGiay, danhSachGiay);
                    dsMaHD = layDanhSachMaHDHienTai(ds);
                    break;
                case 3:
                    ds.xuat();
                    break;
                case 4:
                    ds.xoa(danhSachGiay, danhSachCTHD);
                    dsMaHD = layDanhSachMaHDHienTai(ds);
                    break;
                case 5:
                    ds.sua(maNV, maKH, maGiay, danhSachGiay);
                    break;
                case 6:
                    ds.timKiem();
                    break;
                case 7:
                    ds.thongKeTongThuTheoNV();
                    break;
                case 8:
                    ds.thongKeTongThuTheoKH();
                    break;
                case 9:
                    ds.thongKeTongThuTheoQuy();
                    break;
                case 0:
                    System.out.println("Quay lai Menu chinh...");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);
    }

    public static void menuCTHD(DSHoaDon dshd,DSCTHD ds, String[] maGiay, double[] donGia, int[] soLuongTon) {
        String[] DSmaHD = layDanhSachMaHDHienTai(dshd);
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Quan ly Danh Sach Chi Tiet Hoa Don ---");
            System.out.println("1. Them 1 Chi Tiet Hoa Don");
            System.out.println("2. Them K Chi Tiet Hoa Don");
            System.out.println("3. Xuat danh sach Chi Tiet Hoa Don (Man hinh)");
            System.out.println("4. Xoa Chi Tiet Hoa Don");
            System.out.println("5. Sua Chi Tiet Hoa Don");
            System.out.println("6. Tim kiem Chi Tiet Hoa Don");
            System.out.println("7. Thong ke tong thu theo San Pham");
            System.out.println("0. Quay lai Menu chinh");
            System.out.print("Nhap lua chon: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Lua chon khong hop le, vui long nhap so.");
                sc.nextLine();
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    ds.them(DSmaHD, maGiay, donGia, soLuongTon);
                    CTHD[] dsCT = ds.getDscthd();
                    if (dsCT.length > 0) {
                        new QuanLyHD().capNhatTonKhoSauKhiBan(dsCT[dsCT.length - 1]);
                    }
                    break;
                case 2:
                    int truoc = ds.getN();
                    ds.themKphantu(DSmaHD,maGiay, donGia, soLuongTon);
                    CTHD[] dsCT2 = ds.getDscthd();
                    QuanLyHD qlhd2 = new QuanLyHD();
                    for (int i = truoc; i < dsCT2.length; i++) {
                        qlhd2.capNhatTonKhoSauKhiBan(dsCT2[i]);
                    }
                    break;
                case 3:
                    System.out.print("Nhap ma hoa don can xem chi tiet: ");
                    String maHD = sc.nextLine();
                    ds.xuat(maHD);
                    break;
                case 4:
                    ds.xoa();
                    break;
                case 5:
                    ds.sua();
                    break;
                case 6:
                    ds.timKiem();
                    break;
                case 7:
                    ds.thongKeTongThuTheoSP();
                    break;
                case 0:
                    System.out.println("Quay lai Menu chinh...");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);
    }

    private static String[] layDanhSachMaNhanVienHopLe() {
        return database.dsNV.layDanhSachMaNhanVien();
    }

    private static String[] layDanhSachMaKhachHangHopLe() {
        return database.dsKH.layDanhSachMaKhachHang();
    }

    private static String[] layDanhSachMaGiayHopLe() {
        return database.dsGiay.layTatCaMaGiay();
    }

    private static Giay[] layDanhSachGiay() {
        return database.dsGiay.getDsGiay();
    }

    private static double[] layDanhSachDonGia() {
        Giay[] danhSachGiay = database.dsGiay.getDsGiay();
        double[] donGia = new double[danhSachGiay.length];
        for (int i = 0; i < danhSachGiay.length; i++) {
            donGia[i] = danhSachGiay[i].getDonGia();
        }
        return donGia;
    }

    private static int[] layDanhSachSoLuongTon() {
        Giay[] danhSachGiay = database.dsGiay.getDsGiay();
        int[] soLuongTon = new int[danhSachGiay.length];
        for (int i = 0; i < danhSachGiay.length; i++) {
            soLuongTon[i] = danhSachGiay[i].getSoLuong();
        }
        return soLuongTon;
    }

    private static String[] layDanhSachMaHDHienTai(DSHoaDon ds) {
        String[] dsMa = new String[ds.getN()];
        for (int i = 0; i < ds.getN(); i++) {
            dsMa[i] = ds.getDshd()[i].getMaHD();
        }
        return dsMa;
    }

    public void capNhatTonKhoSauKhiBan(CTHD cthd) {
        DSSG dsGiay = database.dsGiay;
        Giay g = dsGiay.timTheoMa1(cthd.getMaGiay());
        if (g != null) {
            int soLuongCon = g.getSoLuong();
            if (soLuongCon >= cthd.getSoLuong()) {
                g.setSoLuong(soLuongCon - cthd.getSoLuong());
                System.out.println("Da cap nhat ton kho cho " + g.getTenGiay()
                        + ": -" + cthd.getSoLuong() + " (Con " + g.getSoLuong() + ")");
            } else {
                System.out.println("Khong du hang! Con " + soLuongCon + ", yeu cau " + cthd.getSoLuong());
            }
        } else {
            System.out.println("Khong tim thay ma giay " + cthd.getMaGiay());
        }
    }
}

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

class DSPNH {

    private PNH[] dspnh;
    private int n;

    public DSPNH() {
        n = 0;
        dspnh = new PNH[0];
    }

    public DSPNH(int n, PNH[] dspnh2) {
        this.n = n;
        this.dspnh = new PNH[n];
        for (int i = 0; i < n; i++) {
            dspnh[i] = dspnh2[i];
        }
    }

    public void Nhap(String[] maGiay, String[] maNV, String[] manNCC) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so luong phieu nhap hang: ");
        n = sc.nextInt();
        dspnh = new PNH[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Phieu nhap hang thu " + i + 1 + " :");
            dspnh[i] = new PNH();
            dspnh[i].nhap(maGiay, maNV, manNCC);
        }
    }

    public void Xuat() {
        XuatDS();
    }

    public void Xuat1Phieu(PNH pnh) {
        pnh.xuat();
    }

    public void XuatDS() {
        for (int i = 0; i < n; i++) {
            dspnh[i].xuat();
        }
    }

    public void Them(String[] maGiay, String[] maNV, String[] maNCC) {
        dspnh = Arrays.copyOf(dspnh, n + 1);
        dspnh[n] = new PNH();
        dspnh[n].nhap(maGiay, maNV, maNCC);
        n++;
    }

    public void ThemKPhanTu(String[] maGiay, String[] maNV, String[] maNCC) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so luong phieu nhap hang can them");
        int index = sc.nextInt();
        for (int i = 0; i < index; i++) {
            System.out.print("Phieu nhap hang thu " + (i + 1) + " : \n");
            dspnh = Arrays.copyOf(dspnh, n + 1);
            dspnh[n] = new PNH();
            dspnh[n].nhap(maGiay, maNV, maNCC);
            n++;
        }
    }

    public void Xoa() {
        Scanner sc = new Scanner(System.in);
        n = dspnh.length;
        String ma;
        System.out.print("Nhap ma phieu nhap hang can xoa: ");
        ma = sc.nextLine();
        int index = -1;
        for (int i = 0; i < n; i++) {
            if (dspnh[i].getMaPNH().equals(ma)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Khong tim thay phieu nhap hang can xoa!");
            return;
        }
        for (int i = index; i < n - 1; i++) {
            dspnh[i] = dspnh[i + 1];
        }
        dspnh = Arrays.copyOf(dspnh, n - 1);
        n--;
    }

    void XoaTheoMa(String maPNH) {
        int index = -1;
        for (int i = 0; i < n; i++) {
            if (dspnh[i].getMaPNH().equals(maPNH)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Khong tim thay phieu nhap hang can xoa!");
            return;
        }
        for (int i = index; i < n - 1; i++) {
            dspnh[i] = dspnh[i + 1];
        }
        dspnh = Arrays.copyOf(dspnh, n - 1);
        n--;
    }

    public void Sua(String[] maNV, String[] maNCC) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ma phieu nhap hang can sua: ");
        String ma = sc.nextLine();
        int index = -1;
        for (int i = 0; i < n; i++) {
            if (dspnh[i].getMaPNH().equals(ma)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Khong tim thay phieu nhap hang can sua!");
            return;
        }

        int choice;
        do {
            System.out.println("\n=== MENU SUA THONG TIN ===");
            System.out.println("1. Sua ma phieu nhap hang");
            System.out.println("2. Sua ma nhan vien");
            System.out.println("3. Sua ma nha cung cap");
            System.out.println("4. Sua ngay thanh lap phieu nhap hang");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Nhap ma phieu nhap hang moi: ");
                    dspnh[index].setMaPNH(sc.nextLine());
                    System.out.println(">> Da cap nhat ma phieu nhap hang moi!");
                }

                case 2 -> {
                    String maMoi;
                    boolean hopLe;
                    do {
                        System.out.print("Nhap ma nhan vien moi: ");
                        maMoi = sc.nextLine();
                        hopLe = false;
                        for (String m : maNV) {
                            if (m.equals(maMoi)) {
                                hopLe = true;
                                break;
                            }
                        }
                        if (!hopLe) {
                            System.out.println("⚠ Ma nhan vien khong ton tai! Vui long nhap lai.");
                        }
                    } while (!hopLe);
                    dspnh[index].setMaNV(maMoi);
                    System.out.println(">> Da cap nhat ma nhan vien moi!");
                }

                case 3 -> {
                    String maMoi;
                    boolean hopLe;
                    do {
                        System.out.print("Nhap ma nha cung cap moi: ");
                        maMoi = sc.nextLine();
                        hopLe = false;
                        for (String m : maNCC) {
                            if (m.equals(maMoi)) {
                                hopLe = true;
                                break;
                            }
                        }
                        if (!hopLe) {
                            System.out.println("⚠ Ma nha cung cap khong ton tai! Vui long nhap lai.");
                        }
                    } while (!hopLe);
                    dspnh[index].setMaNCC(maMoi);
                    System.out.println(">> Da cap nhat ma nha cung cap moi!");
                }

                case 4 -> {
                    System.out.print("Nhap ngay thanh lap phieu nhap hang moi: ");
                    dspnh[index].setNgay(sc.nextLine());
                    System.out.println(">> Da cap nhat ngay thanh lap phieu nhap hang moi!");
                }

                case 0 ->
                    System.out.println("Thoat sua thong tin!");

                default ->
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);
    }

    public PNH TimKiemMaPNH() {
        Scanner sc = new Scanner(System.in);
        String ma;
        System.out.println("Nhap ma phieu nhap hang can tim: ");
        ma = sc.nextLine();
        for (int i = 0; i < n; i++) {
            if (dspnh[i].getMaPNH().equals(ma)) {
                return dspnh[i];
            }
        }
        System.out.println("Khong tim thay phieu nhap hang");
        return null;
    }

    public PNH[] TimKiemMaNV() {
        Scanner sc = new Scanner(System.in);
        String ma;
        PNH[] ketQua = new PNH[0];
        int dem = 0;
        System.out.println("Nhap ma nhan vien can tim: ");
        ma = sc.nextLine();
        for (int i = 0; i < n; i++) {
            if (dspnh[i].getMaNV().equals(ma)) {
                ketQua = Arrays.copyOf(ketQua, dem + 1);
                ketQua[dem++] = dspnh[i];
            }
        }
        if (dem == 0) {
            System.out.println("Khong tim thay phieu nhap hang co ma nhan vien " + ma);
            return null;
        }
        return ketQua;
    }

    // ================= THỐNG KÊ 1 KHÓA =================
    // Thống kê tổng tiền nhập hàng theo mã nhân viên
    public void thongKeTheoMaNV() {
        if (n == 0) {
            System.out.println("Danh sach phieu nhap hang trong!");
            return;
        }

        System.out.println("\n===== THONG KE TONG TIEN THEO MA NHAN VIEN =====");

        // Lưu các mã NV đã thống kê
        String[] dsMaNV = new String[0];
        double[] tongTienTheoNV = new double[0];
        Integer[] soLuong = new Integer[0];
        int dem = 0;

        for (int i = 0; i < n; i++) {
            String maNV = dspnh[i].getMaNV();
            double tien = dspnh[i].getTongTien();

            boolean found = false;
            for (int j = 0; j < dem; j++) {
                if (dsMaNV[j].equalsIgnoreCase(maNV)) {
                    tongTienTheoNV[j] += tien;
                    soLuong[j]++;
                    found = true;
                    break;
                }
            }
            if (!found) {
                dsMaNV = Arrays.copyOf(dsMaNV, dem + 1);
                tongTienTheoNV = Arrays.copyOf(tongTienTheoNV, dem + 1);
                soLuong = Arrays.copyOf(soLuong, dem + 1);
                dsMaNV[dem] = maNV;
                tongTienTheoNV[dem] = tien;
                soLuong[dem] = 1;
                dem++;
            }
        }

        System.out.printf("%-15s %-15s %-15s\n", "Ma NV", "So luong phieu", "Tong tien nhap");
        System.out.println("----------------------------------");
        for (int i = 0; i < dem; i++) {
            System.out.printf("%-15s %-15d %-15.2f\n", dsMaNV[i], soLuong[i], tongTienTheoNV[i]);
        }
    }

    // ================= THỐNG KÊ THEO QUÝ =================
    public void thongKeTheoQuy() {
        if (n == 0) {
            System.out.println("Danh sach phieu nhap hang trong!");
            return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("\nNhap nam can thong ke (vi du: 2024): ");
        String namCanThongKe = sc.nextLine();
        System.out.println("\n===== THONG KE TONG TIEN THEO QUY NAM " + namCanThongKe + " =====");

        double[] tongTienTheoQuy = new double[4]; // 4 quý
        int[] soLuongTheoQuy = new int[4];

        for (int i = 0; i < n; i++) {
            String ngay = dspnh[i].getNgay(); // dạng dd/MM/yyyy
            double tongTien = dspnh[i].getTongTien();

            // Tách năm từ chuỗi ngày
            String[] parts = ngay.split("/");
            String nam = parts[2].trim();

            if (namCanThongKe.equals(nam)) {
                int quy = layQuyTuNgay(ngay);
                if (quy >= 1 && quy <= 4) {
                    tongTienTheoQuy[quy - 1] += tongTien;
                    soLuongTheoQuy[quy - 1]++;
                }
            }
        }

        System.out.printf("%-10s %-15s %-15s\n", "Quy", "So phieu", "Tong tien nhap");
        System.out.println("-------------------------------------------");
        for (int i = 0; i < 4; i++) {
            if (soLuongTheoQuy[i] > 0) {
                System.out.printf("%-10d %-15d %-15.2f\n", (i + 1), soLuongTheoQuy[i], tongTienTheoQuy[i]);
            }
        }
    }

// ================= HÀM PHỤ TRỢ =================
    private int layQuyTuNgay(String ngay) {
        try {
            // Giả định định dạng dd/MM/yyyy hoặc d/M/yyyy
            String[] parts = ngay.split("/");
            int thang = Integer.parseInt(parts[1]);
            if (thang >= 1 && thang <= 3) {
                return 1;
            }
            if (thang >= 4 && thang <= 6) {
                return 2;
            }
            if (thang >= 7 && thang <= 9) {
                return 3;
            }
            if (thang >= 10 && thang <= 12) {
                return 4;
            }
        } catch (Exception e) {
            // Nếu lỗi định dạng
            System.out.println("Lỗi định dạng ngày: " + ngay);
        }
        return 0;
    }

    public PNH getPNH(int i) {
        return dspnh[i];
    }

    public int getSoLuongPNH() {
        return dspnh.length;
    }

    public void ghiFile(String tenFilePNH, String tenFileCTPNH) {
        try {
            BufferedWriter bwPNH = new BufferedWriter(new FileWriter(tenFilePNH));
            BufferedWriter bwCTPNH = new BufferedWriter(new FileWriter(tenFileCTPNH));

            for (int i = 0; i < n; i++) {
                bwPNH.write(
                        dspnh[i].getMaPNH() + "|"
                        + dspnh[i].getMaNV() + "|"
                        + dspnh[i].getMaNCC() + "|"
                        + dspnh[i].getNgay() + "|"
                        + dspnh[i].getTongTien()
                );
                bwPNH.newLine();

                DSCTPNH dsct = dspnh[i].getDSCTPNH();
                for (int j = 0; j < dsct.getSoLuongChiTiet(); j++) {
                    CTPNH ct = dsct.getChiTiet(j);
                    bwCTPNH.write(
                            ct.getMaPNH() + "|" + ct.getMaGiay() + "|"
                            + ct.getSoLuong() + "|" + ct.getDonGia() + "|"
                            + ct.getThanhTien()
                    );
                    bwCTPNH.newLine();
                }
            }

            bwPNH.close();
            bwCTPNH.close();
        } catch (IOException e) {
            System.out.println("Loi khi ghi file: " + e.getMessage());
        }
    }

    public void docFile(String tenFilePNH, String tenFileCTPNH) {
        try {
            BufferedReader brPNH = new BufferedReader(new FileReader(tenFilePNH));
            BufferedReader brCTPNH = new BufferedReader(new FileReader(tenFileCTPNH));
            String line;
            dspnh = new PNH[0];
            this.n = 0;

            while ((line = brPNH.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    PNH pnh = new PNH(parts[0], parts[1], parts[2], parts[3], Double.parseDouble(parts[4]));
                    dspnh = Arrays.copyOf(dspnh, this.n + 1);
                    dspnh[this.n++] = pnh;
                }
            }
            brPNH.close();

            while ((line = brCTPNH.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String maPNH = parts[0];
                    String maGiay = parts[1];
                    int soLuong = Integer.parseInt(parts[2]);
                    double donGia = Double.parseDouble(parts[3]);
                    double thanhTien = Double.parseDouble(parts[4]);

                    for (int i = 0; i < this.n; i++) {
                        if (dspnh[i].getMaPNH().equals(maPNH)) {
                            DSCTPNH dsctpnh = dspnh[i].getDSCTPNH();
                            CTPNH ctpnh = new CTPNH(maPNH, maGiay, soLuong, donGia, thanhTien);
                            dsctpnh.themChiTiet(ctpnh);
                            dspnh[i].setTongTien(dspnh[i].getTongTien() + thanhTien);
                            break;
                        }
                    }
                }
            }
            brCTPNH.close();
        } catch (IOException e) {
            System.out.println("Loi khi doc file: " + e.getMessage());
        }
    }

    //tong theo nam va ncc
    public void TongTienTheoNamVaNCC() {
        String[] dsncc = new String[0];
        double[] tongtien = new double[0];
        int dem = 0;
        String nam;
        boolean found = false;
        System.out.println("Nhap nam: ");
        nam = sc.nextLine();
        for (int i = 0; i < n; i++) {
            String ncc = dspnh[i].getMaNCC();
            double tongtien2 = dspnh[i].getTongTien();
            String[] ngaypnh = dspnh[i].getNgay().split("/");
            String nampnh = ngaypnh[2];
            if (nampnh.equals(nam)) {
                for (int j = 0; j < dem; dem++) {
                    if (dsncc[j].equals(ncc)) {
                        tongtien[j] += tongtien2;
                        found = true;
                    }
                    if (!found) {
                        dsncc = Arrays.copyOf(dsncc, dem + 1);
                        tongtien = Arrays.copyOf(tongtien, dem + 1);
                        dsncc[dem] = ncc;
                        tongtien[dem] = tongtien2;
                        dem++;
                    }
                }
            }
        }
}

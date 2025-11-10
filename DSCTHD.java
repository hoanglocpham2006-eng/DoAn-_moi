import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class DSCTHD implements HD_Interface {

    private CTHD[] dscthd;
    private int n;

    public DSCTHD() {
        this.n = 0;
        this.dscthd = new CTHD[0];
    }

    public DSCTHD(int n, CTHD[] dscthd2) {
        this.n = n;
        this.dscthd = new CTHD[n];
        for (int i = 0; i < n; i++) {
            this.dscthd[i] = new CTHD(dscthd2[i]);
        }
    }

    @Override
    public void nhap() {
    }

    public boolean docFile(String tenFile) {
        this.n = 0;
        this.dscthd = new CTHD[0];
        System.out.println("Dang doc du lieu Chi Tiet Hoa Don tu file: " + tenFile + "...");

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                CTHD cthd = CTHD.fromFileString(line);
                if (cthd != null) {
                    this.dscthd = Arrays.copyOf(this.dscthd, this.n + 1);
                    this.dscthd[this.n] = cthd;
                    this.n++;
                }
            }
            System.out.println("Doc file Chi Tiet Hoa Don hoan tat. Tong so " + this.n + " Chi Tiet duoc tai.");
            return true;
        } catch (IOException e) {
            System.err.println("LOI DOC FILE CHI TIET HOA DON: " + e.getMessage());
            System.out.println("Du lieu se duoc khoi tao rong.");
            return false;
        }
    }

    public boolean ghiFile(String tenFile) {
        System.out.println("Dang ghi du lieu Chi Tiet Hoa Don ra file: " + tenFile + "...");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (int i = 0; i < this.n; i++) {
                bw.write(this.dscthd[i].toFileString());
                bw.newLine();
            }
            System.out.println("Ghi file Chi Tiet Hoa Don hoan tat.");
            return true;
        } catch (IOException e) {
            System.err.println("LOI GHI FILE CHI TIET HOA DON: " + e.getMessage());
            return false;
        }
    }

    @Override
    public void xuat() {
        if (this.n == 0) {
            System.out.println("Danh sach chi tiet hoa don trong");
            return;
        }
        System.out.println("\n-------------------------------------------------------------");
        System.out.println("               DANH SACH CHI TIET HOA DON");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-15s | %-15s | %-15s |\n",
                "Ma HD", "Ma Giay", "So Luong", "Don Gia", "Thanh Tien");
        System.out.println("-------------------------------------------------------------");
        for (int i = 0; i < this.n; i++) {
            this.dscthd[i].xuat();
        }
        System.out.println("-------------------------------------------------------------");
    }

    public void xuat(String maHD) {
        boolean found = false;
        System.out.println("\n===== CHI TIET HOA DON " + maHD + " =====");
        System.out.println("----------------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-15s | %-15s | %-15s |\n",
                "Ma HD", "Ma Giay", "So Luong", "Don Gia", "Thanh Tien");
        System.out.println("----------------------------------------------------------------------------------");
        for (int i = 0; i < n; i++) {
            if (dscthd[i].getMaHD().equalsIgnoreCase(maHD)) {
                dscthd[i].xuat();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay chi tiet hoa don voi ma: " + maHD);
        }
        System.out.println("----------------------------------------------------------------------------------");
    }

    @Override
    public void xoa() {
        Scanner sc = new Scanner(System.in);
        if (this.n == 0) {
            System.out.println("Danh sach Chi Tiet Hoa Don trong, khong the xoa.");
            return;
        }

        System.out.print("Nhap ma hoa don can xoa chi tiet: ");
        String maHD = sc.nextLine();
        System.out.print("Nhap ma giay can xoa: ");
        String maGiay = sc.nextLine();

        int index = -1;
        for (int i = 0; i < this.n; i++) {
            if (dscthd[i].getMaHD().equalsIgnoreCase(maHD) && dscthd[i].getMaGiay().equalsIgnoreCase(maGiay)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Khong tim thay chi tiet hoa don voi ma HD: " + maHD + " va ma giay: " + maGiay);
            return;
        }

        System.out.print("Ban co chac chan muon xoa chi tiet nay? (y/n): ");
        String confirm = sc.nextLine();
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Da huy thao tac xoa!");
            return;
        }

        hoanTraTonKhoKhiXoaCTHD(dscthd[index]);

        for (int i = index; i < this.n - 1; i++) {
            dscthd[i] = dscthd[i + 1];
        }
        dscthd = Arrays.copyOf(dscthd, this.n - 1);
        this.n--;

        System.out.println("Da xoa thanh cong chi tiet hoa don!");
    }

    private void hoanTraTonKhoKhiXoaCTHD(CTHD cthd) {
        DSSG dsGiay = database.dsGiay;
        Giay g = dsGiay.timTheoMa1(cthd.getMaGiay());
        if (g != null) {
            int soLuongHoanTra = cthd.getSoLuong();
            int tonKhoHienTai = g.getSoLuong();
            g.setSoLuong(tonKhoHienTai + soLuongHoanTra);
            System.out.println("Da hoan tra " + soLuongHoanTra + " " + g.getTenGiay() + " ve kho (Ton kho: " + tonKhoHienTai + " -> " + g.getSoLuong() + ")");
        } else {
            System.out.println("Canh bao: Khong tim thay giay " + cthd.getMaGiay() + " trong kho!");
        }
    }

    @Override
    public void sua() {
        Scanner sc = new Scanner(System.in);
        if (this.n == 0) {
            System.out.println("Danh sach Chi Tiet Hoa Don trong, khong the sua.");
            return;
        }

        System.out.print("Nhap ma hoa don can sua chi tiet: ");
        String maHD = sc.nextLine();
        System.out.print("Nhap ma giay can sua: ");
        String maGiay = sc.nextLine();

        CTHD cthdCanSua = null;
        int index = -1;
        for (int i = 0; i < this.n; i++) {
            if (dscthd[i].getMaHD().equalsIgnoreCase(maHD) && dscthd[i].getMaGiay().equalsIgnoreCase(maGiay)) {
                cthdCanSua = dscthd[i];
                index = i;
                break;
            }
        }

        if (cthdCanSua == null) {
            System.out.println("Khong tim thay chi tiet hoa don voi ma HD: " + maHD + " va ma giay: " + maGiay);
            return;
        }

        System.out.println("Thong tin chi tiet hien tai:");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-15s | %-15s | %-15s |\n",
                "Ma HD", "Ma Giay", "So Luong", "Don Gia", "Thanh Tien");
        System.out.println("-------------------------------------------------------------");
        cthdCanSua.xuat();

        int choice;
        do {
            System.out.println("\n--- Menu Sua Chi Tiet Hoa Don ---");
            System.out.println("1. Sua ma giay");
            System.out.println("2. Sua so luong");
            System.out.println("0. Quay lai");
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
                    String maGiayMoi;
                    boolean hopLe;
                    do {
                        System.out.print("Nhap ma giay moi: ");
                        maGiayMoi = sc.nextLine();
                        hopLe = false;
                        
                        String[] danhSachMaGiay = database.dsGiay.layTatCaMaGiay();
                        for (String ma : danhSachMaGiay) {
                            if (ma.equals(maGiayMoi)) {
                                hopLe = true;
                                break;
                            }
                        }
                        
                        if (!hopLe) {
                            System.out.println("Ma giay khong ton tai! Vui long nhap lai.");
                        }
                    } while (!hopLe);
                    
                    capNhatKhoKhiSuaMaGiay(cthdCanSua, maGiayMoi);
                    cthdCanSua.setMaGiay(maGiayMoi);
                    System.out.println("Cap nhat ma giay moi thanh cong");
                    break;
                    
                case 2:
                    int soLuongCu = cthdCanSua.getSoLuong();
                    System.out.print("Nhap so luong moi: ");
                    int soLuongMoi = sc.nextInt();
                    sc.nextLine();
                    
                    if (soLuongMoi > 0) {
                        capNhatKhoKhiSuaSoLuong(cthdCanSua, soLuongCu, soLuongMoi);
                        cthdCanSua.setSoLuong(soLuongMoi);
                        System.out.println("Cap nhat so luong moi thanh cong");
                    } else {
                        System.out.println("So luong phai lon hon 0!");
                    }
                    break;
                    
                case 0:
                    System.out.println("Da thoat chuc nang sua!");
                    break;
                    
                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai");
                    break;
            }
        } while (choice != 0);
    }

    private void capNhatKhoKhiSuaMaGiay(CTHD cthd, String maGiayMoi) {
        DSSG dsGiay = database.dsGiay;
        
        Giay gCu = dsGiay.timTheoMa1(cthd.getMaGiay());
        if (gCu != null) {
            gCu.setSoLuong(gCu.getSoLuong() + cthd.getSoLuong());
            System.out.println("Hoan tra " + cthd.getSoLuong() + " " + gCu.getTenGiay() + " ve kho");
        }
        
        Giay gMoi = dsGiay.timTheoMa1(maGiayMoi);
        if (gMoi != null) {
            if (gMoi.getSoLuong() >= cthd.getSoLuong()) {
                gMoi.setSoLuong(gMoi.getSoLuong() - cthd.getSoLuong());
                System.out.println("Tru " + cthd.getSoLuong() + " " + gMoi.getTenGiay() + " khoi kho");
            } else {
                System.out.println("Canh bao: Khong du ton kho cho " + maGiayMoi + " (Ton: " + gMoi.getSoLuong() + ", Can: " + cthd.getSoLuong() + ")");
            }
        }
    }

    private void capNhatKhoKhiSuaSoLuong(CTHD cthd, int soLuongCu, int soLuongMoi) {
        DSSG dsGiay = database.dsGiay;
        Giay g = dsGiay.timTheoMa1(cthd.getMaGiay());
        
        if (g != null) {
            int chenhLech = soLuongMoi - soLuongCu;
            if (chenhLech > 0) {
                if (g.getSoLuong() >= chenhLech) {
                    g.setSoLuong(g.getSoLuong() - chenhLech);
                    System.out.println("Tru them " + chenhLech + " " + g.getTenGiay() + " khoi kho");
                } else {
                    System.out.println("Canh bao: Khong du ton kho! (Ton: " + g.getSoLuong() + ", Can them: " + chenhLech + ")");
                }
            } else if (chenhLech < 0) {
                g.setSoLuong(g.getSoLuong() + Math.abs(chenhLech));
                System.out.println("Hoan tra " + Math.abs(chenhLech) + " " + g.getTenGiay() + " ve kho");
            }
        }
    }

    @Override
    public void timKiem() {
        if (this.n == 0) {
            System.out.println("Danh sach Chi Tiet Hoa Don trong, khong the tim kiem.");
            return;
        }

        CTHD[] ketQua = timkiem();
        if (ketQua.length > 0) {
            System.out.println("\n-------------------------------------------------------------");
            System.out.printf("| %-10s | %-10s | %-15s | %-15s | %-15s |\n",
                    "Ma HD", "Ma Giay", "So Luong", "Don Gia", "Thanh Tien");
            System.out.println("-------------------------------------------------------------");
            for (CTHD cthd : ketQua) {
                cthd.xuat();
            }
            System.out.println("-------------------------------------------------------------");
        }
    }

    public CTHD[] timkiem() {
        Scanner sc = new Scanner(System.in);
        if (this.n == 0) {
            return new CTHD[0];
        }

        System.out.println("--- Tim kiem Chi Tiet Hoa Don (Nhieu khoa & Gan dung) ---");
        System.out.print("Nhap Ma Hoa Don can tim (Bo trong de bo qua): ");
        String maHDCanTim = sc.nextLine().trim().toLowerCase();

        System.out.print("Nhap Ma Giay can tim (Bo trong de bo qua): ");
        String maGiayCanTim = sc.nextLine().trim().toLowerCase();

        if (maHDCanTim.isEmpty() && maGiayCanTim.isEmpty()) {
            System.out.println("Vui long nhap it nhat mot tieu chi tim kiem (Ma HD hoac Ma Giay).");
            return new CTHD[0];
        }

        CTHD[] ketQuaTam = new CTHD[this.n];
        int count = 0;

        for (int i = 0; i < this.n; i++) {
            CTHD currentCTHD = this.dscthd[i];
            boolean matchHD = true;
            boolean matchGiay = true;

            if (!maHDCanTim.isEmpty()) {
                if (!currentCTHD.getMaHD().toLowerCase().contains(maHDCanTim)) {
                    matchHD = false;
                }
            }

            if (!maGiayCanTim.isEmpty()) {
                if (!currentCTHD.getMaGiay().toLowerCase().contains(maGiayCanTim)) {
                    matchGiay = false;
                }
            }

            if (matchHD && matchGiay) {
                ketQuaTam[count] = currentCTHD;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Khong tim thay Chi Tiet Hoa Don nao phu hop.");
            return new CTHD[0];
        } else {
            System.out.println("Tim thay " + count + " Chi Tiet Hoa Don phu hop:");
            return Arrays.copyOf(ketQuaTam, count);
        }
    }

    public void thongKeTongThuTheoSP() {
        if (this.n == 0) {
            System.out.println("Danh sach Chi Tiet Hoa Don trong, khong the thong ke.");
            return;
        }
        String[] arr = new String[0];
        double[] totalSum = new double[0];
        int count = 0;

        for (int i = 0; i < this.n; i++) {
            CTHD cthd = this.dscthd[i];
            String maGiay = cthd.getMaGiay();
            double thanhTien = cthd.getThanhTien();
            int index = -1;

            for (int j = 0; j < count; j++) {
                if (arr[j].equals(maGiay)) {
                    index = j;
                    break;
                }
            }

            if (index == -1) {
                count++;
                arr = Arrays.copyOf(arr, count);
                totalSum = Arrays.copyOf(totalSum, count);
                arr[count - 1] = maGiay;
                totalSum[count - 1] = thanhTien;
            } else {
                totalSum[index] += thanhTien;
            }
        }

        System.out.println("\n=============================================");
        System.out.println("THONG KE TONG THU THEO SAN PHAM");
        System.out.println("=============================================");
        System.out.printf("| %-15s | %-20s |%n", "Ma San Pham", "Tong Tien (VND)");
        System.out.println("---------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("| %-15s | %,.2f |%n",
                    arr[i],
                    totalSum[i]);
        }
        System.out.println("---------------------------------------------");
    }

    public void themChiTiet(CTHD cthd) {
        dscthd = Arrays.copyOf(dscthd, n + 1);
        dscthd[n++] = cthd;
    }

    public void nhap(String maHD, String[] danhSachMaGiay, Giay[] danhSachGiay) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong chi tiet hoa don: ");
        if (sc.hasNextInt()) {
            n = sc.nextInt();
            sc.nextLine();
        } else {
            System.out.println("So luong khong hop le, dat mac dinh 0.");
            n = 0;
            sc.next();
            return;
        }

        dscthd = new CTHD[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap chi tiet thu " + (i + 1) + " :");
            dscthd[i] = new CTHD();

            boolean success = dscthd[i].nhap(maHD, danhSachMaGiay, danhSachGiay);

            if (success) {
                System.out.println("Da them chi tiet hoa don thu " + (i + 1));
            } else {
                System.out.println("Them chi tiet hoa don thu " + (i + 1) + " that bai!");
                i--;
            }
        }
    }

    public double tinhTongTien() {
        double tong = 0;
        for (int i = 0; i < n; i++) {
            tong += dscthd[i].getThanhTien();
        }
        return tong;
    }

    @Override
    public void them(String[] dsMaHD, String[] danhSachMaGiay, double[] danhSachDonGia, int[] danhSachSoLuongTon) {
        Scanner sc = new Scanner(System.in);
        this.dscthd = Arrays.copyOf(this.dscthd, this.n + 1);
        this.dscthd[this.n] = new CTHD();

        System.out.println("=== NHAP CHI TIET HOA DON MOI ===");

        String maHD;
        boolean trung;
        do {
            System.out.print("Nhap ma hoa don: ");
            maHD = sc.nextLine();
            trung = false;
            for (String dsMaHD1 : dsMaHD) {
                if (maHD.equals(dsMaHD1)) {
                    System.out.println("Ma hoa don da ton tai, vui long nhap ma khac.");
                    trung = true;
                    break;
                }
            }
        } while (trung);

        boolean nhapThanhCong = this.dscthd[this.n].nhap(maHD, danhSachMaGiay, danhSachDonGia, danhSachSoLuongTon);

        if (nhapThanhCong) {
            this.n++;
            System.out.println("Da them thanh cong chi tiet hoa don.");
        } else {
            System.out.println("Them chi tiet hoa don that bai.");
            this.dscthd = Arrays.copyOf(this.dscthd, this.n);
        }
    }

    @Override
    public void themKphantu(String[] dsMaHD, String[] danhSachMaGiay, double[] danhSachDonGia, int[] danhSachSoLuongTon) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong chi tiet hoa don can them (k): ");
        int k = sc.nextInt();
        sc.nextLine();

        if (k <= 0) {
            System.out.println("So luong chi tiet hoa don can them phai lon hon 0.");
            return;
        }

        String maHD;
        boolean trung;
        do {
            System.out.print("Nhap ma hoa don chung cho tat ca chi tiet: ");
            maHD = sc.nextLine();
            trung = false;
            for (String dsMaHD1 : dsMaHD) {
                if (maHD.equals(dsMaHD1)) {
                    System.out.println("Ma hoa don da ton tai, vui long nhap ma khac.");
                    trung = true;
                    break;
                }
            }
        } while (trung);

        int soLuongThemThanhCong = 0;
        this.dscthd = Arrays.copyOf(this.dscthd, this.n + k);

        for (int i = 0; i < k; i++) {
            System.out.println("\n=== NHAP CHI TIET HOA DON THU " + (i + 1) + " ===");
            this.dscthd[this.n + i] = new CTHD();

            boolean nhapThanhCong = this.dscthd[this.n + i].nhap(maHD, danhSachMaGiay, danhSachDonGia, danhSachSoLuongTon);

            if (nhapThanhCong) {
                soLuongThemThanhCong++;
                System.out.println("Da them chi tiet thu " + (i + 1));
            } else {
                System.out.println("Them chi tiet thu " + (i + 1) + " that bai.");
            }
        }

        this.n += soLuongThemThanhCong;

        if (soLuongThemThanhCong < k) {
            this.dscthd = Arrays.copyOf(this.dscthd, this.n);
            System.out.println("Da them thanh cong " + soLuongThemThanhCong + "/" + k + " chi tiet hoa don.");
        } else {
            System.out.println("Da them thanh cong " + k + " chi tiet hoa don vao danh sach.");
        }
    }

    public CTHD[] getDscthd() {
        return dscthd;
    }

    public void setDscthd(CTHD[] dscthd) {
        this.dscthd = dscthd;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }
}
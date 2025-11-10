import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class DSHoaDon implements HD_Interface2 {
    private HoaDon[] dshd;
    private int n;

    public DSHoaDon(){
        this.n=0;
        this.dshd= new HoaDon[0];
    }
    
    public DSHoaDon(int n,HoaDon[] dshd2) {
        this.n=n;
        this.dshd=new HoaDon[n];
        for(int i=0;i<n;i++) {
            this.dshd[i] =new HoaDon(dshd2[i]);
        }
    }
    
    @Override
    public void nhap() {
        
    }

    public boolean docFile(String tenFile) {
        this.n = 0;
        this.dshd = new HoaDon[0];
        System.out.println("Dang doc du lieu Hoa Don tu file: " + tenFile + "...");

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                HoaDon hd = HoaDon.fromFileString(line);
                if (hd != null) {
                    this.dshd = Arrays.copyOf(this.dshd, this.n + 1);
                    this.dshd[this.n] = hd;
                    this.n++;
                }
            }
            System.out.println("Doc file Hoa Don hoan tat. Tong so " + this.n + " Hoa Don duoc tai.");
            return true;
        } catch (IOException e) {
            System.err.println("LOI DOC FILE HOA DON: " + e.getMessage());
            System.out.println("Du lieu se duoc khoi tao rong.");
            return false;
        }
    }

    public boolean ghiFile(String tenFile) {
        System.out.println("Dang ghi du lieu Hoa Don ra file: " + tenFile + "...");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (int i = 0; i < this.n; i++) {
                bw.write(this.dshd[i].toFileString());
                bw.newLine();
            }
            System.out.println("Ghi file Hoa Don hoan tat.");
            return true;
        } catch (IOException e) {
            System.err.println("LOI GHI FILE HOA DON: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public void xuat() {
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong.");
            return;
        }
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("                   DANH SACH HOA DON");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-12s | %-15s | %-15s |\n", 
            "Ma HD", "Ma NV", "Ma KH", "Ngay Lap", "Tong Tien");
        System.out.println("--------------------------------------------------------------------------------");
        for (int i = 0; i < this.n; i++) {
            this.dshd[i].xuatKoChiTiet();
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void them(String[] dsMaHD, String[] maNV, String[] maKH, String[] danhSachMaGiay, Giay[] danhSachGiay) {
    Scanner sc=new Scanner(System.in);
    this.dshd = Arrays.copyOf(this.dshd, this.n + 1);
    this.dshd[this.n] = new HoaDon();
    System.out.println("Nhap hoa don can them:");
    this.dshd[this.n].nhap(dsMaHD, maNV, maKH, danhSachMaGiay, danhSachGiay);
    
    HoaDon hdMoi = this.dshd[this.n];
    DSCTHD dsCTHDToanCuc = database.dsCTHD;
    
    CTHD[] dsCTHDCuaHoaDon = hdMoi.getDSCTHD().getDscthd();
    for (CTHD cthd : dsCTHDCuaHoaDon) {
        dsCTHDToanCuc.themChiTiet(cthd);
    }
    
    this.n++;
    System.out.println("Da them thanh cong mot hoa don vao danh sach.");
}
    
    
    public void themKphantu(String[] dsMaHD, String[] maNV, String[] maKH, String[] danhSachMaGiay, Giay[] danhSachGiay) {
    Scanner sc =new Scanner(System.in);
    System.out.print("Nhap so luong hoa don can them (k): ");
    int k = sc.nextInt();
    sc.nextLine(); 
    if (k <= 0) {
        System.out.println("So luong hoa don can them phai lon hon 0.");
        return;
    }
    this.dshd = Arrays.copyOf(this.dshd, this.n + k);
    
    DSCTHD dsCTHDToanCuc = database.dsCTHD;
    
    for (int i = 0; i < k; i++) {
        System.out.println("Nhap hoa don thu " + (this.n + i + 1));
        this.dshd[this.n + i] = new HoaDon();
        this.dshd[this.n + i].nhap(dsMaHD, maNV, maKH, danhSachMaGiay, danhSachGiay);
        
        HoaDon hdMoi = this.dshd[this.n + i];
        CTHD[] dsCTHDCuaHoaDon = hdMoi.getDSCTHD().getDscthd();
        for (CTHD cthd : dsCTHDCuaHoaDon) {
            dsCTHDToanCuc.themChiTiet(cthd);
        }
    }
    this.n += k;
    System.out.println("Da them thanh cong " + k + " hoa don vao danh sach.");
}

    public void xoa(Giay[] danhSachGiay, CTHD[] danhSachCTHD) {
        Scanner sc = new Scanner(System.in);
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong, khong the xoa.");
            return;
        }
        
        System.out.print("Nhap ma hoa don can xoa: ");
        String ma = sc.nextLine();
        int index = -1;
        
        for (int i = 0; i < this.n; i++) {
            if (this.dshd[i].getMaHD().equals(ma)) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Khong tim thay hoa don co ma: " + ma);
            return;
        }

        // XAC NHAN XOA
        System.out.print("Ban co chac chan muon xoa hoa don " + ma + "? (y/n): ");
        String confirm = sc.nextLine();
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Da huy thao tac xoa!");
            return;
        }

        // HOAN TRA TON KHO
        System.out.println("\n=== DANG HOAN TRA TON KHO ===");
        boolean daHoanTra = hoanTraTonKhoKhiXoaHD(this.dshd[index].getMaHD(), danhSachGiay, danhSachCTHD);
        
        if (daHoanTra) {
            System.out.println("Da hoan tra ton kho thanh cong!");
        } else {
            System.out.println("Hoa don khong co chi tiet nao.");
        }

        // XOA HOA DON
        for (int i = index; i < this.n - 1; i++) {
            this.dshd[i] = this.dshd[i + 1];
        }
        this.dshd = Arrays.copyOf(this.dshd, this.n - 1);
        this.n--;
        
        System.out.println("Da xoa thanh cong hoa don: " + ma);
    }

    public void sua(String[] maNV, String[] maKH, String[] danhSachMaGiay, Giay[] danhSachGiay) {
        Scanner sc = new Scanner(System.in);
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong, khong the sua.");
            return;
        }
        
        System.out.print("Nhap ma hoa don can sua: ");
        String ma = sc.nextLine();
        HoaDon hdCanSua = null;
        int index = -1;
        
        for (int i = 0; i < this.n; i++) {
            if (this.dshd[i].getMaHD().equals(ma)) {
                hdCanSua = this.dshd[i];
                index = i;
                break;
            }
        }
        
        if (hdCanSua == null) {
            System.out.println("Khong tim thay hoa don co ma: " + ma);
            return;
        }

        int choice;
        do {
            System.out.println("\n--- Menu Sua Hoa Don Ma: " + ma + " ---");
            System.out.println("1. Sua ma nhan vien");
            System.out.println("2. Sua ma hoa don");
            System.out.println("3. Sua ngay lap hoa don");
            System.out.println("4. Sua ma khach hang");
            System.out.println("5. Sua chi tiet hoa don");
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
                    String maMoiNV;
                    boolean hopLeNV;
                    do {
                        System.out.print("Nhap ma nhan vien moi: ");
                        maMoiNV = sc.nextLine();
                        hopLeNV = false;
                        for (String m : maNV) {
                            if (m.equals(maMoiNV)) {
                                hopLeNV = true;
                                break;
                            }
                        }
                        if (!hopLeNV) {
                            System.out.println("Ma nhan vien khong ton tai! Vui long nhap lai.");
                        }
                    } while (!hopLeNV);
                    hdCanSua.setMaNV(maMoiNV);
                    System.out.println("Cap nhat ma nhan vien moi thanh cong");
                    break;
                case 2:
                    System.out.print("Nhap ma hoa don moi: ");
                    String maHDMoi = sc.nextLine();
                    // Kiem tra trung ma truoc khi doi
                    if (!kiemTraTrungMaHD(maHDMoi) || maHDMoi.equals(ma)) {
                        hdCanSua.setMaHD(maHDMoi);
                        System.out.println("Cap nhat ma hoa don moi thanh cong");
                    } else {
                        System.out.println("Ma hoa don da ton tai! Vui long nhap ma khac.");
                    }
                    break;
                case 3:
                    System.out.print("Nhap ngay lap moi (dd/MM/yyyy): ");
                    hdCanSua.setNgayLapHD(sc.nextLine());
                    System.out.println("Cap nhat ngay lap moi thanh cong");
                    break;
                case 4:
                    String maMoiKH;
                    boolean hopLeKH;
                    do {
                        System.out.print("Nhap ma khach hang moi: ");
                        maMoiKH = sc.nextLine();
                        hopLeKH = false;
                        for (String m : maKH) {
                            if (m.equals(maMoiKH)) {
                                hopLeKH = true;
                                break;
                            }
                        }
                        if (!hopLeKH) {
                            System.out.println("Ma khach hang khong ton tai! Vui long nhap lai.");
                        }
                    } while (!hopLeKH);
                    hdCanSua.setMaKH(maMoiKH);
                    System.out.println("Cap nhat ma khach hang moi thanh cong");
                    break;
                case 5:
                    // SUA CHI TIET HOA DON + CAP NHAT KHO
                    suaChiTietHoaDon(ma, danhSachMaGiay, danhSachGiay);
                    // Cap nhat lai tong tien sau khi sua chi tiet
                    capNhatTongTienHoaDon(hdCanSua);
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

    @Override
    public void timKiem() {
        Scanner sc=new Scanner(System.in);
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong, khong the tim kiem.");
            return;
        }

        HoaDon[] ketQua = timkiem();
        if (ketQua.length > 0) {
            System.out.println("\nThong tin Hoa Don tim duoc:");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.printf("| %-10s | %-10s | %-12s | %-15s | %-15s |\n", 
                "Ma HD", "Ma NV", "Ma KH", "Ngay Lap", "Tong Tien");
            System.out.println("--------------------------------------------------------------------------------");
            for (HoaDon hdKetQua : ketQua) {
                hdKetQua.xuatKoChiTiet();
            }
            System.out.println("--------------------------------------------------------------------------------");
        }
    }

    // ==================== CAC PHUONG THUC HO TRO ====================
    
    // KIEM TRA TRUNG MA HOA DON
    private boolean kiemTraTrungMaHD(String maHD) {
        for (int i = 0; i < this.n; i++) {
            if (this.dshd[i].getMaHD().equals(maHD)) {
                return true;
            }
        }
        return false;
    }

    // HOAN TRA TON KHO KHI XOA HOA DON
    private boolean hoanTraTonKhoKhiXoaHD(String maHD, Giay[] danhSachGiay, CTHD[] danhSachCTHD) {
        boolean coChiTiet = false;
        
        System.out.println("Dang tim chi tiet hoa don " + maHD + "...");
        
        for (CTHD ct : danhSachCTHD) {
            if (ct.getMaHD().equals(maHD)) {
                Giay g = timGiayTheoMa(ct.getMaGiay(), danhSachGiay);
                if (g != null) {
                    int soLuongHoanTra = ct.getSoLuong();
                    int tonKhoHienTai = g.getSoLuong();
                    g.setSoLuong(tonKhoHienTai + soLuongHoanTra);
                    
                    System.out.println("Hoan tra " + soLuongHoanTra + " " + g.getMaGiay() + 
                                     " (Ton kho: " + tonKhoHienTai + " -> " + g.getSoLuong() + ")");
                    coChiTiet = true;
                } else {
                    System.out.println("Canh bao: Khong tim thay giay " + ct.getMaGiay() + " trong kho!");
                }
            }
        }
        
        return coChiTiet;
    }

    private Giay timGiayTheoMa(String maGiay, Giay[] danhSachGiay) {
        for (Giay g : danhSachGiay) {
            if (g.getMaGiay().equals(maGiay)) {
                return g;
            }
        }
        return null;
    }

    // SUA CHI TIET HOA DON + CAP NHAT KHO
    private void suaChiTietHoaDon(String maHD, String[] danhSachMaGiay, Giay[] danhSachGiay) {
        DSCTHD dscthd = new DSCTHD();
        boolean found = false;
        
        System.out.println("\n=== DANH SACH CHI TIET HOA DON " + maHD + " ===");
        
        // Hien thi tat ca chi tiet cua hoa don
        for (int i = 0; i < dscthd.getN(); i++) {
            CTHD ct = dscthd.getDscthd()[i];
            if (ct.getMaHD().equals(maHD)) {
                System.out.println("STT " + (i + 1) + ":");
                ct.xuat();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Khong co chi tiet nao cho hoa don nay!");
            return;
        }
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap STT chi tiet muon sua: ");
        int stt = sc.nextInt();
        sc.nextLine();
        
        if (stt < 1 || stt > dscthd.getN()) {
            System.out.println("STT khong hop le!");
            return;
        }
        
        CTHD ctSua = dscthd.getDscthd()[stt - 1];
        if (!ctSua.getMaHD().equals(maHD)) {
            System.out.println("Chi tiet khong thuoc hoa don nay!");
            return;
        }
        
        // Luu thong tin cu de hoan tra kho
        String maGiayCu = ctSua.getMaGiay();
        int soLuongCu = ctSua.getSoLuong();
        
        System.out.println("\n=== SUA CHI TIET ===");
        System.out.print("Nhap ma giay moi (bo trong de giu nguyen): ");
        String maGiayMoi = sc.nextLine();
        if (!maGiayMoi.trim().isEmpty()) {
            // Kiem tra ma giay moi co hop le khong
            boolean hopLe = false;
            for (String ma : danhSachMaGiay) {
                if (ma.equals(maGiayMoi)) {
                    hopLe = true;
                    break;
                }
            }
            if (!hopLe) {
                System.out.println("Ma giay khong ton tai! Giu nguyen ma cu.");
            } else {
                ctSua.setMaGiay(maGiayMoi);
            }
        }
        
        System.out.print("Nhap so luong moi (nhap -1 de giu nguyen): ");
        int soLuongMoi = sc.nextInt();
        sc.nextLine();
        
        if (soLuongMoi != -1) {
            // CAP NHAT KHO KHI SUA SO LUONG
            capNhatKhoKhiSuaSoLuong(maGiayCu, soLuongCu, ctSua.getMaGiay(), soLuongMoi, danhSachGiay);
            ctSua.setSoLuong(soLuongMoi);
        }
        
        System.out.print("Nhap don gia moi (nhap -1 de giu nguyen): ");
        double donGiaMoi = sc.nextDouble();
        sc.nextLine();
        if (donGiaMoi != -1) {
            ctSua.setDonGia(donGiaMoi);
        }
        
        System.out.println("Da cap nhat chi tiet hoa don!");
    }

    // CAP NHAT KHO KHI SUA SO LUONG
    private void capNhatKhoKhiSuaSoLuong(String maGiayCu, int soLuongCu, String maGiayMoi, int soLuongMoi, Giay[] danhSachGiay) {
        // Hoan tra kho cho ma giay cu
        if (!maGiayCu.isEmpty()) {
            Giay gCu = timGiayTheoMa(maGiayCu, danhSachGiay);
            if (gCu != null) {
                gCu.setSoLuong(gCu.getSoLuong() + soLuongCu);
                System.out.println("Hoan tra " + soLuongCu + " " + maGiayCu + " ve kho");
            }
        }
        
        // Tru kho cho ma giay moi
        if (!maGiayMoi.isEmpty()) {
            Giay gMoi = timGiayTheoMa(maGiayMoi, danhSachGiay);
            if (gMoi != null) {
                // Kiem tra ton kho du khong
                if (gMoi.getSoLuong() >= soLuongMoi) {
                    gMoi.setSoLuong(gMoi.getSoLuong() - soLuongMoi);
                    System.out.println("Tru " + soLuongMoi + " " + maGiayMoi + " khoi kho");
                } else {
                    System.out.println("Canh bao: Khong du ton kho cho " + maGiayMoi + 
                                     " (Ton: " + gMoi.getSoLuong() + ", Can: " + soLuongMoi + ")");
                }
            }
        }
    }

    // CAP NHAT LAI TONG TIEN HOA DON
    private void capNhatTongTienHoaDon(HoaDon hd) {
        DSCTHD dscthd = new DSCTHD();
        double tongTienMoi = 0;
        
        for (int i = 0; i < dscthd.getN(); i++) {
            CTHD ct = dscthd.getDscthd()[i];
            if (ct.getMaHD().equals(hd.getMaHD())) {
                tongTienMoi += ct.getThanhTien();
            }
        }
        
        hd.setTongTien(tongTienMoi);
        System.out.println("Da cap nhat tong tien hoa don: " + tongTienMoi);
    }

    public HoaDon[] timkiem() {
        Scanner sc =new Scanner(System.in);
        if (this.n == 0) {
            return new HoaDon[0];
        }

        System.out.println("--- Tim kiem Hoa Don  ---");
        System.out.print("Nhap Ma Hoa Don (Bo trong de bo qua): ");
        String maHDCanTim = sc.nextLine().trim().toLowerCase(); 

        System.out.print("Nhap Ma Khach Hang (Bo trong de bo qua): ");
        String maKHCanTim = sc.nextLine().trim().toLowerCase(); 

        System.out.print("Nhap Ma Nhan Vien (Bo trong de bo qua): ");
        String maNVCanTim = sc.nextLine().trim().toLowerCase(); 

        if (maHDCanTim.isEmpty() && maKHCanTim.isEmpty() && maNVCanTim.isEmpty()) {
            System.out.println("Vui long nhap it nhat mot tieu chi tim kiem.");
            return new HoaDon[0];
        }

        HoaDon[] ketQuaTam = new HoaDon[this.n];
        int count = 0;

        for (int i = 0; i < this.n; i++) {
            HoaDon currentHD = this.dshd[i];
            boolean matchHD = true;
            boolean matchKH = true;
            boolean matchNV = true;

            if (!maHDCanTim.isEmpty()) {
                if (!currentHD.getMaHD().toLowerCase().contains(maHDCanTim)) {
                    matchHD = false;
                }
            }

            if (!maKHCanTim.isEmpty()) {
                if (!currentHD.getMaKH().toLowerCase().contains(maKHCanTim)) {
                    matchKH = false;
                }
            }

            if (!maNVCanTim.isEmpty()) {
                if (!currentHD.getMaNV().toLowerCase().contains(maNVCanTim)) {
                    matchNV = false;
                }
            }

            if (matchHD && matchKH && matchNV) {
                ketQuaTam[count] = currentHD;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Khong tim thay Hoa Don nao phu hop.");
            return new HoaDon[0];
        } else {
            return Arrays.copyOf(ketQuaTam, count);
        }
    }

    public void thongKeTongThuTheoNV() {
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong, khong the thong ke.");
            return;
        }
        String[] arr=new String[0];
        double[] totalSum=new double[0];
        int count=0;
        for(int i=0;i<this.n;i++) {
            HoaDon hd=this.dshd[i];
            String maNV=hd.getMaNV();
            double tongTienHD=hd.getTongTien();
            int index=-1;
            for(int j=0;j<count;j++) {
                if(arr[j].equals(maNV)) {
                    index=j;
                    break;
                }
            }
            if(index==-1) {
                count++;
                arr=Arrays.copyOf(arr, count);
                totalSum=Arrays.copyOf(totalSum, count);
                arr[count-1]=maNV;
                totalSum[count-1]=tongTienHD;
            }
            else {
                totalSum[index]+=tongTienHD;
            }
        }
        System.out.println("\n=============================================");
        System.out.println("THONG KE TONG THU THEO NHAN VIEN");
        System.out.println("=============================================");
        System.out.printf("| %-15s | %-20s |%n", "Ma Nhan Vien", "Tong Tien (VND)");
        System.out.println("---------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("| %-15s | %,.2f |%n", 
                arr[i], 
                totalSum[i]);
        }
        System.out.println("---------------------------------------------");
    }

    public void thongKeTongThuTheoKH() {
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong, khong the thong ke.");
            return;
        }
        String[] arr=new String[0];
        double[] totalSum=new double[0];
        int count=0;
        for(int i=0;i<this.n;i++) {
            HoaDon hd=this.dshd[i];
            String maKH=hd.getMaKH();
            double tongTienHD=hd.getTongTien();
            int index=-1;
            for(int j=0;j<count;j++) {
                if(arr[j].equals(maKH)) {
                    index=j;
                    break;
                }
            }
            if(index==-1) {
                count++;
                arr=Arrays.copyOf(arr, count);
                totalSum=Arrays.copyOf(totalSum, count);
                arr[count-1]=maKH;
                totalSum[count-1]=tongTienHD;
            }
            else {
                totalSum[index]+=tongTienHD;
            }
        }
        System.out.println("\n=============================================");
        System.out.println("THONG KE TONG THU THEO KHACH HANG");
        System.out.println("=============================================");
        System.out.printf("| %-15s | %-20s |%n", "Ma Khach Hang", "Tong Tien (VND)");
        System.out.println("---------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("| %-15s | %,.2f |%n", 
                arr[i], 
                totalSum[i]);
        }
        System.out.println("---------------------------------------------");
    }

    public void thongKeTongThuTheoQuy() {
        if (this.n == 0) {
            System.out.println("Danh sach Hoa Don trong, khong the thong ke.");
            return;
        }
        String[] arrQuy = new String[0];
        double[] totalSum = new double[0];
        int count = 0;

        for (int i = 0; i < this.n; i++) {
            HoaDon hd = this.dshd[i];
            LocalDate date = hd.getNgayLapLocalDate();
            if (date == null) {
                System.err.println("Bo qua Hoa Don " + hd.getMaHD() + " do ngay lap khong hop le.");
                continue;
            }
            
            int quy = (date.getMonthValue() - 1) / 3 + 1;
            String key = date.getYear() + " - Q" + quy;
            double tongTienHD = hd.getTongTien();
            
            int index = -1;
            for (int j = 0; j < count; j++) {
                if (arrQuy[j].equals(key)) {
                    index = j;
                    break;
                }
            }

            if (index == -1) {
                count++;
                arrQuy = Arrays.copyOf(arrQuy, count);
                totalSum = Arrays.copyOf(totalSum, count);
                arrQuy[count - 1] = key;
                totalSum[count - 1] = tongTienHD;
            } else {
                totalSum[index] += tongTienHD;
            }
        }
        
        System.out.println("\n=============================================");
        System.out.println("THONG KE TONG THU THEO QUY (Nam - Quy)");
        System.out.println("=============================================");
        System.out.printf("| %-15s | %-20s |%n", "Nam - Quy", "Tong Tien (VND)");
        System.out.println("---------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("| %-15s | %,.2f |%n", 
                arrQuy[i], 
                totalSum[i]);
        }
        System.out.println("---------------------------------------------");
    }

    // Getter va Setter
    public HoaDon[] getDshd() {
        return dshd;
    }

    public void setDshd(HoaDon[] dshd) {
        this.dshd = dshd;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    // Trien khai cac phuong thuc tu interface voi tham so mac dinh
    public void them(String[] danhSachMaGiay, double[] danhSachDonGia, int[] danhSachSoLuongTon) {
        // Khong su dung trong lop nay
    }

    
    public void themKphantu(String[] danhSachMaGiay, double[] danhSachDonGia, int[] danhSachSoLuongTon) {
        // Khong su dung trong lop nay
    }

    @Override
    public void xoa() {
        // Khong su dung trong lop nay
    }

    @Override
    public void sua() {
        // Khong su dung trong lop nay
    }
}
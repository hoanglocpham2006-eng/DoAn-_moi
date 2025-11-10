import java.util.Scanner;

public class CTHD {
    private int soLuong;
    private double donGia;
    private double thanhTien;
    private String maGiay;
    private String maHD;

    public CTHD() {
        this.soLuong = 0;
        this.donGia = 0.0;
        this.thanhTien = 0.0;
        this.maGiay = "";
        this.maHD = "";
    }

    public CTHD(int soLuong, double donGia, double thanhTien, String maGiay, String maHD) {
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
        this.maGiay = maGiay;
        this.maHD = maHD;
    }

    public CTHD(CTHD cthd) {
        this.soLuong = cthd.soLuong;
        this.donGia = cthd.donGia;
        this.thanhTien = cthd.thanhTien;
        this.maGiay = cthd.maGiay;
        this.maHD = cthd.maHD;
    }

    public void tinhThanhTien() {
        this.thanhTien = this.soLuong * this.donGia;
    }

    public boolean nhap(String maHD, String[] danhSachMaGiay, double[] danhSachDonGia, int[] danhSachSoLuongTon) {
        Scanner sc = new Scanner(System.in);
        boolean hopLe = false;
        int index = -1;
        this.maHD = maHD;

        // Nhập mã giày và kiểm tra với danh sách mã được truyền vào
        do {
            System.out.print("Nhap ma giay: ");
            this.maGiay = sc.nextLine();
            
            // Kiểm tra mã giày có trong danh sách hợp lệ không
            for (int i = 0; i < danhSachMaGiay.length; i++) {
                if (danhSachMaGiay[i].equals(this.maGiay)) {
                    hopLe = true;
                    index = i; // Lưu vị trí để lấy thông tin tương ứng
                    break;
                }
            }
            
            if (!hopLe) {
                System.out.println(">> Ma giay khong ton tai! Vui long nhap lai!");
            }
        } while (!hopLe);

        // Lấy đơn giá và số lượng tồn từ mảng truyền vào
        this.donGia = danhSachDonGia[index];
        int soLuongTon = danhSachSoLuongTon[index];
        
        System.out.println(">> Don gia: " + this.donGia);
        System.out.println(">> So luong ton hien tai: " + soLuongTon);

        // Nhập số lượng
        boolean soLuongHopLe = false;
        do {
            System.out.print("Nhap so luong can ban: ");
            if (sc.hasNextInt()) {
                this.soLuong = sc.nextInt();
                sc.nextLine(); // Đọc ký tự newline còn lại
                
                if (this.soLuong > 0 && this.soLuong <= soLuongTon) {
                    soLuongHopLe = true;
                } else if (this.soLuong <= 0) {
                    System.out.println(">> So luong ban phai lon hon 0!");
                } else {
                    System.out.println(">> So luong ton kho hien tai la: " + soLuongTon + ". Khong du so luong de ban!");
                }
            } else {
                System.out.println(">> So luong khong hop le!");
                sc.next(); 
            }
        } while (!soLuongHopLe);

        tinhThanhTien();
        return true;
    }
    
    public boolean nhap(String maHD, String[] maGiay, Giay[] danhSachGiay) {
        Scanner sc = new Scanner(System.in);
        this.maHD = maHD;
        
        // Validation mã giày
        boolean hopLe = false;
        do {
            System.out.print("Nhap ma giay: ");
            this.maGiay = sc.nextLine();
            
            for (String ma : maGiay) {
                if (ma.equalsIgnoreCase(this.maGiay)) {
                    hopLe = true;
                    break;
                }
            }
            
            if (!hopLe) {
                System.out.println(">> Ma giay khong ton tai! Vui long nhap lai!");
            }
        } while (!hopLe);
        
        // Lấy đơn giá từ danh sách giày truyền vào
        boolean found = false;
        for (Giay g : danhSachGiay) {
            if (g.getMaGiay().equalsIgnoreCase(this.maGiay)) {
                this.donGia = g.getDonGia();
                System.out.println(">> Don gia: " + this.donGia);
                System.out.println(">> So luong ton: " + g.getSoLuong());
                found = true;
                
                // Nhập số lượng với kiểm tra tồn kho
                boolean soLuongHopLe = false;
                do {
                    System.out.print("Nhap so luong: ");
                    if (sc.hasNextInt()) {
                        this.soLuong = sc.nextInt();
                        sc.nextLine();
                        
                        if (this.soLuong > 0 && this.soLuong <= g.getSoLuong()) {
                            soLuongHopLe = true;
                            // Cập nhật tồn kho
                            g.setSoLuong(g.getSoLuong() - this.soLuong);
                        } else if (this.soLuong <= 0) {
                            System.out.println(">> So luong phai lon hon 0!");
                        } else {
                            System.out.println(">> Khong du so luong ton! Hien co: " + g.getSoLuong());
                        }
                    } else {
                        System.out.println(">> So luong khong hop le!");
                        sc.next();
                    }
                } while (!soLuongHopLe);
                break;
            }
        }
        
        if (!found) {
            System.out.println(">> Khong tim thay thong tin gia cho ma giay: " + this.maGiay);
            return false;
        }
        
        tinhThanhTien();
        return true;
    }

    public void xuat() {
        System.out.printf("| %-10s | %-10s | %-15s | %-15.2f | %-15.2f |\n", 
                maHD, maGiay, soLuong, donGia, thanhTien);
    }
    
    public static CTHD fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) { 
            return null;
        }
        try {
            String maHD = parts[0].trim();
            String maGiay = parts[1].trim();
            int soLuong = Integer.parseInt(parts[2].trim());
            double donGia = Double.parseDouble(parts[3].trim());
            double thanhTien = Double.parseDouble(parts[4].trim());
            CTHD cthd = new CTHD(soLuong, donGia, thanhTien, maGiay, maHD);
            return cthd;
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    public String toFileString() {
        return String.format("%s|%s|%d|%.2f|%.2f", maHD, maGiay, soLuong, donGia, thanhTien);
    }

    public String getMaHD() { 
        return maHD; 
    }
    public void setMaHD(String maHD) { 
        this.maHD = maHD; 
    }
    public String getMaGiay() { 
        return maGiay; 
    }
    public void setMaGiay(String maGiay) { 
        this.maGiay = maGiay; 
    }
    public int getSoLuong() { 
        return soLuong; 
    }
    public void setSoLuong(int soLuong) { 
        this.soLuong = soLuong; 
        tinhThanhTien(); 
    }
    public double getDonGia() { 
        return donGia; 
    }
    public void setDonGia(double donGia) { 
        this.donGia = donGia; 
        tinhThanhTien(); 
    }
    public double getThanhTien() { 
        return thanhTien; 
    }
    public void setThanhTien(double thanhTien) { 
        this.thanhTien = thanhTien; 
    }
}
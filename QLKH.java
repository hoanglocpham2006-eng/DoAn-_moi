
public class QLKH {
    private final DSKhachHang dsKH = database.dsKH;
    private boolean dirty = false;

    public void Menu() {
        while (true) {
            System.out.println("\n==== QUAN LY KHACH HANG ====");
            System.out.println("1. Them k khach hang");
            System.out.println("2. Xoa theo ma");
            System.out.println("3. Cap nhat");
            System.out.println("4. Tim kiem gan dung");
            System.out.println("5. Thong ke");
            System.out.println("6. Xem danh sach");
            System.out.println("0. Thoat");
            int ch = Input.readIntInRange("Chon: ", 0, 6);
            if (ch == 0) {
                System.out.println("Thoat quan ly Khach hang.");
                break;
            }
            switch (ch) {
                case 1 -> themK();
                case 2 -> xoaTheoMa();
                case 3 -> capNhat();
                case 4 -> timGanDung();
                case 5 -> thongKe();
                case 6 -> xemDanhSach();
            }
        }
    }


    private void themK() {
        int k = Input.readIntInRange("Nhap k (so luong can them): ", 1, Integer.MAX_VALUE);
        int added = dsKH.themKTuBanPhim(k);
        System.out.println("Da them thanh cong: " + added + "/" + k);
        if (added > 0) danhDauThayDoi();
    }

    private void xoaTheoMa() {
        String ma = Input.readNonEmpty("Nhap ma KH can xoa: ");
        boolean ok = dsKH.xoaTheoMa(ma);
        System.out.println(ok ? "Da xoa." : "Khong tim thay ma can xoa.");
        if (ok) danhDauThayDoi();
    }

    private void capNhat() {
        String ma = Input.readNonEmpty("Nhap ma KH can cap nhat: ");
        System.out.println("Chon truong can cap nhat:");
        System.out.println("1. Ho");
        System.out.println("2. Ten");
        System.out.println("3. Dien thoai");
        int field = Input.readIntInRange("Chon (1-3): ", 1, 3);
        String val = Input.readNonEmpty("Nhap gia tri moi: ");
        boolean ok = dsKH.capNhat(ma, field, val);
        System.out.println(ok ? "Cap nhat thanh cong." : "Cap nhat that bai (ma khong ton tai hoac gia tri khong hop le).");
        if (ok) danhDauThayDoi();
    }

    private void timGanDung() {
        String key = Input.readNonEmpty("Nhap tu khoa tim gan dung: ");
        KhachHang[] rs = dsKH.timGanDung(key);
        System.out.println("Ket qua (" + rs.length + "):");
        for (KhachHang kh : rs) kh.xuat();
    }

    private void thongKe() {
        System.out.println("Chon che do thong ke:");
        System.out.println("1. Theo Ho (so sanh bang, khong phan biet hoa thuong)");
        System.out.println("2. Theo Ten (so sanh bang, khong phan biet hoa thuong)");
        System.out.println("3. Theo tien to Dien thoai (startsWith)");
        int mode = Input.readIntInRange("Chon (1-3): ", 1, 3);
        String lineKeys = Input.readNonEmpty("Nhap cac khoa, cach nhau boi dau phay: ");
        String[] keys = splitKeys(lineKeys);
        int[] counts = dsKH.thongKe(mode, keys);
        printCounts(keys, counts, false);
    }

    private void xemDanhSach() {
        System.out.println("Danh sach khach hang (" + dsKH.soLuong() + "):");
        dsKH.xuatDanhSach();
    }

    private void danhDauThayDoi() {
        dirty = true;
    }

    private String[] splitKeys(String line) {
        String[] parts = line.split(",");
        for (int i = 0; i < parts.length; i++) {
            if (parts[i] != null) parts[i] = parts[i].trim();
        }
        return parts;
    }

    private void printCounts(String[] keys, int[] counts, boolean isLuong) {
        int n = Math.min(keys.length, counts.length);
        for (int i = 0; i < n; i++) {
            if (isLuong) System.out.println("= " + keys[i] + " -> " + counts[i]);
            else System.out.println(keys[i] + " -> " + counts[i]);
        }
    }
}
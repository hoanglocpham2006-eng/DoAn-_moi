
public class QLNV {
    private final DSNhanVien dsNV = database.dsNV;
    private boolean dirty = false; // Đánh dấu có thay đổi để ghi file

    public void Menu() {
        while (true) {
            System.out.println("\n==== QUAN LY NHAN VIEN ====");
            System.out.println("1. Them k nhan vien");
            System.out.println("2. Xoa theo ma");
            System.out.println("3. Cap nhat");
            System.out.println("4. Tim kiem gan dung");
            System.out.println("5. Thong ke");
            System.out.println("6. Xem danh sach");
            System.out.println("0. Thoat");
            int ch = Input.readIntInRange("Chon: ", 0, 6);
            if (ch == 0) {
                System.out.println("Thoat quan ly Nhan vien.");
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
        int added = dsNV.themKTuBanPhim(k);
        System.out.println("Da them thanh cong: " + added + "/" + k);
        if (added > 0) danhDauThayDoi();
    }

    private void xoaTheoMa() {
        String ma = Input.readNonEmpty("Nhap ma NV can xoa: ");
        boolean ok = dsNV.xoaTheoMa(ma);
        System.out.println(ok ? "Da xoa." : "Khong tim thay ma can xoa.");
        if (ok) danhDauThayDoi();
    }

    private void capNhat() {
        String ma = Input.readNonEmpty("Nhap ma NV can cap nhat: ");
        System.out.println("Chon truong can cap nhat:");
        System.out.println("1. Ho");
        System.out.println("2. Ten");
        System.out.println("3. Dien thoai");
        System.out.println("4. Luong thang");
        int field = Input.readIntInRange("Chon (1-4): ", 1, 4);
        String val = Input.readNonEmpty("Nhap gia tri moi: ");
        boolean ok = dsNV.capNhat(ma, field, val);
        System.out.println(ok ? "Cap nhat thanh cong." : "Cap nhat that bai (ma khong ton tai hoac gia tri khong hop le).");
        if (ok) danhDauThayDoi();
    }

    private void timGanDung() {
        String key = Input.readNonEmpty("Nhap tu khoa tim gan dung: ");
        NhanVien[] rs = dsNV.timGanDung(key);
        System.out.println("Ket qua (" + rs.length + "):");
        for (NhanVien nv : rs) nv.xuat();
    }

    private void thongKe() {
        System.out.println("Chon che do thong ke:");
        System.out.println("1. Theo Ho (so sanh bang, khong phan biet hoa thuong)");
        System.out.println("2. Theo Ten (so sanh bang, khong phan biet hoa thuong)");
        System.out.println("3. Theo tien to Dien thoai (startsWith)");
        System.out.println("4. Theo Luong thang (nhap so)");
        int mode = Input.readIntInRange("Chon (1-4): ", 1, 4);
        String lineKeys = Input.readNonEmpty("Nhap cac khoa, cach nhau boi dau phay: ");
        String[] keys = splitKeys(lineKeys);
        int[] counts = dsNV.thongKe(mode, keys);
        printCounts(keys, counts, mode == 4);
    }

    private void xemDanhSach() {
        System.out.println("Danh sach nhan vien (" + dsNV.soLuong() + "):");
        dsNV.xuatDanhSach();
    }

    private void danhDauThayDoi() {
        dirty = true;
    }

    // Helpers giống như trước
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
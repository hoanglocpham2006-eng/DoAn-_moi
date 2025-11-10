
import java.util.Scanner;

// ===============================================
//  LỚP QUẢN LÝ PHIẾU NHẬP HÀNG (QLPNH)
//  Quản lý danh sách phiếu nhập (DSPNH)
//  Cho phép thêm, xóa, sửa, tìm kiếm, thống kê, v.v.
// ===============================================
public class QLPNH {

    // Liên kết tới danh sách phiếu nhập hàng lưu trong database
    DSPNH dspnh = database.dsPNH;

    // ----------------- HÀM CHÍNH MENU -----------------
    public void Menu() {
        Scanner sc = new Scanner(System.in);

        // Lấy danh sách mã hợp lệ từ database để ràng buộc nhập
        String[] maGiay = layDanhSachMaGiayHopLe();
        String[] maNV = layDanhSachMaNhanVienHopLe();
        String[] maNCC = layDanhSachMaNCCHopLe();

        int choice;
        do {
            // ======= HIỂN THỊ MENU CHÍNH =======
            System.out.println("\n========== MENU QUAN LY PHIEU NHAP HANG ==========");
            System.out.println("1. Them phieu nhap hang");
            System.out.println("2. Xuat danh sach phieu nhap hang");
            System.out.println("3. Xoa phieu nhap hang");
            System.out.println("4. Sua phieu nhap hang");
            System.out.println("5. Tim kiem phieu nhap hang");
            System.out.println("6. Them chi tiet phieu nhap hang");
            System.out.println("7. Xuat chi tiet phieu nhap hang");
            System.out.println("8. Xoa chi tiet phieu nhap hang");
            System.out.println("9. Sua chi tiet phieu nhap hang");
            System.out.println("10. Tim kiem chi tiet phieu nhap hang");
            System.out.println("11. Thong ke");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("=================================================");
            System.out.print("-> Nhap lua chon cua ban: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // =================== CASE 1: THÊM PHIẾU ===================
                case 1 -> {
                    int subThem;
                    do {
                        System.out.println("\n=== THEM PHIEU NHAP HANG ===");
                        System.out.println("1. Them 1 phieu");
                        System.out.println("2. Them nhieu phieu");
                        System.out.println("0. Quay lai");
                        System.out.print("Chon: ");
                        subThem = sc.nextInt();
                        sc.nextLine();

                        switch (subThem) {
                            // --- Thêm 1 phiếu ---
                            case 1 -> {
                                dspnh.Them(maGiay, maNV, maNCC);

                                // Lấy phiếu nhập vừa thêm (ở cuối danh sách)
                                PNH phieuMoi = dspnh.getPNH(dspnh.getSoLuongPNH() - 1);

                                // Cập nhật tồn kho cho từng chi tiết phiếu mới
                                for (int i = 0; i < phieuMoi.getDSCTPNH().getSoLuongChiTiet(); i++) {
                                    CTPNH ct = phieuMoi.getDSCTPNH().getChiTiet(i);
                                    capNhatTonKho(ct.getMaGiay(), ct.getSoLuong());
                                }
                                System.out.println(">> Da cap nhat ton kho sau khi them phieu nhap!");
                            }

                            // --- Thêm nhiều phiếu liên tiếp ---
                            case 2 -> {
                                int truocThem = dspnh.getSoLuongPNH(); // số lượng phiếu trước khi thêm
                                dspnh.ThemKPhanTu(maGiay, maNV, maNCC);

                                // Chỉ cập nhật tồn kho cho các phiếu mới thêm
                                for (int i = truocThem; i < dspnh.getSoLuongPNH(); i++) {
                                    PNH pnh = dspnh.getPNH(i);
                                    for (int j = 0; j < pnh.getDSCTPNH().getSoLuongChiTiet(); j++) {
                                        CTPNH ct = pnh.getDSCTPNH().getChiTiet(j);
                                        capNhatTonKho(ct.getMaGiay(), ct.getSoLuong());
                                    }
                                }

                                System.out.println(">> Da cap nhat ton kho sau khi them nhieu phieu!");
                            }

                            case 0 ->
                                System.out.println("Quay lai menu chinh...");
                            default ->
                                System.out.println("Lua chon khong hop le!");
                        }
                    } while (subThem != 0);
                }

                // =================== CASE 2: XUẤT PHIẾU ===================
                case 2 -> {
                    int subXuat;
                    do {
                        System.out.println("\n=== XUAT PHIEU NHAP HANG ===");
                        System.out.println("1. Xuat 1 phieu (gom chi tiet)");
                        System.out.println("2. Xuat danh sach phieu");
                        System.out.println("0. Quay lai");
                        System.out.print("Chon: ");
                        subXuat = sc.nextInt();
                        sc.nextLine();

                        switch (subXuat) {
                            case 1 -> {
                                // Xuất 1 phiếu cụ thể
                                PNH pnh = dspnh.TimKiemMaPNH();
                                if (pnh == null) {
                                    System.out.println("Khong tim thay phieu nhap hang can xuat!");
                                } else {
                                    dspnh.Xuat1Phieu(pnh);
                                }
                            }
                            case 2 ->
                                dspnh.XuatDS(); // Xuất toàn bộ danh sách
                            case 0 ->
                                System.out.println("Quay lai menu chinh...");
                            default ->
                                System.out.println("Lua chon khong hop le!");
                        }
                    } while (subXuat != 0);
                }

                // =================== CASE 3: XÓA PHIẾU ===================
                case 3 -> {
                    System.out.println("\n=== XOA PHIEU NHAP HANG ===");

                    // Tìm phiếu cần xóa
                    PNH pnhCanXoa = dspnh.TimKiemMaPNH();

                    if (pnhCanXoa == null) {
                        System.out.println(">> Khong tim thay phieu nhap hang can xoa!");
                    } else {
                        // Trừ tồn kho cho tất cả chi tiết trong phiếu này
                        for (int i = 0; i < pnhCanXoa.getDSCTPNH().getSoLuongChiTiet(); i++) {
                            CTPNH ct = pnhCanXoa.getDSCTPNH().getChiTiet(i);
                            capNhatTonKho(ct.getMaGiay(), -ct.getSoLuong());
                        }

                        // Xóa phiếu khỏi danh sách
                        dspnh.XoaTheoMa(pnhCanXoa.getMaPNH());
                        System.out.println(">> Da xoa phieu " + pnhCanXoa.getMaPNH() + " va cap nhat ton kho!");
                    }
                }

                // =================== CASE 4: SỬA PHIẾU ===================
                case 4 ->
                    dspnh.Sua(maNV, maNCC);

                // =================== CASE 5: TÌM KIẾM PHIẾU ===================
                case 5 -> {
                    int subTim;
                    do {
                        System.out.println("\n=== TIM KIEM PHIEU NHAP HANG ===");
                        System.out.println("1. Tim theo ma phieu nhap hang");
                        System.out.println("2. Tim theo ma nhan vien");
                        System.out.println("0. Quay lai");
                        System.out.print("Chon: ");
                        subTim = sc.nextInt();
                        sc.nextLine();

                        switch (subTim) {
                            case 1 -> {
                                PNH foundMa = dspnh.TimKiemMaPNH();
                                if (foundMa != null) {
                                    System.out.println("\n=== KET QUA TIM KIEM ===");
                                    foundMa.xuat();
                                }
                            }
                            case 2 -> {
                                PNH[] foundNV = dspnh.TimKiemMaNV();
                                if (foundNV != null) {
                                    System.out.println("\n=== DANH SACH PHIEU CUA NHAN VIEN ===");
                                    for (PNH p : foundNV) {
                                        p.xuatKoChiTiet();
                                    }
                                }
                            }
                            case 0 ->
                                System.out.println("Quay lai menu chinh...");
                            default ->
                                System.out.println("Lua chon khong hop le!");
                        }
                    } while (subTim != 0);
                }

                // =================== CASE 6: THÊM CHI TIẾT ===================
                case 6 -> {
                    System.out.println("\n=== THEM CHI TIET PHIEU NHAP ===");
                    PNH pnhThem = dspnh.TimKiemMaPNH();
                    if (pnhThem == null) {
                        System.out.println("Khong tim thay phieu nhap hang de them chi tiet!");
                    } else {
                        // Nhập chi tiết mới
                        CTPNH ctMoi = new CTPNH();
                        ctMoi.Nhap(pnhThem.getMaPNH(), maGiay);

                        // Thêm vào danh sách chi tiết
                        pnhThem.getDSCTPNH().themChiTiet(ctMoi);

                        // Cập nhật tổng tiền phiếu và tồn kho
                        pnhThem.setTongTien(pnhThem.getDSCTPNH().tinhTongTien());
                        capNhatTonKho(ctMoi.getMaGiay(), ctMoi.getSoLuong());
                        System.out.println("Da them chi tiet cho phieu nhap hang!");
                    }
                }

                // =================== CASE 7: XUẤT CHI TIẾT ===================
                case 7 -> {
                    System.out.println("\n=== XUAT CHI TIET PHIEU NHAP ===");
                    PNH pnhXuat = dspnh.TimKiemMaPNH();
                    if (pnhXuat != null) {
                        pnhXuat.getDSCTPNH().Xuat(pnhXuat.getMaPNH());
                    } else {
                        System.out.println("Khong tim thay phieu nhap hang!");
                    }
                }

                // =================== CASE 8: XÓA CHI TIẾT ===================
                case 8 -> {
                    System.out.println("\n=== XOA CHI TIET PHIEU NHAP ===");
                    PNH pnhXoa = dspnh.TimKiemMaPNH();

                    if (pnhXoa != null) {
                        boolean found = false;
                        System.out.println("\n=== DANH SACH CHI TIET CUA PHIEU " + pnhXoa.getMaPNH() + " ===");

                        // Xuất tất cả chi tiết
                        for (int i = 0; i < pnhXoa.getDSCTPNH().getSoLuongChiTiet(); i++) {
                            System.out.println("STT " + (i + 1) + ":");
                            pnhXoa.getDSCTPNH().getChiTiet(i).Xuat(pnhXoa.getMaPNH());
                            found = true;
                        }

                        if (!found) {
                            System.out.println("Khong co chi tiet nao thuoc phieu " + pnhXoa.getMaPNH() + " !");
                            return;
                        }

                        // Nhập STT cần xóa
                        System.out.print("Nhap chi tiet thu may can xoa: ");
                        int stt = sc.nextInt();

                        if (stt < 1 || stt > pnhXoa.getDSCTPNH().getSoLuongChiTiet()) {
                            System.out.println(">> STT khong hop le!");
                            return;
                        }

                        // Lấy chi tiết cần xóa 
                        CTPNH ctXoa = pnhXoa.getDSCTPNH().getChiTiet(stt-1);

                        // Trừ tồn kho
                        capNhatTonKho(ctXoa.getMaGiay(), -ctXoa.getSoLuong());

                        // Xóa chi tiết và cập nhật tổng tiền
                        pnhXoa.getDSCTPNH().xoaChiTietTheoSTT(stt);
                        pnhXoa.setTongTien(pnhXoa.getDSCTPNH().tinhTongTien());
                        System.out.println(">> Da xoa chi tiet va cap nhat ton kho!");
                    }
                }

                // =================== CASE 9: SỬA CHI TIẾT ===================
                case 9 -> {
                    System.out.println("\n=== SUA CHI TIET PHIEU NHAP ===");
                    PNH foundpnh = dspnh.TimKiemMaPNH();
                    if (foundpnh != null) {
                        DSCTPNH dsct = foundpnh.getDSCTPNH();

                        // Hiển thị danh sách chi tiết để chọn sửa
                        dsct.Xuat(foundpnh.getMaPNH());
                        System.out.print("Nhap chi tiet thu may can sua: ");
                        int stt = sc.nextInt();

                        // Lưu lại số lượng cũ
                        CTPNH ctCu = dsct.getChiTiet(stt - 1);
                        int soLuongCu = ctCu.getSoLuong();
                        String magiayCu = ctCu.getMaGiay();

                        // Tiến hành sửa
                        dsct.suaChiTiet(foundpnh.getMaPNH(), stt-1 ,maGiay);

                        // Lấy lại số lượng mới sau khi sửa
                        CTPNH ctMoi = dsct.getChiTiet(stt - 1);
                        int soLuongMoi = ctMoi.getSoLuong();

                        // Tính chênh lệch số lượng để cập nhật tồn kho
                        int chenhlech = soLuongMoi - soLuongCu;

                        // Cập nhật tồn kho đúng chênh lệch
                        capNhatTonKho(foundpnh.getDSCTPNH().getChiTiet(stt-1).getMaGiay(), chenhlech);

                        // Cập nhật tổng tiền phiếu
                        double tongMoi = dsct.tinhTongTien();
                        foundpnh.setTongTien(tongMoi);

                        System.out.println(">> Da cap nhat chi tiet va ton kho thanh cong!");
                    }
                }

                // =================== CASE 10: TÌM KIẾM CHI TIẾT ===================
                case 10 -> {
                    PNH pnhTim = dspnh.TimKiemMaPNH();
                    if (pnhTim != null) {
                        int subTimCT;
                        do {
                            System.out.println("\n=== TIM KIEM CHI TIET PHIEU NHAP ===");
                            System.out.println("1. Tim chi tiet theo STT");
                            System.out.println("2. Tim chi tiet theo ma giay");
                            System.out.println("0. Quay lai");
                            System.out.print("Chon: ");
                            subTimCT = sc.nextInt();
                            sc.nextLine();

                            switch (subTimCT) {
                                case 1 -> {
                                    boolean found = false;
                                    System.out.println("\n=== DANH SACH CHI TIET CUA PHIEU " + pnhTim.getMaPNH() + " ===");

                                    // Xuất tất cả chi tiết
                                    for (int i = 0; i < pnhTim.getDSCTPNH().getSoLuongChiTiet(); i++) {
                                        System.out.println("STT " + (i + 1) + ":");
                                        pnhTim.getDSCTPNH().getChiTiet(i).Xuat(pnhTim.getMaPNH());
                                        found = true;
                                    }

                                    if (!found) {
                                        System.out.println("Khong co chi tiet nao thuoc phieu " + pnhTim.getMaPNH() + " !");
                                        return;
                                    }
                                    System.out.print("Nhap STT chi tiet can tim: ");
                                    int sttTim = sc.nextInt();
                                    CTPNH ctTim = pnhTim.getDSCTPNH().timChiTietTheoSTT(sttTim);
                                    if (ctTim != null) {
                                        ctTim.Xuat(pnhTim.getMaPNH());
                                    }
                                }
                                case 2 -> {
                                    CTPNH[] dsTim = pnhTim.getDSCTPNH().TimKiemMaGiay();
                                    if (dsTim != null) {
                                        for (CTPNH ct : dsTim) {
                                            ct.Xuat(pnhTim.getMaPNH());
                                        }
                                    }
                                }
                                case 0 ->
                                    System.out.println("Quay lai menu chinh...");
                                default ->
                                    System.out.println("Lua chon khong hop le!");
                            }
                        } while (subTimCT != 0);
                    }
                }

                // =================== CASE 11: THỐNG KÊ ===================
                case 11 -> {
                    int subThongKe;
                    do {
                        System.out.println("\n=== THONG KE ===");
                        System.out.println("1. Thong ke tong tien theo ma nhan vien");
                        System.out.println("2. Thong ke tong tien theo quy");
                        System.out.println("0. Quay lai");
                        System.out.print("Chon: ");
                        subThongKe = sc.nextInt();
                        sc.nextLine();

                        switch (subThongKe) {
                            case 1 ->
                                dspnh.thongKeTheoMaNV();
                            case 2 ->
                                dspnh.thongKeTheoQuy();
                            case 0 ->
                                System.out.println("Quay lai menu chinh...");
                            default ->
                                System.out.println("Lua chon khong hop le!");
                        }
                    } while (subThongKe != 0);
                }

                // =================== CASE 0: THOÁT ===================
                case 0 ->
                    System.out.println("Thoat chuong trinh quan ly phieu nhap hang!");
                default ->
                    System.out.println("Lua chon khong hop le, vui long nhap lai!");
            }
        } while (choice != 0);

    }

    // ----------------- HÀM HỖ TRỢ -----------------
    // Lấy danh sách mã giày từ database
    private String[] layDanhSachMaGiayHopLe() {
        return database.dsGiay.layTatCaMaGiay();
    }

    // Lấy danh sách mã nhân viên từ database
    private String[] layDanhSachMaNhanVienHopLe() {
        return database.dsNV.layDanhSachMaNhanVien();
    }

    // Lấy danh sách mã nhà cung cấp từ database
    private String[] layDanhSachMaNCCHopLe() {
        return database.dsNCC.layDanhSachMaNCC();
    }

    // Hàm cập nhật số lượng giày trong tồn kho (dùng khi thêm/xóa chi tiết)
    private void capNhatTonKho(String maGiay, int soLuongNhap) {
        Giay g = database.dsGiay.timTheoMa1(maGiay);
        if (g != null) {
            g.setSoLuong(g.getSoLuong() + soLuongNhap);
            System.out.println(">> Da cap nhat so luong giay " + g.getMaGiay() + ": " + (soLuongNhap >= 0 ? "+" : "") + soLuongNhap);
        } else {
            System.out.println(">> Canh bao: Ma giay " + maGiay + " khong ton tai!");
        }
    }
}

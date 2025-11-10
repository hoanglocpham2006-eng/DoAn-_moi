
import java.io.FileNotFoundException;
import java.util.Scanner;

public class QLBH {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        database.docTatCa(); // Doc du lieu tu file truoc khi vao menu
        int choice;
        do {
            System.out.println("\n========= MENU QUAN LY TONG HOP =========");
            System.out.println("1. Quan ly Giay");
            System.out.println("2. Quan ly Khach Hang");
            System.out.println("3. Quan ly Nha Cung Cap");
            System.out.println("4. Quan ly Nhan Vien");
            System.out.println("5. Quan ly Phieu Nhap Hang");
            System.out.println("6. Quan ly Hoa Don");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("========================================");
            System.out.print("Nhap lua chon: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // xoa buffer
            } else {
                System.out.println("Lua chon khong hop le, vui long nhap so!");
                sc.nextLine();
                choice = -1;
            }

            switch (choice) {
                case 1 -> {
                    QLGiay qlGiay = new QLGiay();
                    qlGiay.menu();
                }
                case 2 -> {
                    QLKH qlKH = new QLKH();
                    qlKH.Menu();
                }
                case 3 -> {
                    QLNCC qlNCC = new QLNCC();
                    qlNCC.Menu();
                }
                case 4 -> {
                    QLNV qlNV = new QLNV();
                    qlNV.Menu();
                }
                case 5 -> {
                    QLPNH qlPNH = new QLPNH();
                    qlPNH.Menu();
                }
                case 6 -> {
                    QuanLyHD.Menu();
                }
                case 0 -> {
                    System.out.println("Dang thoat chuong trinh...");
                    database.ghiTatCa(); // Ghi du lieu ra file truoc khi thoat
                }
                default ->
                    System.out.println("Lua chon khong hop le, vui long thu lai!");
            }
        } while (choice != 0);
        sc.close();
    }
}

import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n========= QUAN LY THU VIEN =========");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Xoa sach theo ma");
            System.out.println("6. Cap nhat sach theo ma");
            System.out.println("7. Thong ke so luong & tong thanh tien");
            System.out.println("8. Tinh trung binh don gia sach tham khao");
            System.out.println("9. Xuat sach giao khoa theo NXB");
            System.out.println("10. Ghi danh sach ra file " + TEN_FILE);
            System.out.println("11. Doc danh sach tu file " + TEN_FILE);
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1:
                        SachGiaoKhoa sgk = new SachGiaoKhoa();
                        sgk.nhapThongTin(sc);
                        ds.themSach(sgk);
                        System.out.println("-> Them SGK thanh cong!");
                        break;
                    case 2:
                        SachThamKhao stk = new SachThamKhao();
                        stk.nhapThongTin(sc);
                        ds.themSach(stk);
                        System.out.println("-> Them STK thanh cong!");
                        break;
                    case 3:
                        ds.hienThiDanhSach();
                        break;
                    case 4:
                        System.out.print("Nhap ma sach can tim: ");
                        Sach found = ds.timTheoMa(sc.nextLine());
                        if (found != null) found.hienThiThongTin();
                        else System.out.println("-> Khong tim thay sach!");
                        break;
                    case 5:
                        System.out.print("Nhap ma sach can xoa: ");
                        ds.xoaTheoMa(sc.nextLine());
                        System.out.println("-> Xoa thanh cong!");
                        break;
                    case 6:
                        System.out.print("Nhap ma sach can cap nhat: ");
                        ds.capNhatTheoMa(sc.nextLine(), sc);
                        System.out.println("-> Cap nhat thanh cong!");
                        break;
                    case 7:
                        ds.thongKe();
                        break;
                    case 8:
                        System.out.printf("-> Trung binh don gia STK: %,.0f\n", ds.tinhTrungBinhDonGiaSTK());
                        break;
                    case 9:
                        System.out.print("Nhap ten NXB can loc SGK: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 10:
                        ds.ghiFile(TEN_FILE);
                        System.out.println("-> Ghi file " + TEN_FILE + " thanh cong!");
                        break;
                    case 11:
                        ds.docFile(TEN_FILE);
                        System.out.println("-> Doc file " + TEN_FILE + " thanh cong!");
                        ds.hienThiDanhSach();
                        break;
                    case 0:
                        System.out.println("Da thoat chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so hop le!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi nghiep vu: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}
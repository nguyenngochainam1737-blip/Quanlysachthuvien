import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "Moi" hoặc "Cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    @Override
    public void nhapThongTin(Scanner sc) {
        nhapThongTinChung(sc);
        while (true) {
            System.out.print("Nhap tinh trang (Moi / Cu): ");
            String tt = sc.nextLine().trim();
            if (tt.equalsIgnoreCase("Moi") || tt.equalsIgnoreCase("Cu")) {
                this.tinhTrang = tt.equalsIgnoreCase("Moi") ? "Moi" : "Cu";
                break;
            }
            System.out.println("Loi: Chi duoc nhap 'Moi' hoac 'Cu'!");
        }
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + String.format(" | Tinh trang: %-4s | Thanh tien: %,.0f", tinhTrang, tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return String.format("SGK|%s|%s|%s|%d|%.2f|%d|%s",
                getMaSach(), getTenSach(), getNhaXuatBan(), getNamXuatBan(),
                getDonGia(), getSoLuong(), tinhTrang);
    }
}
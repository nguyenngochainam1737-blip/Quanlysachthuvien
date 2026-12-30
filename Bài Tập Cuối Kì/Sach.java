import java.util.Scanner;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    // Constructor không tham số
    public Sach() {
    }

    // Constructor đầy đủ tham số
    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    // Getter & Setter (Có kiểm tra dữ liệu hợp lệ)
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1900 || namXuatBan > 2026) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le (1900 - 2026)!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am!");
        }
        this.soLuong = soLuong;
    }

    // Phương thức trừu tượng để lớp con ghi đè
    public abstract void nhapThongTin(Scanner sc);
    public abstract String toFileString(); // Chuyển đối tượng thành chuỗi lưu file

    // Hàm nhập phần thông tin chung
    protected void nhapThongTinChung(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine().trim();
        System.out.print("Nhap ten sach: ");
        this.tenSach = sc.nextLine().trim();
        System.out.print("Nhap nha xuat ban: ");
        this.nhaXuatBan = sc.nextLine().trim();

        while (true) {
            try {
                System.out.print("Nhap nam xuat ban (1900-2026): ");
                setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Nhap don gia: ");
                setDonGia(Double.parseDouble(sc.nextLine().trim()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so thuc!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Nhap so luong: ");
                setSoLuong(Integer.parseInt(sc.nextLine().trim()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }

    public void hienThiThongTin() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return String.format("Ma: %-8s | Ten: %-20s | NXB: %-15s | Nam: %d | Gia: %,.0f | SL: %d",
                maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
}
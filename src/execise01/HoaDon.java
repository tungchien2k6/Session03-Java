package execise01;

import java.util.Scanner;

public class HoaDon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========== NHẬP THÔNG TIN HÓA ĐƠN ==========");

        System.out.print("Nhập tên khách hàng: ");
        String tenKhachHang = sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String tenSanPham = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double gia = sc.nextDouble();

        System.out.print("Nhập số lượng mua: ");
        int soLuong = sc.nextInt();

        System.out.print("Khách có thẻ thành viên? (true/false): ");
        boolean theThanhVien = sc.nextBoolean();

        double thanhTien = gia * soLuong;
        double giamGia = 0;
        if (theThanhVien) {
            giamGia = thanhTien * 0.10;
        }
        double tienVAT = thanhTien * 0.08;
        double tongThanhToan = thanhTien - giamGia + tienVAT;

        System.out.println("\n========== HÓA ĐƠN ==========");
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Sản phẩm: " + tenSanPham);
        System.out.println("Số lượng : " + soLuong);

        System.out.printf("Đơn giá      : %,.2f VND\n", gia);
        System.out.printf("Thành tiền   : %,.2f VND\n", thanhTien);

        if (theThanhVien) {
            System.out.printf("Giảm giá thành viên (10%%): %,.2f VND\n", giamGia);
        } else {
            System.out.println("Giảm giá: 0 VND");
        }

        System.out.printf("Tiền VAT (8%%): %,.2f VND\n", tienVAT);
        System.out.printf("Tổng thanh toán: %,.2f VND\n", tongThanhToan);

        sc.close();
    }
}

package exercise03;

import java.util.Scanner;

public class QuanLyLuongNhanVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soNhanVien      = 0;
        double tongLuong    = 0;
        double luongCaoNhat  = 0;
        double luongThapNhat = 500000000;

        while (true) {
            System.out.println("\n*************** MENU NHẬP LƯƠNG ***************");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = sc.nextInt();
            sc.nextLine(); // xả buffer

            if (luaChon == 1) {
                System.out.println("\n--- Nhập lương nhân viên (nhập -1 để kết thúc) ---");

                while (true) {
                    System.out.print("Nhập lương: ");
                    double luong = sc.nextDouble();
                    sc.nextLine(); // xả buffer

                    if (luong == -1) break;

                    if (luong < 0 || luong > 500000000) {
                        System.out.println("Lương không hợp lệ. Nhập lại.");
                        continue;
                    }

                    soNhanVien++;
                    tongLuong += luong;
                    if (luong > luongCaoNhat)  luongCaoNhat  = luong;
                    if (luong < luongThapNhat) luongThapNhat = luong;

                    String phanLoai;
                    if      (luong < 5000000)   phanLoai = "Thu nhập thấp";
                    else if (luong < 15000000)  phanLoai = "Thu nhập trung bình";
                    else if (luong < 50000000)  phanLoai = "Thu nhập khá";
                    else                        phanLoai = "Thu nhập cao";

                    System.out.println("→ Phân loại: " + phanLoai);
                }

            } else if (luaChon == 2) {
                System.out.println("\n--- Thống kê ---");
                if (soNhanVien == 0) {
                    System.out.println("Chưa có dữ liệu.");
                } else {
                    System.out.println("Số nhân viên      : " + soNhanVien);
                    System.out.printf("Tổng lương         : %,.0f VND\n", tongLuong);
                    System.out.printf("Lương trung bình   : %,.0f VND\n", tongLuong / soNhanVien);
                    System.out.printf("Lương cao nhất     : %,.0f VND\n", luongCaoNhat);
                    System.out.printf("Lương thấp nhất    : %,.0f VND\n", luongThapNhat);
                }

            } else if (luaChon == 3) {
                System.out.println("\n--- Tính tổng tiền thưởng ---");
                if (soNhanVien == 0) {
                    System.out.println("Chưa có dữ liệu.");
                } else {
                    double tongThuong = tinhTongThuong(tongLuong, soNhanVien);
                    System.out.printf("Tổng tiền thưởng   : %,.0f VND\n", tongThuong);
                }

            } else if (luaChon == 4) {
                System.out.println("Kết thúc chương trình.");
                System.exit(0);

            } else {
                System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    static double tinhTongThuong(double tongLuong, int soNhanVien) {
        double luongTB = tongLuong / soNhanVien;

        double tyLeThuong;
        if      (luongTB > 100000000) tyLeThuong = 0.25;
        else if (luongTB >  50000000) tyLeThuong = 0.20;
        else if (luongTB >  15000000) tyLeThuong = 0.15;
        else if (luongTB >=  5000000) tyLeThuong = 0.10;
        else                          tyLeThuong = 0.05;

        return tongLuong * tyLeThuong;
    }
}
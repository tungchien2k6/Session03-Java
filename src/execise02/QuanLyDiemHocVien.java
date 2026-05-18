package execise02;

import java.util.Scanner;

public class QuanLyDiemHocVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soHocVien = 0;
        double tongDiem     = 0;
        double diemCaoNhat  = 0;
        double diemThapNhat = 10;

        while (true) {
            System.out.println("\n*************** MENU NHẬP ĐIỂM ***************");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = sc.nextInt();
            sc.nextLine();

            if (luaChon == 1) {
                System.out.println("\n--- Nhập điểm học viên (nhập -1 để dừng) ---");

                while (true) {
                    System.out.print("Nhập điểm: ");
                    double diem = sc.nextDouble();
                    sc.nextLine();

                    if (diem == -1) break;

                    if (diem < 0 || diem > 10) {
                        System.out.println("Điểm không hợp lệ. Nhập lại.");
                        continue;
                    }

                    soHocVien++;
                    tongDiem += diem;
                    if (diem > diemCaoNhat)  diemCaoNhat  = diem;
                    if (diem < diemThapNhat) diemThapNhat = diem;

                    String hocLuc;
                    if      (diem >= 9) hocLuc = "Xuất sắc";
                    else if (diem >= 8) hocLuc = "Giỏi";
                    else if (diem >= 7) hocLuc = "Khá";
                    else if (diem >= 5) hocLuc = "Trung bình";
                    else                hocLuc = "Yếu";

                    System.out.println("Học lực: " + hocLuc);
                }

            } else if (luaChon == 2) {
                System.out.println("\n--- KẾT QUẢ ---");
                if (soHocVien == 0) {
                    System.out.println("Chưa có dữ liệu.");
                } else {
                    System.out.println("Số học viên đã nhập : " + soHocVien);
                    System.out.printf("Điểm trung bình     : %.2f\n", tongDiem / soHocVien);
                    System.out.printf("Điểm cao nhất       : %.2f\n", diemCaoNhat);
                    System.out.printf("Điểm thấp nhất      : %.2f\n", diemThapNhat);
                }

            } else if (luaChon == 3) {
                System.out.println("Kết thúc chương trình.");
                System.exit(0);

            } else {
                System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

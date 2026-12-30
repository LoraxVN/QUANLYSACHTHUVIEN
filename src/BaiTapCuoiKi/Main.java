package BaiTapCuoiKi;

import java.io.IOException;
import java.util.Scanner;

public class Main
{
    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon = -1;

        do
        {
            System.out.println("\n===== QUẢN LÝ SÁCH THƯ VIỆN =====");
            System.out.println("1. Thêm Sách giáo khoa");
            System.out.println("2. Thêm Sách tham khảo");
            System.out.println("3. Hiển thị danh sách sách");
            System.out.println("4. Tìm kiếm sách theo mã");
            System.out.println("5. Sửa sách theo mã");
            System.out.println("6. Xóa sách theo mã");
            System.out.println("7. Thống kê tổng tiền theo loại & tất cả sách");
            System.out.println("8. Tính TBC đơn giá Sách tham khảo");
            System.out.println("9. Xuất Sách giáo khoa theo NXB");
            System.out.println("10. Ghi file SACH.TXT");
            System.out.println("11. Đọc file SACH.TXT");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try
            {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon)
                {
                    case 1:
                        System.out.print("Mã sách: ");
                        String ma1 = sc.nextLine();
                        System.out.print("Tên sách: ");
                        String ten1 = sc.nextLine();
                        System.out.print("Năm xuất bản: ");
                        int nam1 = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Đơn giá: ");
                        double gia1 = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Số lượng: ");
                        int sl1 = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nhà xuất bản: ");
                        String nxb1 = sc.nextLine();
                        System.out.print("Tình trạng (moi/cu): ");
                        String tt = sc.nextLine();
                        ds.themSach(new SachGiaoKhoa(ma1, ten1, nam1, gia1, sl1, nxb1, tt));
                        System.out.println("Thêm SGK thành công.");
                        break;

                    case 2:
                        System.out.print("Mã sách: ");
                        String ma2 = sc.nextLine();
                        System.out.print("Tên sách: ");
                        String ten2 = sc.nextLine();
                        System.out.print("Năm xuất bản: ");
                        int nam2 = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Đơn giá: ");
                        double gia2 = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Số lượng: ");
                        int sl2 = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nhà xuất bản: ");
                        String nxb2 = sc.nextLine();
                        System.out.print("Thuế: ");
                        double thue = Double.parseDouble(sc.nextLine().trim());
                        ds.themSach(new SachThamKhao(ma2, ten2, nam2, gia2, sl2, nxb2, thue));
                        System.out.println("Thêm STK thành công.");
                        break;

                    case 3:
                        ds.hienThi();
                        break;

                    case 4:
                        System.out.print("Nhập mã sách cần tìm: ");
                        Sach tim = ds.timKiem(sc.nextLine());
                        System.out.println(tim);
                        break;

                    case 5:
                        System.out.print("Nhập mã sách cần sửa: ");
                        String maSua = sc.nextLine();
                        System.out.print("Tên mới: ");
                        String tenMoi = sc.nextLine();
                        System.out.print("Năm XB mới: ");
                        int namMoi = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Đơn giá mới: ");
                        double giaMoi = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Số lượng mới: ");
                        int slMoi = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("NXB mới: ");
                        String nxbMoi = sc.nextLine();
                        ds.suaSach(maSua, tenMoi, namMoi, giaMoi, slMoi, nxbMoi);
                        System.out.println("Sửa sách thành công.");
                        break;

                    case 6:
                        System.out.print("Nhập mã sách cần xóa: ");
                        ds.xoaSach(sc.nextLine());
                        System.out.println("Xóa sách thành công.");
                        break;

                    case 7:
                        ds.thongKeTongTien();
                        break;

                    case 8:
                        System.out.printf("TBC đơn giá Sách tham khảo: %,.0f VND\n", ds.tinhTBCDonGiaSTK());
                        break;

                    case 9:
                        System.out.print("Nhập tên NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                        break;

                    case 10:
                        ds.ghiFile(FILE_NAME);
                        System.out.println("Đã ghi dữ liệu vào " + FILE_NAME);
                        break;

                    case 11:
                        ds.docFile(FILE_NAME);
                        ds.hienThi();
                        break;

                    case 0:
                        System.out.println("Đã thoát.");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Lỗi: Vui lòng nhập đúng định dạng số.");
            }
            catch (IllegalArgumentException | BookNotFoundException e)
            {
                System.out.println("Lỗi: " + e.getMessage());
            }
            catch (IOException e)
            {
                System.out.println("Lỗi đọc/ghi file: " + e.getMessage());
            }
        }
        while (chon != 0);
    }
}

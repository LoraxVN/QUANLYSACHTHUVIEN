package BTT7;

import java.util.ArrayList;
import java.util.Scanner;

public class Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Yêu cầu 3: Tạo đối tượng mẫu từ lớp Sach và hiển thị
        Sach sachMau = new Sach();
        sachMau.maSach = "S001";
        sachMau.tieuDe = "De Men Phieu Luu Ky";
        sachMau.tacGia = "To Hoai";
        sachMau.namXuatBan = 1941;
        sachMau.soLuong = 25;

        // Yêu cầu 4: Quản lý danh sách Sach bằng ArrayList
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        danhSachSach.add(sachMau);

        int luaChon;
        do
        {
            System.out.println("\n============ QUẢN LÝ SÁCH (TUẦN 7 - LỚP & ĐỐI TƯỢNG) ============");
            System.out.println("1. Thêm sách mới vào danh sách");
            System.out.println("2. Hiển thị toàn bộ danh sách sách");
            System.out.println("3. Tìm sách theo mã");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("0. Thoát");
            System.out.println("=================================================================");
            System.out.print("Mời bạn chọn chức năng (0-4): ");
            luaChon = sc.nextInt();
            sc.nextLine(); // Tránh trôi lệnh

            switch (luaChon)
            {
                case 1:
                    Sach s = new Sach();
                    System.out.println("\n--- NHẬP THÔNG TIN SÁCH MỚI ---");
                    System.out.print("Nhập mã sách: ");
                    s.maSach = sc.nextLine();

                    System.out.print("Nhập tiêu đề: ");
                    s.tieuDe = sc.nextLine();

                    System.out.print("Nhập tác giả: ");
                    s.tacGia = sc.nextLine();

                    System.out.print("Nhập năm xuất bản: ");
                    s.namXuatBan = sc.nextInt();

                    System.out.print("Nhập số lượng: ");
                    s.soLuong = sc.nextInt();
                    sc.nextLine(); // Tránh trôi lệnh

                    danhSachSach.add(s);
                    System.out.println("=> Đã thêm sách vào danh sách!");
                    break;

                case 2:
                    if (danhSachSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách sách đang trống.");
                    }
                    else
                    {
                        System.out.println("\n--- DANH SÁCH SÁCH (" + danhSachSach.size() + " cuốn) ---");
                        for (Sach item : danhSachSach)
                        {
                            item.hienThiThongTin();
                        }
                    }
                    break;

                case 3:
                    System.out.print("\nNhập mã sách cần tìm: ");
                    String maTim = sc.nextLine();
                    boolean timThay = false;

                    for (Sach item : danhSachSach)
                    {
                        if (item.maSach.equalsIgnoreCase(maTim))
                        {
                            System.out.println("[+] Đã tìm thấy sách:");
                            item.hienThiThongTin();
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay)
                    {
                        System.out.println("[-] Không tìm thấy sách có mã: " + maTim);
                    }
                    break;

                case 4:
                    System.out.print("\nNhập mã sách cần xóa: ");
                    String maXoa = sc.nextLine();
                    boolean daXoa = false;

                    for (int i = 0; i < danhSachSach.size(); i++)
                    {
                        if (danhSachSach.get(i).maSach.equalsIgnoreCase(maXoa))
                        {
                            danhSachSach.remove(i);
                            daXoa = true;
                            System.out.println("=> Đã xóa sách có mã: " + maXoa);
                            break;
                        }
                    }
                    if (!daXoa)
                    {
                        System.out.println("[-] Không tìm thấy mã sách để xóa.");
                    }
                    break;

                case 0:
                    System.out.println("\nĐã thoát chương trình!");
                    break;

                default:
                    System.out.println("\nLựa chọn không hợp lệ (0-4)!");
            }
        }
        while (luaChon != 0);
    }
}

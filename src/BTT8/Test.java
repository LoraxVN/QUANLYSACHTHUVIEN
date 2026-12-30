package BTT8;

import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;

public class Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        // Khởi tạo đối tượng mẫu bằng constructor 5 tham số
        Sach sachMau = new Sach("S001", "Lap Trinh Huong Doi Tuong Java", "Pham Thi Tra My", 2024, 30);
        danhSachSach.add(sachMau);

        int luaChon;
        do
        {
            System.out.println("\n============= QUẢN LÝ SÁCH (TUẦN 8 - TÍNH ĐÓNG GÓI) =============");
            System.out.println("1. Thêm sách mới (dùng Constructor 5 tham số)");
            System.out.println("2. Hiển thị toàn bộ danh sách sách");
            System.out.println("3. Cập nhật thông tin sách theo mã (dùng Setter)");
            System.out.println("4. Tìm sách theo mã");
            System.out.println("5. Xóa sách theo mã");
            System.out.println("6. Kiểm tra nhanh validate của setNamXuatBan & setSoLuong");
            System.out.println("0. Thoát");
            System.out.println("=================================================================");
            System.out.print("Mời bạn chọn chức năng (0-6): ");
            luaChon = sc.nextInt();
            sc.nextLine(); // Tránh trôi lệnh

            switch (luaChon)
            {
                case 1:
                    System.out.println("\n--- THÊM SÁCH MỚI ---");
                    System.out.print("Nhập mã sách: ");
                    String ma = sc.nextLine();

                    System.out.print("Nhập tiêu đề: ");
                    String tieuDe = sc.nextLine();

                    System.out.print("Nhập tác giả: ");
                    String tacGia = sc.nextLine();

                    int namHienTai = Year.now().getValue();
                    int namXB;
                    do
                    {
                        System.out.print("Nhập năm xuất bản (1-" + namHienTai + "): ");
                        namXB = sc.nextInt();
                        if (namXB <= 0 || namXB > namHienTai)
                        {
                            System.out.println("[!] Năm xuất bản không hợp lệ, vui lòng nhập lại!");
                        }
                    }
                    while (namXB <= 0 || namXB > namHienTai);

                    int sl;
                    do
                    {
                        System.out.print("Nhập số lượng (>= 0): ");
                        sl = sc.nextInt();
                        if (sl < 0)
                        {
                            System.out.println("[!] Số lượng không được âm, vui lòng nhập lại!");
                        }
                    }
                    while (sl < 0);
                    sc.nextLine(); // Tránh trôi lệnh

                    Sach sachMoi = new Sach(ma, tieuDe, tacGia, namXB, sl);
                    danhSachSach.add(sachMoi);
                    System.out.println("=> Đã thêm sách thành công!");
                    break;

                case 2:
                    if (danhSachSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách sách đang trống.");
                    }
                    else
                    {
                        System.out.println("\n--- DANH SÁCH SÁCH (" + danhSachSach.size() + " cuốn) ---");
                        for (Sach s : danhSachSach)
                        {
                            s.hienThiThongTin();
                        }
                    }
                    break;

                case 3:
                    System.out.print("\nNhập mã sách cần cập nhật: ");
                    String maSua = sc.nextLine();
                    Sach sachSua = null;

                    for (Sach s : danhSachSach)
                    {
                        if (s.getMaSach().equalsIgnoreCase(maSua))
                        {
                            sachSua = s;
                            break;
                        }
                    }

                    if (sachSua == null)
                    {
                        System.out.println("[-] Không tìm thấy sách có mã: " + maSua);
                    }
                    else
                    {
                        System.out.print("Nhập tiêu đề mới: ");
                        sachSua.setTieuDe(sc.nextLine());

                        System.out.print("Nhập tác giả mới: ");
                        sachSua.setTacGia(sc.nextLine());

                        System.out.print("Nhập năm xuất bản mới: ");
                        sachSua.setNamXuatBan(sc.nextInt());

                        System.out.print("Nhập số lượng mới: ");
                        sachSua.setSoLuong(sc.nextInt());
                        sc.nextLine(); // Tránh trôi lệnh

                        System.out.println("=> Thông tin sách sau khi cập nhật:");
                        sachSua.hienThiThongTin();
                    }
                    break;

                case 4:
                    System.out.print("\nNhập mã sách cần tìm: ");
                    String maTim = sc.nextLine();
                    boolean timThay = false;

                    for (Sach s : danhSachSach)
                    {
                        if (s.getMaSach().equalsIgnoreCase(maTim))
                        {
                            System.out.println("[+] Đã tìm thấy sách:");
                            s.hienThiThongTin();
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay)
                    {
                        System.out.println("[-] Không tìm thấy sách có mã: " + maTim);
                    }
                    break;

                case 5:
                    System.out.print("\nNhập mã sách cần xóa: ");
                    String maXoa = sc.nextLine();
                    boolean daXoa = false;

                    for (int i = 0; i < danhSachSach.size(); i++)
                    {
                        if (danhSachSach.get(i).getMaSach().equalsIgnoreCase(maXoa))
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

                case 6:
                    System.out.println("\n--- KIỂM TRA VALIDATE SETTER ---");
                    Sach testSach = new Sach("TEST", "Sach Kiem Thu", "Tac Gia", 2020, 10);
                    System.out.println("Thử gán năm xuất bản = 3000:");
                    testSach.setNamXuatBan(3000);
                    System.out.println("Thử gán số lượng = -5:");
                    testSach.setSoLuong(-5);
                    System.out.println("Giá trị sau khi chặn dữ liệu sai (vẫn giữ nguyên 2020 và 10):");
                    testSach.hienThiThongTin();
                    break;

                case 0:
                    System.out.println("\nĐã thoát chương trình!");
                    break;

                default:
                    System.out.println("\nLựa chọn không hợp lệ (0-6)!");
            }
        }
        while (luaChon != 0);
    }
}

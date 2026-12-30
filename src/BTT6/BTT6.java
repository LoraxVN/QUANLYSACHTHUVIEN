package BTT6;

import java.util.ArrayList;
import java.util.Scanner;

public class BTT6
{
    // Bài 1: Thao tác với mảng tĩnh int[] soLuong (5 cuốn sách)
    public static void thucHienBai1Mang(Scanner sc)
    {
        int[] soLuong = new int[5];
        int tong = 0;

        System.out.println("\n--- [BÀI 1] NHẬP SỐ LƯỢNG CHO 5 CUỐN SÁCH (MẢNG int[]) ---");
        for (int i = 0; i < soLuong.length; i++)
        {
            do
            {
                System.out.print("Nhập số lượng cuốn sách thứ " + (i + 1) + " (>= 0): ");
                soLuong[i] = sc.nextInt();
                if (soLuong[i] < 0)
                {
                    System.out.println("[!] Số lượng không được âm.");
                }
            }
            while (soLuong[i] < 0);
            tong += soLuong[i];
        }
        sc.nextLine(); // Tránh trôi lệnh

        int max = soLuong[0];
        System.out.print("Danh sách số lượng 5 cuốn sách: ");
        for (int i = 0; i < soLuong.length; i++)
        {
            System.out.print(soLuong[i] + (i < soLuong.length - 1 ? ", " : "\n"));
            if (soLuong[i] > max)
            {
                max = soLuong[i];
            }
        }
        System.out.println(">> Tổng số lượng (mảng 5 cuốn): " + tong);
        System.out.println(">> Số lượng lớn nhất: " + max);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Bài 2: ArrayList<String> lưu mã sách
        ArrayList<String> dsMaSach = new ArrayList<>();
        // Bài 3: ArrayList<String> lưu thông tin từng cuốn sách
        ArrayList<String> danhSachSach = new ArrayList<>();
        // Danh sách song song phục vụ Bài 4 (tính tổng số lượng & tổng giá trị)
        ArrayList<Integer> dsSoLuong = new ArrayList<>();
        ArrayList<Double> dsDonGia = new ArrayList<>();

        int luaChon;
        do
        {
            System.out.println("\n================ MENU QUẢN LÝ THƯ VIỆN (TUẦN 6) ================");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị sách");
            System.out.println("3. Tìm sách (theo mã)");
            System.out.println("4. Xóa sách (theo mã)");
            System.out.println("5. Sửa sách (theo mã)");
            System.out.println("6. Tính tổng số lượng");
            System.out.println("7. Tính tổng giá trị");
            System.out.println("9. [Bài 1] Mảng int[] soLuong (5 cuốn: hiển thị, tổng, max)");
            System.out.println("8. Thoát");
            System.out.println("================================================================");
            System.out.print("Mời bạn chọn chức năng: ");
            luaChon = sc.nextInt();
            sc.nextLine(); // Tránh trôi lệnh

            switch (luaChon)
            {
                case 1:
                    // Thêm sách vào dsMaSach (Bài 2) & danhSachSach (Bài 3)
                    System.out.println("\n--- THÊM SÁCH MỚI ---");
                    System.out.print("Nhập mã sách: ");
                    String ma = sc.nextLine();

                    if (dsMaSach.contains(ma))
                    {
                        System.out.println("[!] Mã sách '" + ma + "' đã tồn tại!");
                        break;
                    }

                    System.out.print("Nhập tên sách: ");
                    String ten = sc.nextLine();

                    double gia;
                    do
                    {
                        System.out.print("Nhập đơn giá (> 0): ");
                        gia = sc.nextDouble();
                        if (gia <= 0)
                        {
                            System.out.println("[!] Đơn giá phải lớn hơn 0.");
                        }
                    }
                    while (gia <= 0);

                    int sl;
                    do
                    {
                        System.out.print("Nhập số lượng (>= 0): ");
                        sl = sc.nextInt();
                        if (sl < 0)
                        {
                            System.out.println("[!] Số lượng không được âm.");
                        }
                    }
                    while (sl < 0);
                    sc.nextLine(); // Tránh trôi lệnh

                    String thongTin = String.format("Mã: %-8s | Tên: %-22s | Đơn giá: %,10.0f | SL: %-4d",
                            ma, ten, gia, sl);

                    dsMaSach.add(ma);
                    danhSachSach.add(thongTin);
                    dsDonGia.add(gia);
                    dsSoLuong.add(sl);

                    System.out.println("=> Đã thêm sách thành công!");
                    break;

                case 2:
                    // Hiển thị danh sách sách
                    if (danhSachSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách sách đang trống.");
                    }
                    else
                    {
                        System.out.println("\n--- DANH SÁCH SÁCH (" + danhSachSach.size() + " cuốn) ---");
                        for (int i = 0; i < danhSachSach.size(); i++)
                        {
                            System.out.println((i + 1) + ". " + danhSachSach.get(i));
                        }
                    }
                    break;

                case 3:
                    // Tìm sách theo mã
                    if (dsMaSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách rỗng.");
                    }
                    else
                    {
                        System.out.print("\nNhập mã sách cần tìm: ");
                        String maTim = sc.nextLine();
                        int viTri = dsMaSach.indexOf(maTim);

                        if (viTri != -1)
                        {
                            System.out.println("[+] Tìm thấy sách tại vị trí " + (viTri + 1) + ":");
                            System.out.println("    " + danhSachSach.get(viTri));
                        }
                        else
                        {
                            System.out.println("[-] Không tìm thấy sách có mã: " + maTim);
                        }
                    }
                    break;

                case 4:
                    // Xóa sách theo mã
                    if (dsMaSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách rỗng.");
                    }
                    else
                    {
                        System.out.print("\nNhập mã sách cần xóa: ");
                        String maXoa = sc.nextLine();
                        int viTri = dsMaSach.indexOf(maXoa);

                        if (viTri != -1)
                        {
                            dsMaSach.remove(viTri);
                            danhSachSach.remove(viTri);
                            dsDonGia.remove(viTri);
                            dsSoLuong.remove(viTri);
                            System.out.println("=> Đã xóa sách có mã: " + maXoa);
                        }
                        else
                        {
                            System.out.println("[-] Không tìm thấy mã sách để xóa.");
                        }
                    }
                    break;

                case 5:
                    // Sửa thông tin sách theo mã (sử dụng set())
                    if (dsMaSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách rỗng.");
                    }
                    else
                    {
                        System.out.print("\nNhập mã sách cần sửa: ");
                        String maSua = sc.nextLine();
                        int viTri = dsMaSach.indexOf(maSua);

                        if (viTri != -1)
                        {
                            System.out.println("Thông tin hiện tại: " + danhSachSach.get(viTri));
                            System.out.print("Nhập tên sách mới: ");
                            String tenMoi = sc.nextLine();

                            double giaMoi;
                            do
                            {
                                System.out.print("Nhập đơn giá mới (> 0): ");
                                giaMoi = sc.nextDouble();
                                if (giaMoi <= 0)
                                {
                                    System.out.println("[!] Đơn giá phải lớn hơn 0.");
                                }
                            }
                            while (giaMoi <= 0);

                            int slMoi;
                            do
                            {
                                System.out.print("Nhập số lượng mới (>= 0): ");
                                slMoi = sc.nextInt();
                                if (slMoi < 0)
                                {
                                    System.out.println("[!] Số lượng không được âm.");
                                }
                            }
                            while (slMoi < 0);
                            sc.nextLine(); // Tránh trôi lệnh

                            String thongTinMoi = String.format("Mã: %-8s | Tên: %-22s | Đơn giá: %,10.0f | SL: %-4d",
                                    maSua, tenMoi, giaMoi, slMoi);

                            danhSachSach.set(viTri, thongTinMoi);
                            dsDonGia.set(viTri, giaMoi);
                            dsSoLuong.set(viTri, slMoi);
                            System.out.println("=> Đã cập nhật thông tin sách thành công!");
                        }
                        else
                        {
                            System.out.println("[-] Không tìm thấy mã sách để sửa.");
                        }
                    }
                    break;

                case 6:
                    // Tính tổng số lượng sách
                    if (dsSoLuong.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách rỗng.");
                    }
                    else
                    {
                        int tongSoLuong = 0;
                        for (int slItem : dsSoLuong)
                        {
                            tongSoLuong += slItem;
                        }
                        System.out.println(">> TỔNG SỐ LƯỢNG SÁCH TRONG THƯ VIỆN: " + tongSoLuong + " cuốn");
                    }
                    break;

                case 7:
                    // Tính tổng giá trị sách
                    if (dsSoLuong.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách rỗng.");
                    }
                    else
                    {
                        double tongGiaTri = 0;
                        for (int i = 0; i < dsSoLuong.size(); i++)
                        {
                            tongGiaTri += dsSoLuong.get(i) * dsDonGia.get(i);
                        }
                        System.out.printf(">> TỔNG GIÁ TRỊ SÁCH TRONG THƯ VIỆN: %,.0f VND\n", tongGiaTri);
                    }
                    break;

                case 9:
                    thucHienBai1Mang(sc);
                    break;

                case 8:
                    System.out.println("\nĐã thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("\nLựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
        while (luaChon != 8);
    }
}

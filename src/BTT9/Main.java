package BTT9;

import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        int luaChon;
        do
        {
            System.out.println("\n========= QUẢN LÝ SÁCH (TUẦN 9 + 10 - KẾ THỪA & TRỪU TƯỢNG) =========");
            System.out.println("1. Nhập thêm Sách giáo khoa");
            System.out.println("2. Nhập thêm Sách tham khảo");
            System.out.println("3. Xuất danh sách tất cả các loại sách");
            System.out.println("4. Tính tổng thành tiền cho từng loại sách");
            System.out.println("5. Tính trung bình cộng đơn giá của các sách tham khảo");
            System.out.println("6. Xuất các sách giáo khoa của nhà xuất bản X");
            System.out.println("7. [Tuần 10] Tính tổng tiền của tất cả các cuốn sách trong thư viện");
            System.out.println("0. Thoát");
            System.out.println("=====================================================================");
            System.out.print("Mời bạn chọn chức năng (0-7): ");
            luaChon = sc.nextInt();
            sc.nextLine(); // Tránh trôi lệnh

            switch (luaChon)
            {
                case 1:
                    System.out.print("\nNhập số lượng Sách giáo khoa muốn thêm: ");
                    int nSGK = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < nSGK; i++)
                    {
                        System.out.println("\n--- Nhập Sách giáo khoa thứ " + (i + 1) + " ---");
                        SachGiaoKhoa sgk = new SachGiaoKhoa();
                        sgk.nhap(sc);
                        danhSachSach.add(sgk);
                    }
                    break;

                case 2:
                    System.out.print("\nNhập số lượng Sách tham khảo muốn thêm: ");
                    int nSTK = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < nSTK; i++)
                    {
                        System.out.println("\n--- Nhập Sách tham khảo thứ " + (i + 1) + " ---");
                        SachThamKhao stk = new SachThamKhao();
                        stk.nhap(sc);
                        danhSachSach.add(stk);
                    }
                    break;

                case 3:
                    if (danhSachSach.isEmpty())
                    {
                        System.out.println("\n[!] Danh sách sách đang trống.");
                    }
                    else
                    {
                        System.out.println("\n--- DANH SÁCH CÁC LOẠI SÁCH (" + danhSachSach.size() + " cuốn) ---");
                        for (Sach s : danhSachSach)
                        {
                            System.out.println(s);
                        }
                    }
                    break;

                case 4:
                    double tongTienSGK = 0;
                    double tongTienSTK = 0;
                    for (Sach s : danhSachSach)
                    {
                        if (s instanceof SachGiaoKhoa)
                        {
                            tongTienSGK += s.tinhThanhTien();
                        }
                        else if (s instanceof SachThamKhao)
                        {
                            tongTienSTK += s.tinhThanhTien();
                        }
                    }
                    System.out.println("\n--- TỔNG THÀNH TIỀN THEO TỪNG LOẠI ---");
                    System.out.printf(">> Tổng thành tiền Sách giáo khoa : %,.0f VND\n", tongTienSGK);
                    System.out.printf(">> Tổng thành tiền Sách tham khảo : %,.0f VND\n", tongTienSTK);
                    break;

                case 5:
                    double tongDonGiaSTK = 0;
                    int demSTK = 0;
                    for (Sach s : danhSachSach)
                    {
                        if (s instanceof SachThamKhao)
                        {
                            tongDonGiaSTK += s.getDonGia();
                            demSTK++;
                        }
                    }
                    if (demSTK == 0)
                    {
                        System.out.println("\n[!] Chưa có Sách tham khảo nào trong danh sách.");
                    }
                    else
                    {
                        double tbc = tongDonGiaSTK / demSTK;
                        System.out.printf("\n>> Trung bình cộng đơn giá Sách tham khảo: %,.0f VND\n", tbc);
                    }
                    break;

                case 6:
                    System.out.print("\nNhập tên nhà xuất bản X cần tìm: ");
                    String nxbX = sc.nextLine().trim();
                    boolean timThay = false;

                    System.out.println("\n--- SÁCH GIÁO KHOA CỦA NXB '" + nxbX + "' ---");
                    for (Sach s : danhSachSach)
                    {
                        if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX))
                        {
                            System.out.println(s);
                            timThay = true;
                        }
                    }
                    if (!timThay)
                    {
                        System.out.println("[-] Không tìm thấy sách giáo khoa nào của NXB: " + nxbX);
                    }
                    break;

                case 7:
                    // Tuần 10 - Yêu cầu 3: Tính tổng tiền tất cả các cuốn sách trong thư viện (đa hình)
                    if (danhSachSach.isEmpty())
                    {
                        System.out.println("\n[!] Thư viện chưa có cuốn sách nào.");
                    }
                    else
                    {
                        double tongTienThuVien = 0;
                        for (Sach s : danhSachSach)
                        {
                            tongTienThuVien += s.tinhThanhTien();
                        }
                        System.out.printf("\n>> TỔNG TIỀN TẤT CẢ SÁCH TRONG THƯ VIỆN: %,.0f VND\n", tongTienThuVien);
                    }
                    break;

                case 0:
                    System.out.println("\nĐã thoát chương trình!");
                    break;

                default:
                    System.out.println("\nLựa chọn không hợp lệ (0-7)!");
            }
        }
        while (luaChon != 0);
    }
}

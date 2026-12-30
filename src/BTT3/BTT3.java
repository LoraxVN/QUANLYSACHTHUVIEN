package BTT3;

import java.time.Year;
import java.util.Scanner;

public class BTT3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int namHienTai = Year.now().getValue();

        // ===== TUAN 3: Nhap thong tin sach =====
        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        String tacGia = sc.nextLine();

        System.out.print("Nhap nam xuat ban: ");
        int namXuatBan = sc.nextInt();

        System.out.print("Nhap don gia: ");
        double donGia = sc.nextDouble();

        System.out.print("Nhap so luong: ");
        int soLuong = sc.nextInt();

        // Bai 4 (Tuan 4): Dung switch chon loai sach
        System.out.println("\nChon loai sach:");
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.println("3. Sach chuyen nganh");
        System.out.println("4. Sach khac");
        System.out.print("Lua chon cua ban (1-4): ");
        int loaiSach = sc.nextInt();

        String tenLoaiSach;
        switch (loaiSach)
        {
            case 1:
                tenLoaiSach = "Sach giao khoa";
                break;
            case 2:
                tenLoaiSach = "Sach tham khao";
                break;
            case 3:
                tenLoaiSach = "Sach chuyen nganh";
                break;
            case 4:
                tenLoaiSach = "Sach khac";
                break;
            default:
                tenLoaiSach = "Khong xac dinh (lua chon khong hop le)";
                break;
        }

        // Hien thi thong tin sach
        System.out.println("\n===== THONG TIN SACH =====");
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Loai sach: " + tenLoaiSach);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.printf("Don gia: %,.0f VND\n", donGia);
        System.out.println("So luong: " + soLuong);

        // ===== TUAN 4 - Bai 1: Kiem tra tinh hop le =====
        System.out.println("\n===== KIEM TRA & PHAN LOAI (TUAN 4) =====");
        boolean giaHopLe = donGia > 0;
        boolean soLuongHopLe = soLuong >= 0;
        boolean namHopLe = namXuatBan > 0 && namXuatBan <= namHienTai;

        if (!giaHopLe)
        {
            System.out.println("[!] Don gia khong hop le (phai > 0).");
        }
        if (!soLuongHopLe)
        {
            System.out.println("[!] So luong khong hop le (phai >= 0).");
        }
        if (!namHopLe)
        {
            System.out.println("[!] Nam xuat ban khong hop le (phai tu 1 den " + namHienTai + ").");
        }

        if (giaHopLe && soLuongHopLe && namHopLe)
        {
            System.out.println("[OK] Thong tin sach hop le.");

            // Tinh tien (Tuan 3 - Bai 2, 3, 4)
            double thanhTien = donGia * soLuong;
            double phiVanChuyen = thanhTien * 0.05;
            double tongTienNhap = thanhTien + phiVanChuyen;

            System.out.println("\n===== TINH GIA TRI NHAP KHO (TUAN 3) =====");
            System.out.printf("Thanh tien: %,.0f VND\n", thanhTien);
            System.out.printf("Phi van chuyen (5%%): %,.0f VND\n", phiVanChuyen);
            System.out.printf("Tong tien nhap: %,.0f VND\n", tongTienNhap);

            // Bai 2 (Tuan 4): Phan loai gia
            String phanLoaiGia;
            if (donGia < 50000)
            {
                phanLoaiGia = "Sach gia thap";
            }
            else if (donGia <= 100000)
            {
                phanLoaiGia = "Sach gia trung binh";
            }
            else if (donGia <= 200000)
            {
                phanLoaiGia = "Sach gia cao";
            }
            else
            {
                phanLoaiGia = "Sach gia dac biet";
            }
            System.out.println("Phan loai gia: " + phanLoaiGia);

            // Bai 3 (Tuan 4): Phan loai ton kho
            String phanLoaiTonKho;
            if (soLuong == 0)
            {
                phanLoaiTonKho = "Het sach";
            }
            else if (soLuong <= 5)
            {
                phanLoaiTonKho = "Sap het";
            }
            else if (soLuong <= 20)
            {
                phanLoaiTonKho = "Con it";
            }
            else
            {
                phanLoaiTonKho = "Con nhieu";
            }
            System.out.println("Phan loai ton kho: " + phanLoaiTonKho);
        }
        else
        {
            System.out.println("=> Khong the tinh tien va phan loai vi du lieu khong hop le.");
        }
    }
}

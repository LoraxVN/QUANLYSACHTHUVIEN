package BaiTapCuoiKi;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach
{
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // 1. Thêm sách
    public void themSach(Sach s)
    {
        for (Sach item : danhSach)
        {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach()))
            {
                throw new IllegalArgumentException("Mã sách '" + s.getMaSach() + "' đã tồn tại");
            }
        }
        danhSach.add(s);
    }

    // 2. Hiển thị sách (đa hình)
    public void hienThi()
    {
        if (danhSach.isEmpty())
        {
            System.out.println("Danh sách sách đang trống.");
            return;
        }
        for (Sach s : danhSach)
        {
            System.out.println(s);
        }
    }

    // 3. Tìm kiếm sách theo mã (ném BookNotFoundException nếu không thấy)
    public Sach timKiem(String maSach) throws BookNotFoundException
    {
        for (Sach s : danhSach)
        {
            if (s.getMaSach().equalsIgnoreCase(maSach))
            {
                return s;
            }
        }
        throw new BookNotFoundException("Không tìm thấy sách có mã: " + maSach);
    }

    // 4. Sửa thông tin sách theo mã
    public void suaSach(String maSach, String tenMoi, int namMoi, double giaMoi, int slMoi, String nxbMoi)
            throws BookNotFoundException
    {
        Sach s = timKiem(maSach);
        s.setTenSach(tenMoi);
        s.setNamXuatBan(namMoi);
        s.setDonGia(giaMoi);
        s.setSoLuong(slMoi);
        s.setNhaXuatBan(nxbMoi);
    }

    // 5. Xóa sách theo mã
    public void xoaSach(String maSach) throws BookNotFoundException
    {
        Sach s = timKiem(maSach);
        danhSach.remove(s);
    }

    // 6. Thống kê tổng tiền từng loại sách và tổng tiền tất cả sách
    public void thongKeTongTien()
    {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : danhSach)
        {
            if (s instanceof SachGiaoKhoa)
            {
                tongSGK += s.tinhThanhTien();
            }
            else if (s instanceof SachThamKhao)
            {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.printf("Tổng tiền Sách giáo khoa : %,.0f VND\n", tongSGK);
        System.out.printf("Tổng tiền Sách tham khảo : %,.0f VND\n", tongSTK);
        System.out.printf("Tổng tiền tất cả sách    : %,.0f VND\n", tongSGK + tongSTK);
    }

    // 7. Tính trung bình cộng đơn giá sách tham khảo
    public double tinhTBCDonGiaSTK()
    {
        double tongGia = 0;
        int dem = 0;
        for (Sach s : danhSach)
        {
            if (s instanceof SachThamKhao)
            {
                tongGia += s.getDonGia();
                dem++;
            }
        }
        return (dem == 0) ? 0 : (tongGia / dem);
    }

    // 8. Xuất sách giáo khoa theo nhà xuất bản
    public void xuatSGKTheoNXB(String nxb)
    {
        boolean co = false;
        for (Sach s : danhSach)
        {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb))
            {
                System.out.println(s);
                co = true;
            }
        }
        if (!co)
        {
            System.out.println("Không có sách giáo khoa nào của NXB: " + nxb);
        }
    }

    // 9. Ghi danh sách ra file SACH.TXT
    public void ghiFile(String tenFile) throws IOException
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile)))
        {
            for (Sach s : danhSach)
            {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // 10. Đọc danh sách từ file SACH.TXT và kiểm tra dữ liệu từng dòng
    public void docFile(String tenFile) throws IOException
    {
        danhSach.clear();
        int dongLoi = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile)))
        {
            String line;
            while ((line = br.readLine()) != null)
            {
                if (line.trim().isEmpty())
                {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length != 8)
                {
                    dongLoi++;
                    continue;
                }
                try
                {
                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    int nam = Integer.parseInt(parts[3].trim());
                    double gia = Double.parseDouble(parts[4].trim());
                    int sl = Integer.parseInt(parts[5].trim());
                    String nxb = parts[6].trim();

                    if (loai.equalsIgnoreCase("SGK"))
                    {
                        themSach(new SachGiaoKhoa(ma, ten, nam, gia, sl, nxb, parts[7].trim()));
                    }
                    else if (loai.equalsIgnoreCase("STK"))
                    {
                        double thue = Double.parseDouble(parts[7].trim());
                        themSach(new SachThamKhao(ma, ten, nam, gia, sl, nxb, thue));
                    }
                    else
                    {
                        dongLoi++;
                    }
                }
                catch (IllegalArgumentException e)
                {
                    dongLoi++;
                }
            }
        }
        System.out.println("Đọc file xong: " + danhSach.size() + " sách hợp lệ, " + dongLoi + " dòng lỗi bị bỏ qua.");
    }
}

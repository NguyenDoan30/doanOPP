/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;

import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

/**
 *
 * @author NguyenDoan
 */
public class NhanVienQuanLy extends NhanVien {
    private List<Shipper> danhSachShipper = new ArrayList<>();
    private List<DonHang> danhSachDonHang = new ArrayList<>();

    public NhanVienQuanLy() {
        super();
    }

    public NhanVienQuanLy(String maNV, String hoTen, String soDienThoai, String email, String tenDangNhap, String matKhau) {
        super(maNV, hoTen, soDienThoai, email, tenDangNhap, matKhau);
    }

    public void themShipper() {
        int hopLe = 0;
        for (Shipper s : danhSachShipper) {
            if (s != null && s.kiemTraDuLieu()) {
                s.setNguoiQuanLy(this);
                if (s.getTrangThai() == null || s.getTrangThai().trim().isEmpty()) {
                    s.setTrangThai("SanSang");
                }
                hopLe++;
            }
        }
        System.out.println("Quản lý " + getHoTen() + " đã đồng bộ " + hopLe + " shipper hợp lệ.");
    }

    public void suaShipper() {
        int daCapNhat = 0;
        for (Shipper s : danhSachShipper) {
            if (s != null && s.kiemTraDuLieu()) {
                s.setHoTen(s.getHoTen().trim());
                s.setSoDienThoai(s.getSoDienThoai().trim());
                s.setBienSoXe(s.getBienSoXe().trim().toUpperCase());
                daCapNhat++;
            }
        }
        System.out.println("Đã cập nhật thông tin cho " + daCapNhat + " shipper.");
    }

    public void xoaShipper() {
        Iterator<Shipper> it = danhSachShipper.iterator();
        int daXoa = 0;
        while (it.hasNext()) {
            Shipper s = it.next();
            if (s != null && "DaXoa".equalsIgnoreCase(s.getTrangThai()) && !s.coDonDangXuLy()) {
                it.remove();
                daXoa++;
            }
        }
        System.out.println("Đã xóa " + daXoa + " shipper khỏi hệ thống.");
    }

    public void xemDanhSachShipper() {
        System.out.println("=== DANH SÁCH SHIPPER (" + danhSachShipper.size() + ") ===");
        for (Shipper s : danhSachShipper) {
            System.out.printf("- [%s] %s | SĐT: %s | Biển số: %s | Trạng thái: %s%n",
                    s.getMaShipper(), s.getHoTen(), s.getSoDienThoai(), s.getBienSoXe(), s.getTrangThai());
        }
    }

    public List<Shipper> timShipper() {
        List<Shipper> ketQua = new ArrayList<>();
        for (Shipper s : danhSachShipper) {
            if (s != null && !"DaXoa".equalsIgnoreCase(s.getTrangThai())) {
                ketQua.add(s);
            }
        }
        return ketQua;
    }

    public void taoDonHang() {
        int hopLe = 0;
        for (DonHang dh : danhSachDonHang) {
            if (dh != null && dh.kiemTraDuLieu()) {
                dh.setNguoiQuanLy(this);
                dh.taoDonHang();
                hopLe++;
            }
        }
        System.out.println("Quản lý " + getHoTen() + " đã khởi tạo " + hopLe + " đơn hàng.");
    }

    public void suaDonHang() {
        int daCapNhat = 0;
        for (DonHang dh : danhSachDonHang) {
            if (dh != null && !"DaGiao".equalsIgnoreCase(dh.getTrangThai()) && dh.kiemTraDuLieu()) {
                dh.setDiaChiGiao(dh.getDiaChiGiao().trim());
                dh.setTenNguoiNhan(dh.getTenNguoiNhan().trim());
                dh.capNhatDonHang();
                daCapNhat++;
            }
        }
        System.out.println("Đã cập nhật " + daCapNhat + " đơn hàng.");
    }

    public void xoaDonHang() {
        Iterator<DonHang> it = danhSachDonHang.iterator();
        int daXoa = 0;
        while (it.hasNext()) {
            DonHang dh = it.next();
            if (dh != null && "DaHuy".equalsIgnoreCase(dh.getTrangThai())) {
                it.remove();
                daXoa++;
            }
        }
        System.out.println("Đã xóa " + daXoa + " đơn hàng không còn hiệu lực.");
    }

    public List<DonHang> timDonHang() {
        List<DonHang> ketQua = new ArrayList<>();
        for (DonHang dh : danhSachDonHang) {
            if (dh != null && !"DaHuy".equalsIgnoreCase(dh.getTrangThai())) {
                ketQua.add(dh);
            }
        }
        return ketQua;
    }

    public void xemDanhSachDonHang() {
        System.out.println("=== DANH SÁCH ĐƠN HÀNG (" + danhSachDonHang.size() + ") ===");
        for (DonHang dh : danhSachDonHang) {
            dh.xemChiTiet();
        }
    }

    public List<Shipper> getDanhSachShipper() { return danhSachShipper; }
    public void setDanhSachShipper(List<Shipper> danhSachShipper) { this.danhSachShipper = danhSachShipper; }

    public List<DonHang> getDanhSachDonHang() { return danhSachDonHang; }
    public void setDanhSachDonHang(List<DonHang> danhSachDonHang) { this.danhSachDonHang = danhSachDonHang; }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author NguyenDoan
 */
public class HoaDon {
    private String maHoaDon;
    private Date ngayLap;
    private double tongTien;
    private String phuongThucThanhToan;

    private DonHang donHang;
    private NhanVienDieuPhoi nguoiLap;

    public HoaDon() {
        maHoaDon="";
        ngayLap=null;
        tongTien=0;
        phuongThucThanhToan="";
    }

    public HoaDon(String maHoaDon, Date ngayLap, double tongTien, String phuongThucThanhToan) {
        this.maHoaDon = maHoaDon;
        this.ngayLap = ngayLap;
        this.tongTien = tongTien;
        this.phuongThucThanhToan = phuongThucThanhToan;
    }

    public void taoHoaDon() {
        if (this.ngayLap == null) {
            this.ngayLap = new Date();
        }
        if (this.phuongThucThanhToan == null || this.phuongThucThanhToan.trim().isEmpty()) {
            this.phuongThucThanhToan = "TienMat";
        }
        tinhTongTien();
        if (this.donHang != null) {
            this.donHang.setHoaDon(this);
        }
    }

    public double tinhTongTien() {
        if (donHang != null) {
            this.tongTien = Math.max(0, donHang.getTongTien());
        }
        return this.tongTien;
    }

    public void inHoaDon() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        String ngayStr = ngayLap != null ? sdf.format(ngayLap) : "N/A";
        System.out.println("=========================================");
        System.out.println("HOA DON THANH TOAN: " + maHoaDon);
        System.out.println("Ngay lap   : " + ngayStr);
        if (donHang != null) {
            System.out.println("Ma don hang: " + donHang.getMaDonHang());
            System.out.println("Khach nhan : " + donHang.getTenNguoiNhan() + " - " + donHang.getSoDienThoaiNguoiNhan());
            System.out.println("Dia chi    : " + donHang.getDiaChiGiao());
        }
        System.out.println("Thanh toan : " + phuongThucThanhToan);
        System.out.printf("Tong tien  : %,.0f VND%n", tongTien);
        if (nguoiLap != null) {
            System.out.println("Nguoi lap  : " + nguoiLap.getHoTen());
        }
        System.out.println("=========================================");
    }

    public String getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.maHoaDon = maHoaDon; }

    public Date getNgayLap() { return ngayLap; }
    public void setNgayLap(Date ngayLap) { this.ngayLap = ngayLap; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public String getPhuongThucThanhToan() { return phuongThucThanhToan; }
    public void setPhuongThucThanhToan(String phuongThucThanhToan) { this.phuongThucThanhToan = phuongThucThanhToan; }

    public DonHang getDonHang() { return donHang; }
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }

    public NhanVienDieuPhoi getNguoiLap() { return nguoiLap; }
    public void setNguoiLap(NhanVienDieuPhoi nguoiLap) { this.nguoiLap = nguoiLap; }
}
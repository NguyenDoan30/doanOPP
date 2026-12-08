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
public class LichSuDonHang {
    private String maLichSu;
    private Date thoiGian;
    private String trangThaiCu;
    private String trangThaiMoi;
    private String ghiChu;

    private DonHang donHang;

    public LichSuDonHang() {
        maLichSu="";
        thoiGian=null;
        trangThaiCu=null;
        trangThaiMoi=null;
        ghiChu=null;
    }

    public LichSuDonHang(String maLichSu, Date thoiGian, String trangThaiCu, String trangThaiMoi, String ghiChu) {
        this.maLichSu = maLichSu;
        this.thoiGian = thoiGian;
        this.trangThaiCu = trangThaiCu;
        this.trangThaiMoi = trangThaiMoi;
        this.ghiChu = ghiChu;
    }

    public void themLichSu() {
        if (this.thoiGian == null) {
            this.thoiGian = new Date();
        }
        if (this.donHang != null && !this.donHang.getDanhSachLichSu().contains(this)) {
            this.donHang.getDanhSachLichSu().add(this);
        }
    }

    public void xemLichSu() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String timeStr = thoiGian != null ? sdf.format(thoiGian) : "N/A";
        String maDH = donHang != null ? donHang.getMaDonHang() : "N/A";
        System.out.printf("[%s] (%s) Don %s: %s -> %s | %s%n",
                timeStr, maLichSu, maDH, trangThaiCu, trangThaiMoi, ghiChu);
    }

    public String getMaLichSu() { return maLichSu; }
    public void setMaLichSu(String maLichSu) { this.maLichSu = maLichSu; }

    public Date getThoiGian() { return thoiGian; }
    public void setThoiGian(Date thoiGian) { this.thoiGian = thoiGian; }

    public String getTrangThaiCu() { return trangThaiCu; }
    public void setTrangThaiCu(String trangThaiCu) { this.trangThaiCu = trangThaiCu; }

    public String getTrangThaiMoi() { return trangThaiMoi; }
    public void setTrangThaiMoi(String trangThaiMoi) { this.trangThaiMoi = trangThaiMoi; }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    public DonHang getDonHang() { return donHang; }
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;

import java.util.Date;

/**
 *
 * @author NguyenDoan
 */
public class PhanCong {
    private String maPC;
    private Date ngayPhanCong;
    private String lyDoDoi;

    
    private Shipper shipper;
    private DonHang donHang;
    private NhanVienDieuPhoi nguoiTao;

    public PhanCong() {
       maPC="";
       ngayPhanCong=null;
       lyDoDoi="";
    }

    public PhanCong(String maPC, Date ngayPhanCong, String lyDoDoi) {
        this.maPC = maPC;
        this.ngayPhanCong = ngayPhanCong;
        this.lyDoDoi = lyDoDoi;
    }

    public void taoPhanCong() {
        if (!kiemTraDieuKien()) 
            return;
        if (this.ngayPhanCong == null) {
            this.ngayPhanCong = new Date();
        }
        if (!shipper.getDanhSachPhanCong().contains(this)) {
            shipper.getDanhSachPhanCong().add(this);
        }
        if (!donHang.getDanhSachPhanCong().contains(this)) {
            donHang.getDanhSachPhanCong().add(this);
        }
        if (nguoiTao != null && !nguoiTao.getDanhSachPhanCong().contains(this)) {
            nguoiTao.getDanhSachPhanCong().add(this);
        }
    }

    public void capNhatPhanCong() {
        this.ngayPhanCong = new Date();
        if (shipper != null && donHang != null) {
            if (!shipper.getDanhSachPhanCong().contains(this)) {
                shipper.getDanhSachPhanCong().add(this);
            }
            if (!donHang.getDanhSachPhanCong().contains(this)) {
                donHang.getDanhSachPhanCong().add(this);
            }
            shipper.setTrangThai("DangGiao");
            donHang.setTrangThai("DangGiao");
        }
    }

    public boolean kiemTraDieuKien() {
        if (shipper == null || donHang == null) 
            return false;
        boolean shipperSanSang = shipper.kiemTraDuLieu()
                && "SanSang".equalsIgnoreCase(shipper.getTrangThai())
                && !shipper.coDonDangXuLy();
        boolean donHopLe = donHang.kiemTraDuLieu()
                && ("ChoXuLy".equalsIgnoreCase(donHang.getTrangThai())
                || "DangGiao".equalsIgnoreCase(donHang.getTrangThai()));
        return shipperSanSang && donHopLe;
    }

    public String getMaPC() { return maPC; }
    public void setMaPC(String maPC) { this.maPC = maPC; }

    public Date getNgayPhanCong() { return ngayPhanCong; }
    public void setNgayPhanCong(Date ngayPhanCong) { this.ngayPhanCong = ngayPhanCong; }

    public String getLyDoDoi() { return lyDoDoi; }
    public void setLyDoDoi(String lyDoDoi) { this.lyDoDoi = lyDoDoi; }

    public Shipper getShipper() { return shipper; }
    public void setShipper(Shipper shipper) { this.shipper = shipper; }

    public DonHang getDonHang() { return donHang; }
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }

    public NhanVienDieuPhoi getNguoiTao() { return nguoiTao; }
    public void setNguoiTao(NhanVienDieuPhoi nguoiTao) { this.nguoiTao = nguoiTao; }
}
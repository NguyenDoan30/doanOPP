/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/**
 *
 * @author NguyenDoan
 */
public class BaoCao {
    private String maBC;
    private Date ngayLap;
    private String noiDung;

    
    private NhanVienDieuPhoi nguoiLap;
    private List<ThongKe> danhSachThongKe = new ArrayList<>();

    public BaoCao() {
        maBC="";
        ngayLap=null;
        noiDung="";
    }

    public BaoCao(String maBC, Date ngayLap, String noiDung) {
        this.maBC = maBC;
        this.ngayLap = ngayLap;
        this.noiDung = noiDung;
    }

    public void xuatBaoCao() {
        if (this.ngayLap == null) {
            this.ngayLap = new Date();
        }
        if ((this.noiDung == null || this.noiDung.trim().isEmpty()) && !danhSachThongKe.isEmpty()) {
            int tong = 0, daGiao = 0, conLai = 0;
            for (ThongKe tk : danhSachThongKe) {
                tong += tk.tongSoDon();
                daGiao += tk.soDonDaGiao();
                conLai += tk.soDonConLai();
            }
            this.noiDung = String.format("Tong don: %d | Da giao: %d | Con lai: %d", tong, daGiao, conLai);
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        System.out.println("--------------------------------------------------");
        System.out.println("BAO CAO [" + maBC + "] - Ngay lap: " + sdf.format(ngayLap));
        if (nguoiLap != null) {
            System.out.println("Nguoi lap: " + nguoiLap.getHoTen());
        }
        System.out.println("Noi dung : " + noiDung);
        System.out.println("--------------------------------------------------");
    }

    public String getMaBC() { return maBC; }
    public void setMaBC(String maBC) { this.maBC = maBC; }

    public Date getNgayLap() { return ngayLap; }
    public void setNgayLap(Date ngayLap) { this.ngayLap = ngayLap; }

    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) { this.noiDung = noiDung; }

    public NhanVienDieuPhoi getNguoiLap() { return nguoiLap; }
    public void setNguoiLap(NhanVienDieuPhoi nguoiLap) { this.nguoiLap = nguoiLap; }

    public List<ThongKe> getDanhSachThongKe() { return danhSachThongKe; }
    public void setDanhSachThongKe(List<ThongKe> danhSachThongKe) { this.danhSachThongKe = danhSachThongKe; }
}
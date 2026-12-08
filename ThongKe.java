/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/**
 *
 * @author NguyenDoan
 */
public class ThongKe {
    private Date tuNgay;
    private Date denNgay;

    private BaoCao baoCao;
    private List<DonHang> nguonDuLieuDonHang = new ArrayList<>();

    public ThongKe() {
        tuNgay=null;
        denNgay=null;
    }

    public ThongKe(Date tuNgay, Date denNgay) {
        this.tuNgay = tuNgay;
        this.denNgay = denNgay;
    }

    public int tongSoDon() {
        int count = 0;
        for (DonHang dh : nguonDuLieuDonHang) {
            if (dh != null && !"DaHuy".equalsIgnoreCase(dh.getTrangThai())) {
                count++;
            }
        }
        return count;
    }

    public int soDonConLai() {
      int count = 0;
        for (DonHang dh : nguonDuLieuDonHang) {
            if (dh != null && !"DaHuy".equalsIgnoreCase(dh.getTrangThai())
                    && !"DaGiao".equalsIgnoreCase(dh.getTrangThai())
                ) {
                count++;
            }
        }
        return count;
        
    }

    public int soDonDaGiao() {
        int count = 0;
        for (DonHang dh : nguonDuLieuDonHang) {
            if (dh != null && "DaGiao".equalsIgnoreCase(dh.getTrangThai()) ) {
                count++;
            }
        }
        return count;
    }
  
    public Date getTuNgay() { return tuNgay; }
    
    public void setTuNgay(Date tuNgay) { this.tuNgay = tuNgay; }

    public Date getDenNgay() { return denNgay; }
    public void setDenNgay(Date denNgay) { this.denNgay = denNgay; }

    public BaoCao getBaoCao() { return baoCao; }
    public void setBaoCao(BaoCao baoCao) { this.baoCao = baoCao; }

    public List<DonHang> getNguonDuLieuDonHang() { return nguonDuLieuDonHang; }
    public void setNguonDuLieuDonHang(List<DonHang> nguonDuLieuDonHang) { this.nguonDuLieuDonHang = nguonDuLieuDonHang; }
}
package com.mycompany.bt9_ontapjava;

import java.util.Scanner;

public class SinhVien {
    private String hoTen;
    private String maSV;
    private String ngaySinh;
    private String lop;

    // Constructor mặc định
    public SinhVien() {}

    // Constructor đầy đủ
    public SinhVien(String hoTen, String maSV, String ngaySinh, String lop) {
        this.hoTen = hoTen;
        this.maSV = maSV;
        this.ngaySinh = ngaySinh;
        this.lop = lop;
    }



    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap ma sinh vien: ");
        maSV = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        ngaySinh = sc.nextLine();
        System.out.print("Nhap lop: ");
        lop = sc.nextLine();
    }

    public void hienThi() {
        System.out.print("Ho ten: " + hoTen +
                         ", MaSV: " + maSV +
                         ", Ngay sinh: " + ngaySinh +
                         ", Lop: " + lop);
    }
}

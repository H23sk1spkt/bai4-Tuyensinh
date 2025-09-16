package com.example;

import java.util.Scanner;

public class Thisinh {
    private String Sbd103;
    private String Hoten103;
    private String Diachi103;
    private String Kvut103; 
    //ham khoi tao
    public Thisinh() {
    }
    public Thisinh(String Sbd103,String Hoten103, String Diachi103, String Kvut103){
        this.Sbd103=Sbd103;
        this.Hoten103=Hoten103;
        this.Diachi103=Diachi103;
        this.Kvut103=Kvut103;
    }
    public void nhaptt(Scanner sc){
        System.out.println("Nhap so bao danh thi sinh");
        Sbd103=sc.nextLine();
        System.out.println("\tNhap ho va ten thi sinh");
        Hoten103=sc.nextLine();
        System.out.println("\tNhap dia chi thi sinh");
        Diachi103=sc.nextLine();
        System.out.println("\tNhap khu vuc uu tien thi sinh");
        Kvut103=sc.nextLine();
    } 
    public void Hienthi() {
        System.out.println("\tso bao danh thi sinh la"+Sbd103);
        System.out.println("\tho va ten thi sinh la"+Hoten103);
        System.out.println("\tdia chi thi sinh la"+Diachi103);
        System.out.println("\tkhu vuc uu tien thi sinh la"+Kvut103);
    }
    public String getSbd103(){
        return this.Sbd103;
    }
}

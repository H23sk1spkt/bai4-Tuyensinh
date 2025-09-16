package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Tuyensinh {
    private ArrayList<Thisinh> dsts;
    public Tuyensinh(){
        dsts=new ArrayList<Thisinh>(10);
    }
    public void themts(Thisinh ts){
        dsts.add(ts);
    }
    public void nhaptt(Scanner sc){
        Thisinh ts;
        System.out.println("Nhap so luong sinh vien");
        int n=sc.nextInt();
        sc.nextLine();
        int chon;
        for(int i=0;i<n;i++){
            System.out.println("Nhap thong tin thi sinh thu"+(i+1));
            System.out.println("1.Khoi A\t 2.Khoi B\t 3.Khoi C");
            chon=sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1: 
                    ts=new KhoiA("Toan","Li","Hoa");
                    break;
                case 2:
                    ts=new KhoiB("Toan","Hoa","Sinh");
                    break;
                case 3:
                    ts=new KhoiC("Van","Su","Dia");
                    break;
                default:
                    ts=new KhoiA("Toan","Li","Hoa");
                    break;
            }
            ts.nhaptt(sc);
            themts(ts);
        }  
    }
    public void Hienthi(){
        for (Thisinh ts: dsts){
            ts.Hienthi();
        }
    }
    public void Timsbd(String sbd){
        for(Thisinh ts :dsts){
            if(sbd.equals(ts.getSbd103())){
                ts.Hienthi();
            }
        }

    }
}

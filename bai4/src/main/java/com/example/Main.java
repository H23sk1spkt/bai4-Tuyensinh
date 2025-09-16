package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Tuyensinh qlts=new Tuyensinh();
        int chon;
        String sbd;
        do{
            System.out.println("1.Nhap thong tin\t 2.Hien thi thong tin\t 3.Tim theo sbd");
            chon=sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    qlts.nhaptt(sc);
                    break;
            
                case 2:
                    qlts.Hienthi();
                    break;
            
                case 3:
                    System.out.println("Nhap so bao danh can tim");
                    sbd=sc.nextLine();
                    qlts.Timsbd(sbd);
                    break;
            
                default:
                    break;
            }
        }while(chon!=0);
    }
}
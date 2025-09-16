package com.example;

import java.util.Scanner;

public class KhoiA extends Thisinh {
    private String mon1_103;
    private String mon2_103;
    private String mon3_103;
    public KhoiA(){

    }
    public KhoiA(String mon1_103,String mon2_103, String mon3_103){
        this.mon1_103=mon1_103;
        this.mon2_103=mon2_103;
        this.mon3_103=mon3_103;
        
    }
    public void nhaptt(Scanner sc){
        super.nhaptt(sc);

    }
    public void Hienthi(){
        super.Hienthi();
        System.out.println(""+mon1_103+"-"+mon2_103+"-"+mon3_103);
    }

}

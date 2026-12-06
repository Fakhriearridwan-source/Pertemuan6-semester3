/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan6;

/**
 *
 * @author hi
 */
class AbstrakRekTabungan extends AbstrakRek {
    public AbstrakRekTabungan(String nama, double saldo){
        super(nama, saldo);
    }
    
    @Override
    double hitungbiayaadmin(){
    return 5000;
    }
    
    public static void main(String[] args) {
        AbstrakRek abs = new AbstrakRekTabungan("Budi", 500000);
        abs.getsaldo();
        abs.hitungbiayaadmin();
        System.out.println("Nama        : " + abs.nama);
        System.out.println("Saldo       : " + abs.getsaldo());
        System.out.println("Biaya admin : " + abs.hitungbiayaadmin());

    }
}


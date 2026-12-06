/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Pertemuan6;

/**
 *
 * @author hi
 */
public interface TransaksiBank {
    double setor(double jumlah);
    double tarik(double jumlah);
}

class RekeningTabungan
    implements TransaksiBank {
    protected double saldo;
    
    @Override
    public double setor(double jumlah){
        saldo += jumlah;
    return saldo;
    }
    
    @Override
    public double tarik(double jumlah){
        saldo-= jumlah;
    return saldo;
    }
    
    
    public static void main(String[] args) {
    TransaksiBank Tb = new RekeningTabungan();
    
        System.out.println(Tb.setor(10000));
        System.out.println(Tb.tarik(20000));
    }
}





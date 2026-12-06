/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan6;

/**
 *
 * @author hi
 */

//1. keyword abstract
abstract class AbstrakRek {
    protected String nama;
    protected double saldo;
    
    public AbstrakRek(String nama, double saldo){
        this.nama=nama;
        this.saldo=saldo;
    }
    
    public double getsaldo(){
    return saldo;
    }
    
    abstract double hitungbiayaadmin();
}

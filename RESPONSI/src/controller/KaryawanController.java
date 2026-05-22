/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JOptionPane;
import model.Karyawan;
import view.FrameKaryawan;
import javax.swing.JOptionPane;
/**
 *
 * @author Lab Informatika
 */
public class KaryawanController {
    FrameKaryawan.view;
    
    public CatController(FrameKaryawan view){
        this.view =view;
    }
    public static void tampilData() {
        view.getTable().setModel(Karyawan());
    }
    public void insert(){
        try{
            String nama = view.getTfnama().getText();
            String posisi = view.getTfposisi().getText();
            String kontribusi = view.getTfkontribusi().getText();
            String kedisiplinan = view.getTfkedisiplinan().getText();
            String kerjasama = view.getTfkerjasama().getText();
            
            int nilai = Integer.parseInt(view.getnilai().getText());
           
            JOptionPane.showMessageDialog(null,"input salah");
        }
    }
    public void update(int id){
        try{
            String nama = view.getTfnama().getText();
            String posisi = view.getTfposisi().getText();
            String kontribusi = view.getTfkontribusi().getText();
            String kedisiplinan = view.getTfkedisiplinan().getText();
            String kerjasama = view.getTfkerjasama().getText();
        }
    }
    public void delete(int id){
        Karyawan.delete(id){
        JOptionPane.showMassageDialog(null,"Data berhasil dihapus");
           tampilData();
    }
    }
}

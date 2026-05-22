/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {
    
private static Connection connection;

public static Connection getConnection(){
    try{
        String url = "jbc:mysql://localhost:3306/karyawan_db";
        String user = "root";
        String pass ="";
    
    DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
    connection = DriverManager.getConnection(url, user, pass);
    System.out.println("Koneksi berhasil");
    
}catch (Exception e){
    System.out.println("Koneksi gagal");
    e.printStackTrace();
}
return connection;
}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Karyawan {
    private int id;
    private String nama;
    private String kedisiplinan;
    private String posisi;
    private String kontribusi;
    private String kerjasama;
    private String nilaiakhir;
    private String status;
    
    public Karyawan(int id, String nama, String kedisiplinan, String posisi,
            String kontribusi, String kerjasama, String nilaiakhir, String status){
        this.id=id;
        this.nama =nama;
        this.kedisiplinan=kedisiplinan;
        this.posisi=posisi;
        this.kontribusi=kontribusi;
        this.kerjasama=kerjasama;
        this.nilaiakhir=nilaiakhir;
        this.status=status;
    }
    public int getid(){
        return id;
    }
    public String getnama(){
        return nama;
    }
    public String getposisi(){
        return posisi;
    }
     public String getkontribusi(){
        return kontribusi;
    }
     public String getkerjasama(){
        return kerjasama;
    }
     public String getnilaiakhir(){
        return nilaiakhir;
    }
    public String getstatus(){
        return status;
    }
    public class aturan{
        public int HitungNilai(int nilai){
    }
        public DefaultTableModel getData(){
            String[]kolom ={
                "ID",
                "nama",
                "posisi",
                "kontribusi",
                "kedisiplinan",
                "kerjasama",
                "nilaiakhir",
                "status"
            };
            DefaultTbaleModel model new DefaultTableModel(null,kolom);
            
            try{
                String query = "SELECT * FROM karyawan";
                
                Statement st = FunctionalInterface.createStatemen();
                Result rs = st.excuteQuery(query);
                
                while(rs.next()){
                    Object[]data={
                        rs.getInt("id"),
                        rs.getString("posisi"),
                        rs.getString("kontribusi"),
                        rs.getString("kedisiplinan"),
                        rs.getString("kerjasama"),
                        rs.getString("nilaiakhir"),
                        rs.getSttring("status")
                    };
                    model.addRow(data);
                    
                }catch(Exeption e){
                        e.printStackTrace();
                        }
            } return model;
        }
        public void detele(int id){
            try{
                String query = "DELETE FROM karyawan WHERE id=?";
                
                PrepareStatement ps = conn.PrepareStatement(query);
                
                ps.setInt(1,id);
                
                ps.executeUpdate();
             
            }catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        public void hitung (String nilaiak){
            nilaiakhir = (String kontribusi * 30) +
            (String kedisiplinan * 30) +
            (String kerjasama * 40)
            
            if(nilaiakhir <= 3.5)
                
        }
}



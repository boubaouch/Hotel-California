/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hotels;
/**
 *
 * @author Hp
 */
import java.time.LocalDate;
public class Client {
    private String nif;
    private String nom;
    private String cognom;
    private LocalDate dataNaixement;
    private String localitat;
    private LocalDate datanaixement;
    //--------constructor-----------
    public Client(){
    }
    //----------------constractor----------
    public Client(String nif, String nom, String cognom,
            LocalDate dataNaixement, String localitat){
        this.nif = nif;
        this.nom = nom;
        this.cognom = cognom;
        this.dataNaixement = dataNaixement;
        this.localitat = localitat;
    }
    //----------------GETTERS------------
    public String getNif(){
        return nif;
    }
     public String getNom(){
        return nom;
    }
      public String getCognom(){
        return cognom;
    }
       public LocalDate getDataNaixament(){
        return dataNaixement;
    }
        public String getLocalitat(){
        return localitat;
    }
        //-------SETTERS----------------
        public void setNif(String nif){
            this.nif = nif;
        }
        public void setNom(String nom){
            this.nom = nom;
        }
        public void setCognom(String cognom){
            this.cognom = cognom;
        }
        public void setDataNaixement(LocalDate datanaixement){
            this.datanaixement = datanaixement;
        }
        public void setLocalitat(String localitat){
            this.localitat = localitat;
        }

    @Override
    public String toString() {
        return "Client{" + "nif=" + nif + ", nom=" + nom + ", cognom=" + cognom + ", localitat=" + localitat + '}';
    }
        
}


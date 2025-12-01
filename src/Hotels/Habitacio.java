/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hotels;

/**
 *
 * @author Hp
 */
public class Habitacio {
    private int numHabitacio;
    private double preuPerNit;
    private boolean lliure;
    private String nifClient;
    // ----------CONSTRACTOR_BUIT-----------------
    public Habitacio(){
    }
    //---------CONSTRACTO--------
    public Habitacio(int numHabitacio, double preuPerNit){
        this.numHabitacio = numHabitacio;
        this.preuPerNit = preuPerNit;
        this.lliure = true;  // Per defecte està lliure
        this.nifClient = null;
    }
    //--------Getters--------
    public int getNumHabitacio(){
        return numHabitacio;
    }
    public double getPreuPerNit(){
        return preuPerNit;
    }
    public boolean isLliure() {
        return lliure;
    }
      public String getNifClient(){
        return nifClient;
      }
     //---------SETTERS--------
    public void setNumHabitacio(int numHabitacio){
        this.numHabitacio = numHabitacio;
    }
    public void setPreuPerNit(double preuPerNit){
        this.preuPerNit = preuPerNit;
    }
    // ------Methodes de gestio-------
    public void setLliure(){
        this.lliure = true;
        this.nifClient = null;
    }
     public void setOcupada(String nifClient){
        this.lliure = false;
        this.nifClient = nifClient ;
    }

    @Override
    public String toString() {
        return "Habitacio{" + "numHabitacio=" + numHabitacio + ", preuPerNit=" + preuPerNit + ", lliure=" + lliure + ", nifClient=" + nifClient + '}';
    }

    
   
   
     
    
    
}

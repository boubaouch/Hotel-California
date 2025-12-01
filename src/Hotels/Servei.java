/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hotels;

public class Servei {
    private static int contadorId = 1;
    private int idServei;
    private String descripcio;
    private double preu;

    public Servei() { }

    public Servei(String descripcio, double preu) {
        this.idServei = contadorId++;
        this.descripcio = descripcio;
        this.preu = preu;
    }

    // Getters
    public int getIdServei() {
        return idServei;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public double getPreu() {
        return preu;
    }

    // Setters
    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    @Override
    public String toString() {
        return "Servei{" + "idServei=" + idServei + ", descripcio=" + descripcio + ", preu=" + preu + '}';
    }
}
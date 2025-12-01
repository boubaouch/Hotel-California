/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hotels;

/**
 *
 * @author Hp
 */
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
//class Estada representa l estada d un client a l hotel

public class Estada {
    // ------Atributs privats-----
    private Client client;
    private int numHabitacio;
    private LocalDateTime dataEntrada;
    private LocalDateTime dataSortida;
    private ArrayList<Servei> serveis;
    private double importActualGastat;
    private double facturaFinal;   
    private boolean pagat;
  
//-----------CONSTRACTOR--------
public Estada (Client client, int numHabitacio){
    this.client = client;
    this.numHabitacio = numHabitacio;
    this.serveis = new ArrayList<>();
    this.importActualGastat = 0.00;
    this.facturaFinal = 0.00;
    this.pagat = false;
}
//------METHOD CHECK-IN REGITRADA L ENTRADA DEL CLIENT 
public void checking(){
    this.dataEntrada = LocalDateTime.now();
    this.dataSortida = null;
    System.out.println("Check-in realitzat amb èxit");
    System.out.println("Client:"  +client.getNom()+" " +client.getCognom());
    System.out.println("NIF:" +client.getNif());
    System.out.println("data De Entrada:" +dataEntrada);
    System.out.println("Habitacio:" +numHabitacio);
    System.out.println("import inicial:0.00 euro");
    System.out.println("Estat de pagament: pendent");
   }    
   //-----METHODE AFEGIR sERVEI---- afegeix un servei a l estat
    
    public void afegirServei(Servei servei){
        serveis.add(servei);
        importActualGastat += servei.getPreu();
        System.out.println("Servei afegit: " +servei.getDescripcio() +"("+String.format ("%.2f" , servei.getPreu())+"$)" );
                          
        }
    
    public double consultaImport() {
        return importActualGastat;
    }
    public void checkout (double preuHabitacio){
        this.dataSortida = LocalDateTime.now();
        long dies = ChronoUnit.DAYS.between(dataEntrada,dataSortida);
        if (dies == 0) dies = 1;
        double costHabitacio = dies * preuHabitacio;
        double totalServeis = 0;
        for (Servei s : serveis) {
            totalServeis += s.getPreu();
        }
        double subtotal = costHabitacio + totalServeis;
        double iva =subtotal * 0.16;
        this.facturaFinal = subtotal + iva;
        this.pagat = true;
        
        mostrarFactura(dies, costHabitacio, totalServeis, subtotal, iva );
       }
        private void mostrarFactura(long dies, double costHabitacio,
        double totalServeis, double subtotal, double iva) { 
            System.out.println("\n-----FACTURA FINAL----");
            System.out.println("Client: " +client.getNom() + 
                    " "+client.getCognom());
            System.out.println("NIF: " +client.getNif());
            System.out.println("Habitacio: "+numHabitacio);
            System.out.println("Data de Entrada: "+dataEntrada);
            System.out.println("Data de Sortida: "+dataSortida);
            System.out.println("Dies d estatada: "+dies);
            System.out.println(String.format("Habitació (%d nits × %.2f€): %.2f€", 
            dies, costHabitacio/dies, costHabitacio));
            if (!serveis.isEmpty()) {
            System.out.println("\nServeis consumits:");
            for (Servei s : serveis) {
                System.out.println(String.format("  - %-20s %6.2f€", 
                                               s.getDescripcio(), s.getPreu()));
            }
            System.out.println(String.format("Total serveis: %22.2f€", totalServeis));
        }
        
        System.out.println("------------------------------------------------");
        System.out.println(String.format("Subtotal:      %26.2f€", subtotal));
        System.out.println(String.format("IVA (16%%):     %26.2f€", iva));
        System.out.println("================================================");
        System.out.println(String.format("TOTAL A PAGAR: %26.2f€", facturaFinal));
        System.out.println("================================================");
    }
    
    //-----------------------GETTERS-----
    public Client getClient() { return client; }
    public int getNumHabitacio() { return numHabitacio; }
    public boolean isPagat() { return pagat; }
    public double getFacturaFinal() { return facturaFinal; }
    public ArrayList<Servei> getServeis() { return serveis; }

}


        
        
         
    
    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hotels;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Hp
 */
public class Main {
    private static ArrayList<Client> clients = new ArrayList<>();
    private static ArrayList<Habitacio> habitacions = new ArrayList<>();
    private static ArrayList<Servei> serveis = new ArrayList<>();
    private static ArrayList<Estada> estades = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Inicialitzar serveis predefinits
        inicialitzarServeis();
        
        boolean sortir = false;
        
        while (!sortir) {
            mostrarMenuPrincipal();
            int opcio = llegirOpcio();
            
            switch (opcio) {
                case 1:
                    altaNouClient();
                    break;
                case 2:
                    llistarClients();
                    break;
                case 3:
                    modificarClient();
                    break;
                case 4:
                    menuGestioClient();
                    break;
                case 5:
                    altaHabitacio();
                    break;
                case 6:
                    llistarHabitacions();
                    break;
                case 7:
                    modificarHabitacio();
                    break;
                case 8:
                    nouServei();
                    break;
                case 9:
                    llistarServeis();
                    break;
                case 10:
                    modificarServei();
                    break;
                case 11:
                    System.out.println("\n════════════════════════════════════");
                    System.out.println("  Sortint del sistema... Adéu!");
                    System.out.println("════════════════════════════════════");
                    sortir = true;
                    break;
                default:
                    System.out.println("\n❌ Opció no vàlida! Tria entre 1 i 11.");
            }
            
            if (!sortir) {
                System.out.println("\nPrem ENTER per continuar...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    // ════════════════════════════════════════════════════════
    // MENÚ PRINCIPAL
    // ════════════════════════════════════════════════════════
    private static void mostrarMenuPrincipal() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTIÓ D'HOTEL              ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("1.  Alta nou client");
        System.out.println("2.  Llistar clients");
        System.out.println("3.  Modificar dades client");
        System.out.println("4.  Gestió client (Check-in/Serveis/Check-out)");
        System.out.println("5.  Alta habitació");
        System.out.println("6.  Llistar habitacions");
        System.out.println("7.  Modificar habitació");
        System.out.println("8.  Nou servei");
        System.out.println("9.  Llistar serveis");
        System.out.println("10. Modificar servei");
        System.out.println("11. Sortir del sistema");
        System.out.println("════════════════════════════════════════════");
        System.out.print("Tria una opció: ");
    }
    
    // ════════════════════════════════════════════════════════
    // MÈTODES AUXILIARS
    // ════════════════════════════════════════════════════════
    
    private static int llegirOpcio() {
        try {
            int opcio = scanner.nextInt();
            scanner.nextLine(); // Consumir salt de línia
            return opcio;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    private static void inicialitzarServeis() {
        serveis.add(new Servei("Bugaderia", 10.0));
        serveis.add(new Servei("Esmorzar", 11.0));
        serveis.add(new Servei("Dinar", 20.0));
        serveis.add(new Servei("Sopar", 18.0));
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 1: ALTA NOU CLIENT
    // ════════════════════════════════════════════════════════
    private static void altaNouClient() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         ALTA NOU CLIENT                    ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("NIF: ");
        String nif = scanner.nextLine().trim();
        
        // Comprovar si ja existeix
        if (buscarClient(nif) != null) {
            System.out.println("❌ Ja existeix un client amb aquest NIF!");
            return;
        }
        
        System.out.print("Nom: ");
        String nom = scanner.nextLine().trim();
        
        System.out.print("Cognoms: ");
        String cognoms = scanner.nextLine().trim();
        
        System.out.print("Data de naixement (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine().trim();
        LocalDate dataNaixement;
        try {
            dataNaixement = LocalDate.parse(dataStr, 
                    DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (Exception e) {
            System.out.println("❌ Format de data incorrecte!");
            return;
        }
        
        System.out.print("Localitat: ");
        String localitat = scanner.nextLine().trim();
        
        // Crear i afegir el client
        Client client = new Client(nif, nom, cognoms, dataNaixement, localitat);
        clients.add(client);
        
        System.out.println("\n✓ Client creat amb èxit!");
        System.out.println(client);
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 2: LLISTAR CLIENTS
    // ════════════════════════════════════════════════════════
    private static void llistarClients() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         LLISTAT DE CLIENTS                 ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        if (clients.isEmpty()) {
            System.out.println("❌ No hi ha clients registrats.");
            return;
        }
        
        for (int i = 0; i < clients.size(); i++) {
            System.out.println((i + 1) + ". " + clients.get(i));
        }
        System.out.println("\nTotal clients: " + clients.size());
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 3: MODIFICAR CLIENT
    // ════════════════════════════════════════════════════════
    private static void modificarClient() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         MODIFICAR CLIENT                   ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("NIF del client: ");
        String nif = scanner.nextLine().trim();
        
        Client client = buscarClient(nif);
        if (client == null) {
            System.out.println("❌ Client no trobat!");
            return;
        }
        
        System.out.println("\nClient actual: " + client);
        System.out.println("\n(Deixa en blanc per mantenir el valor actual)");
        
        System.out.print("Nou nom: ");
        String nouNom = scanner.nextLine().trim();
        if (!nouNom.isEmpty()) {
            client.setNom(nouNom);
        }
        
        System.out.print("Nous cognoms: ");
        String nousCognoms = scanner.nextLine().trim();
        if (!nousCognoms.isEmpty()) {
            client.setCognom(nousCognoms);
        }
        
        System.out.print("Nova localitat: ");
        String novaLocalitat = scanner.nextLine().trim();
        if (!novaLocalitat.isEmpty()) {
            client.setLocalitat(novaLocalitat);
        }
        
        System.out.println("\n✓ Client modificat amb èxit!");
        System.out.println(client);
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 4: MENÚ GESTIÓ CLIENT (SUBMENÚ)
    // ════════════════════════════════════════════════════════
    private static void menuGestioClient() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         GESTIÓ CLIENT                      ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("NIF del client: ");
        String nif = scanner.nextLine().trim();
        
        Client client = buscarClient(nif);
        if (client == null) {
            System.out.println("❌ Client no trobat!");
            return;
        }
        
        // Buscar estada activa
        Estada estadaActiva = buscarEstadaActiva(nif);
        
        boolean tornar = false;
        
        while (!tornar) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║  CLIENT: " + client.getNom() + " " + client.getCognoms());
            System.out.println("╚════════════════════════════════════════════╝");
            System.out.println("1. Check-in");
            System.out.println("2. Servei Bugaderia (10€)");
            System.out.println("3. Servei Esmorzar (11€)");
            System.out.println("4. Servei Dinar (20€)");
            System.out.println("5. Servei Sopar (18€)");
            System.out.println("6. Consultar import actual");
            System.out.println("7. Check-out");
            System.out.println("0. Tornar al menú principal");
            System.out.println("════════════════════════════════════════════");
            System.out.print("Tria una opció: ");
            
            int opcio = llegirOpcio();
            
            switch (opcio) {
                case 1:
                    estadaActiva = ferCheckin(client);
                    break;
                case 2:
                    if (estadaActiva != null) {
                        afegirServei(estadaActiva, "Bugaderia");
                    } else {
                        System.out.println("❌ Cal fer check-in primer!");
                    }
                    break;
                case 3:
                    if (estadaActiva != null) {
                        afegirServei(estadaActiva, "Esmorzar");
                    } else {
                        System.out.println("❌ Cal fer check-in primer!");
                    }
                    break;
                case 4:
                    if (estadaActiva != null) {
                        afegirServei(estadaActiva, "Dinar");
                    } else {
                        System.out.println("❌ Cal fer check-in primer!");
                    }
                    break;
                case 5:
                    if (estadaActiva != null) {
                        afegirServei(estadaActiva, "Sopar");
                    } else {
                        System.out.println("❌ Cal fer check-in primer!");
                    }
                    break;
                case 6:
                    if (estadaActiva != null) {
                        consultarImport(estadaActiva);
                    } else {
                        System.out.println("❌ Cal fer check-in primer!");
                    }
                    break;
                case 7:
                    if (estadaActiva != null) {
                        ferCheckout(estadaActiva);
                        estadaActiva = null;
                    } else {
                        System.out.println("❌ Cal fer check-in primer!");
                    }
                    break;
                case 0:
                    tornar = true;
                    break;
                default:
                    System.out.println("❌ Opció no vàlida!");
            }
            
            if (!tornar && opcio != 0) {
                System.out.println("\nPrem ENTER per continuar...");
                scanner.nextLine();
            }
        }
    }
    
    // ════════════════════════════════════════════════════════
    // MÈTODES DEL SUBMENÚ
    // ════════════════════════════════════════════════════════
    
    private static Estada ferCheckin(Client client) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         CHECK-IN                           ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        // Comprovar si ja té una estada activa
        if (buscarEstadaActiva(client.getNif()) != null) {
            System.out.println("❌ Aquest client ja té una estada activa!");
            return null;
        }
        
        // Mostrar habitacions lliures
        ArrayList<Habitacio> lliures = new ArrayList<>();
        for (Habitacio h : habitacions) {
            if (h.isLliure()) {
                lliures.add(h);
            }
        }
        
        if (lliures.isEmpty()) {
            System.out.println("❌ No hi ha habitacions lliures!");
            return null;
        }
        
        System.out.println("Habitacions disponibles:");
        for (int i = 0; i < lliures.size(); i++) {
            System.out.println((i + 1) + ". " + lliures.get(i));
        }
        
        System.out.print("\nTria una habitació (1-" + lliures.size() + "): ");
        int opcio = llegirOpcio() - 1;
        
        if (opcio < 0 || opcio >= lliures.size()) {
            System.out.println("❌ Opció no vàlida!");
            return null;
        }
        
        Habitacio habitacio = lliures.get(opcio);
        habitacio.setLliure(false);
        
        Estada estada = new Estada(client, habitacio.getNumHabitacio());
        estada.checkin();
        estades.add(estada);
        
        return estada;
    }
    
    private static void afegirServei(Estada estada, String nomServei) {
        // Buscar el servei a la llista global
        Servei serveiTrobat = null;
        for (Servei s : serveis) {
            if (s.getDescripcio().equalsIgnoreCase(nomServei)) {
                serveiTrobat = s;
                break;
            }
        }
        
        if (serveiTrobat == null) {
            System.out.println("❌ Servei no trobat!");
            return;
        }
        
        // Crear un nou objecte servei per afegir a l'estada
        Servei nouServei = new Servei(serveiTrobat.getDescripcio(), 
                                      serveiTrobat.getPreu());
        estada.afegirServei(nouServei);
    }
    
    private static void consultarImport(Estada estada) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         IMPORT ACTUAL                      ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Import gastat en serveis: " + 
        String.format("%.2f€", estada.consultarImport()));
    }
    
    private static void ferCheckout(Estada estada) {
        Habitacio hab = buscarHabitacio(estada.getNumHabitacio());
        if (hab != null) {
            estada.checkout(hab.getPreuPerNit());
            habitacio.setLliure(true);
        } else {
            System.out.println("❌ Habitació no trobada!");
        }
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 5: ALTA HABITACIÓ
    // ════════════════════════════════════════════════════════
    private static void altaHabitacio() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         ALTA HABITACIÓ                     ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("Número d'habitació: ");
        int num = llegirOpcio();
        
        if (buscarHabitacio(num) != null) {
            System.out.println("❌ Ja existeix aquesta habitació!");
            return;
        }
        
        System.out.print("Preu per nit (€): ");
        double preu = scanner.nextDouble();
        scanner.nextLine();
        
        Habitacio habitacio = new Habitacio(num, preu);
        habitacions.add(habitacio);
        
        System.out.println("\n✓ Habitació creada amb èxit!");
        System.out.println(habitacio);
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 6: LLISTAR HABITACIONS
    // ════════════════════════════════════════════════════════
    private static void llistarHabitacions() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         LLISTAT D'HABITACIONS              ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        if (habitacions.isEmpty()) {
            System.out.println("❌ No hi ha habitacions registrades.");
            return;
        }
        
        for (Habitacio h : habitacions) {
            System.out.println(h);
        }
        System.out.println("\nTotal habitacions: " + habitacions.size());
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 7: MODIFICAR HABITACIÓ
    // ════════════════════════════════════════════════════════
    private static void modificarHabitacio() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         MODIFICAR HABITACIÓ                ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("Número d'habitació: ");
        int num = llegirOpcio();
        
        Habitacio habitacio = buscarHabitacio(num);
        if (habitacio == null) {
            System.out.println("❌ Habitació no trobada!");
            return;
        }
        
        System.out.println("\nHabitació actual: " + habitacio);
        System.out.print("Nou preu per nit (€): ");
        double nouPreu = scanner.nextDouble();
        scanner.nextLine();
        
        habitacio.setPreuPerNit(nouPreu);
        System.out.println("\n✓ Habitació modificada amb èxit!");
        System.out.println(habitacio);
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 8: NOU SERVEI
    // ════════════════════════════════════════════════════════
    private static void nouServei() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         NOU SERVEI                         ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("Descripció del servei: ");
        String desc = scanner.nextLine().trim();
        
        System.out.print("Preu (€): ");
        double preu = scanner.nextDouble();
        scanner.nextLine();
        
        Servei servei = new Servei(desc, preu);
        serveis.add(servei);
        
        System.out.println("\n✓ Servei creat amb èxit!");
        System.out.println(servei);
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 9: LLISTAR SERVEIS
    // ════════════════════════════════════════════════════════
    private static void llistarServeis() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         LLISTAT DE SERVEIS                 ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        if (serveis.isEmpty()) {
            System.out.println("❌ No hi ha serveis registrats.");
            return;
        }
        
        for (Servei s : serveis) {
            System.out.println(s);
        }
        System.out.println("\nTotal serveis: " + serveis.size());
    }
    
    // ════════════════════════════════════════════════════════
    // OPCIÓ 10: MODIFICAR SERVEI
    // ════════════════════════════════════════════════════════
    private static void modificarServei() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         MODIFICAR SERVEI                   ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.print("ID del servei: ");
        int id = llegirOpcio();
        
        Servei servei = buscarServei(id);
        if (servei == null) {
            System.out.println("❌ Servei no trobat!");
            return;
        }
        
        System.out.println("\nServei actual: " + servei);
        
        System.out.print("Nova descripció (deixa en blanc per mantenir): ");
        String novaDesc = scanner.nextLine().trim();
        if (!novaDesc.isEmpty()) {
            servei.setDescripcio(novaDesc);
        }
        
        System.out.print("Nou preu (€, 0 per mantenir): ");
        double nouPreu = scanner.nextDouble();
        scanner.nextLine();
        if (nouPreu > 0) {
            servei.setPreu(nouPreu);
        }
        
        System.out.println("\n✓ Servei modificat amb èxit!");
        System.out.println(servei);
    }
    
    // ════════════════════════════════════════════════════════
    // MÈTODES DE CERCA
    // ════════════════════════════════════════════════════════
    
    private static Client buscarClient(String nif) {
        for (Client c : clients) {
            if (c.getNif().equalsIgnoreCase(nif)) {
                return c;
            }
        }
        return null;
    }
    
    private static Habitacio buscarHabitacio(int num) {
        for (Habitacio h : habitacions) {
            if (h.getNumHabitacio() == num) {
                return h;
            }
        }
        return null;
    }
    
    private static Servei buscarServei(int id) {
        for (Servei s : serveis) {
            if (s.getIdServei() == id) {
                return s;
            }
        }
        return null;
    }
    
    private static Estada buscarEstadaActiva(String nif) {
        for (Estada e : estades) {
            if (e.getClient().getNif().equalsIgnoreCase(nif) && !e.isPagat()) {
                return e;
            }
        }
        return null;
    }
}
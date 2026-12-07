import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

import llista.SalaEspera;
import llista.SalaPlenaException;
import pacients.Altres;
import pacients.Cardiologia;
import pacients.Ginecologia;
import pacients.Pacient;
import pacients.Traumatologia;

public interface Main {
    static void main(String[] args) throws NumberFormatException {
        Scanner scanner = new Scanner(System.in);
        SalaEspera sala = null;
        sala = new SalaEspera();
        int opcio = 0;
        do {
            System.out.println("\n--- GESTIO SALA D'ESPERA D'URGÈNCIES ---");
            System.out.println("1. Afegir un nou pacient (arribada)");
            System.out.println("2. Assignar grau d'urgència (cribratge)");
            System.out.println("3. Incrementar el grau d'urgència a tothom");
            System.out.println("4. Atendre el pacient més urgent");
            System.out.println("5. Guardar/Carregar informació (Serialitzat)");
            System.out.println("6. Carregar pacients des d'un fitxer de text");
            System.out.println("7. Mostrar tots els pacients");
            System.out.println("8. Consultes");
            System.out.println("9. Sortir");
            System.out.print("Tria una opció: ");

            try {
                opcio = scanner.nextInt();
                scanner.nextLine();

                switch (opcio) {
                    case 1: // Afegir un nou pacient (arribada)
                        System.out.print("Nom del pacient: ");
                        String nom = scanner.nextLine();
                        System.out.print("Edat: ");
                        int edat = scanner.nextInt();
                        System.out.print("Té al·lèrgia a medicaments? (true/false): ");
                        boolean alergia = scanner.nextBoolean();
                        scanner.nextLine();

                        System.out.println("Tria la categoria:");
                        System.out.println("1. Ginecologia");
                        System.out.println("2. Traumatologia");
                        System.out.println("3. Cardiologia");
                        System.out.println("4. Altres");
                        System.out.print("Opció de categoria: ");
                        int cat = scanner.nextInt();
                        scanner.nextLine();

                        Pacient p = null;
                        if (cat == 1) {
                            System.out.print("És el primer fill? (true/false): ");
                            boolean pFill = scanner.nextBoolean();
                            System.out.print("Té diabetis gestacional? (true/false): ");
                            boolean dGestacional = scanner.nextBoolean();
                            p = new Ginecologia(nom, edat, alergia, pFill, dGestacional);
                        } else if (cat == 2) {
                            System.out.print("Zona del cos lesionada: ");
                            String zona = scanner.nextLine();
                            p = new Traumatologia(nom, edat, alergia, zona);
                        } else if (cat == 3) {
                            System.out.print("Minuts des de l'inici dels símptomes: ");
                            int minuts = scanner.nextInt();
                            p = new Cardiologia(nom, edat, alergia, minuts);
                        } else if (cat == 4) {
                            System.out.print("Breu explicació del cas: ");
                            String exp = scanner.nextLine();
                            p = new Altres(nom, edat, alergia, exp);
                        } else {
                            System.out.println("Categoria no vàlida.");
                            break;
                        }

                        if (p != null) {
                            sala.afegirPacient(p);
                            System.out.println("Pacient afegit correctament a la sala d'espera.");
                        }
                        break;

                    case 2: // Assignar grau d'urgència (cribratge)
                        System.out.print("Introdueix el nom del pacient per al cribratge: ");
                        String nomCribratge = scanner.nextLine();
                        

                        boolean assignat = sala.assignarUrgenciaPacient(nomCribratge);
                        if (assignat) {
                            System.out.println("Grau d'urgència assignat correctament.");
                        } else {
                            System.out.println("No s'ha trobat cap pacient amb aquest nom.");
                        }
                        break;

                    case 3: // Incrementar el grau d'urgència a tothom
                        System.out.print("Introdueix els punts a sumar a tothom: ");
                        double punts = scanner.nextDouble();
                        scanner.nextLine();
                        sala.incrementarUrgencia(punts);
                        System.out.println("S'han actualitzat els graus d'urgència de tothom.");
                        break;

                    case 4: // Atendre el pacient més urgent
                        Pacient ates = sala.treurePacientMesUrgent();
                        if (ates != null) {
                            System.out.println("--> Pacient derivat a tractament: " + ates);
                            try (PrintWriter pw = new PrintWriter(new FileWriter("pacients_atesos.txt", true))) {
                                pw.println(ates.toString());
                            }
                        } else {
                            System.out.println("No hi ha pacients esperant a la sala.");
                        }
                        break;

                    case 5: // Guardar/Carregar informació (Serialitzat)
                        int opcioSer = 0;
                         do {
                         System.out.println("\n--- MENÚ SERIALITZACIÓ ---");
                        System.out.println("1. Guardar estat actual al fitxer");
                        System.out.println("2. Carregar estat des del fitxer");
                        System.out.println("3. Tornar al menú principal");
                        System.out.print("Tria una opció: ");
                        opcioSer = scanner.nextInt();
                        scanner.nextLine(); // Neteja buffer

                        switch (opcioSer) {
                            case 1: // Guardar
                                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("sala_urgencies.ser"))) {
                                    oos.writeObject(sala);
                                    System.out.println("Estat de la sala guardat correctament a 'sala_urgencies.ser'.");
                                } catch (IOException e) {
                                    System.out.println("Error al guardar les dades: " + e.getMessage());
                               }
                                break;

                            case 2: // Carregar
                                File fitxer = new File("sala_urgencies.ser");
                                    if (fitxer.exists()) {
                                        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fitxer))) {
                                            sala = (SalaEspera) ois.readObject();
                                            System.out.println("S'ha carregat la sala d'espera correctament des del fitxer.");
                                        } catch (Exception e) {
                                            System.out.println("Error al carregar el fitxer: " + e.getMessage());
                                        }
                                        } else {
                                            System.out.println("No existeix cap fitxer 'sala_urgencies.ser' previ.");
                                        }
                                        break;

                            case 3:
                                System.out.println("Tornant al menú principal...");
                            break;

                            default:
                                System.out.println("Opció no vàlida.");
                            }
                            } while (opcioSer != 3);
                                break;

                    case 6: // Carregar pacients des d'un fitxer de text
    System.out.print("Introdueix el nom del fitxer de text (ex: pacients.txt): ");
    String nomFitxerText = scanner.nextLine();
    
    int comptador = 0;
    try (BufferedReader br = new BufferedReader(new FileReader(nomFitxerText))) {
        String linia;
        while ((linia = br.readLine()) != null) {
            // Opcional: ignorar línies buides o espais en blanc
            if (linia.trim().isEmpty()) {
                continue; 
            }
            
            try {
                // Creem el pacient utilitzant el teu mètode estàtic
                Pacient p1 = SalaEspera.crearDesDeLinia(linia);
                
                // Afegim el pacient a la sala d'espera (canvia 'salaEspera' pel nom 
                // de la teva instància si es diu diferent)
                sala.afegirPacient(p1); // O el mètode que tinguis per guardar-los
                
                comptador++;
            } catch (IllegalArgumentException e) {
                System.out.println("Avís: S'ha ignorat una línia errònia. Motiu: " + e.getMessage());
            }
        }
        System.out.println("S'han carregat " + comptador + " pacients correctament des del fitxer.");
    } catch (IOException e) {
        System.out.println("Error en llegir el fitxer: " + e.getMessage());
    }
    break;

                    case 7: // Mostrar tots els pacients
                        sala.mostrarTots();
                        break;

                   case 8: // Consultes
                        System.out.println("\n--- CONSULTES ---");
                        System.out.println("1. Quants pacients hi ha d'una certa especialitat?");
                        System.out.println("2. Grau d'urgència més alt d'una especialitat");
                        System.out.println("3. Quants pacients amb al·lèrgies?");
                        System.out.println("4. Quantes dones amb diabetis gestacional?");
                        System.out.print("Tria una opció de consulta: ");
                        int opcioConsulta = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcioConsulta) {
                            case 1:
                                System.out.print("Introdueix l'especialitat (Ginecologia, Traumatologia, Cardiologia, Altres): ");
                                String espComptar = scanner.nextLine().trim();
                                int totalEsp = sala.comptarEspecialitat(espComptar);
                                System.out.println("Hi ha " + totalEsp + " pacients de l'especialitat " + espComptar + ".");
                                break;

                            case 2:
                                System.out.print("Introdueix l'especialitat (Ginecologia, Traumatologia, Cardiologia, Altres): ");
                                String espMax = scanner.nextLine().trim();
                                double grauMax = sala.getGrauMaximEspecialitat(espMax);
                                if (grauMax == -1) {
                                    System.out.println("No hi ha cap pacient d'aquesta especialitat a la sala.");
                                } else {
                                    System.out.println("El grau d'urgència més alt a " + espMax + " és: " + grauMax);
                                }
                                break;

                            case 3:
                                int alergics = sala.comptarAlergics();
                                System.out.println("Hi ha " + alergics + " pacients amb al·lèrgies.");
                                break;

                            case 4:
                                int diabetis = sala.comptarDiabetisGestacional();
                                System.out.println("Hi ha " + diabetis + " dones amb diabetis gestacional.");
                                break;

                            default:
                                System.out.println("Opció de consulta no vàlida.");
                        }
                        break;

                    case 9: // Sortir
                        System.out.println("Sortint de l'aplicació...");
                        break;

                    default:
                        System.out.println("Opció no vàlida. Torna-ho a provar.");
                }
            } catch (SalaPlenaException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Error en introduir les dades: " + e.getMessage());
                scanner.nextLine(); // Neteja buffer en cas d'error de format
            }
        } while (opcio != 9);

        scanner.close();
    }
}
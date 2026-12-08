package pacients;
import java.io.Serializable;


public abstract class Pacient implements Serializable {
    private static int contadorId = 1;

    private String nom;
    private int edat;
    private boolean teAlergia;
    private double grauUrgencia;
    private int id;


    public Pacient(String nom, int edat, boolean teAlergia) {
        this.id = contadorId++;
        this.nom = nom;
        this.edat = edat;
        this.teAlergia = teAlergia;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void calcularUrgenciaBase() {
        this.grauUrgencia = (double) this.edat / 20.0;
    }

    public abstract void calcularPuntsAddicionals();

    public String getNom() { return nom; }
    public int getEdat() { return edat; }
    public boolean isTeAlergia() { return teAlergia; }
    public double getGrauUrgencia() { return grauUrgencia; }
    
    public void setGrauUrgencia(double grauUrgencia) {
        this.grauUrgencia = grauUrgencia;
    }

    public abstract Pacient copiar();

    @Override
    public String toString() {
        return "Id: " + id + "Nom: " + nom + ", Edat: " + edat + ", Al·lèrgia: " + (teAlergia ? "Sí" : "No") + ", Grau Urgència: " + String.format("%.2f", grauUrgencia);
    }
}
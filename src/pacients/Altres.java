package pacients;
public class Altres extends Pacient {
    private String explicacio;

    public Altres(String nom, int edat, boolean teAlergia, String explicacio) {
        super(nom, edat, teAlergia);
        this.explicacio = explicacio;
        calcularPuntsAddicionals();
    }

    @Override
    public void calcularPuntsAddicionals() {
        // Sense punts addicionals
    }

    public String getexplicacio(){return explicacio;}

@Override
public Pacient copiar() {
    Altres copia = new Altres(this.getNom(), this.getEdat(), this.isTeAlergia(), this.getexplicacio());
    copia.setGrauUrgencia(this.getGrauUrgencia());
    return copia;
}

    @Override
    public String toString() {
        return "[Altres] " + super.toString() + ", Explicació: " + explicacio;
    }
}
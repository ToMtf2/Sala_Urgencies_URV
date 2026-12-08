package pacients;
public class Traumatologia extends Pacient {
    private String zonaCos;

    public Traumatologia(String nom, int edat, boolean teAlergia, String zonaCos) {
        super(nom, edat, teAlergia);
        this.zonaCos = zonaCos;
        calcularPuntsAddicionals();
    }

    @Override
    public void calcularPuntsAddicionals() {
        // Traumatologia no afegeix punts extres segons l'enunciat
    }

    public String getZona(){return zonaCos;}

    @Override
    public Pacient copiar() {
        Traumatologia copia = new Traumatologia(
            this.getNom(),
            this.getEdat(),
            this.isTeAlergia(),
            this.getZona()
        );
        copia.setId(this.getId());
        return copia;
    }

    @Override
    public String toString() {
        return "[Traumatologia] " + super.toString() + ", Zona del cos: " + zonaCos;
    }
}
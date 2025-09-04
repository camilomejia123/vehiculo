public class Moto extends Vehiculo {
    private String placa;
    private int cilindraje;

    public Moto(String marca, String modelo, String placa, int cilindraje) {
        super(marca, modelo);
        this.placa = placa;
        this.cilindraje = cilindraje;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getCilindraje() {
        return cilindraje;
    }
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Placa: " + placa);
        System.out.println("Cilindraje: " + cilindraje + " cc");
    }
}

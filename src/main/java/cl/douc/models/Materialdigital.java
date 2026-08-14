package cl.douc.models;

public class Materialdigital extends  Material {

    public Materialdigital(int codigo, String tituto, String autor) {
        super(codigo, tituto, autor);
    }

    @Override
    public void presMaterial() {
        System.out.println("Acceso digital habilitado por 24 horas....");
    }
}

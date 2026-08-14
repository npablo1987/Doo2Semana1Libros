package cl.douc.models;

public class Revista extends  Material {
    public Revista(int codigo, String tituto, String autor) {
        super(codigo, tituto, autor);
    }

    @Override
    public void presMaterial() {
        System.out.println("Realizando préstado por 3 dias ....");
    }
}

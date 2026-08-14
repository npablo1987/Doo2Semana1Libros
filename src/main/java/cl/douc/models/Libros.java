package cl.douc.models;

public class Libros extends Material {

    public Libros(int codigo, String tituto, String autor) {
        super(codigo, tituto, autor);
    }

    @Override
    public void presMaterial() {
        System.out.println("Realizando préstado por 7 dias ....");
    }

    public void presMaterial(String nombreUsuario){
        System.out.println("Libro Prestado a "+nombreUsuario+ "por 7 días");
    }

    public void presMaterial(String nombreUsuario, int dias){
        System.out.println("Libro Prestado a "+nombreUsuario+ "por "+dias+" días");
    }


}

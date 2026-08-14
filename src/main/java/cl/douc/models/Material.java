package cl.douc.models;

import cl.duoc.interfaces.Prestable;

public class Material implements Prestable {

    private int codigo;
    private String tituto;
    private String autor;


    public Material(int codigo, String tituto, String autor) {
        this.codigo = codigo;
        this.tituto = tituto;
        this.autor = autor;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTituto() {
        return tituto;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public void presMaterial() {
        System.out.println("Realizando préstamo del material ....");
    }
}

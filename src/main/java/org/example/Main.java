package org.example;

import cl.douc.models.Libros;
import cl.douc.models.Material;
import cl.douc.models.Materialdigital;
import cl.douc.models.Revista;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Material> materiales = new ArrayList<>();

        Material material = new Libros(1, "El principito", "Antoine de Saint-Exupéry");
        Material material2 = new Revista(2, "National Geographic", "Varios");
        Material material3 = new Materialdigital(3, "Java Basico", "Biblioteca");

        materiales.add(material);
        materiales.add(material2);
        materiales.add(material3);

        for(Material m : materiales) {
            m.presMaterial();
        }

        Libros libro =  new Libros(1, "El principito", "Antoine de Saint-Exupéry");
        libro.presMaterial("Pablo");
        libro.presMaterial("Pablo", 10);
    }
}
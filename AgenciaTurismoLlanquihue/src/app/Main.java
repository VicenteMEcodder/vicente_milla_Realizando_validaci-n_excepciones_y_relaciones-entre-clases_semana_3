package app;

import model.*;

public class Main {

    public static void main(String[] args) {

        Direccion d1 = new Direccion(
                "Av. Los Lagos 123",
                "Llanquihue",
                "Los Lagos");

        Direccion d2 = new Direccion(
                "Puerto Varas 456",
                "Puerto Varas",
                "Los Lagos");

        Direccion d3 = new Direccion(
                "Costanera 789",
                "Frutillar",
                "Los Lagos");

        Persona cliente = new Persona(
                "11.111.111-1",
                "Juan Pérez",
                d1);

        GuiaTuristico guia = new GuiaTuristico(
                "22.222.222-2",
                "María Soto",
                d2,
                "Tours Culturales");

        GuiaTuristico guia2 = new GuiaTuristico(
                "33.333.333-3",
                "Pedro Rojas",
                d3,
                "Rutas Gastronómicas");

        System.out.println(cliente);
        System.out.println("-------------------");
        System.out.println(guia);
        System.out.println("-------------------");
        System.out.println(guia2);
    }
}
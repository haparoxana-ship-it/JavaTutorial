package Tema1;

import org.testng.annotations.Test;

public class Masina {

        public String marca;
        public String model;
        public String culoare;
        public int anFabricatie;
        public double pret;
        public boolean esteDisponibila;
        public char tip; // B = berlina, S = SUV, H = hatchback

        @Test
        public void prezentareMasina() {
            marca = "Toyota";
            model = "Corolla";
            culoare = "Gri metalizat";
            anFabricatie = 2022;
            pret = 21500.75;
            esteDisponibila = true;
            tip = 'B';

            System.out.println("Marca mașinii este: " + marca);
            System.out.println("Modelul este: " + model);
            System.out.println("Culoarea este: " + culoare);
            System.out.println("Anul fabricației: " + anFabricatie);
            System.out.println("Prețul este: " + pret + " EUR");
            System.out.println("Este disponibilă în stoc? " + esteDisponibila);
            System.out.println("Tipul caroseriei este: " + tip);
        }
    }



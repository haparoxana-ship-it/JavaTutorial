package Tema1;

import org.testng.annotations.Test;

public class Smartwach {
        public String marca;
        public String model;
        public String culoare;
        public float pret;
        public boolean esteDisponibil;
        public double diagonalaEcran; // în inci
        public char tip; // F = fitness, C = clasic, E = elegant

        @Test
        public void prezentareSmartwatch() {
            marca = "Samsung";
            model = "Galaxy Watch 6";
            culoare = "Negru";
            pret = 1399.99f;
            esteDisponibil = true;
            diagonalaEcran = 1.5;
            tip = 'F';

            System.out.println("Marca smartwatch-ului este: " + marca);
            System.out.println("Modelul este: " + model);
            System.out.println("Culoarea este: " + culoare);
            System.out.println("Prețul este: " + pret + " RON");
            System.out.println("Este disponibil în stoc? " + esteDisponibil);
            System.out.println("Diagonala ecranului este: " + diagonalaEcran + " inch");
            System.out.println("Tipul smartwatch-ului este: " + tip);
        }
    }


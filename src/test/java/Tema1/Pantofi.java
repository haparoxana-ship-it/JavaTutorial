package Tema1;

import org.testng.annotations.Test;


    public class Pantofi {
        public String marca;
        public int marime;
        public String culoare;
        public boolean estePieleNaturala;
        public float pret;
        public char gen; // M = masculin, F = feminin, U = unisex
        public double inaltimeToc; // 0 pentru pantofi fără toc

        @Test
        public void prezentarePantofi() {
            marca = "Nike";
            marime = 42;
            culoare = "Negru";
            estePieleNaturala = false;
            pret = 399.99f;
            gen = 'M';
            inaltimeToc = 0.0;

            System.out.println("Marca pantofilor: " + marca);
            System.out.println("Mărimea: " + marime);
            System.out.println("Culoarea: " + culoare);
            System.out.println("Sunt din piele naturală? " + estePieleNaturala);
            System.out.println("Preț: " + pret + " RON");
            System.out.println("Gen: " + gen);
            System.out.println("Înălțimea tocului: " + inaltimeToc + " cm");
        }
    }




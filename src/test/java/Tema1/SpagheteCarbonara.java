package Tema1;

import org.testng.annotations.Test;

       public class SpagheteCarbonara {
        public String denumire;
        public int cantitateGrame;
        public String ingrediente;
        public boolean areOu;
        public float pret;
        public double timpPreparareMinute;
        public char nivelDificultate; // U = ușor, M = mediu, G = greu

        @Test
        public void prezentareFelPrincipal() {
            denumire = "Spaghete Carbonara";
            cantitateGrame = 450;
            ingrediente = "Spaghete, ou, parmezan, pancetta, piper";
            areOu = true;
            pret = 32.50f;
            timpPreparareMinute = 25.0;
            nivelDificultate = 'M';

            System.out.println("Denumirea preparatului este: " + denumire);
            System.out.println("Cantitatea este: " + cantitateGrame + "g");
            System.out.println("Ingrediente: " + ingrediente);
            System.out.println("Conține ou? " + areOu);
            System.out.println("Prețul este: " + pret + " RON");
            System.out.println("Timpul de preparare este: " + timpPreparareMinute + " minute");
            System.out.println("Nivelul de dificultate: " + nivelDificultate);
        }
    }

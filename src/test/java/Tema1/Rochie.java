package Tema1;

import org.testng.annotations.Test;

public class Rochie {
    public String culoare;
    public String marime;
    public String material;
    public float pret;
    public boolean esteDisponibila;
    public double lungime;
    public char stil; // E = elegantă, C = casual, O = office

    @Test
    public void prezentareRochie() {
        culoare = "Rosie";
        marime = "M";
        material = "Matase";
        pret = 249.99f;
        esteDisponibila = true;
        lungime = 1.10;
        stil = 'E';

        System.out.println("Culoarea rochiei este: " + culoare);
        System.out.println("Mărimea este: " + marime);
        System.out.println("Materialul este: " + material);
        System.out.println("Prețul este: " + pret + " RON");
        System.out.println("Este disponibilă în stoc? " + esteDisponibila);
        System.out.println("Lungimea rochiei este: " + lungime + " m");
        System.out.println("Stilul rochiei este: " + stil);
    }
}


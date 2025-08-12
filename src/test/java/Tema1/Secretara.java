package Tema1;

import org.testng.annotations.Test;

public class Secretara {
    public String nume;
    public String prenume;
    public int varsta;
    public String adresa;
    public double inaltime;
    public float greutate;
    public char sex;
    public boolean areCurs;

    @Test
    public void prezentareStudent() {
        nume = "Rus";
        prenume = "Andreea";
        varsta = 20;
        adresa = "Strada Liane, NR4544, AP9";
        greutate = 50.83f;
        sex = 'f';
        areCurs = true;


        System.out.println("Numele este " + nume);
        System.out.println("Prenumele este " + prenume);
        System.out.println("Varsta este " + varsta);
        System.out.println("Adresa este " + adresa);
        System.out.println("Greutatea este " + greutate);
        System.out.println("Are curs? " + areCurs);
    }
}



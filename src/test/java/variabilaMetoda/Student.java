package variabilaMetoda;

import org.testng.annotations.Test;

public class Student {
    //acesta este un comentariu
    //clasa=sablon specific unei entitati care contine variabile si metode
    //intr-un fisier java recunoaste o clasa dupa cuvantul "class"
    //o clasa trebuie sa aiba un nume
    //variabilele / metodele unei clase se regasesc intre acolade
    //intr-un fisier java putem avea mai multe clase diferentiate prin nume
    //nu este un practice bun sa avem mai multe clase in java
    //variabila=proprietatea unei clase
    //variabilele pot fi de doua feluri:globale si locale
    //variabila globala=variabila care este prezenta peste tot in fisierul java
    //variabila globala=public tipvariabila numevariabila
    //o variabila poate sau nu sa primeasca o valoare
    //variabila locala=variabila care este prezenta doar in locul in care a fost definite
    //variabila locala=tipvariabila numevariabila
    //metoda=actiunea unei clase
    //metodele pot fie de doua feluri:void si return
    //metoda void=metoda care afiseaza rezultatul codului scris
    //metoda void=public void numemetoda (){}

    public String nume;
    public String prenume;
    public int varsta;
    public String adresa;
    public double inaltime;
    public float greutate;
    public char sex;
    public boolean areBursa;

    @Test
    public void prezentareStudent() {
        nume = "Costea";
        prenume = "Virgil";
        varsta = 27;
        adresa = "Drumul taberei C45 AP98";
        greutate = 88.45f;
        sex = 'M';
        areBursa = true;


        System.out.println("Numele este " + nume);
        System.out.println("Prenumele este " + prenume);
        System.out.println("Varsta este " + varsta);
        System.out.println("Adresa este " + adresa);
        System.out.println("Greutatea este " + greutate);
        System.out.println("Adevarat are bursa " + areBursa);
    }
}



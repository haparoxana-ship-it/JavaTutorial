
    package Structuri;

import org.testng.annotations.Test;

    public class StructuriAlternative {

//Structuri alternative: IF (conditie 1..conditie N) Then..Else, Swich..Case
//Putem avea mai multe conditii intre paranteze care se delimiteaza folosind operatorilogici: &&, ||,
//Nu este obligatoriu ca un IF sa aiba Else
//Putem adauga mai multe structuri de tipul IF cu ajutorul lui Else folosind Else/IF

    @Test
    public void testmethod(){
        celMaiMareNumar(56,78);
        celMaiMareNumar(33,22);

        numarPar(2);
        numarPar(0);
        numarPar(-1);
        numarPar(7);
        numarPar(-6);
        numarPar(-3);
        numarPar(1223599999);


    }

    //Verificam care este numarul cel mai mare dintre doua valori
    public void celMaiMareNumar(int nr1, int nr2) {
        if (nr1 > nr2) {
            System.out.println("Cel mai mare numar dinte " + nr1 + " si " + nr2 + " este" + nr1);
        } else {
            System.out.println("Cel mai mare numar dintre " + nr1 + " si " + nr2 + "este" + nr2);
        }

    }

    // Verificam daca un numar este par
        // Daca vrem sa lucram cu catul unei impartiri folosim / (divide)
        //Daca vrem sa lucram cu restul unei impartiri folosim % (modulo)

    public void numarPar(int nr){
        if (nr%2==0){

            System.out.println("Numarul 2 este par");
        } else {
            System.out.println();
        }
        }

        //Verificam daca un numar este par si pozitiv
        public void numarPar2(int nr) {
        if (nr % 2 == 0){


            System.out.println();
        }
        }
    }

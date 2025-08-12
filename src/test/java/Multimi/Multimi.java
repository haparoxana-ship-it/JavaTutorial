package Multimi;

import org.testng.annotations.Test;

import java.util.*;

public class Multimi {

    // Multimi = array, list (arraylist), map

    @Test

    public void testMethod(){
//        colegiCurs();
//        multimeFructe();
//        multimeFructeLista();
//        colegiCursList();
//        obiectiveTuristice();
//        obiectiveTuristiceV3();
        obiectiveTuristiceV4();
    }


    // Afisam numele colegilor de la curs

    public void colegiCurs(){
        String[] colegi = new String[10];
        colegi[0] = "Monica";
        colegi[1] = "Mihai";
        colegi[2] = "Roxana";
        colegi[3] = "Adina";
        colegi[4] = "Alex";
        for (int index = 0; index < colegi.length; index++){
            System.out.println("Numele colegului este: " + colegi[index]);
        }
    }

    public void colegiCursList(){
        List<String> colegCurs = new ArrayList<>();
        colegCurs.add("Ana-Maria");
        colegCurs.add("Adrian");
        colegCurs.add("Monica");
        colegCurs.add("Roxana");
        for(int index = 0; index < colegCurs.size(); index++){
            System.out.println("Colegul se numeste: " + colegCurs.get(index));
        }
    }

    // Afisam o multime de fructe array

    public void multimeFructe(){
        String[] fructe = new String[5];
        fructe[0] = "Banana";
        fructe[1] = "Mar";
        fructe[2] = "Pruna";
        fructe[3] = "Piersica";
        fructe[4] = "Caisa";
        for (int index = 0; index < fructe.length; index++){
            System.out.println("Fructul ales este: " + fructe[index]);
        }
    }

    // Afisam o multume de fructe - V2 lista

    public void multimeFructeLista(){
        List<String> fruct = new ArrayList<>();
        fruct.add("mar");
        fruct.add("banana");
        fruct.add("pruna");
        fruct.add("piersica");
        fruct.add("caisa");
        for (int index = 0; index < fruct.size(); index++){
            System.out.println("Fructul ales este: " + fruct.get(index));
        }
    }

    // Afisam niste obiective turistice alaturi de orasele in care se afle
    // Map = key - value.


    public void obiectiveTuristice(){
        Map<String, String> obiective = new HashMap<>();
        obiective.put("Baia Mare", "Parcul Central");
        obiective.put("Constanta", "Casino");
        obiective.put("Brasov", "Piata Sfatului");
        obiective.put("Roma", "Panteon");
        obiective.put("Barcelona", "Sagrada Familia");
        obiective.put("Berlin", "Zidul Berlinului");
        for(String key: obiective.keySet()){
            System.out.println("Orasul curent este: " + key);
            System.out.println("Obiectivul din oras este " + obiective.get(key));
        }
    }

    public void obiectiveTuristiceV2(){
        Map<String, String> obiective = new LinkedHashMap<>();
        obiective.put("Baia Mare", "Parcul Central");
        obiective.put("Constanta", "Casino");
        obiective.put("Brasov", "Piata Sfatului");
        obiective.put("Roma", "Panteon");
        obiective.put("Barcelona", "Sagrada Familia");
        obiective.put("Berlin", "Zidul Berlinului");
        for(String key: obiective.keySet()){
            System.out.println("Orasul curent este: " + key);
            System.out.println("Obiectivul din oras este " + obiective.get(key));
        }
    }

    public void obiectiveTuristiceV3(){
        Map<String, List<String>> obiective = new LinkedHashMap<>();
        obiective.put("Baia Mare", Arrays.asList("Parcul Central"));
        obiective.put("Constanta", Arrays.asList("Acvariu", "Casino", "Parc Distractie"));
        obiective.put("Brasov", Arrays.asList("Piata Sfatului", "Tampa"));
        obiective.put("Roma", Arrays.asList("Pisa", "Coloseum"));
        obiective.put("Barcelona", Arrays.asList("Marea Caspica", "Biserica"));
        obiective.put("Berlin", Arrays.asList("Zidul", "Valea"));
        for(String key: obiective.keySet()){
            System.out.println("Orasul curent este: " + key);
            System.out.println("Obiectivele din oras este " + obiective.get(key));
        }
    }

    public void obiectiveTuristiceV4(){
        Map<String, Map<String, List<String>>> obiective = new LinkedHashMap<>();

        Map<String, List<String>> oraseObiectiveFranta = new LinkedHashMap<>();
        oraseObiectiveFranta.put("Paris", Arrays.asList("Parcul Central"));
        oraseObiectiveFranta.put("Lyon", Arrays.asList("Acvariu", "Casino", "Parc Distractie"));
        oraseObiectiveFranta.put("Nice", Arrays.asList("Piata Sfatului", "Tampa"));

        Map<String, List<String>> oraseObiectiveItalia = new LinkedHashMap<>();
        oraseObiectiveItalia.put("Roma", Arrays.asList("Parcul Central"));
        oraseObiectiveItalia.put("Milano", Arrays.asList("Acvariu", "Casino", "Parc Distractie"));

        Map<String, List<String>> oraseObiectiveSpania = new LinkedHashMap<>();
        oraseObiectiveSpania.put("Barcelona", Arrays.asList("Parcul Central"));
        oraseObiectiveSpania.put("Madrid", Arrays.asList("Acvariu", "Casino", "Parc Distractie"));
        oraseObiectiveSpania.put("Sevilla", Arrays.asList("Acvariu", "Piata"));

        obiective.put("Franta", oraseObiectiveFranta);
        obiective.put("Italia", oraseObiectiveItalia);
        obiective.put("Spania", oraseObiectiveSpania);

        for (Map.Entry<String, Map<String, List<String>>> taraEntry : obiective.entrySet()) {
            String tara = taraEntry.getKey();
            //System.out.println("Țara: " + tara);

            Map<String, List<String>> orase = taraEntry.getValue();
            for (Map.Entry<String, List<String>> orasEntry : orase.entrySet()) {
                String oras = orasEntry.getKey();
                // System.out.println("  Oraș: " + oras);

                List<String> obiectiveOras = orasEntry.getValue();
                for (String obiectiv : obiectiveOras) {
                    // System.out.println("    - " + obiectiv);
                    System.out.println("Țara: " + tara +"  Oraș: " + oras +" Obiectiv:  " + obiectiv );

                }
            }
        }
    }

    // Definiti o carte de reteta cu mai multe retete care se diferentiaza prin numele lor, cu ingrediente.
}
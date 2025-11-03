package com.karesova.houseplants;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String inputFile = "C:\\Users\\135kares\\IdeaProjects\\HousePlants\\resources\\kvetiny.txt";
        String wrongFileFrequency = "C:\\Users\\135kares\\IdeaProjects\\HousePlants\\resources\\kvetiny-spatne-frekvence.txt";
        String wrongFileDate = "C:\\Users\\135kares\\IdeaProjects\\HousePlants\\resources\\kvetiny-spatne-datum.txt";
        String outPutFile = "C:\\Users\\135kares\\IdeaProjects\\HousePlants\\resources\\kvetiny-vystup.txt";
        String delimiter = "\t";

        PlantManager manager = new PlantManager(new ArrayList<>());

        //načtení seznamu ze souboru
        try {
            manager.loadContentFromFile(inputFile, delimiter);
            System.out.println("Soubor: " + inputFile + " načten úspěšně!");
        } catch (PlantException e) {
            System.err.println("Chyba při načtení souboru: " + e.getMessage());
        }

        //vypsání informací o zálivce pro všechny květiny
        System.out.println("\n --- Informace o zálivce ---");
        for (Plant plant : manager.getPlants()) {
            System.out.println(plant.getWateringInfo());
        }

        //přidání rostliny
        try{
            Plant aloe = new Plant("Aloe Vera","Zelené dlouhé listy s léčivou dužinou",14,
                    LocalDate.of(2025,10,25),
                    LocalDate.of(2025,7,7));
            manager.addPlant(aloe);
            System.out.println("\n--- Přidána nová květina ---" + "\n Květina jménem: " + aloe.getName());
        } catch(PlantException e){
            System.err.println("Chyba při přidávání: " + e.getMessage());
        }

        //přidání 10 tulipánů
        try{
            for(int i = 1; i<=10;i++) {
                Plant tulip = new Plant("Tulipán na prodej " + i, 14);
                manager.addPlant(tulip);
            }
        } catch(PlantException e){
            System.err.println("Chyba při vytváření tulipánů: " + e.getMessage());
        }

        //odstranění květiny na 3 pozici z důvodu prodeje
        if(!manager.getPlants().isEmpty()){
            manager.removePlantByIndex(2);
            System.out.println("\n!!!Třetí květina byla odstraněna ze seznamu z důvodu prodeje!!!");
        }

        //uložení do nového souboru
        try{
            manager.saveContentToFile(outPutFile,delimiter);
            System.out.println("\nSeznam květin byl uložen do souboru jménem: " + outPutFile);
        } catch (PlantException e){
            System.err.println("Chyba při ukládání souboru: " + e.getMessage());
        }

        //oveření načtení ze souboru + kontrola obsahu
        try{
            manager.loadContentFromFile(outPutFile,delimiter);
            System.out.println("Soubor znovu načten, počet rostlin je: " + manager.getPlants().size());
            System.out.println(("\n --- Výpis všech rostlin ---"));
            for(Plant plant: manager.getAllPlants()){
                System.out.println(plant);
            }

        } catch (PlantException e){
            System.err.println("Chyba při načtení souboru: " + outPutFile + "-->" + e.getMessage());
        }

        //seřazení rostlin + výpis
        System.out.println("\n --- Seřazeno podle názvu ---");
        manager.sortByName();
        for (Plant plant : manager.getAllPlants()){
            System.out.println(plant.getName());
        }

        System.out.println("\n --- Seřazeno podle zálivky ---");
        manager.sortByLastWatering();
        for(Plant plant : manager.getAllPlants()){
            System.out.println(plant.getName() + " -->  poslední zálivka: " + plant.getWatering());
        }

        //test vadných souborů
        System.out.println("\n --- Test načítání vadného souboru (datum)---");
        try{
            manager.loadContentFromFile(wrongFileDate,delimiter);
        }catch (PlantException e){
            System.err.println("Nastala očekávaná chyba u souboru : " + wrongFileDate + " ---> " + e.getMessage());
        }

        System.out.println("\n --- Test načítání vadného souboru (frekvence)---");
        try{
            manager.loadContentFromFile(wrongFileFrequency,delimiter);
        }catch (PlantException e){
            System.err.println("Nastala očekávaná chyba u souboru : " + wrongFileFrequency + " ---> " + e.getMessage());
        }

    }
}

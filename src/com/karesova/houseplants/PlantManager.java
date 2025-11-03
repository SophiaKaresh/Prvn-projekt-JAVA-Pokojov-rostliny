package com.karesova.houseplants;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class PlantManager {
    //atribut
    List<Plant> plants = new ArrayList<>();//kolekce uchovávající informace o rostlinách


    //konstruktor pro výchozí řazení dle jmén rostlin
    public PlantManager(List<Plant> plants){
        this.plants = plants;
        sortByName();
    }

    //getter
    public List<Plant> getPlants(){
        return plants;
    }

    //metoda pro přidání nové rostliny
    public void addPlant(Plant plant){
        plants.add(plant);
    }

    //metoda pro získání indexu
    public Plant getPlant(int index){
        return plants.get(index);
    }

    //metoda pro odstranění rostliny
    public void removePlantByIndex(int index){
        plants.remove(index);
    }

    //metoda pro odstranění rostliny dle objektu
    public void removePlantByObject(Plant plant){
        plants.remove(plant);
    }

    //metoda pro kopii seznamu
    public List<Plant> getAllPlants(){
        return new ArrayList<>(plants);
    }

    //řazení podle názvu
    public void sortByName(){
        plants.sort(Comparator.comparing(Plant ::getName));
    }

    //řazení podle poslední zálivkY
    public void sortByLastWatering(){
        plants.sort(Comparator.comparing(Plant ::getWatering));
    }

    //metoda pro vrácení seznamu rostlin, které je třeba zalít
    public List<Plant> getWhichPlantWatering(){
        List<Plant> necessaryWaterring = new ArrayList<>();

        for(Plant plant : plants){
            LocalDate lastWatering = plant.getWatering();
            LocalDate shouldBeWatering = lastWatering.plusDays(plant.getFrequencyOfWatering());

            if(shouldBeWatering.isBefore(LocalDate.now())){
                necessaryWaterring.add(plant);
                System.out.println("Je třeba zalít: " + plant.getName() +
                        " (naposledy zalitá: " + lastWatering + " , mělo být: " + shouldBeWatering + " ).");
            }
        }
        return necessaryWaterring;
    }

    //region pro práci se soubory
    // metoda pro načtení souboru
    public void loadContentFromFile(String fileName, String delimiter) throws PlantException{
        final int NUMBER_OF_PARTS_ON_LINE = 5;
        int lineNumber = 0;
        plants.clear();

        try(Scanner scanner = new Scanner(new BufferedReader(new FileReader(fileName)))){
            while(scanner.hasNext()) {
                lineNumber++;
                String line = scanner.nextLine();
                String[] parts = line.split(delimiter);

                if (parts.length != NUMBER_OF_PARTS_ON_LINE) {
                    throw new PlantException("Nesprávný počet informací na řádku číslo " +
                            lineNumber + "\n" + line + "\nOčekáváno: " + NUMBER_OF_PARTS_ON_LINE +
                            " ,skutečně bylo napsáno: " + parts.length);
                }
                try {
                    String name = parts[0];
                    String notes = parts[1];
                    LocalDate planted = LocalDate.parse(parts[4]);
                    LocalDate watering = LocalDate.parse(parts[3]);
                    int frequency = Integer.parseInt(parts[2]);

                    plants.add(new Plant(name, notes,frequency, watering, planted));
                } catch (Exception e) {
                    throw new PlantException("Chyba při načtení dat na řádku " + lineNumber + " : " + e.getMessage());
                }
            }
        } catch(FileNotFoundException e){
            throw new PlantException("Soubor " + fileName + " nebyl nalezen: " + e.getLocalizedMessage());
        } catch (IOException e){
            throw new PlantException("Chyba při načítání souboru " + fileName + " --> " + e.getLocalizedMessage());
        }
    }

    // metoda pro ukládání do souboru

    public void saveContentToFile(String fileName, String delimiter) throws PlantException {
        if (plants.isEmpty()) {
            throw new PlantException("Seznam rostlin je prázdný, není co ukládat.");
        }
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName)))) {
            for (Plant plant : plants) {
                String line = plant.getName() + delimiter + plant.getNotes() + delimiter + plant.getFrequencyOfWatering() +
                        delimiter + plant.getWatering() + delimiter + plant.getPlanted();
                writer.println((line));
            }
        } catch (IOException e) {
            throw new PlantException("Chyba při načítání souboru! " + fileName + ":\n" +
                    e.getLocalizedMessage());
        }
    }
    //end region
}

package com.karesova.houseplants;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Plant{
    //atributy
    private String name;
    private String notes;
    private int frequencyOfWatering;//běžná frekvence zálivky ve dnech
    private LocalDate watering;//datum poslední zálivky
    private LocalDate planted;//datum, kdy byla zasazena

    //konstruktor pro nastavení všech atributů
    public Plant(String name, String notes,int frequencyOfWatering, LocalDate watering, LocalDate planted) throws PlantException {
        //u hlídané výjimky musí být v názvu konstruktoru taktéž throws + výjimka, aby bylo jasné, že ji může vyhodit
        this.name = name;
        this.notes = notes;
        this.planted = planted;
        setWatering(watering);
        setFrequencyOfWatering(frequencyOfWatering);//použití ošetřeného vstupu
    }

    //konstruktor pro nastavení prázdného řetězce v poznámce a datumů zasazení i poslední zálivky na dnešní datum
    public Plant(String name,int frequencyOfWatering) throws PlantException{
        this(name,"",frequencyOfWatering,LocalDate.now(), LocalDate.now());
    }

    //konstruktor provádějící to co druhý + navíc výchozí hodnota zálivky nastavena na 7 dní
    public Plant(String name)throws PlantException{
        this(name,"",7,LocalDate.now(), LocalDate.now());
    }


    //gettery a settery
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getNotes(){
        return notes;
    }

    public void setNotes(String notes){
        this.notes=notes;
    }

    public LocalDate getPlanted(){
        return planted;
    }

    public void setPlanted(LocalDate planted){
        this.planted=planted;
    }

    public LocalDate getWatering(){
        return watering;
    }

    public void setWatering(LocalDate watering)throws PlantException{
        if(watering.isBefore(planted)){
            throw new PlantException("Datum poslední zálivky nesmí být starší než datum zasazení rostliny! Zadané datum " +
                    "poslední zálivky: " + watering + " \n Zadané datum zasazení rostliny: " + planted );
        }
        this.watering=watering;
    }

    public int getFrequencyOfWatering(){
        return frequencyOfWatering;
    }

    public void setFrequencyOfWatering(int frequencyOfWatering) throws PlantException{//musí zde být throws
        // z důvodu nastavené hlídané výjimky
        if(frequencyOfWatering <= 0) {
            throw new PlantException("Tato hodnota nesmí být nulová či záporná! Zadáno: " + frequencyOfWatering);
        }
        this.frequencyOfWatering = frequencyOfWatering;
    }

    //metoda vrátí textovou informaci (název květiny, datum poslední zálivky + datum doporučené další zálivky)
    public String  getWateringInfo(){
        LocalDate nextWatering = watering.plusDays(frequencyOfWatering);//přidá dny dle nastavené frekvence
        return "Květina jménem: " + name + " ,byla naposledy zalita: " + watering +
                ". Další doporučené datum zálivky je: " + nextWatering;
    }
    //metoda nastaví datum poslední zálivky na dnešní den
    public void doWateringNow(){
        watering = LocalDate.now();
    }

    @Override
    public String toString(){
        return name + " (" + notes + " ), frekvence zalévání: " + frequencyOfWatering +
                " , naposledy zalita: " + watering + " a zasazena dne: " + planted;
    }
}
package LLD.design_patterns.CreationalDesignPattern.Builder_Pattern.solution;

import LLD.design_patterns.CreationalDesignPattern.Builder_Pattern.House;

public class WithBuilderPattern {
    


    public static void main(String[] args) {
        

        House myHouse = new  House.HouseBuilder("Concrete", "Wooden", "Tile")
                                 .setHasGarage(true)
                                 .build();

        System.out.println(myHouse);
    }
}

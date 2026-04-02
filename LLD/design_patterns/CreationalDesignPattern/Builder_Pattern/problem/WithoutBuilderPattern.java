package LLD.design_patterns.CreationalDesignPattern.Builder_Pattern.problem;

public class WithoutBuilderPattern {


    public static void main(String[] args) {
        House house = new House("Concrete","Wood","Shingles",true,true,false);
        System.out.println(house);
    }
}

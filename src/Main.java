import java.io.File;

public class Main {
    public static void main(String[] args) {
        SaunaVillage village = new SaunaVillage();

        village.loadFromCSV("Sauna.csv");

        village.printReport();

        System.out.println("Average cost for wood saunas: " + village.getAverageCost("wood"));

        System.out.println("Average cost for electric saunas: " + village.getAverageCost("electric"));

        System.out.println("Most expensive sauna: " + village.getMostExpensive().getName());

        System.out.println("Cheapest sauna: " + village.getCheapest().getName());
    }
}
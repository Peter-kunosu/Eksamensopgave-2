import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class SaunaVillage {
    private ArrayList<Sauna> saunas;

    public SaunaVillage (){
        saunas = new ArrayList<>();
    }

    static Path rootDir = Paths.get(".");

    public static String findFirstFile(String fileName) {
        try (var paths = Files.walk(rootDir)) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().equals(fileName))
                    .findFirst()
                    .map(Path::toString)
                    .orElse(null);
        } catch (IOException e) {
            System.out.println("Error");
            return "";
        }
    }

    public void loadFromCSV(String filename) {
        String filePath = findFirstFile(filename);

        if (filePath == null || filePath.isEmpty()) {
            System.out.println("Kunne ikke finde filen: " + filename);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Som opgaven beskrev skulle headeren springes over hvilket den gør her.
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                int degrees = Integer.parseInt(parts[1]);
                String name = parts[2];
                String type = parts[3];

                Sauna sauna = findSaunaByName(name);

                if (sauna == null) {
                    if (type.equalsIgnoreCase("wood")) {
                        sauna = new WoodSauna(name);
                    } else if (type.equalsIgnoreCase("electric")) {
                        sauna = new ElectricSauna(name);
                    }
                    saunas.add(sauna);
                }
                sauna.addTemperature(degrees);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Sauna findSaunaByName(String name){
        for (Sauna s : saunas) {
            if(s.getName().equals(name)){
                return s;
            }
        }
        return null;
    }

    public void printReport(){
        for (Sauna s : saunas) {
            System.out.println(s.getName() + ": " + s.calculateDailyCost() + " kr.");
        }
    }

    public double getAverageCost (String type){
    double sum = 0;
    int count = 0;

        for (Sauna s : saunas) {
            if (type.equalsIgnoreCase("wood") && s instanceof WoodSauna ||
                    type.equalsIgnoreCase("electric") && s instanceof ElectricSauna) {
                sum += s.calculateDailyCost();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    public Sauna getMostExpensive (){
        Sauna max = null;

        for (Sauna s : saunas) {
            if (max == null || s.calculateDailyCost() > max.calculateDailyCost()) {
                max = s;
            }
        }
        return max;
    }

    public Sauna getCheapest(){
        Sauna min = null;

        for (Sauna s : saunas) {
            if (min == null || s.calculateDailyCost() < min.calculateDailyCost()){
                min = s;
            }
        }
        return min;
    }
}

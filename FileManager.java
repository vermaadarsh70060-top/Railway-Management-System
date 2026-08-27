import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;


public class FileManager {


    // Save Data in File

    public void saveData(String data) {


        try {


            FileWriter writer = new FileWriter("RailwayData.txt", true);


            writer.write(data);
            writer.write("\n");


            writer.close();


            System.out.println("Data Saved Successfully");


        }
        catch(IOException e) {


            System.out.println("File Error");

        }

    }



    // Read Data From File

    public void readData() {


        try {


            FileReader reader = new FileReader("RailwayData.txt");


            BufferedReader br =
                    new BufferedReader(reader);



            String line;



            System.out.println("\n===== Railway Data =====");



            while((line = br.readLine()) != null) {


                System.out.println(line);

            }


            br.close();


        }
        catch(IOException e) {


            System.out.println("No Data Found");

        }

    }

}
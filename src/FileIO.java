import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class FileIO {

    public static void writeData(String path, String data, boolean append) throws IOException {
        FileWriter writer = new FileWriter(path, append);
            writer.write(data);
            writer.close();
        }

    public static String readData(String path) throws FileNotFoundException
    {
        Scanner scan = new Scanner(new File(path));
        String readData = "";
        while(scan.hasNextLine())
        {
            readData += scan.nextLine() + "\n";
        }
        scan.close();
        return readData;
    }

    public HashMap<String, Admin> readAdminData(String path){
        HashMap<String, Admin> admins = new HashMap<>();
        File file = new File(path);
        try{
            Scanner scan = new Scanner(file);
            scan.nextLine();
            while(scan.hasNext()){
                String line = scan.nextLine();
                String[] values = line.split(";");
                String username = values[0].trim();
                String password = values[1].trim();
                String address = values[2].trim();
                Admin admin = new Admin(username,password,address);
                admins.put(username, admin);
            }
        } catch (FileNotFoundException e){
            System.out.println("File not found");
        }
        return admins;
    }
}
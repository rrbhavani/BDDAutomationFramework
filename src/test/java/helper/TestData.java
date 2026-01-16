package helper;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class TestData {
    public static void main(String[] args) throws IOException {
        try {
            String path = "src/test/java/helper/testdata.csv";
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Username: " + data[0] + ", Password: " + data[1]);
            }
            br.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public static String[] getCredentials() throws IOException {
        String[] credentials = new String[2];
        try {
            String path = "src/test/java/helper/testdata.csv";
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Username: " + data[0] + ", Password: " + data[1]);
                credentials[0] = data[0];
                credentials[1] = data[1];
            }
            br.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return credentials;
    }




}

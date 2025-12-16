import java.io.*;
import java.util.*;

public class UserManager {

private static final String FILE = "src/data/users.txt";


    // Register User
    public static boolean registerUser(String name, String email, String pass, String enroll) {
        try {
            // Check duplicate enrollment
            if (enrollmentExists(enroll)) {
                return false; // Enrollment already exists
            }

            FileWriter fw = new FileWriter(FILE, true);
            fw.write(name + "|" + email + "|" + pass + "|" + enroll + "\n");
            fw.close();
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Check if enrollment already exists
    private static boolean enrollmentExists(String enroll) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 4) {
                    String fileEnroll = data[3];
                    if (fileEnroll.equals(enroll)) {
                        br.close();
                        return true;
                    }
                }
            }
            br.close();
        } catch (Exception ignored) {
        }

        return false;
    }

     // Login user using EMAIL + PASSWORD
public static String loginUser(String email, String pass) {
    try {
        BufferedReader br = new BufferedReader(new FileReader(FILE));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");
            if (data.length == 4) {
                String fileName   = data[0];
                String fileEmail  = data[1];
                String filePass   = data[2];
                String fileEnroll = data[3]; // still stored for issues/returns

                // check EMAIL + PASSWORD
                if (fileEmail.equals(email) && filePass.equals(pass)) {
                    br.close();
                    return fileName; // send name to dashboard
                }
            }
        }

        br.close();
    } catch (Exception e) {
        return null;
    }

    return null;
}
}

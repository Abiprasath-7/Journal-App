package Console_Project;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;

public class Authentication {
    String password;
    String email;
    String userName;
    File userLogin;
    File journalistLogin;
    File userDataStorage;
    static String folderPath = "/home/workspace/Java/Console_Project";
    ArrayList<User> users = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    void createFolder() {
        try {
            userDataStorage = new File(folderPath);
            userDataStorage.mkdir();
            userLogin = new File(userDataStorage, "userLoginData.txt");
            userLogin.createNewFile();
            journalistLogin = new File(userDataStorage, "journalistLoginData.txt");
            journalistLogin.createNewFile();
        } 
        catch (IOException e) {
            e.getMessage();
        }
    }

    boolean validation(String mailId, String userPass) {

        if (!(mailId.endsWith(".com") || mailId.endsWith(".in")) || !mailId.contains("@") || mailId.startsWith("@")) {
            System.out.println(JournalApp.RED + " ===== Enter a correct Mail ID ===== " + JournalApp.RESET);
            return false;
        }
        
        if (userPass.length() < 8) {
            System.out.println(
                    JournalApp.RED + "====== Password must be at least 8 characters ======" + JournalApp.RESET);
            return false;
        }

        return true;
    }

    boolean emailExists(String mailId, boolean isJournalist) {
        String fileName = (isJournalist ? "journalistLoginData.txt" : "userLoginData.txt");
        File file = new File(userDataStorage, fileName);
        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                String arr[] = line.split(",");
                if (arr.length >= 2 && arr[1].equalsIgnoreCase(mailId)) {
                    return true;
                }
                line = br.readLine();
            }
        } catch (IOException e) {
            e.getMessage();
        }
        return false;
    }

    String signup(int option) {
        try {
            createFolder();
            boolean isJournalist = (option == 1);
            
                try {
                    System.out.print(JournalApp.CYAN+"\nEnter the user name: "+JournalApp.RESET);
                    String userName = input.nextLine();

                    System.out.print(JournalApp.CYAN+"Enter the Email id: "+JournalApp.RESET);
                    String mailId = input.nextLine();

                    System.out.print(JournalApp.CYAN+"Enter the Password: "+JournalApp.RESET);
                    String userPass = input.nextLine();
                    boolean isPremium = false;

                    if (!isJournalist) {
                        System.out.print(JournalApp.MAGENTA+"you want to be a premium user(y or n): "+JournalApp.RESET);
                        char premium = input.next().charAt(0);
                        input.nextLine();
                        isPremium = (premium == 'y' || premium == 'Y');
                    }

                    if (!validation(mailId, userPass)){
                        return "";
                    }

                    if (emailExists(mailId, isJournalist)) {
                        System.out.println(JournalApp.RED + "Email already registered, Please log in or try a new gmail"
                                + JournalApp.RESET);
                        return "";
                    }

                    int ascii = 0;
                    int key = 7;
                    String resEncrypt = "";
                    // String resDecrypt = "";
                    for (int i = 0; i < userPass.length(); i++) {
                       
                        ascii = (int) (userPass.charAt(i));
                        resEncrypt += (char) (ascii + key);
                    }
                    

                    File targetFile = isJournalist ? journalistLogin : userLogin;
                    try {
                        FileWriter fw = new FileWriter(targetFile, true);
                        BufferedWriter bw = new BufferedWriter(fw);

                        System.out.println(
                                JournalApp.GREEN + "\n======= Data registered successfully ======= " + JournalApp.RESET);
                        bw.write(userName + "," + mailId.toLowerCase() + "," + resEncrypt + "\n");
                        bw.close();
                        if (!isJournalist) {
                            return userName + "," + mailId + "," + resEncrypt + "," + isPremium;
                        }
                        return userName + "," + mailId + "," + resEncrypt + "," + 0;
                    } 
                    catch (IOException e) {
                        e.getMessage();
                        return "";
                    }

                } 
                catch (Exception e) {
                    System.out.println(e.getMessage());
                    return "";
                }

        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }

    String signIn(int option) {
        createFolder();
        boolean isJournalist = (option == 1);
        String mailId;
        String userPass;
            try {
                System.out.print(JournalApp.CYAN +"\nEnter your Email ID: " + JournalApp.RESET);
                mailId = input.nextLine();
                System.out.print(JournalApp.CYAN+"Enter your password: "+JournalApp.RESET);
                userPass = input.nextLine();

                if (!validation(mailId, userPass))
                    return "";
                File targetFile = isJournalist ? journalistLogin : userLogin;
                boolean isSignIn = false;

                try {

                    FileReader fr = new FileReader(targetFile);
                    BufferedReader br = new BufferedReader(fr);
                    String line = br.readLine();
                    while (line != null) {
                        String[] arr = line.split(",");
                        int ascii = 0;
                        int key = 7;
                        String orgPass = arr[2];
                        // String resEncrypt = "";
                        String resDecrypt = "";

                        for (int i = 0; i < orgPass.length(); i++) {
                            ascii = (int) (orgPass.charAt(i) - key);
                            resDecrypt += (char) (ascii);
                        }
                        // System.out.println(resDecrypt);
                        if (arr.length >= 2 && arr[1].equalsIgnoreCase(mailId) && resDecrypt.equals(userPass)) {

                            System.out.println(
                                    JournalApp.GREEN + "\nLogin successfull! Welcome, " + arr[0] + JournalApp.RESET);
                            isSignIn = true;
                            return arr[0] + "," + arr[1] + "," + arr[2] + "," + 0;

                        }
                        line = br.readLine();
                    }
                } catch (IOException e) {
                    e.getMessage();
                }

                if (!isSignIn) {
                    System.out.println(JournalApp.RED + "Invalid email or password." + JournalApp.RESET);
                    return "";
                }
                return "";
            } catch (Exception e) {
                e.getMessage();
                return "";
            }
    }
}

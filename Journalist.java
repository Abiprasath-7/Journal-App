package Console_Project;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Journalist extends Person {

    int totalPosts = 0;
    static ArrayList<Journal> journals = new ArrayList<>();
    File journalFile;
    File journalistData;
    int id = 1;

    String generateJournalId() {
        return "journal~" + id;
    }

    void isDuplicateJournalId() {

        try {
            FileReader fr = new FileReader(journalFile);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                String[] arr = line.split("~");
                if (Integer.parseInt(arr[1]) >= id) {
                    id = Integer.parseInt(arr[1]) + 1;
                }
                line = br.readLine();
            }
        } 
        catch (Exception e) {
            e.getMessage();
        }

    }

    Journalist(String name, String email, String password, int totalPosts) {
        super(name, email, password);
        this.totalPosts = totalPosts;
    }

    void createJournal(String title, String content, boolean premium, String id) {
        
        Journal newJournal = new Journal(title, content, this, premium, id);
        journals.add(newJournal);
        totalPosts++;
        System.out.println(JournalApp.GREEN+"===== Journal created successfully! =====");
        saveJournalData(newJournal);
        try {
            journalistData = new File(Authentication.folderPath, "journalistData.txt");
            journalistData.createNewFile();
            FileWriter fw = new FileWriter(journalistData, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(name + "," + email + "," + password + "," + totalPosts + "\n");
            bw.close();

        } catch (IOException e) {
            e.getMessage();
        }
    }

    void saveJournalData(Journal journal) {
        try {
            journalFile = new File(Authentication.folderPath, "journals.txt");
            if (!journalFile.exists()) {
                journalFile.createNewFile();
            }
            FileWriter fw = new FileWriter(journalFile, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(name  + "," + journal.toFileString() + "\n");
            bw.close();
        } catch (IOException e) {
           e.getMessage();
        }
    }

    void myJournal(Journalist journalist){
        int index =0;
        for (Journal j : journals) {
            if (j.author.email.equals(journalist.email)){
                journals.get(index).displayJournal();
            }
            index++;
        }     
    }

    public void loadJournalsData() {
        try {
            journalFile = new File(Authentication.folderPath, "journals.txt");
            if (!journalFile.exists()) {
                journalFile.createNewFile();
            }
            if (journals.isEmpty()) {

                FileReader fr = new FileReader(journalFile);
                BufferedReader br = new BufferedReader(fr);
                String line = br.readLine();
                while (line != null) {
                    String[] arr = line.split(",");
                    
                    Journalist author = new Journalist(arr[0], "", "", 0);
                    Journal newJournal = new Journal(arr[1], arr[2], author, Boolean.parseBoolean(arr[3]), arr[4]);
                    journals.add(newJournal);
                    line = br.readLine();
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }

    }
    boolean checkJournalist(Journalist journalist){
        for (Journal j : journals) {
            if (j.author.email.equals(journalist.email)) {  
                return true;
            }
        }
        System.out.println(JournalApp.RED + "You don't have access" + JournalApp.RESET);
        return false;
    }

    void editJournal(String title, String content, String id) {
        for (Journal j : journals) {
            if (j.journalId.equals(id)) {
                j.setTitle(title);
                j.setContent(content);
                reWriteJournal();
                System.out.println(JournalApp.GREEN+"===== Journal updated successfully! ===== "+JournalApp.RESET);
                return;
            }
        }
        System.out.println(JournalApp.RED + "Invalid journal Id"+JournalApp.RESET);
    }


    void deleteJournal(String id) {
        try {
            int index =0;
            for (Journal j : journals) {
                if (j.journalId.equals(id)) {
                    journals.remove(index);
                    reWriteJournal();
                    System.out.println(JournalApp.GREEN+"The journal removed!"+JournalApp.RESET);
                    return;
                }
                index++;
            }
            System.out.println(JournalApp.YELLOW+"Invalid journal Id"+JournalApp.RESET);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    void reWriteJournal() {
        try {
            journalFile = new File(Authentication.folderPath, "journals.txt");
            if (!journalFile.exists()) {
                journalFile.createNewFile();
            }
            FileWriter fw = new FileWriter(journalFile);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("");
            bw.flush();
            for (int i = 0; i < journals.size(); i++) {
                bw.write(name + "," + journals.get(i).toFileString() + "\n");
            }
            bw.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    void viewJournal(String id) {
        if (journals.isEmpty()) {
            loadJournalsData();
        }
        for (int i = 0; i < journals.size(); i++) {
            if (journals.get(i).journalId.equals(id)) {
                journals.get(i).displayJournal();
                return;
            }
        }
        System.out.println(JournalApp.YELLOW + "Invalid Id" + JournalApp.RESET);

    }

    void displayAllJournal() {
        for (int i = 0; i < journals.size(); i++) {
            journals.get(i).displayJournal();
            System.out.println();
        }
    }
}

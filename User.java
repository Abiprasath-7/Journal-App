package Console_Project;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;

public class User extends Person {
    int id =1;
    boolean isPremium;
    ArrayList<Journal> favJournals = new ArrayList<>();
    ArrayList<Journal> likedJournals = new ArrayList<>();
    File userData;
    String userId;

    ArrayList<User> users = new ArrayList<>();
    static int userCount;

    User(String name, String email, String password, String userId, boolean isPremium) {
        super(name, email, password);
        this.isPremium = isPremium;
        this.userId = userId;
        userCount++;
    }

    String generateUserId() {
        return "user~" + id;
    }

    void isUserDuplicateId(){

        try {
            FileReader fr = new FileReader(userData);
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

    void viewLikedJournal(){
        System.out.println(JournalApp.BLUE + "===== Liked Journals =====" + JournalApp.RESET);
        if (likedJournals.isEmpty()) {
            System.out.println(JournalApp.RED+"There is no liked Journal is Available"+JournalApp.RESET);
            return;
        }
        for (Journal j : likedJournals) {
            j.displayJournal();
        }
    }

    void storeUserData() {
        try {
            userData = new File(Authentication.folderPath, "userData.txt");
            userData.createNewFile();
            FileWriter fw = new FileWriter(userData, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(name + "," + email + "," + password + "," + userId + "," + isPremium + "\n");
            bw.close();

        } catch (IOException e) {
            e.getMessage();
        }
    }

    void viewAvailableJournal() {
        System.out.println(JournalApp.BLUE + "===== Available journals =====" + JournalApp.RESET);
    
        if (Journalist.journals.isEmpty()) {
            System.out.println(JournalApp.YELLOW+"No Journals Available!"+JournalApp.RESET);
            return;
        }
    
        for (Journal j : Journalist.journals) {
            if (this.isPremium || !j.premium) {
                j.displayJournal();
                System.out.println();
            }
        }
    }
    

    void addFavourites(String id) {

        for (Journal j : Journalist.journals) {
            if (favJournals.contains(j)) {
                    System.out.println(JournalApp.YELLOW+"This Jouurnal already in your favourite!"+JournalApp.RESET);
                    return;
                }
            if (j.journalId.equals(id)) {
                favJournals.add(j);
                System.out.println(JournalApp.GREEN + "added to favourites " +JournalApp.RESET);
                return;
            }
        }
        System.out.println(JournalApp.YELLOW + "Invalid Id" + JournalApp.RESET);

    }

    void searchJournal(String searchWord) {
        boolean found = false;
        for (Journal j : Journalist.journals) {
            if (j.title.toLowerCase().contains(searchWord.toLowerCase())) {
                j.displayJournal();
                found = true;
            }
        }
        if (!found) {
            System.out.println(JournalApp.YELLOW+"No journals found matching your search" + searchWord+JournalApp.RESET);
        }
    }

    void viewFavourite() {
        System.out.println(JournalApp.BLUE + "===== Favourite Journals =====" + JournalApp.RESET);
        if (favJournals.isEmpty()) {
            System.out.println(JournalApp.YELLOW+"No favourites added, please add the favourite Journal"+JournalApp.RESET);
            return;
        }
        for (Journal j : favJournals) {
            j.displayJournal();
        }
    }

    void likeJournal(String journalId) {

        for (Journal j : Journalist.journals) {
    
            if (j.journalId.equals(journalId)) {
    
                if (likedJournals.contains(j)) {
                    System.out.println(JournalApp.YELLOW+"You already liked this journal!"+JournalApp.RESET);
                    return;
                }
                j.addLike();
                likedJournals.add(j);
                System.out.println(JournalApp.GREEN + "You liked the journal successfully!" + JournalApp.RESET);
                return;
            }
        }
        System.out.println(JournalApp.YELLOW + "Invalid Id" + JournalApp.RESET);

    }
    
    boolean checkId(String journalId){
        for (Journal j : Journalist.journals) {
            if (j.journalId.equals(journalId)) {
                return true;
            }
        }
        System.out.println(JournalApp.YELLOW + "Invalid Id" + JournalApp.RESET);
        return false;   
    }

    void commentOnJournal(String journalId, String comment,User user) {
        for (Journal j : Journalist.journals) {
            if (j.journalId.equals(journalId)) {
                j.addComment(comment,user);
                System.out.println(JournalApp.GREEN + "Comment added successfully!" + JournalApp.RESET);
                return;
            }
        }

    }

}

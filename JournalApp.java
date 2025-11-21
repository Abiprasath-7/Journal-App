package Console_Project;

import java.util.InputMismatchException;
import java.util.Scanner;

public class JournalApp {
    static Scanner sc = new Scanner(System.in);
    public static String RESET = "\u001B[0m", RED = "\u001B[31m", GREEN = "\u001B[32m", YELLOW = "\u001B[93m",
            BLUE = "\u001B[34m", CYAN = "\u001B[36m", BOLD = "\u001B[1m", WHITE_BOLD = "\u001B[1;37m", MAGENTA = "\033[35m",
            BRIGHT_PURPLE = "\u001B[95m";

    public static void main(String[] args) {
        Journalist journalist = new Journalist("unknown", "unknown@gmail.com", "1234@1234", 0);
        journalist.loadJournalsData();
        System.out.println(CYAN + BOLD + "-------------------------------------------------");
        System.out.println("=========== Welcome to ZS Journal App ===========");
        System.out.println("-------------------------------------------------" + RESET);
        int option;
        int roleOption;
        // Authentication loop
        do {
            while (true) {
                try {
                    System.out.println(
                            RESET + BRIGHT_PURPLE +
                                    "\n╔══════════════════════════════════╗\n" +
                                    "║           " + WHITE_BOLD + "LOGIN MENU" + RESET + BRIGHT_PURPLE
                                    + "             ║\n" +
                                    "╠══════════════════════════════════╣\n" +
                                    "║  " + YELLOW + "1." + WHITE_BOLD + " Sign In" + RESET + BRIGHT_PURPLE
                                    + "                      ║\n" +
                                    "║  " + YELLOW + "2." + WHITE_BOLD + " Sign Up" + RESET + BRIGHT_PURPLE
                                    + "                      ║\n" +
                                    "║  " + YELLOW + "3." + WHITE_BOLD + " Exit" + RESET + BRIGHT_PURPLE
                                    + "                         ║\n" +
                                    "╚══════════════════════════════════╝\n" +
                                    RESET);
                    System.out.print(CYAN + "Enter the option: " + RESET);
                    option = sc.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    sc.nextLine();
                    System.out.println(YELLOW + " ❌ Enter the valid input" + RESET);
                }
            }

            switch (option) {
                case 1:
                    System.out.println(GREEN + "\n ====== Welcome to Signin Page ====== \n" + RESET);
                    // signIn
                    do {
                        while (true) {
                            try {
                                 System.out.println(BRIGHT_PURPLE+
    "\n╔══════════════════════════════════════════╗" +
    "\n║             Sign in MENU                 ║" +
    "\n╠══════════════════════════════════════════╣" +
    "\n║ 1. Journalist                            ║" +
    "\n║ 2. User                                  ║" +
    "\n║ 3. Exit                                  ║" +
    "\n╚══════════════════════════════════════════╝"+RESET
);

                                System.out.print(CYAN + "Enter the option: " + RESET);
                                roleOption = sc.nextInt();
                                break;

                            } catch (InputMismatchException e) {
                                sc.nextLine();
                                System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                            }
                        }
                        Authentication auth = new Authentication();

                        switch (roleOption) {
                            case 1:

                                String journalistArr = "";
                                journalistArr = auth.signIn(roleOption);
                                if (journalistArr.equals("")){
                                    break;
                                }
                                String[] temp = journalistArr.split(",");
                                journalist = new Journalist(temp[0], temp[1], temp[2],
                                        Integer.parseInt(temp[3]));
                                journalistMenu(journalist);
                                roleOption = 3;
                                break;

                            case 2:
                                String userArr = "";
                                userArr = auth.signIn(roleOption);
                                if (userArr.equals("")){
                                    break;
                                }

                                temp = userArr.split(",");
                                User user = new User(temp[0], temp[1], temp[2], "user1", Boolean.parseBoolean(temp[3]));
                                userMenu(user);
                                roleOption = 3;
                                break;
                            case 3:
                                System.out.println(WHITE_BOLD + "Thank you..... \n" + RESET);
                                break;
                            default:
                                System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                                break;
                        }
                    } while (roleOption != 3);

                    break;
                case 2:

                    do {
                        while (true) {
                            try {
                                
                    System.out.println(BRIGHT_PURPLE+
    "\n╔══════════════════════════════════════════╗" +
    "\n║            Sign up MENU                  ║" +
    "\n╠══════════════════════════════════════════╣" +
    "\n║ 1. Journalist                            ║" +
    "\n║ 2. User                                  ║" +
    "\n║ 3. Exit                                  ║" +
    "\n╚══════════════════════════════════════════╝"+RESET
);

                                System.out.print(CYAN + "Enter the option: " + RESET);
                                roleOption = sc.nextInt();
                                sc.nextLine();
                                break;

                            } catch (InputMismatchException e) {
                                sc.nextLine();
                                System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                            }
                        }
                        Authentication auth = new Authentication();
                        String[] temp;
                        switch (roleOption) {
                            case 1:
                                String journalistArr = "";
                                    journalistArr = auth.signup(roleOption);
                                    if (journalistArr.equals("")){
                                        break;
                                    }
                                
                                temp = journalistArr.split(",");
                                journalist = new Journalist(temp[0], temp[1], temp[2],
                                        Integer.parseInt(temp[3]));
                                journalistMenu(journalist);
                                roleOption = 3;
                                break;
                            case 2:
                                String userArr = "";
                                    userArr = auth.signup(roleOption);
                                    if (userArr.equals("")){
                                        break;
                                    }
                                
                                temp = userArr.split(",");
                                User user = new User(temp[0], temp[1], temp[2], "user1", Boolean.parseBoolean(temp[3]));
                                userMenu(user);
                                roleOption = 3;
                                break;
                            case 3:
                                System.out.println(WHITE_BOLD + "Thank you..... \n" + RESET);
                                break;
                            default:
                                System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                                break;
                        }
                    } while (roleOption != 3);

                    break;
                case 3:
                    System.out.println(WHITE_BOLD+"Thank you ..... \n" + RESET);
                    break;
                default:
                    System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                    break;
            }
        } while (option != 3);

    }

    public static void journalistMenu(Journalist journalist) {
        int option;
        String id;
        String title;
        String content;
        boolean isPremium;
        do {
            while (true) {
                try {
                     
                    System.out.println(BRIGHT_PURPLE+
    "\n╔══════════════════════════════════════════╗" +
    "\n║             JOURNALIST MENU              ║" +
    "\n╠══════════════════════════════════════════╣" +
    "\n║ 1. Create Journal                        ║" +
    "\n║ 2. Edit Journal                          ║" +
    "\n║ 3. Display My Journal                    ║" +
    "\n║ 4. Display All Journal                   ║" +
    "\n║ 5. View Journal                          ║" +
    "\n║ 6. Remove Journal                        ║" +
    "\n║ 7. Back                                  ║" +
    "\n╚══════════════════════════════════════════╝"+RESET
);
                    System.out.print(CYAN + "Enter your Option: " +RESET);
                    option = sc.nextInt();
                    sc.nextLine();
                    break;

                } catch (InputMismatchException e) {
                    sc.nextLine();
                    System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                }
            }

            switch (option) {
                case 1:
                    System.out.print(CYAN+"Enter the title: "+RESET);
                    title = sc.nextLine();
                    System.out.print(CYAN+"Enter the Content: "+RESET);
                    content = sc.nextLine();
                    System.out.print(MAGENTA+"show your journal to premium users?(y/n): "+RESET);
                    char premium = sc.next().charAt(0);
                    isPremium = (premium == 'y' || premium == 'Y');

                    journalist.loadJournalsData();
                    journalist.isDuplicateJournalId();
                    String journalId = journalist.generateJournalId();
                    journalist.createJournal(title, content, isPremium, journalId);
                    break;
                case 2:
                    System.out.print(CYAN + "Enter the id of the journal(journal~(num)): " +RESET);
                    id = sc.nextLine();
                    if(journalist.checkJournalist(journalist)){
                        System.out.print(CYAN+"Enter the title: "+RESET);
                        title = sc.nextLine();
                        System.out.print(CYAN+"Enter the Content: "+RESET);
                        content = sc.nextLine();
                        journalist.editJournal(title, content, id);
                        break;
                    }
                    break;
                case 3:
                    journalist.myJournal(journalist);
                    break;
                case 4:
                    journalist.displayAllJournal();
                    break;

                case 5:
                    System.out.print(CYAN+"Enter the id of the journal(journal~(num)): "+RESET);
                    id = sc.nextLine();
                    journalist.viewJournal(id);
                    break;
                case 6:
                    System.out.print(CYAN+"Enter the id of the journal(journal~(num)): "+RESET);
                    id = sc.nextLine();
                    if(journalist.checkJournalist(journalist)){
                        journalist.deleteJournal(id);
                        break;
                    }
                    break;
                case 7:
                    System.out.println(WHITE_BOLD + "Thank you..... " + RESET);
                    break;
                default:
                    System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                    break;
            }
        } while (option != 7);
    }

    public static void userMenu(User user) {
        int option;
        String id;

        do {
            while (true) {
                try {
                    System.out.println(BRIGHT_PURPLE+
    "\n╔══════════════════════════════════════════╗" +
    "\n║             JOURNAL MENU                 ║" +
    "\n╠══════════════════════════════════════════╣" +
    "\n║ 1. View Available Journals               ║" +
    "\n║ 2. Add to Favourites                     ║" +
    "\n║ 3. View Favourites                       ║" +
    "\n║ 4. Search Journal                        ║" +
    "\n║ 5. Like Journal                          ║" +
    "\n║ 6. View Liked Journals                   ║" +
    "\n║ 7. Comment on Journal                    ║" +
    "\n║ 8. Back                                  ║" +
    "\n╚══════════════════════════════════════════╝"+RESET
);

                    System.out.print(CYAN+"Enter the option: "+RESET);
                    option = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (Exception e) {
                    sc.nextLine();
                    System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                }
            }

            switch (option) {
                case 1:
                    user.viewAvailableJournal();
                    break;
                case 2:
                    System.out.print(CYAN+"Enter the id of the title(journal~(num)): "+RESET);
                    id = sc.nextLine();
                    user.addFavourites(id);
                    break;
                case 3:
                    user.viewFavourite();
                    break;
                case 4:
                    System.out.print(CYAN+"Enter the title or key word of the journal: "+RESET);
                    String searchWord = sc.nextLine();
                    user.searchJournal(searchWord.toLowerCase());
                    break;
                case 5:
                    System.out.print(CYAN+"Enter the id of the title(journal~(num)): "+RESET);
                    id = sc.nextLine();
                    user.likeJournal(id);
                    break;
                case 6:
                    user.viewLikedJournal();
                    break;
                case 7:
                    System.out.print(CYAN+"Enter the id of the title(journal~(num)): "+RESET);
                    id = sc.nextLine();
                    if(user.checkId(id)){
                        System.out.print(CYAN+"Enter the comment of the journal: "+RESET);
                        String comment = sc.nextLine();
                        user.commentOnJournal(id,comment,user);
                        break;
                    }
                    break;
                    
                case 8:
                    System.out.println(WHITE_BOLD + "Thank you..... " + RESET);
                    break;
                default:
                    System.out.println(YELLOW + "Enter the correct Option \n" + RESET);
                    break;
            }
        } while (option != 8);
    }
}
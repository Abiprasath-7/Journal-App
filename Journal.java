package Console_Project;

class Journal{
    String title;
    String content;
    int likes;
    String date;
    String comment ="";
    Journalist author;
    boolean premium;
    // int postCount =1;
    String journalId;
    
    Journal(String title,String content,Journalist author,boolean premium,String journalId){
        this.title = title;
        this.content = content;
        this.premium = premium;
        this.author = author;
        this.journalId = journalId;
    }

    String getTitle(){
        return title;
    }

    String getContent(){
        return content;
    }

    void setContent(String content){
        this.content = content;
    }

    void setTitle(String title){
        this.title = title;
    }

    void displayJournal(){
        System.out.println( JournalApp.YELLOW +"\nJournal Id: " + journalId +
                            "\nJournal Title: "+title +
                            "\nJournal Content: " + content+
                            "\nAuthor: " + author.name +
                            "\nLikes: "+likes +JournalApp.RESET
                            );

        if(comment != null && !comment.isEmpty()){
            System.out.println(JournalApp.YELLOW  + "Comments: " + comment+ JournalApp.RESET);
        }
    }
    
    String toFileString(){
        return title + "," + content + "," + premium  + ","+ journalId;
    }

    void addLike(){
        likes++;
    }

    void addComment(String newComment , User user){
        if(comment.isEmpty()){
            comment = newComment +"(Dropped By: "+user.name +")";
        }
        else{
            comment += "\n" + newComment+"(Dropped By: "+user.name +")";
        }
    }
}

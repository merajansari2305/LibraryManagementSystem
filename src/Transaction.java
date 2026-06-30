package LibraryManagementSystem.src;

import java.sql.Date;

public class Transaction {

    private int id;
    private int bookId;
    private int userId;
    private Date issueDate;
    private Date returnDate;

    public Transaction() {
    }

    public Transaction(int bookId,int userId,Date issueDate){

        this.bookId=bookId;
        this.userId=userId;
        this.issueDate=issueDate;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public int getBookId(){
        return bookId;
    }

    public void setBookId(int bookId){
        this.bookId=bookId;
    }

    public int getUserId(){
        return userId;
    }

    public void setUserId(int userId){
        this.userId=userId;
    }

    public Date getIssueDate(){
        return issueDate;
    }

    public void setIssueDate(Date issueDate){
        this.issueDate=issueDate;
    }

    public Date getReturnDate(){
        return returnDate;
    }

    public void setReturnDate(Date returnDate){
        this.returnDate=returnDate;
    }
}
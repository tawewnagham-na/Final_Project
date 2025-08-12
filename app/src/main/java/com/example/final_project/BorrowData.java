package com.example.final_project;

public class BorrowData {
    private String studentName , bookTitle ,borrowDate;

    public BorrowData(String studentName , String bookTitle , String borrowDate){
        this.studentName=studentName;
        this.bookTitle=bookTitle;
        this.borrowDate=borrowDate;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }
}

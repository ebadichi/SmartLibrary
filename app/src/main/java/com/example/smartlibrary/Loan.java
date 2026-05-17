package com.example.smartlibrary;

public class Loan {
    public int loanId;
    public String bookId;
    public String readerId;
    public String loanDate;
    public boolean isReturned;

    public Loan() {
    }

    public Loan(int loanId, String bookId, String readerId, String loanDate) {
        this.loanId = loanId;
        this.bookId = bookId;
        this.readerId = readerId;
        this.loanDate = loanDate;
        this.isReturned = false;
    }
}
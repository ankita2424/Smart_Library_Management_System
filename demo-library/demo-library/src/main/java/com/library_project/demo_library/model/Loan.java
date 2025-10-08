package com.library_project.demo_library.model;

//public class Loan {
	//package com.example.library.model;

	import java.time.LocalDate;

	public class Loan {
	    private Integer id;
	    private Integer bookId;
	    private Integer memberId;
	    private LocalDate loanDate;
	    private LocalDate dueDate;
	    private LocalDate returnDate;
	    private String status; // LOANED, RETURNED, OVERDUE

	    public Loan() {}

	    public Integer getId() { return id; }
	    public void setId(Integer id) { this.id = id; }
	    public Integer getBookId() { return bookId; }
	    public void setBookId(Integer bookId) { this.bookId = bookId; }
	    public Integer getMemberId() { return memberId; }
	    public void setMemberId(Integer memberId) { this.memberId = memberId; }
	    public LocalDate getLoanDate() { return loanDate; }
	    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }
	    public LocalDate getDueDate() { return dueDate; }
	    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
	    public LocalDate getReturnDate() { return returnDate; }
	    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }
	}




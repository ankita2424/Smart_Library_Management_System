package com.library_project.demo_library.model;

//public class Member {
	//package com.example.library.model;

	import java.time.LocalDate;

	public class Member {
	    private Integer id;
	    private String name;
	    private String email;
	    private String phone;
	    private LocalDate joinedDate;

	    public Member() {}

	    public Integer getId() { return id; }
	    public void setId(Integer id) { this.id = id; }
	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }
	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
	    public String getPhone() { return phone; }
	    public void setPhone(String phone) { this.phone = phone; }
	    public LocalDate getJoinedDate() { return joinedDate; }
	    public void setJoinedDate(LocalDate joinedDate) { this.joinedDate = joinedDate; }
	}




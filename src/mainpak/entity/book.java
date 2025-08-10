package mainpak.entity;

public  class book {
	private  int sNo;
	private String bookName;
    private String authorName;
    private int bookQty;
 
    
    
	public book() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public book(int sNo, String bookName, String authorName, int bookQty) {
		super();
		this.sNo = sNo;
		this.bookName = bookName;
		this.authorName = authorName;
		this.bookQty = bookQty;
		
	}


	public int getsNo() {
		return sNo;
	}

	public void setsNo(int sNo) {
		this.sNo = sNo;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public int getBookQty() {
		return bookQty;
	}
	public void setBookQty(int bookQty) {
		this.bookQty = bookQty;
	}

	


	@Override
	public String toString() {
		return "book [sNo=" + sNo + ", bookName=" + bookName + ", authorName=" + authorName + ", bookQty=" + bookQty
				  + "]";
	}
	
	

	
	


	
	
    
}

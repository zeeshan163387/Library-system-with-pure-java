package books;
public class book{
    private int id;
    private String title;
    private String aurtherName;
    private boolean isIssued;
//add new books
    public book( int id,String title, String aurtherName){
        this.id=id;
        this.title=title;
        this.aurtherName=aurtherName;
        this.isIssued=false;
    }
//add issued books
    public book(int id, String title, String aurtherName,boolean isIssued ){
        this.id=id;
        this.title=title;
        this.aurtherName=aurtherName;
        this.isIssued=isIssued;

    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAurtherName() {
        return aurtherName;
    }
    public void setAurtherName(String aurtherName) {
        this.aurtherName = aurtherName;
    }
    public boolean isIssued() {
        return isIssued;
    }
    public void setIssued(boolean isIssued) {
        this.isIssued = isIssued;
    }
    @Override
    public String toString(){
        return "Id : "+id+" | Title : "+title+" | Autrher Name : "+aurtherName+" | Issued : "+isIssued; 
     }
    }
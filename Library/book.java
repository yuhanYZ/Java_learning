package Library;

public class book extends LibraryItem{
    private int daysBorrowed;
    public book(String title,int daysBorrowed){
        super(title);
        this.daysBorrowed =daysBorrowed;
    }
    @Override
    public double borrowFee(){
        return daysBorrowed * 1;
    }
}

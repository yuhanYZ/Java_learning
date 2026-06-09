package Library;

public class DVD extends LibraryItem{
    private int daysBorrowed;
    public DVD(String title,int daysBorrowed){
        super(title);
        this.daysBorrowed =daysBorrowed;
    }
    @Override
    public double borrowFee(){
        return daysBorrowed * 3;
    }   
}

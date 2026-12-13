//ProductReports.java
import java.time.*;
public class ProductReports extends Report{ 
    private String mostOrdered;
    private int itemStockLevel;
    private  Duration orderDuration;
    
    public ProductReports(LocalDateTime startTime,LocalDateTime endTime,
            String mostOrdered,int itemStockLevel)
        {super(startTime,endTime);  
        this.orderDuration=Duration.between(startTime, endTime);
        this.mostOrdered=mostOrdered;
        this.itemStockLevel=itemStockLevel;}
    
    public Duration getorderDuration(){return orderDuration;}
    public String getmostOrdered(){return mostOrdered;}
    public int getitemStockLevel(){return itemStockLevel;}
    
   public void setorderDuration(Duration orderDuration){
        this.orderDuration=orderDuration;}
public void setitemStockLevel(int itemStockLevel){
     this.itemStockLevel=itemStockLevel;}
public void setmostOrdered(String mostOrdered){
     this.mostOrdered=mostOrdered;}}

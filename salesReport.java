//salesReport.java
import java.time.*;
public class salesReport extends Report{
        private  Duration SalesDuration;
        private float totalSales;
         
   public salesReport(LocalDateTime startTime, LocalDateTime endTime,float totalSales)
        {super(startTime,endTime);
        this.SalesDuration=Duration.between(startTime, endTime);
        this.totalSales=totalSales;}
   
  public Duration getSalesDuration(){return SalesDuration;}
  public float gettotalSales(){return totalSales;}
  
public void setSalesDuration(Duration SalesDuration){
        this.SalesDuration=SalesDuration;}
 public void settotalSales(float totalSales){
     this.totalSales=totalSales;} }

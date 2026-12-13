//orderReports.java
import java.time.*;
public class orderReports extends Report {
    private  Duration OrderDuration;
    private  int customer_id;
    private  boolean orderStatus;
    
   public orderReports(LocalDateTime startTime, LocalDateTime endTime,int customer_id,
        boolean orderStatus){super(startTime,endTime);
        this.OrderDuration=Duration.between(startTime, endTime);
        this.customer_id=customer_id;
        this.orderStatus=orderStatus;}
   
    public Duration getOrderDuration(){return OrderDuration;}
    public int getCustomer_id(){return customer_id;}
    public  boolean getorderStatus(){return orderStatus;}
    
public void setOrderDuration(Duration OrderDuration){
        this.OrderDuration=OrderDuration;}
 public void setcustomer_id(int customer_id){
     this. customer_id=customer_id;}
 public void setorderStatus(boolean orderStatus){
     this.orderStatus=orderStatus;} }

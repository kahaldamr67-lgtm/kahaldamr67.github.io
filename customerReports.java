//customerReports.java
import java.time.*;//customer order history
public class customerReports extends Report{
    private  Duration orderHistory;
    private int order_id;
    private int Cust_id;
    
    public customerReports(LocalDateTime startTime,LocalDateTime endTime,
            int order_id,int Cust_id)
        {super(startTime,endTime);
        this.orderHistory=Duration.between(startTime, endTime);
        this.order_id=order_id;
        this.Cust_id=Cust_id;}
    
    public Duration getorderHistory(){return orderHistory;}
    public int getorder_id(){return order_id;}
    public int Cust_id(){return Cust_id;}
    
   public void setorderHistory(Duration orderHistory){
     this.orderHistory=orderHistory;}
   public void setorder_id(int order_id){
     this.order_id=order_id;}
   public void setCust_id(int Cust_id){
     this.Cust_id=Cust_id;}}

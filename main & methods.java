//The main &its methods.java:
import java.util.*;
import java.time.*;
public class NewClass1 {
        //Admin generates reports on orders by date,customer,status
        public static void orderReports(LocalDateTime x,LocalDateTime y,int customer_id,boolean status){ 
        Duration d=Duration.between(x, y);
        int orders=3;
        if(d.isZero()){System.out.println("The inputs are equal!");}
        else if(d.isNegative()){System.out.println("The inputs are inverted!");}
        else if(status){System.out.println("The customer with id:"+customer_id+"has "+orders+".");}
        else System.out.println("Failed or cancelled Order!");}
        ////////////////////////////////////////
        //Admin calculates total sales for selected time
        public static void totalSales(LocalDateTime x,LocalDateTime y){ 
        Duration d=Duration.between(x, y);
        double totSales=10.4;
        if(d.isZero()){System.out.println("The inputs are equal!");}
        else if(d.isNegative()){System.out.println("The inputs are inverted!");}
        else{System.out.println("Thetotal sales from:"+x+"to"+y+"is:"+totSales);}}
        
        ////////////////////////////////////////
        //Admin Shows the most ordered item till now
        public static void mostOrdered(LocalDateTime x){ 
        LocalDateTime y=LocalDateTime.of(2026,12,16,10,48);
        Duration d=Duration.between(x, y);
        String item_name="Nike Air Max";
        if(d.isZero()){System.out.println("The inputs are equal!");}
        else if(d.isNegative()){System.out.println("The inputs are inverted!");}
        else{System.out.println("Themost ordered item is:"+item_name);}}

        ////////////////////////////////////////
        //Admin Shows current stock level
        public static void stockLevel(LocalDateTime x){
        LocalDateTime y=LocalDateTime.of(2026,12,16,10,48);    
        Duration d=Duration.between(x, y);
        int stock_level=10;
        if(d.isZero()){System.out.println("The inputs are equal!");}
        else if(d.isNegative()){System.out.println("The inputs are inverted!");}
        else{System.out.println("The stock level is:"+stock_level);}}
        
        ////////////////////////////////////////
        //Admin Shows order history by customer id for a selected time
        public static void orderHistory(LocalDateTime x,LocalDateTime y,int Customer_id){
        Duration d=Duration.between(x, y);
        Customer_id=7;
        int orders_number=8;
        if(d.isZero()){System.out.println("The inputs are equal!");}
        else if(d.isNegative()){System.out.println("The inputs are inverted!");}
        else{System.out.println("The order history for customer with id:"+Customer_id+"is:"+orders_number+"orders");}}

public static void main(String[] args){
        Scanner input=new Scanner (System.in);
        LocalDateTime startdate=LocalDateTime.of(2011,1,1,19,48);//2011/1/1-19:48
        LocalDateTime enddate=LocalDateTime.of(2011,3,1,19,48);
        Report report1=new Report(startdate,enddate);
        customerReports custRep1=new customerReports(startdate,enddate,65,3);
        ProductReports prod1=new ProductReports(startdate,enddate,"Nike Air Max",15);
        salesReport slrep1=new salesReport(startdate,enddate, (float) 19.65);
        orderReports ordrep1=new orderReports(startdate,enddate,15,true);
        System.out.println("Welcome to Java!");
        orderReports(startdate,enddate,6,true);
        totalSales(startdate,enddate);
        mostOrdered(startdate);
        stockLevel(startdate);
        orderHistory(startdate,enddate,4);}}

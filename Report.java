//Report.java ---the parent class
import java.time.*;
public class Report { //The Parent Class
    LocalDateTime startTime;//private
    LocalDateTime endTime;//private

public Report(LocalDateTime startTime,LocalDateTime endTime){
  this.startTime=startTime;
  this.startTime=startTime;}

    Report() {   throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates. }

public LocalDateTime getstartTime(){return startTime;}
public LocalDateTime getendTime(){return endTime;}

public void setstartTime(LocalDateTime startTime){this.startTime=startTime;}
public void setendTime(LocalDateTime endTime){this.endTime=endTime;}}

package Package.Payment;
import Package.Booking.*;
import Package.Flight.*;
import Package.Passenger.*;
import java.util.*;


public class Payment {
	int paymentID;
	double amount;
	String status;
	String paymentMode;
	
	Payment(int paymentID, double amount ,String status,String paymentMode)
	{
		
		this.paymentID=paymentID;
		this.amount=amount;
		this.status=status;
		this.paymentMode=paymentMode;
	}
	public String getStatus()
	{
		return status;
	}
	public void paymentInfo()
	{
		System.out.println("Payment ID:-"+paymentID+", amount:-"+ amount+",status:-"+status+", PaymentMode"+paymentMode);
	}
	

}

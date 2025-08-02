package nceh.cms;

import java.util.*;

public class CustomerImpl implements custServices {

	static List<Customer> clist = new ArrayList();

	public static void main(String[] args) {

		CustomerImpl cpl = new CustomerImpl();
		cpl.addCust();
		cpl.display();
		Customer c1 = cpl.custSearch(0);
if(c1!=null)
{
System.out.println(c1);
}
else
	System.out.println("Customer not found");

	}

	@Override
	public void addCust() {
		Customer c1 = new Customer(1,"mokshith","ckm","xyz","m2@gmail.com",98356271);
		clist.add(c1);

	}

	@Override
	public Customer custSearch(int cId) {
		for(Customer c:clist) 
		{
			if(c.getCustId()==cId)
				return c;
		}                 

		return null;
	}

	@Override
	public void display() {
		System.out.println(clist);

	}

}
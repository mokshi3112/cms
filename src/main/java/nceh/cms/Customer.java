package nceh.cms;

public class Customer {
private int custId;
private String custName;
private String custPlace;
private String cusrAdress;
private String custEmail;
private long custContact;
public Customer(int custId, String custName, String custPlace, String cusrAdress, String custEmail,
		long custContact) {
	super();
	this.custId = custId;
	this.custName = custName;
	this.custPlace = custPlace;
	this.cusrAdress = cusrAdress;
	this.custEmail = custEmail;
	this.custContact = custContact;
}
@Override
public String toString() {
	return "Customer [custId=" + custId + ", custName=" + custName + ", custPlace=" + custPlace + ", cusrAdress="
			+ cusrAdress + ", custEmail=" + custEmail + ", custContact=" + custContact + "]";
}
public int getCustId() {
	return custId;
}
public void setCustId(int custId) {
	this.custId = custId;
}
public String getCustName() {
	return custName;
}
public void setCustName(String custName) {
	this.custName = custName;
}
public String getCustPlace() {
	return custPlace;
}
public void setCustPlace(String custPlace) {
	this.custPlace = custPlace;
}
public String getCusrAdress() {
	return cusrAdress;
}
public void setCusrAdress(String cusrAdress) {
	this.cusrAdress = cusrAdress;
}
public String getCustEmail() {
	return custEmail;
}
public void setCustEmail(String custEmail) {
	this.custEmail = custEmail;
}
public long getCustContact() {
	return custContact;
}
public void setCustContact(long custContact) {
	this.custContact = custContact;
}



}
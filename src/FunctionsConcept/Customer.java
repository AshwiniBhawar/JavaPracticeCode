package FunctionsConcept;

import java.util.ArrayList;

public class Customer {
	
	public ArrayList<String> getProductList(String name) {
		System.out.println("getting the product list for customers: "+ name);
		ArrayList<String> productList= new ArrayList<String>();	//pc=0(size()); vc=10;
		
		if(name.toLowerCase().equals("ramya")) {
			productList.add("imac");
			productList.add("Macbook pro");
			productList.add("ipad");
		}
		
		else if(name.toLowerCase().equals("kiran")) {
			productList.add("samsung galaxy");
			productList.add("samsung tablet");
			productList.add("android charger");
		}
		else if(name.toLowerCase().equals("ash")) {
			productList.add("Airtel sim");
		}
		else{
			System.out.println("customer not found");
			}
		return productList;
	}

	public static void main(String[] args) {
		Customer cus= new Customer();
		ArrayList<String> products=cus.getProductList("ramya");
		System.out.println("size of products is: "+products.size());
		System.out.println(products);
		

	}

}

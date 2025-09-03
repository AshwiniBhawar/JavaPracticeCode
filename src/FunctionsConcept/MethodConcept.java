package FunctionsConcept;

import java.util.Arrays;

public class MethodConcept {

	//can not create a function inside another function
	//but I can call a function from another function
	//no concept of nested function
	//functions are parallel to each other
	//a function can return only one entity/value at a time
	
	public void test() {
		
	}
	public void name() {
		
	}
	public int calculateSalary(int baseSalary, int bonus, int tax, boolean isApplicable, int performanceBonus) {
		int finalSalary= baseSalary+bonus-tax;
		
		if(isApplicable) {
			finalSalary=finalSalary+performanceBonus;
		}
		return finalSalary;
	}
	
	public String[] getProductList() {
		String[] productList={"mac","ipad","tablet","sim"};
		return productList;
	}
	
	
	public static void main(String[] args) {
		MethodConcept obj= new MethodConcept();
		int salary1=obj.calculateSalary(20000, 5000, 700, true, 2500);
		System.out.println("Salary with performance bonus is:"+salary1);
		
		int salary2=obj.calculateSalary(20000, 5000, 700, false, 2500);
		System.out.println("Salary without performance bonus is:"+ salary2);
		
		System.out.println("---------------------");
		
		String[] list=obj.getProductList();
		System.out.println(Arrays.toString(list));
		System.out.println("size of product list is: " +list.length);
	}

}

package ClassConcept;

public class Page {
	
	String title;
	String partialUrl;
	static String baseUrl;						//common property but value can be changed
	int loadingTime;
	static final String logo="nal.lang";		//common property which has common value throughout pages
	static final String footer="help";
	
	public static void main(String[] args) {
		int bill=200;
		final int days=7;
		Page p1= new Page();		//local ref variable
		
		Page.baseUrl="https://www.abc.com";
		System.out.println(Page.baseUrl);
		
		//qa
		Page.baseUrl="https://www.qa.abc.com";
		System.out.println(Page.baseUrl);
		
		//stage
		Page.baseUrl="https://www.stage.abc.com";
		System.out.println(Page.baseUrl);
		
		//uat
		Page.baseUrl="https://www.uat.abc.com";
		System.out.println(Page.baseUrl);
		
		//oms
		Page.baseUrl="https://www.oms.com";
		System.out.println(Page.baseUrl);

		//Upto jdk1.7--permanent generation -- Static memory(size is fixed)
		//jdk8 or + --MetaSpace-- Dynamic memory(size will be increased automatically)
	}

}

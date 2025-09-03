package FunctionsConcept;

public class Browser {

	//AC:
	//WAF:
	//name:launchBrowser
	//input para: String browserName
	//logic: launch the browser
	//return: boolean:true
	//if browser is not found: return false
	
	public boolean launchBrowser(String browserName) {		//parameter
		System.out.println("trying to launch browser: "+browserName);
		boolean isLaunched= true;
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("chrome is launched");
			break;
		case "firefox":
			System.out.println("firefox is launched");
			break;
		case "edge":
			System.out.println("edge is launched");
			break;
		case "safari":
			System.out.println("safari is launched");
			break;
		
		default:
			System.out.println("browser is not found..please pass the right browser");
			isLaunched=false;
			break;
		}
		return isLaunched;
	}
	
	public boolean launchMyBrowser(String browserName) {		//parameter
		System.out.println("trying to launch browser: "+browserName);
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("chrome is launched");
			return true;
			//break;											//unreachable code-return and break can't be together								
		case "firefox":
			System.out.println("firefox is launched");
			return true;
		case "edge":
			System.out.println("edge is launched");
			return true;
		case "safari":
			System.out.println("safari is launched");
			return true;
		
		default:
			System.out.println("browser is not found..please pass the right browser");
			return false;
		}
		
	}
	
	public static void main(String[] args) {
	
		Browser b= new Browser();
		boolean flag1=b.launchBrowser("chrome");	//argument- call by value
		System.out.println(flag1);
		if(flag1) {
			System.out.println("enter the app url....");
		}
		System.out.println("--------------------");
		
		boolean flag2=b.launchMyBrowser("chrome");
		System.out.println(flag2);
		if(flag2) {
			System.out.println("enter the app url....");
		}
	}

}

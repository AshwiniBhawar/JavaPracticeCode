package OOP_Encapsulation;

public class Brower {
	public void launchBrowser() {
		System.out.println("launchBrowser");
		checkBrowserVersion();
		checkOSCompatible();
		checkRamSize();
		checkUpgrade();
	}
	
	private void checkBrowserVersion() {
		System.out.println("checkBrowserVersion");
	}
	private void checkOSCompatible() {
		System.out.println("checkOSCompatible");
	}
	private void checkRamSize() {
		System.out.println("checkRamSize");
	}
	private void checkUpgrade() {
		System.out.println("checkUpgrade");
	}
	
}

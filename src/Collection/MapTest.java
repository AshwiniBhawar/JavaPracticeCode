package Collection;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class MapTest {

	public static void main(String[] args) {
		LinkedHashMap ma= new LinkedHashMap();
		ma.put("test",1);
		ma.put(null, 2);
		ma.put("best", 3);
		System.out.println(ma);
	}
	
}

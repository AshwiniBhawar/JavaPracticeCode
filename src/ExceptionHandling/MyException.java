package ExceptionHandling;

import java.io.IOException;

public class MyException extends RuntimeException{
	
	public MyException(String mesg) {
		super(mesg);
	}

}
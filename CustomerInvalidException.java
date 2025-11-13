package exceptions;

public class CustomerInvalidException extends RuntimeException
{
	private String exceptionmsg;
	public CustomerInvalidException() {}
	
	public String getExceptionmsg() {
		return exceptionmsg;
	}

	public void setExceptionmsg(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}

	public CustomerInvalidException(String exceptionmsg) {
		super();
		this.exceptionmsg = exceptionmsg;
	}

	public String toString()
	{
		return "CustomerInvalidException[exceptionmsg="+ exceptionmsg +"]" ;
	}
	
}

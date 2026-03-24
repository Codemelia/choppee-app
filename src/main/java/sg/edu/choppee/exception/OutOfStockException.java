package sg.edu.choppee.exception;

public class OutOfStockException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5827473019735149560L;

	public OutOfStockException(String cMain, String name) {
		super(String.format("%s is out of stock for %s", cMain, name));
	}
	
}

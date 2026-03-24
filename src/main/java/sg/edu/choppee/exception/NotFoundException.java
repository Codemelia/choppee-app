package sg.edu.choppee.exception;

public class NotFoundException extends RuntimeException {

	private static final long serialVersionUID = -2206467663680549390L;

	public NotFoundException(String cMain, String cRel, Long id) {
		super(String.format("%s not found for %s %d", cMain, cRel, id));
	}
	
}

package rs.ac.singidunum.muzickaskola.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -2983182564165886438L;

	public ResourceNotFoundException(String message) {
        super(message);
    }
}
package tn.esprit.fraj.WebController.exception;

// Regle metier violee (ex. immatriculation deja utilisee) -> 409
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}

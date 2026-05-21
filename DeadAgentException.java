// Custom Exception untuk agen yang mati
public class DeadAgentException extends Exception {

    // Constructor dengan parameter pesan error
    public DeadAgentException(String message) {
        super(message);
    }
}

package main.exceptions;

public class UserConflictException extends RuntimeException {
    public UserConflictException() {
        super("Já existe um usuário com as mesmas credenciais");
    }
}

package main.exceptions;

public class CompanyConflictException extends RuntimeException {
  public CompanyConflictException() {
    super("Já existe uma empresa com as mesmas credenciais");
  }
}

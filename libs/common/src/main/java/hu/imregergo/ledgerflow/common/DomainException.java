package hu.imregergo.ledgerflow.common;

public abstract class DomainException extends RuntimeException {
    public DomainException() {
        super(null, null);
    }
}

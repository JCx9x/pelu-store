package com.pelustore.common.domain.exception;

public class EntityNotFoundException extends DomainException {

    public EntityNotFoundException(String entity, Object id) {
        super(entity + " no encontrado con id: " + id);
    }

    public EntityNotFoundException(String message) {
        super(message);
    }
}

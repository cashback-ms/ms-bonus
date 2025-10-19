package com.company.msbonuscalculate.exception;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Getter
@ToString(callSuper = true)
@FieldDefaults(makeFinal = true,level = PRIVATE)
public class RemoteServiceUnavailableException extends RuntimeException {
      String rawBody;
      Integer status;

    public RemoteServiceUnavailableException(String message, Integer status, String rawBody) {
        super(message);
        this.status = status;
        this.rawBody = rawBody;
    }
}

package com.company.msbonuscalculate.exception;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Getter
@ToString(callSuper = true)
@FieldDefaults(makeFinal = true,level = PRIVATE)
public class RemoteServiceException extends RuntimeException {

      Integer status;
      String error;
      String rawBody;

    public RemoteServiceException(String message, Integer status, String error, String rawBody) {
        super(message);
        this.status = status;
        this.error = error;
        this.rawBody = rawBody;
    }
}

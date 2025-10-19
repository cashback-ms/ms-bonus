package com.company.msbonuscalculate.client.decoder;

import com.company.common.exception.AlreadyExist;
import com.company.common.exception.ErrorResponse;
import com.company.common.exception.NotFoundException;
import com.company.msbonuscalculate.exception.RemoteServiceException;
import com.company.msbonuscalculate.exception.RemoteServiceUnavailableException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

import static java.nio.charset.StandardCharsets.UTF_8;
import static lombok.AccessLevel.PRIVATE;

@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class CustomFeignErrorDecoder implements ErrorDecoder {
    ObjectMapper mapper;

    @Override
    public Exception decode(String methodKey, Response response) {

        String rawBody = extractBody(response);
        int status = response.status();

        log.warn("Feign error at {} | status={} | body={}", methodKey, status, rawBody);

        ErrorResponse parsed = tryParseError(rawBody, status);

        return mapByStatus(parsed, rawBody);
    }

    private Exception mapByStatus(ErrorResponse err, String rawBody) {
        int status = err.getStatus();

        return switch (status) {

            case 404 -> new NotFoundException(err.getMessage());

            case 409 -> new AlreadyExist(err.getMessage());

            case 400, 422 -> new RemoteServiceException(
                    err.getMessage(),
                    status,
                    err.getError(),
                    rawBody
            );

            default -> {
                if (status >= 500) {
                    yield new RemoteServiceUnavailableException(
                            err.getMessage(),
                            status,
                            rawBody
                    );
                }
                yield new RemoteServiceException(
                        err.getMessage(),
                        status,
                        err.getError(),
                        rawBody
                );
            }
        };
    }

    private String extractBody(Response response) {
        try {
            if (response.body() == null) return "no-body";
            try (InputStream is = response.body().asInputStream()) {
                return new String(is.readAllBytes(), UTF_8);
            }
        } catch (IOException e) {
            return "unreadable-body";
        }
    }

    private ErrorResponse tryParseError(String body, int status) {
        try {
            return mapper.readValue(body, ErrorResponse.class);
        } catch (Exception e) {
            return ErrorResponse.builder()
                    .status(status)
                    .error("REMOTE_SERVICE_ERROR")
                    .message(body)
                    .build();
        }
    }
}


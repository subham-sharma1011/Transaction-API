package com.payment.exception;

import io.micronaut.context.annotation.Requires;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;

@Produces
@Singleton
@Requires(classes = { IllegalArgumentException.class, ExceptionHandler.class })
public class GlobalExceptionHandler implements ExceptionHandler<IllegalArgumentException, HttpResponse<?>> {

    @Override
    public HttpResponse<?> handle(HttpRequest request, IllegalArgumentException exception) {
        return HttpResponse.badRequest(exception.getMessage());
    }
}

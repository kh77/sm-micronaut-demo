package com.sm.api.handler;


import static com.sm.constant.FilterConstant.CORRELATION_ID;

import com.sm.exception.InvalidCustomException;
import com.sm.model.CustomError;
import io.micronaut.context.annotation.Requires;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;
import org.slf4j.MDC;

@Singleton
@Produces
@Requires(classes = {InvalidCustomException.class, ExceptionHandler.class})
public class InvalidCustomExceptionHandler
  implements ExceptionHandler<InvalidCustomException, HttpResponse<CustomError>> {

  @Override
  public HttpResponse<CustomError> handle(
    HttpRequest request,
    InvalidCustomException exception) {

    CustomError response = new CustomError(
      HttpStatus.BAD_REQUEST.getCode(),
      HttpStatus.BAD_REQUEST.getReason(),
      exception.getMessage(),
      request.getPath(),
      MDC.get(CORRELATION_ID)
    );

    return HttpResponse.badRequest(response);
  }
}

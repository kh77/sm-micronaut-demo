package com.sm.api.handler;

import static com.sm.constant.FilterConstant.CORRELATION_ID;

import com.sm.model.CustomError;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;
import org.slf4j.MDC;

@Singleton
@Produces
public class DefaultExceptionHandler
  implements ExceptionHandler<Exception, HttpResponse<CustomError>> {

  @Override
  public HttpResponse<CustomError> handle(
    HttpRequest request,
    Exception ex) {

    CustomError error = new CustomError(
      HttpStatus.INTERNAL_SERVER_ERROR.getCode(),
      "INTERNAL_ERROR",
      "Unexpected error occurred",
      request.getPath(),
      MDC.get(CORRELATION_ID)
    );

    return HttpResponse.serverError(error);
  }
}

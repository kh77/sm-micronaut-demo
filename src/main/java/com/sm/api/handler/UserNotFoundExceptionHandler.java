package com.sm.api.handler;

import static com.sm.constant.FilterConstant.CORRELATION_ID;

import com.sm.exception.UserNotFoundException;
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
public class UserNotFoundExceptionHandler
  implements ExceptionHandler<UserNotFoundException, HttpResponse<CustomError>> {

  @Override
  public HttpResponse<CustomError> handle(
    HttpRequest request,
    UserNotFoundException ex) {

    CustomError error = new CustomError(
      HttpStatus.NOT_FOUND.getCode(),
      "USER_NOT_FOUND",
      ex.getMessage(),
      request.getPath(),
      MDC.get(CORRELATION_ID)
    );

    return HttpResponse.notFound(error);
  }
}

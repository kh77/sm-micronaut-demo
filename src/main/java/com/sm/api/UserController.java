package com.sm.api;

import static com.sm.constant.UserAttribute.LANGUAGE;
import static com.sm.constant.UserAttribute.USER_FULL_NAME;

import java.security.Principal;
import java.util.Map;

import com.sm.exception.InvalidCustomException;
import com.sm.service.UserService;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.rules.SecurityRule;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Secured(SecurityRule.IS_AUTHENTICATED)
@Controller("/users")
@RequiredArgsConstructor
public class UserController {

  private static final Logger LOG = LoggerFactory.getLogger(UserController.class);
  private final UserService userService;

  @Get("/status")
  public Map<String, Object> status(Principal principal) {
    Authentication details = (Authentication) principal;
    LOG.info("User Details: {}", details.getAttributes());
    return Map.of("name" , details.getName(),
                  "user_full_name" , details.getAttributes().get(USER_FULL_NAME),
                  "lang" , details.getAttributes().get(LANGUAGE));

  }

  @Get("/custom-exception")
  public void getCustomException() {
    throw new InvalidCustomException("Custom Exception");
  }

  @Get("/count")
  public long getUserCount() {
    return userService.countUser();
  }
}

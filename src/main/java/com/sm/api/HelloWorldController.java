package com.sm.api;

import com.sm.service.HelloWorldService;
import com.sm.config.HelloWorldConfig;
import io.micronaut.context.annotation.Property;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.rules.SecurityRule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Secured(SecurityRule.IS_ANONYMOUS)
@Controller("/hello")
public class HelloWorldController {

  private static final Logger logger = LoggerFactory.getLogger(HelloWorldController.class);

  private final HelloWorldService service;
  private final String smAppConfig ;
  private final HelloWorldConfig translationConfig;

  public HelloWorldController(HelloWorldService service,
                              @Property(name = "sm.app.message") String smAppConfig,
                              HelloWorldConfig translationConfig) {
    this.service = service;
    this.smAppConfig = smAppConfig;
    this.translationConfig = translationConfig;
  }

  @Get(produces = MediaType.TEXT_PLAIN)
  public String helloWorld() {
    return service.helloFromService();
  }

  @Get(uri = "/config", produces = MediaType.TEXT_PLAIN)
  public String helloConfig() {
    logger.info("Return Hello From Config Message: {}", smAppConfig);
    return smAppConfig;
  }

  @Get(uri = "/translation", produces = MediaType.APPLICATION_JSON)
  public HelloWorldConfig helloTranslation() {
    return translationConfig;
  }

}

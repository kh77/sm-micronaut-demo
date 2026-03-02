package com.sm.config;

import io.micronaut.context.annotation.ConfigurationProperties;

import javax.validation.constraints.NotBlank;

@ConfigurationProperties("sm.app.info")
public interface HelloWorldConfig {

  @NotBlank
  String getDetails();

  @NotBlank
  String getVersion();

}

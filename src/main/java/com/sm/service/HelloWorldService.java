package com.sm.service;

import io.micronaut.context.annotation.Primary;
import jakarta.inject.Singleton;


@Singleton
public class HelloWorldService  {


  public String helloFromService() {
    return "Hello from Service!";
  }

}

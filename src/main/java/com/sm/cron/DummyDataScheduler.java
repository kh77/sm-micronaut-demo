package com.sm.cron;

import io.micronaut.scheduling.annotation.Scheduled;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class DummyDataScheduler {

  private static final Logger LOG = LoggerFactory.getLogger(DummyDataScheduler.class);

  @Scheduled(fixedDelay = "10s")
  void log() {
    LOG.info("DummyDataScheduler running");
  }
}

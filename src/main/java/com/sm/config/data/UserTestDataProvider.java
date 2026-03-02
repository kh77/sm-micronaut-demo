package com.sm.config.data;

import com.sm.persistence.UserEntity;
import com.sm.persistence.repo.UserRepository;
import io.micronaut.context.event.StartupEvent;
import io.micronaut.runtime.event.annotation.EventListener;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class UserTestDataProvider {

  private static final Logger LOG = LoggerFactory.getLogger(UserTestDataProvider.class);
  private final UserRepository userRepository;

  public UserTestDataProvider(final UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @EventListener
  public void init(StartupEvent event) {
    if (userRepository.count() == 0) {


      userRepository.save(UserEntity.builder().email("hello@sm.com").password("hello")
                            .fullName("hello world").build());

      userRepository.save(UserEntity.builder().email("john@sm.com").password("john")
                            .fullName("mark john").build());

      LOG.debug("Count user {}", userRepository.count());
    }
  }
}

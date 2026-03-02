package com.sm.service;

import com.sm.config.UserAuthenticationProvider;
import com.sm.persistence.repo.UserRepository;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Singleton
public class UserService {
  private static final Logger logger = LoggerFactory.getLogger(UserService.class);
  private final UserRepository userRepository;

  public UserService(final UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public long countUser() {
    return userRepository.count();
  }

}

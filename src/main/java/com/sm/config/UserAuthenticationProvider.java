package com.sm.config;

import static com.sm.constant.UserAttribute.LANGUAGE;
import static com.sm.constant.UserAttribute.USER_FULL_NAME;

import java.util.Collections;
import java.util.HashMap;
import java.util.Optional;

import com.sm.persistence.UserEntity;
import com.sm.persistence.repo.UserRepository;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.HttpRequest;
import io.micronaut.security.authentication.AuthenticationException;
import io.micronaut.security.authentication.AuthenticationFailed;
import io.micronaut.security.authentication.AuthenticationProvider;
import io.micronaut.security.authentication.AuthenticationRequest;
import io.micronaut.security.authentication.AuthenticationResponse;
import io.reactivex.rxjava3.core.BackpressureStrategy;
import io.reactivex.rxjava3.core.Flowable;
import jakarta.inject.Singleton;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class UserAuthenticationProvider implements AuthenticationProvider {

  private static final Logger logger = LoggerFactory.getLogger(UserAuthenticationProvider.class);
  private final UserRepository userRepository;

  public UserAuthenticationProvider(final UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public Publisher<AuthenticationResponse> authenticate(
    @Nullable final HttpRequest<?> httpRequest,
    final AuthenticationRequest<?, ?> authenticationRequest) {

    return Flowable.create(emitter -> {
      final String identity = (String) authenticationRequest.getIdentity();

      final Optional<UserEntity> userExist = userRepository.findByEmail(identity);

      if (userExist.isPresent()) {

        final String secret = (String) authenticationRequest.getSecret();

        if (userExist.get().getPassword().equals(secret)) {

          final HashMap<String, Object> attributes = new HashMap<>();
          attributes.put(USER_FULL_NAME, userExist.get().getFullName());
          attributes.put(LANGUAGE, "en");

          var userDetails = AuthenticationResponse.success(
            identity,
            Collections.singletonList("ROLE_USER"),
            attributes
          );
          emitter.onNext(userDetails);
          emitter.onComplete();
          logger.info("user login");
          return;
        }
      }
      logger.error("user login failed");
      emitter.onError(new AuthenticationException(new AuthenticationFailed("Wrong username or password")));
    }, BackpressureStrategy.ERROR);
  }
}

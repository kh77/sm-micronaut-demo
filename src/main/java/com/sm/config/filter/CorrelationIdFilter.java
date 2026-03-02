package com.sm.config.filter;

import java.time.LocalDateTime;
import java.util.UUID;

import io.micronaut.core.order.Ordered;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.MutableHttpResponse;
import io.micronaut.http.annotation.Filter;
import io.micronaut.http.filter.HttpServerFilter;
import io.micronaut.http.filter.ServerFilterChain;
import io.reactivex.rxjava3.core.Flowable;
import jakarta.inject.Singleton;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

@Singleton
@Filter("/**")
public class CorrelationIdFilter implements HttpServerFilter, Ordered {

  private static final Logger LOG = LoggerFactory.getLogger(CorrelationIdFilter.class);
  public static final String CORRELATION_ID = "X-Correlation-Id";

  @Override
  public Publisher<MutableHttpResponse<?>> doFilter(HttpRequest<?> request,
                                                    ServerFilterChain chain) {

    String correlationId = request.getHeaders()
      .get(CORRELATION_ID, String.class)
      .orElse(UUID.randomUUID().toString());

    MDC.put(CORRELATION_ID, correlationId);
    LOG.info(String.format("Request Path %s , correlation-id %s", request.getPath(), correlationId));

    return Flowable.fromPublisher(chain.proceed(request))
      .doFinally(() -> {
        LOG.info(String.format("Request Path %s , request-time %s", request.getPath(), LocalDateTime.now()));
        MDC.remove(CORRELATION_ID);
      });
  }

  @Override
  public int getOrder() {
    return Ordered.HIGHEST_PRECEDENCE;
  }
}

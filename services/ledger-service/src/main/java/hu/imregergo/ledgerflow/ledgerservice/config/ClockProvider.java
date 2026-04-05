package hu.imregergo.ledgerflow.ledgerservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;

import java.time.Clock;

@Configuration
public class ClockProvider {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}

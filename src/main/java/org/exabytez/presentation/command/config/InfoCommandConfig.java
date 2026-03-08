package org.exabytez.presentation.command.config;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.shell.command.CommandRegistration;


@Configuration
public class InfoCommandConfig {
    Logger logger = LoggerFactory.getLogger(InfoCommandConfig.class);

    @Bean
    CommandRegistration infoCommand() {
        return CommandRegistration.builder().command("info")
                .description("Give information about application")
                .withTarget()
                .   function(ctx -> "Welcome to CLI application")
                .   and()
                .build();
    }
}
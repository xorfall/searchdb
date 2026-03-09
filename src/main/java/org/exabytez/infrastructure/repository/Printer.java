package org.exabytez.infrastructure.repository;

import org.exabytez.model.Token;
import org.exabytez.model.port.TokenReposityory;
import org.springframework.stereotype.Component;

@Component
public class Printer implements TokenReposityory {

    @Override
    public void save(Token token) {
        System.out.println("Token: " + token.toString());
    }
}

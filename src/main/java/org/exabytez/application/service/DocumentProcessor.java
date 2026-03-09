package org.exabytez.application.service;

import org.exabytez.application.usecase.DocumentProcessUseCase;
import org.exabytez.model.Analyzer;
import org.exabytez.model.port.TokenReposityory;
import org.springframework.stereotype.Service;

@Service
public class DocumentProcessor implements DocumentProcessUseCase {
    Analyzer analyzer;
    TokenReposityory repository;

    public DocumentProcessor(Analyzer analyzer, TokenReposityory repository) {
        this.analyzer = analyzer;
        this.repository = repository;
    }

    @Override
    public void process(String text) throws RuntimeException {
        try {
            var stream = analyzer.analyze(text);

            while(stream.nextToken()) {
                repository.save(stream.getToken());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

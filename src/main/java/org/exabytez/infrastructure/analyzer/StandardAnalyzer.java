package org.exabytez.infrastructure.analyzer;

import org.exabytez.infrastructure.Tokenizer.WhitespaceTokenizer;
import org.exabytez.model.Analyzer;
import org.springframework.stereotype.Component;

@Component
public class StandardAnalyzer extends Analyzer {

    @Override
    public TokenStreamComponents createComponents() {
        var tokenizer = new WhitespaceTokenizer();
        return new TokenStreamComponents(tokenizer);
    }
}

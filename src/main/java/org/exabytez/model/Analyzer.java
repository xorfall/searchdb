package org.exabytez.model;

import java.io.StringReader;

public abstract class Analyzer {
    ThreadLocal<TokenStreamComponents> tsComponents = ThreadLocal.withInitial(this::createComponents);

    public Analyzer() {

    }

    public void resetState() {
        tsComponents.remove();
    }

    public TokenStream analyze(String text) {
        var components = tsComponents.get();

        components.source.setReader(new StringReader(text));
        components.sink.resetState();

        return components.sink;
    }

    public abstract TokenStreamComponents createComponents();

    public class TokenStreamComponents{
        TokenStream sink;
        Tokenizer source;

        public TokenStreamComponents(Tokenizer source, TokenStream sink){
            this.sink = sink;
            this.source = source;
        }

        public TokenStreamComponents(Tokenizer source){
            this.sink = source;
            this.source = source;
        }
    }
}

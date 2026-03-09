package org.exabytez.model;

import java.io.IOException;
import java.io.Reader;

public abstract class Tokenizer implements TokenStream {
    protected Reader reader;
    protected Token token;

    public void setReader(Reader reader){
        this.reader = reader;
    }

    @Override
    public void resetState() {
        try {
            reader.reset();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void close() throws IOException {
        reader.close();
    }
}

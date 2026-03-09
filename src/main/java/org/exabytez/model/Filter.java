package org.exabytez.model;

import org.exabytez.model.Token;

public abstract class Filter implements TokenStream {
    TokenStream stream;

    Filter(TokenStream stream){
        this.stream = stream;
    }

    @Override
    public boolean nextToken() {
        return stream.nextToken();
    }

    @Override
    public Token getToken() {
        return stream.getToken();
    }

    @Override
    public void resetState(){
        stream.resetState();
    }
}

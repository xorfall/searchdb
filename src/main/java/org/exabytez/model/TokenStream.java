package org.exabytez.model;

import java.io.Closeable;

public interface TokenStream extends Closeable {

    boolean nextToken();
    Token getToken();
    void resetState();
}

package org.exabytez.infrastructure.Tokenizer;

import org.exabytez.model.Token;
import org.exabytez.model.Tokenizer;

import java.io.IOException;

/**
 * A tokenizer that splits text on whitespace characters.
 * Each contiguous sequence of non-whitespace characters becomes a token.
 */
public class WhitespaceTokenizer extends Tokenizer {

    private static final int BUFFER_SIZE = 4096;

    private final char[] buffer = new char[BUFFER_SIZE];
    private int bufferLength = 0;
    private int bufferPosition = 0;
    private long currentOffset = 0;
    private boolean endOfStream = false;

    @Override
    public boolean nextToken() {
        if (endOfStream && bufferPosition >= bufferLength) {
            token = new Token("", 1, currentOffset, currentOffset, Token.Type.EOF);
            return false;
        }

        var tokenText = new StringBuilder();
        long startOffset = currentOffset;

        try {
            // Skip leading whitespace
            skipWhitespace();

            if (endOfStream && bufferPosition >= bufferLength) {
                token = new Token("", 1, currentOffset, currentOffset, Token.Type.EOF);
                return false;
            }

            startOffset = currentOffset;

            // Read non-whitespace characters
            while (true) {
                if (bufferPosition >= bufferLength) {
                    if (!fillBuffer()) {
                        break;
                    }
                }

                char c = buffer[bufferPosition];
                if (Character.isWhitespace(c)) {
                    break;
                }

                tokenText.append(c);
                bufferPosition++;
                currentOffset++;
            }

        } catch (IOException e) {
            throw new RuntimeException("Error reading from input", e);
        }

        if (tokenText.isEmpty()) {
            token = new Token("", 1, currentOffset, currentOffset, Token.Type.EOF);
            return false;
        }

        token = new Token(
                tokenText.toString(),
                1,
                startOffset,
                currentOffset,
                Token.Type.WORD
        );

        return true;
    }

    @Override
    public Token getToken() {
        return token;
    }

    private void skipWhitespace() throws IOException {
        while (true) {
            if (bufferPosition >= bufferLength) {
                if (!fillBuffer()) {
                    return;
                }
            }

            char c = buffer[bufferPosition];
            if (!Character.isWhitespace(c)) {
                return;
            }

            bufferPosition++;
            currentOffset++;
        }
    }

    private boolean fillBuffer() throws IOException {
        bufferLength = reader.read(buffer);
        bufferPosition = 0;

        if (bufferLength == -1) {
            endOfStream = true;
            bufferLength = 0;
            return false;
        }

        return true;
    }

    @Override
    public void resetState() {
        super.resetState();
        bufferLength = 0;
        bufferPosition = 0;
        currentOffset = 0;
        endOfStream = false;
        token = null;
    }
}

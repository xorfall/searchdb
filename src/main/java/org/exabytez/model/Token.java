package org.exabytez.model;

public record Token(
        String text,
        int positionIncrement,
        long startOffset,
        long endOffset,
        Type type
) {
    public enum Type {
        WORD,
        CONTRADICTION,
        PUNCTUATION,
        EOF
    }
}

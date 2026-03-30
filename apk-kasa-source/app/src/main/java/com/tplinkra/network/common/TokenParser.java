package com.tplinkra.network.common;

import java.util.BitSet;

/* JADX INFO: loaded from: classes7.dex */
public class TokenParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TokenParser f73330a = new TokenParser();

    public static boolean d(char c11) {
        return c11 == ' ' || c11 == '\t' || c11 == '\r' || c11 == '\n';
    }

    public void a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet, StringBuilder sb2) {
        int pos = parserCursor.getPos();
        int upperBound = parserCursor.getUpperBound();
        for (int pos2 = parserCursor.getPos(); pos2 < upperBound; pos2++) {
            char cCharAt = charArrayBuffer.charAt(pos2);
            if ((bitSet != null && bitSet.get(cCharAt)) || d(cCharAt)) {
                break;
            }
            pos++;
            sb2.append(cCharAt);
        }
        parserCursor.b(pos);
    }

    public void b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, StringBuilder sb2) {
        if (parserCursor.a()) {
            return;
        }
        int pos = parserCursor.getPos();
        int pos2 = parserCursor.getPos();
        int upperBound = parserCursor.getUpperBound();
        if (charArrayBuffer.charAt(pos) != '\"') {
            return;
        }
        int i11 = pos + 1;
        int i12 = pos2 + 1;
        boolean z11 = false;
        while (true) {
            if (i12 >= upperBound) {
                break;
            }
            char cCharAt = charArrayBuffer.charAt(i12);
            if (z11) {
                if (cCharAt != '\"' && cCharAt != '\\') {
                    sb2.append('\\');
                }
                sb2.append(cCharAt);
                z11 = false;
            } else if (cCharAt == '\"') {
                i11++;
                break;
            } else if (cCharAt == '\\') {
                z11 = true;
            } else if (cCharAt != '\r' && cCharAt != '\n') {
                sb2.append(cCharAt);
            }
            i12++;
            i11++;
        }
        parserCursor.b(i11);
    }

    public void c(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet, StringBuilder sb2) {
        int pos = parserCursor.getPos();
        int upperBound = parserCursor.getUpperBound();
        for (int pos2 = parserCursor.getPos(); pos2 < upperBound; pos2++) {
            char cCharAt = charArrayBuffer.charAt(pos2);
            if ((bitSet != null && bitSet.get(cCharAt)) || d(cCharAt) || cCharAt == '\"') {
                break;
            }
            pos++;
            sb2.append(cCharAt);
        }
        parserCursor.b(pos);
    }

    public String e(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet) {
        StringBuilder sb2 = new StringBuilder();
        loop0: while (true) {
            boolean z11 = false;
            while (!parserCursor.a()) {
                char cCharAt = charArrayBuffer.charAt(parserCursor.getPos());
                if (bitSet != null && bitSet.get(cCharAt)) {
                    break loop0;
                }
                if (d(cCharAt)) {
                    g(charArrayBuffer, parserCursor);
                    z11 = true;
                } else {
                    if (z11 && sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    a(charArrayBuffer, parserCursor, bitSet, sb2);
                }
            }
            break loop0;
        }
        return sb2.toString();
    }

    public String f(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet) {
        StringBuilder sb2 = new StringBuilder();
        loop0: while (true) {
            boolean z11 = false;
            while (!parserCursor.a()) {
                char cCharAt = charArrayBuffer.charAt(parserCursor.getPos());
                if (bitSet != null && bitSet.get(cCharAt)) {
                    break loop0;
                }
                if (d(cCharAt)) {
                    g(charArrayBuffer, parserCursor);
                    z11 = true;
                } else if (cCharAt == '\"') {
                    if (z11 && sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    b(charArrayBuffer, parserCursor, sb2);
                } else {
                    if (z11 && sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    c(charArrayBuffer, parserCursor, bitSet, sb2);
                }
            }
            break loop0;
        }
        return sb2.toString();
    }

    public void g(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        int pos = parserCursor.getPos();
        int upperBound = parserCursor.getUpperBound();
        for (int pos2 = parserCursor.getPos(); pos2 < upperBound && d(charArrayBuffer.charAt(pos2)); pos2++) {
            pos++;
        }
        parserCursor.b(pos);
    }
}

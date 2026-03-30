package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.NumberInput;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes.dex */
public class JsonPointer {
    protected static final JsonPointer EMPTY = new JsonPointer();
    protected final String _asString;
    protected final int _matchingElementIndex;
    protected final String _matchingPropertyName;
    protected final JsonPointer _nextSegment;

    protected JsonPointer() {
        this._nextSegment = null;
        this._matchingPropertyName = "";
        this._matchingElementIndex = -1;
        this._asString = "";
    }

    private static void _appendEscape(StringBuilder sb2, char c11) {
        if (c11 == '0') {
            c11 = '~';
        } else if (c11 == '1') {
            c11 = '/';
        } else {
            sb2.append('~');
        }
        sb2.append(c11);
    }

    private static final int _parseIndex(String str) {
        int length = str.length();
        if (length == 0 || length > 10) {
            return -1;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt <= '0') {
            return (length == 1 && cCharAt == '0') ? 0 : -1;
        }
        if (cCharAt > '9') {
            return -1;
        }
        for (int i11 = 1; i11 < length; i11++) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return -1;
            }
        }
        if (length != 10 || NumberInput.parseLong(str) <= 2147483647L) {
            return NumberInput.parseInt(str);
        }
        return -1;
    }

    protected static JsonPointer _parseQuotedTail(String str, int i11) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(Math.max(16, length));
        if (i11 > 2) {
            sb2.append((CharSequence) str, 1, i11 - 1);
        }
        int i12 = i11 + 1;
        _appendEscape(sb2, str.charAt(i11));
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '/') {
                return new JsonPointer(str, sb2.toString(), _parseTail(str.substring(i12)));
            }
            i12++;
            if (cCharAt != '~' || i12 >= length) {
                sb2.append(cCharAt);
            } else {
                _appendEscape(sb2, str.charAt(i12));
                i12++;
            }
        }
        return new JsonPointer(str, sb2.toString(), EMPTY);
    }

    protected static JsonPointer _parseTail(String str) {
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '/') {
                return new JsonPointer(str, str.substring(1, i11), _parseTail(str.substring(i11)));
            }
            i11++;
            if (cCharAt == '~' && i11 < length) {
                return _parseQuotedTail(str, i11);
            }
        }
        return new JsonPointer(str, str.substring(1), EMPTY);
    }

    public static JsonPointer compile(String str) throws IllegalArgumentException {
        if (str == null || str.length() == 0) {
            return EMPTY;
        }
        if (str.charAt(0) == '/') {
            return _parseTail(str);
        }
        throw new IllegalArgumentException("Invalid input: JSON Pointer expression must start with '/': \"" + str + SSLClient.DOUBLE_QUOTATION);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof JsonPointer)) {
            return this._asString.equals(((JsonPointer) obj)._asString);
        }
        return false;
    }

    public int hashCode() {
        return this._asString.hashCode();
    }

    public JsonPointer matchElement(int i11) {
        if (i11 != this._matchingElementIndex || i11 < 0) {
            return null;
        }
        return this._nextSegment;
    }

    public JsonPointer matchProperty(String str) {
        if (this._nextSegment == null || !this._matchingPropertyName.equals(str)) {
            return null;
        }
        return this._nextSegment;
    }

    public boolean matches() {
        return this._nextSegment == null;
    }

    public String toString() {
        return this._asString;
    }

    protected JsonPointer(String str, String str2, JsonPointer jsonPointer) {
        this._asString = str;
        this._nextSegment = jsonPointer;
        this._matchingPropertyName = str2;
        this._matchingElementIndex = _parseIndex(str2);
    }
}

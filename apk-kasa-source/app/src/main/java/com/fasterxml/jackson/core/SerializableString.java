package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes.dex */
public interface SerializableString {
    int appendQuotedUTF8(byte[] bArr, int i11);

    char[] asQuotedChars();

    byte[] asQuotedUTF8();

    byte[] asUnquotedUTF8();

    String getValue();
}

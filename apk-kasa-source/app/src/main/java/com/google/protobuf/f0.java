package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public interface f0 extends g0 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends g0, Cloneable {
        a I(k kVar, s sVar) throws IOException;

        a W(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException;

        f0 b();

        f0 build();

        a l(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException;

        a p(byte[] bArr) throws InvalidProtocolBufferException;
    }

    m0<? extends f0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;
}

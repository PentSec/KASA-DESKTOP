package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes2.dex */
public interface m0<MessageType> {
    MessageType a(byte[] bArr) throws InvalidProtocolBufferException;

    MessageType b(ByteString byteString, s sVar) throws InvalidProtocolBufferException;

    MessageType c(ByteString byteString) throws InvalidProtocolBufferException;

    MessageType d(k kVar) throws InvalidProtocolBufferException;

    MessageType e(InputStream inputStream, s sVar) throws InvalidProtocolBufferException;

    MessageType f(k kVar, s sVar) throws InvalidProtocolBufferException;

    MessageType g(InputStream inputStream) throws InvalidProtocolBufferException;

    MessageType h(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException;

    MessageType i(InputStream inputStream, s sVar) throws InvalidProtocolBufferException;

    MessageType j(ByteBuffer byteBuffer) throws InvalidProtocolBufferException;

    MessageType k(k kVar, s sVar) throws InvalidProtocolBufferException;

    MessageType l(InputStream inputStream) throws InvalidProtocolBufferException;

    MessageType m(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException;

    MessageType n(byte[] bArr, s sVar) throws InvalidProtocolBufferException;

    MessageType o(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException;
}

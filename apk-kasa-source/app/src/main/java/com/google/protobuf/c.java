package com.google.protobuf;

import com.google.protobuf.b;
import com.google.protobuf.f0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<MessageType extends f0> implements m0<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f8960a = s.a();

    private MessageType p(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw q(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    private UninitializedMessageException q(MessageType messagetype) {
        return messagetype instanceof b ? ((b) messagetype).newUninitializedMessageException() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public MessageType m(ByteBuffer byteBuffer, s sVar) throws InvalidProtocolBufferException {
        try {
            k kVarH = k.h(byteBuffer);
            MessageType messagetypeK = k(kVarH, sVar);
            try {
                kVarH.a(0);
                return (MessageType) p(messagetypeK);
            } catch (InvalidProtocolBufferException e11) {
                throw e11.setUnfinishedMessage(messagetypeK);
            }
        } catch (InvalidProtocolBufferException e12) {
            throw e12;
        }
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public MessageType a(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) n(bArr, f8960a);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public MessageType h(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
        return (MessageType) o(bArr, i11, i12, f8960a);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public MessageType o(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException {
        return (MessageType) p(I(bArr, i11, i12, sVar));
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public MessageType n(byte[] bArr, s sVar) throws InvalidProtocolBufferException {
        return (MessageType) o(bArr, 0, bArr.length, sVar);
    }

    public MessageType F(InputStream inputStream, s sVar) throws InvalidProtocolBufferException {
        try {
            int i11 = inputStream.read();
            if (i11 == -1) {
                return null;
            }
            return (MessageType) H(new b.a.C0173a(inputStream, k.B(i11, inputStream)), sVar);
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11);
        }
    }

    public MessageType G(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        try {
            k kVarNewCodedInput = byteString.newCodedInput();
            MessageType messagetypeK = k(kVarNewCodedInput, sVar);
            try {
                kVarNewCodedInput.a(0);
                return messagetypeK;
            } catch (InvalidProtocolBufferException e11) {
                throw e11.setUnfinishedMessage(messagetypeK);
            }
        } catch (InvalidProtocolBufferException e12) {
            throw e12;
        }
    }

    public MessageType H(InputStream inputStream, s sVar) throws InvalidProtocolBufferException {
        k kVarF = k.f(inputStream);
        MessageType messagetypeK = k(kVarF, sVar);
        try {
            kVarF.a(0);
            return messagetypeK;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.setUnfinishedMessage(messagetypeK);
        }
    }

    public MessageType I(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException {
        try {
            k kVarK = k.k(bArr, i11, i12);
            MessageType messagetypeK = k(kVarK, sVar);
            try {
                kVarK.a(0);
                return messagetypeK;
            } catch (InvalidProtocolBufferException e11) {
                throw e11.setUnfinishedMessage(messagetypeK);
            }
        } catch (InvalidProtocolBufferException e12) {
            throw e12;
        }
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public MessageType l(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) e(inputStream, f8960a);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public MessageType e(InputStream inputStream, s sVar) throws InvalidProtocolBufferException {
        return (MessageType) p(F(inputStream, sVar));
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MessageType c(ByteString byteString) throws InvalidProtocolBufferException {
        return (MessageType) b(byteString, f8960a);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public MessageType b(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
        return (MessageType) p(G(byteString, sVar));
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public MessageType d(k kVar) throws InvalidProtocolBufferException {
        return (MessageType) f(kVar, f8960a);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public MessageType f(k kVar, s sVar) throws InvalidProtocolBufferException {
        return (MessageType) p(k(kVar, sVar));
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public MessageType g(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) i(inputStream, f8960a);
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public MessageType i(InputStream inputStream, s sVar) throws InvalidProtocolBufferException {
        return (MessageType) p(H(inputStream, sVar));
    }

    @Override // com.google.protobuf.m0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public MessageType j(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MessageType) m(byteBuffer, f8960a);
    }
}

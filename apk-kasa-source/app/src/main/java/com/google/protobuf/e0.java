package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.f0;

/* JADX INFO: compiled from: Message.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e0 extends f0, h0 {

    /* JADX INFO: compiled from: Message.java */
    public interface a extends f0.a, h0 {
        a R(ByteString byteString, s sVar) throws InvalidProtocolBufferException;

        /* JADX INFO: renamed from: a */
        a e0(Descriptors.FieldDescriptor fieldDescriptor, Object obj);

        a a0(b1 b1Var);

        e0 b();

        e0 build();

        a c(Descriptors.FieldDescriptor fieldDescriptor, Object obj);

        @Override // com.google.protobuf.h0
        Descriptors.b getDescriptorForType();

        a q(Descriptors.FieldDescriptor fieldDescriptor);

        /* JADX INFO: renamed from: t */
        a x(e0 e0Var);
    }

    m0<? extends e0> getParserForType();

    a newBuilderForType();

    a toBuilder();
}

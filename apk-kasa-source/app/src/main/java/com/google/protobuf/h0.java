package com.google.protobuf;

import com.google.protobuf.Descriptors;
import java.util.Map;

/* JADX INFO: compiled from: MessageOrBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h0 extends g0 {
    Map<Descriptors.FieldDescriptor, Object> getAllFields();

    e0 getDefaultInstanceForType();

    Descriptors.b getDescriptorForType();

    Object getField(Descriptors.FieldDescriptor fieldDescriptor);

    b1 getUnknownFields();

    boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);
}

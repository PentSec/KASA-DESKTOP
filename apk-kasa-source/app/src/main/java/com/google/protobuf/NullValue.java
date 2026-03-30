package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.w;

/* JADX INFO: loaded from: classes2.dex */
public enum NullValue implements o0 {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private final int value;
    private static final w.b<NullValue> internalValueMap = new w.b<NullValue>() { // from class: com.google.protobuf.NullValue.a
    };
    private static final NullValue[] VALUES = values();

    NullValue(int i11) {
        this.value = i11;
    }

    public static NullValue forNumber(int i11) {
        if (i11 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static final Descriptors.c getDescriptor() {
        return w0.b().i().get(0);
    }

    public static w.b<NullValue> internalGetValueMap() {
        return internalValueMap;
    }

    public final Descriptors.c getDescriptorForType() {
        return getDescriptor();
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public final Descriptors.d getValueDescriptor() {
        return getDescriptor().i().get(ordinal());
    }

    @Deprecated
    public static NullValue valueOf(int i11) {
        return forNumber(i11);
    }

    public static NullValue valueOf(Descriptors.d dVar) {
        if (dVar.g() == getDescriptor()) {
            if (dVar.f() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[dVar.f()];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}

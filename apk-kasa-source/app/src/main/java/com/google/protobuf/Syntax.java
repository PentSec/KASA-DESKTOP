package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.w;

/* JADX INFO: loaded from: classes2.dex */
public enum Syntax implements o0 {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private final int value;
    private static final w.b<Syntax> internalValueMap = new w.b<Syntax>() { // from class: com.google.protobuf.Syntax.a
    };
    private static final Syntax[] VALUES = values();

    Syntax(int i11) {
        this.value = i11;
    }

    public static Syntax forNumber(int i11) {
        if (i11 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i11 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    public static final Descriptors.c getDescriptor() {
        return a1.b().i().get(0);
    }

    public static w.b<Syntax> internalGetValueMap() {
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
    public static Syntax valueOf(int i11) {
        return forNumber(i11);
    }

    public static Syntax valueOf(Descriptors.d dVar) {
        if (dVar.g() == getDescriptor()) {
            if (dVar.f() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[dVar.f()];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}

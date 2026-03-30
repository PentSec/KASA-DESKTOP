package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.f0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Extension<ContainingType extends f0, Type> extends p<ContainingType, Type> {

    protected enum ExtensionType {
        IMMUTABLE,
        MUTABLE,
        PROTO1
    }

    public enum MessageType {
        PROTO1,
        PROTO2
    }

    @Override // com.google.protobuf.p
    final boolean b() {
        return false;
    }

    protected abstract Object c(Object obj);

    public abstract Descriptors.FieldDescriptor d();

    protected abstract Object e(Object obj);
}

package com.google.protobuf;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class GeneratedMessageLite$SerializedForm implements Serializable {
    private static final long serialVersionUID = 0;
    private final byte[] asBytes;
    private final String messageClassName;

    GeneratedMessageLite$SerializedForm(f0 f0Var) {
        this.messageClassName = f0Var.getClass().getName();
        this.asBytes = f0Var.toByteArray();
    }

    public static GeneratedMessageLite$SerializedForm of(f0 f0Var) {
        return new GeneratedMessageLite$SerializedForm(f0Var);
    }

    @Deprecated
    private Object readResolveFallback() throws ObjectStreamException {
        try {
            java.lang.reflect.Field declaredField = Class.forName(this.messageClassName).getDeclaredField("defaultInstance");
            declaredField.setAccessible(true);
            return ((f0) declaredField.get(null)).newBuilderForType().p(this.asBytes).b();
        } catch (InvalidProtocolBufferException e11) {
            throw new RuntimeException("Unable to understand proto buffer", e11);
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e12);
        } catch (IllegalAccessException e13) {
            throw new RuntimeException("Unable to call parsePartialFrom", e13);
        } catch (NoSuchFieldException e14) {
            throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e14);
        } catch (SecurityException e15) {
            throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e15);
        }
    }

    protected Object readResolve() throws ObjectStreamException {
        try {
            java.lang.reflect.Field declaredField = Class.forName(this.messageClassName).getDeclaredField("DEFAULT_INSTANCE");
            declaredField.setAccessible(true);
            return ((f0) declaredField.get(null)).newBuilderForType().p(this.asBytes).b();
        } catch (InvalidProtocolBufferException e11) {
            throw new RuntimeException("Unable to understand proto buffer", e11);
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e12);
        } catch (IllegalAccessException e13) {
            throw new RuntimeException("Unable to call parsePartialFrom", e13);
        } catch (NoSuchFieldException unused) {
            return readResolveFallback();
        } catch (SecurityException e14) {
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e14);
        }
    }
}

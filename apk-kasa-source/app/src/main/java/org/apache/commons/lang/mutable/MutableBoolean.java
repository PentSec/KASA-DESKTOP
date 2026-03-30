package org.apache.commons.lang.mutable;

import java.io.Serializable;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes8.dex */
public class MutableBoolean implements Serializable, Comparable {
    private static final long serialVersionUID = -4830728138360036487L;
    private boolean value;

    public MutableBoolean() {
    }

    public boolean booleanValue() {
        return this.value;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        boolean z11 = ((MutableBoolean) obj).value;
        boolean z12 = this.value;
        if (z12 == z11) {
            return 0;
        }
        return z12 ? 1 : -1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableBoolean) && this.value == ((MutableBoolean) obj).booleanValue();
    }

    public Object getValue() {
        return b.f(this.value);
    }

    public int hashCode() {
        return (this.value ? Boolean.TRUE : Boolean.FALSE).hashCode();
    }

    public boolean isFalse() {
        return !this.value;
    }

    public boolean isTrue() {
        return this.value;
    }

    public void setValue(boolean z11) {
        this.value = z11;
    }

    public Boolean toBoolean() {
        return b.f(this.value);
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableBoolean(boolean z11) {
        this.value = z11;
    }

    public void setValue(Object obj) {
        setValue(((Boolean) obj).booleanValue());
    }

    public MutableBoolean(Boolean bool) {
        this.value = bool.booleanValue();
    }
}

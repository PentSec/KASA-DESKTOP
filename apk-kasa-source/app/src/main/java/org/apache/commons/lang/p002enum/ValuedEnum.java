package org.apache.commons.lang.p002enum;

import org.apache.commons.lang.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ValuedEnum extends Enum {
    private static final long serialVersionUID = -7129650521543789085L;
    private final int iValue;

    protected ValuedEnum(String str, int i11) {
        super(str);
        this.iValue = i11;
    }

    protected static Enum getEnum(Class cls, int i11) {
        if (cls == null) {
            throw new IllegalArgumentException("The Enum Class must not be null");
        }
        for (ValuedEnum valuedEnum : Enum.getEnumList(cls)) {
            if (valuedEnum.getValue() == i11) {
                return valuedEnum;
            }
        }
        return null;
    }

    @Override // org.apache.commons.lang.p002enum.Enum, java.lang.Comparable
    public int compareTo(Object obj) {
        return this.iValue - ((ValuedEnum) obj).iValue;
    }

    public final int getValue() {
        return this.iValue;
    }

    @Override // org.apache.commons.lang.p002enum.Enum
    public String toString() {
        if (this.iToString == null) {
            String strC = d.c(getEnumClass());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strC);
            stringBuffer.append("[");
            stringBuffer.append(getName());
            stringBuffer.append("=");
            stringBuffer.append(getValue());
            stringBuffer.append("]");
            this.iToString = stringBuffer.toString();
        }
        return this.iToString;
    }
}

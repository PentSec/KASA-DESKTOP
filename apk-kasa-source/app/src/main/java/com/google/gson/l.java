package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8312a;

    public l(Boolean bool) {
        this.f8312a = com.google.gson.internal.a.b(bool);
    }

    private static boolean q(l lVar) {
        Object obj = lVar.f8312a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.h
    public boolean a() {
        return p() ? ((Boolean) this.f8312a).booleanValue() : Boolean.parseBoolean(j());
    }

    @Override // com.google.gson.h
    public double b() {
        return r() ? i().doubleValue() : Double.parseDouble(j());
    }

    @Override // com.google.gson.h
    public int c() {
        return r() ? i().intValue() : Integer.parseInt(j());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f8312a == null) {
            return lVar.f8312a == null;
        }
        if (q(this) && q(lVar)) {
            return i().longValue() == lVar.i().longValue();
        }
        Object obj2 = this.f8312a;
        if (!(obj2 instanceof Number) || !(lVar.f8312a instanceof Number)) {
            return obj2.equals(lVar.f8312a);
        }
        double dDoubleValue = i().doubleValue();
        double dDoubleValue2 = lVar.i().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    @Override // com.google.gson.h
    public long h() {
        return r() ? i().longValue() : Long.parseLong(j());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f8312a == null) {
            return 31;
        }
        if (q(this)) {
            jDoubleToLongBits = i().longValue();
        } else {
            Object obj = this.f8312a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(i().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.h
    public Number i() {
        Object obj = this.f8312a;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    @Override // com.google.gson.h
    public String j() {
        return r() ? i().toString() : p() ? ((Boolean) this.f8312a).toString() : (String) this.f8312a;
    }

    public float o() {
        return r() ? i().floatValue() : Float.parseFloat(j());
    }

    public boolean p() {
        return this.f8312a instanceof Boolean;
    }

    public boolean r() {
        return this.f8312a instanceof Number;
    }

    public boolean s() {
        return this.f8312a instanceof String;
    }

    public l(Number number) {
        this.f8312a = com.google.gson.internal.a.b(number);
    }

    public l(String str) {
        this.f8312a = com.google.gson.internal.a.b(str);
    }
}

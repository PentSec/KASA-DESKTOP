package com.tplink.tdp.tlv.adapter;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: TypeToken.java */
/* JADX INFO: loaded from: classes6.dex */
public class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? super T> f71942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f71943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type[] f71944c;

    public e(Class cls, Type type) {
        this.f71942a = cls;
        this.f71944c = f.d(type);
        this.f71943b = cls.hashCode();
    }

    public Class<? super T> a() {
        return this.f71942a;
    }

    public Type[] b() {
        return this.f71944c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && f.a(this, (e) obj);
    }

    public int hashCode() {
        return this.f71943b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TypeToken");
        sb2.append("\n");
        sb2.append("rawType:");
        sb2.append(this.f71942a.toString());
        sb2.append("\n");
        Type[] typeArr = this.f71944c;
        if (typeArr != null) {
            for (Type type : typeArr) {
                sb2.append("typeArgs:");
                sb2.append(type.toString());
                sb2.append("\t");
            }
        }
        return sb2.toString();
    }

    public e(Type type) {
        this.f71942a = (Class<? super T>) f.b(type);
        this.f71944c = f.d(type);
        this.f71943b = type.hashCode();
    }
}

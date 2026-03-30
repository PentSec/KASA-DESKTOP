package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public class z extends d<String> implements a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z f9192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f9193d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f9194b;

    static {
        z zVar = new z();
        f9192c = zVar;
        zVar.c();
        f9193d = zVar;
    }

    public z() {
        this(10);
    }

    private static ByteString f(Object obj) {
        return obj instanceof ByteString ? (ByteString) obj : obj instanceof String ? ByteString.copyFromUtf8((String) obj) : ByteString.copyFrom((byte[]) obj);
    }

    private static String g(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ByteString ? ((ByteString) obj).toStringUtf8() : w.l((byte[]) obj);
    }

    @Override // com.google.protobuf.a0
    public List<?> G() {
        return Collections.unmodifiableList(this.f9194b);
    }

    @Override // com.google.protobuf.a0
    public ByteString L(int i11) {
        Object obj = this.f9194b.get(i11);
        ByteString byteStringF = f(obj);
        if (byteStringF != obj) {
            this.f9194b.set(i11, byteStringF);
        }
        return byteStringF;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.d
    public /* bridge */ /* synthetic */ boolean b() {
        return super.b();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.f9194b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.a0
    public void d(ByteString byteString) {
        a();
        this.f9194b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        a();
        this.f9194b.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.a0
    public Object getRaw(int i11) {
        return this.f9194b.get(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f9194b.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f9194b.set(i11, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String strL = w.l(bArr);
        if (w.j(bArr)) {
            this.f9194b.set(i11, strL);
        }
        return strL;
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        a();
        Object objRemove = this.f9194b.remove(i11);
        ((AbstractList) this).modCount++;
        return g(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        a();
        return g(this.f9194b.set(i11, str));
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f9194b.size();
    }

    @Override // com.google.protobuf.a0
    public a0 w() {
        return b() ? new c1(this) : this;
    }

    public z(int i11) {
        this((ArrayList<Object>) new ArrayList(i11));
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection<? extends String> collection) {
        a();
        if (collection instanceof a0) {
            collection = ((a0) collection).G();
        }
        boolean zAddAll = this.f9194b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public z(a0 a0Var) {
        this.f9194b = new ArrayList(a0Var.size());
        addAll(a0Var);
    }

    private z(ArrayList<Object> arrayList) {
        this.f9194b = arrayList;
    }
}

package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes2.dex */
public class c1 extends AbstractList<String> implements a0, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f8973a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f8974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8975b;

        a(int i11) {
            this.f8975b = i11;
            this.f8974a = c1.this.f8973a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f8974a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f8974a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f8974a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f8974a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f8974a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f8974a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f8977a;

        b() {
            this.f8977a = c1.this.f8973a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f8977a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8977a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public c1(a0 a0Var) {
        this.f8973a = a0Var;
    }

    @Override // com.google.protobuf.a0
    public List<?> G() {
        return this.f8973a.G();
    }

    @Override // com.google.protobuf.a0
    public ByteString L(int i11) {
        return this.f8973a.L(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return this.f8973a.get(i11);
    }

    @Override // com.google.protobuf.a0
    public void d(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.a0
    public Object getRaw(int i11) {
        return this.f8973a.getRaw(i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i11) {
        return new a(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8973a.size();
    }

    @Override // com.google.protobuf.a0
    public a0 w() {
        return this;
    }
}

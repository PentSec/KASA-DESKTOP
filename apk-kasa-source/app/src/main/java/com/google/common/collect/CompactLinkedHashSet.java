package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f7401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int[] f7402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int f7403g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f7404i;

    CompactLinkedHashSet() {
    }

    public static <E> CompactLinkedHashSet<E> create() {
        return new CompactLinkedHashSet<>();
    }

    public static <E> CompactLinkedHashSet<E> createWithExpectedSize(int expectedSize) {
        return new CompactLinkedHashSet<>(expectedSize);
    }

    private int n(int entry) {
        return o()[entry] - 1;
    }

    private int[] o() {
        int[] iArr = this.f7401e;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f7402f;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void q(int entry, int pred) {
        o()[entry] = pred + 1;
    }

    private void r(int pred, int succ) {
        if (pred == -2) {
            this.f7403g = succ;
        } else {
            s(pred, succ);
        }
        if (succ == -2) {
            this.f7404i = pred;
        } else {
            q(succ, pred);
        }
    }

    private void s(int entry, int succ) {
        p()[entry] = succ + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // com.google.common.collect.CompactHashSet
    int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.f7401e = new int[iAllocArrays];
        this.f7402f = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f7403g = -2;
        this.f7404i = -2;
        int[] iArr = this.f7401e;
        if (iArr != null && this.f7402f != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f7402f, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.f7401e = null;
        this.f7402f = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashSet
    int firstEntryIndex() {
        return this.f7403g;
    }

    @Override // com.google.common.collect.CompactHashSet
    int getSuccessor(int entry) {
        return p()[entry] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    void init(int expectedSize) {
        super.init(expectedSize);
        this.f7403g = -2;
        this.f7404i = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    void insertEntry(int entryIndex, E object, int hash, int mask) {
        super.insertEntry(entryIndex, object, hash, mask);
        r(this.f7404i, entryIndex);
        r(entryIndex, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    void moveLastEntry(int dstIndex, int mask) {
        int size = size() - 1;
        super.moveLastEntry(dstIndex, mask);
        r(n(dstIndex), getSuccessor(dstIndex));
        if (dstIndex < size) {
            r(n(size), dstIndex);
            r(dstIndex, getSuccessor(size));
        }
        o()[size] = 0;
        p()[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    void resizeEntries(int newCapacity) {
        super.resizeEntries(newCapacity);
        this.f7401e = Arrays.copyOf(o(), newCapacity);
        this.f7402f = Arrays.copyOf(p(), newCapacity);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return l0.f(this);
    }

    CompactLinkedHashSet(int expectedSize) {
        super(expectedSize);
    }

    public static <E> CompactLinkedHashSet<E> create(Collection<? extends E> collection) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactLinkedHashSetCreateWithExpectedSize.addAll(collection);
        return compactLinkedHashSetCreateWithExpectedSize;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) l0.g(this, tArr);
    }

    @SafeVarargs
    public static <E> CompactLinkedHashSet<E> create(E... elements) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(elements.length);
        Collections.addAll(compactLinkedHashSetCreateWithExpectedSize, elements);
        return compactLinkedHashSetCreateWithExpectedSize;
    }
}

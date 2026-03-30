package io.netty.handler.codec;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
final class CodecOutputList extends AbstractList<Object> implements RandomAccess {
    private Object[] array;
    private boolean insertSinceRecycled;
    private final CodecOutputListRecycler recycler;
    private int size;
    private static final CodecOutputListRecycler NOOP_RECYCLER = new CodecOutputListRecycler() { // from class: io.netty.handler.codec.CodecOutputList.1
        @Override // io.netty.handler.codec.CodecOutputList.CodecOutputListRecycler
        public void recycle(CodecOutputList codecOutputList) {
        }
    };
    private static final FastThreadLocal<CodecOutputLists> CODEC_OUTPUT_LISTS_POOL = new FastThreadLocal<CodecOutputLists>() { // from class: io.netty.handler.codec.CodecOutputList.2
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.concurrent.FastThreadLocal
        public CodecOutputLists initialValue() throws Exception {
            return new CodecOutputLists(16);
        }
    };

    private interface CodecOutputListRecycler {
        void recycle(CodecOutputList codecOutputList);
    }

    private static final class CodecOutputLists implements CodecOutputListRecycler {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int count;
        private int currentIdx;
        private final CodecOutputList[] elements;
        private final int mask;

        CodecOutputLists(int i11) {
            this.elements = new CodecOutputList[MathUtil.safeFindNextPositivePowerOfTwo(i11)];
            int i12 = 0;
            while (true) {
                CodecOutputList[] codecOutputListArr = this.elements;
                if (i12 >= codecOutputListArr.length) {
                    this.count = codecOutputListArr.length;
                    this.currentIdx = codecOutputListArr.length;
                    this.mask = codecOutputListArr.length - 1;
                    return;
                }
                codecOutputListArr[i12] = new CodecOutputList(this, 16);
                i12++;
            }
        }

        public CodecOutputList getOrCreate() {
            int i11 = this.count;
            if (i11 == 0) {
                return new CodecOutputList(CodecOutputList.NOOP_RECYCLER, 4);
            }
            this.count = i11 - 1;
            int i12 = (this.currentIdx - 1) & this.mask;
            CodecOutputList codecOutputList = this.elements[i12];
            this.currentIdx = i12;
            return codecOutputList;
        }

        @Override // io.netty.handler.codec.CodecOutputList.CodecOutputListRecycler
        public void recycle(CodecOutputList codecOutputList) {
            int i11 = this.currentIdx;
            this.elements[i11] = codecOutputList;
            this.currentIdx = this.mask & (i11 + 1);
            this.count++;
        }
    }

    private void checkIndex(int i11) {
        if (i11 >= this.size) {
            throw new IndexOutOfBoundsException();
        }
    }

    private void expandArray() {
        Object[] objArr = this.array;
        int length = objArr.length << 1;
        if (length < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        this.array = objArr2;
    }

    private void insert(int i11, Object obj) {
        this.array[i11] = obj;
        this.insertSinceRecycled = true;
    }

    static CodecOutputList newInstance() {
        return CODEC_OUTPUT_LISTS_POOL.get().getOrCreate();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        try {
            insert(this.size, obj);
        } catch (IndexOutOfBoundsException unused) {
            expandArray();
            insert(this.size, obj);
        }
        this.size++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.size = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i11) {
        checkIndex(i11);
        return this.array[i11];
    }

    Object getUnsafe(int i11) {
        return this.array[i11];
    }

    boolean insertSinceRecycled() {
        return this.insertSinceRecycled;
    }

    void recycle() {
        for (int i11 = 0; i11 < this.size; i11++) {
            this.array[i11] = null;
        }
        this.size = 0;
        this.insertSinceRecycled = false;
        this.recycler.recycle(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i11) {
        checkIndex(i11);
        Object[] objArr = this.array;
        Object obj = objArr[i11];
        int i12 = (this.size - i11) - 1;
        if (i12 > 0) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, i12);
        }
        Object[] objArr2 = this.array;
        int i13 = this.size - 1;
        this.size = i13;
        objArr2[i13] = null;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i11, Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        checkIndex(i11);
        Object obj2 = this.array[i11];
        insert(i11, obj);
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private CodecOutputList(CodecOutputListRecycler codecOutputListRecycler, int i11) {
        this.recycler = codecOutputListRecycler;
        this.array = new Object[i11];
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i11, Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        checkIndex(i11);
        if (this.size == this.array.length) {
            expandArray();
        }
        int i12 = this.size;
        if (i11 != i12) {
            Object[] objArr = this.array;
            System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
        }
        insert(i11, obj);
        this.size++;
    }
}

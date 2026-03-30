package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ByteBufAllocator alloc;
    private int componentCount;
    private Component[] components;
    private final boolean direct;
    private boolean freed;
    private Component lastAccessed;
    private final int maxNumComponents;
    private static final ByteBuffer EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
    private static final Iterator<ByteBuf> EMPTY_ITERATOR = Collections.emptyList().iterator();
    static final ByteWrapper<byte[]> BYTE_ARRAY_WRAPPER = new ByteWrapper<byte[]>() { // from class: io.netty.buffer.CompositeByteBuf.1
        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public boolean isEmpty(byte[] bArr) {
            return bArr.length == 0;
        }

        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public ByteBuf wrap(byte[] bArr) {
            return Unpooled.wrappedBuffer(bArr);
        }
    };
    static final ByteWrapper<ByteBuffer> BYTE_BUFFER_WRAPPER = new ByteWrapper<ByteBuffer>() { // from class: io.netty.buffer.CompositeByteBuf.2
        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public boolean isEmpty(ByteBuffer byteBuffer) {
            return !byteBuffer.hasRemaining();
        }

        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public ByteBuf wrap(ByteBuffer byteBuffer) {
            return Unpooled.wrappedBuffer(byteBuffer);
        }
    };

    interface ByteWrapper<T> {
        boolean isEmpty(T t11);

        ByteBuf wrap(T t11);
    }

    private static final class Component {
        int adjustment;
        final ByteBuf buf;
        int endOffset;
        int offset;
        private ByteBuf slice;
        int srcAdjustment;
        final ByteBuf srcBuf;

        Component(ByteBuf byteBuf, int i11, ByteBuf byteBuf2, int i12, int i13, int i14, ByteBuf byteBuf3) {
            this.srcBuf = byteBuf;
            this.srcAdjustment = i11 - i13;
            this.buf = byteBuf2;
            this.adjustment = i12 - i13;
            this.offset = i13;
            this.endOffset = i13 + i14;
            this.slice = byteBuf3;
        }

        ByteBuf duplicate() {
            return this.srcBuf.duplicate();
        }

        void free() {
            this.slice = null;
            this.srcBuf.release();
        }

        int idx(int i11) {
            return i11 + this.adjustment;
        }

        ByteBuffer internalNioBuffer(int i11, int i12) {
            return this.srcBuf.internalNioBuffer(srcIdx(i11), i12);
        }

        int length() {
            return this.endOffset - this.offset;
        }

        void reposition(int i11) {
            int i12 = i11 - this.offset;
            this.endOffset += i12;
            this.srcAdjustment -= i12;
            this.adjustment -= i12;
            this.offset = i11;
        }

        ByteBuf slice() {
            ByteBuf byteBuf = this.slice;
            if (byteBuf != null) {
                return byteBuf;
            }
            ByteBuf byteBufSlice = this.srcBuf.slice(srcIdx(this.offset), length());
            this.slice = byteBufSlice;
            return byteBufSlice;
        }

        int srcIdx(int i11) {
            return i11 + this.srcAdjustment;
        }

        void transferTo(ByteBuf byteBuf) {
            byteBuf.writeBytes(this.buf, idx(this.offset), length());
            free();
        }
    }

    private final class CompositeByteBufIterator implements Iterator<ByteBuf> {
        private int index;
        private final int size;

        private CompositeByteBufIterator() {
            this.size = CompositeByteBuf.this.numComponents();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.size > this.index;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-Only");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ByteBuf next() {
            if (this.size != CompositeByteBuf.this.numComponents()) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            try {
                Component[] componentArr = CompositeByteBuf.this.components;
                int i11 = this.index;
                this.index = i11 + 1;
                return componentArr[i11].slice();
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    private CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z11, int i11, int i12) {
        super(Integer.MAX_VALUE);
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        if (i11 >= 1) {
            this.direct = z11;
            this.maxNumComponents = i11;
            this.components = newCompArray(i12, i11);
        } else {
            throw new IllegalArgumentException("maxNumComponents: " + i11 + " (expected: >= 1)");
        }
    }

    private void addComp(int i11, Component component) {
        shiftComps(i11, 1);
        this.components[i11] = component;
    }

    private int addComponent0(boolean z11, int i11, ByteBuf byteBuf) {
        boolean z12 = false;
        try {
            checkComponentIndex(i11);
            Component componentNewComponent = newComponent(ensureAccessible(byteBuf), 0);
            int length = componentNewComponent.length();
            checkForOverflow(capacity(), length);
            addComp(i11, componentNewComponent);
            z12 = true;
            if (length > 0 && i11 < this.componentCount - 1) {
                updateComponentOffsets(i11);
            } else if (i11 > 0) {
                componentNewComponent.reposition(this.components[i11 - 1].endOffset);
            }
            if (z11) {
                this.writerIndex += length;
            }
            return i11;
        } catch (Throwable th2) {
            if (!z12) {
                byteBuf.release();
            }
            throw th2;
        }
    }

    private CompositeByteBuf addComponents0(boolean z11, int i11, ByteBuf[] byteBufArr, int i12) {
        int length = byteBufArr.length;
        int i13 = length - i12;
        int iCapacity = capacity();
        int i14 = 0;
        for (ByteBuf byteBuf : byteBufArr) {
            i14 += byteBuf.readableBytes();
            checkForOverflow(iCapacity, i14);
        }
        int i15 = Integer.MAX_VALUE;
        try {
            checkComponentIndex(i11);
            shiftComps(i11, i13);
            int i16 = i11 > 0 ? this.components[i11 - 1].endOffset : 0;
            i15 = i11;
            while (i12 < length) {
                ByteBuf byteBuf2 = byteBufArr[i12];
                if (byteBuf2 == null) {
                    break;
                }
                Component componentNewComponent = newComponent(ensureAccessible(byteBuf2), i16);
                this.components[i15] = componentNewComponent;
                i16 = componentNewComponent.endOffset;
                i12++;
                i15++;
            }
            return this;
        } finally {
            if (i15 < this.componentCount) {
                int i17 = i13 + i11;
                if (i15 < i17) {
                    removeCompRange(i15, i17);
                    while (i12 < length) {
                        ReferenceCountUtil.safeRelease(byteBufArr[i12]);
                        i12++;
                    }
                }
                updateComponentOffsets(i15);
            }
            if (z11 && i15 > i11 && i15 <= this.componentCount) {
                int i18 = this.writerIndex;
                Component[] componentArr = this.components;
                this.writerIndex = i18 + (componentArr[i15 - 1].endOffset - componentArr[i11].offset);
            }
        }
    }

    private ByteBuf allocBuffer(int i11) {
        return this.direct ? alloc().directBuffer(i11) : alloc().heapBuffer(i11);
    }

    private void checkComponentIndex(int i11) {
        ensureAccessible();
        if (i11 < 0 || i11 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", Integer.valueOf(i11), Integer.valueOf(this.componentCount)));
        }
    }

    private static void checkForOverflow(int i11, int i12) {
        if (i11 + i12 >= 0) {
            return;
        }
        throw new IllegalArgumentException("Can't increase by " + i12 + " as capacity(" + i11 + ") would overflow 2147483647");
    }

    private void clearComps() {
        removeCompRange(0, this.componentCount);
    }

    private void consolidate0(int i11, int i12) {
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 + i12;
        ByteBuf byteBufAllocBuffer = allocBuffer(this.components[i13 - 1].endOffset - (i11 != 0 ? this.components[i11].offset : 0));
        for (int i14 = i11; i14 < i13; i14++) {
            this.components[i14].transferTo(byteBufAllocBuffer);
        }
        this.lastAccessed = null;
        removeCompRange(i11 + 1, i13);
        this.components[i11] = newComponent(byteBufAllocBuffer, 0);
        if (i11 == 0 && i12 == this.componentCount) {
            return;
        }
        updateComponentOffsets(i11);
    }

    private void consolidateIfNeeded() {
        int i11 = this.componentCount;
        if (i11 > this.maxNumComponents) {
            consolidate0(0, i11);
        }
    }

    private void copyTo(int i11, int i12, int i13, ByteBuf byteBuf) {
        int i14 = 0;
        while (i12 > 0) {
            Component component = this.components[i13];
            int iMin = Math.min(i12, component.endOffset - i11);
            component.buf.getBytes(component.idx(i11), byteBuf, i14, iMin);
            i11 += iMin;
            i14 += iMin;
            i12 -= iMin;
            i13++;
        }
        byteBuf.writerIndex(byteBuf.capacity());
    }

    private static ByteBuf ensureAccessible(ByteBuf byteBuf) {
        if (!AbstractByteBuf.checkAccessible || byteBuf.isAccessible()) {
            return byteBuf;
        }
        throw new IllegalReferenceCountException(0);
    }

    private Component findComponent(int i11) {
        Component component = this.lastAccessed;
        if (component == null || i11 < component.offset || i11 >= component.endOffset) {
            checkIndex(i11);
            return findIt(i11);
        }
        ensureAccessible();
        return component;
    }

    private Component findComponent0(int i11) {
        Component component = this.lastAccessed;
        return (component == null || i11 < component.offset || i11 >= component.endOffset) ? findIt(i11) : component;
    }

    private Component findIt(int i11) {
        int i12 = this.componentCount;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            Component component = this.components[i14];
            if (i11 >= component.endOffset) {
                i13 = i14 + 1;
            } else {
                if (i11 >= component.offset) {
                    this.lastAccessed = component;
                    return component;
                }
                i12 = i14 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private static Component[] newCompArray(int i11, int i12) {
        return new Component[Math.max(i11, Math.min(16, i12))];
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private io.netty.buffer.CompositeByteBuf.Component newComponent(io.netty.buffer.ByteBuf r10, int r11) {
        /*
            r9 = this;
            int r2 = r10.readerIndex()
            int r6 = r10.readableBytes()
            r0 = r10
        L9:
            boolean r1 = r0 instanceof io.netty.buffer.WrappedByteBuf
            if (r1 != 0) goto L5e
            boolean r1 = r0 instanceof io.netty.buffer.SwappedByteBuf
            if (r1 == 0) goto L12
            goto L5e
        L12:
            boolean r1 = r0 instanceof io.netty.buffer.AbstractUnpooledSlicedByteBuf
            if (r1 == 0) goto L25
            r1 = r0
            io.netty.buffer.AbstractUnpooledSlicedByteBuf r1 = (io.netty.buffer.AbstractUnpooledSlicedByteBuf) r1
            r3 = 0
            int r1 = r1.idx(r3)
            int r1 = r1 + r2
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
        L23:
            r4 = r1
            goto L41
        L25:
            boolean r1 = r0 instanceof io.netty.buffer.PooledSlicedByteBuf
            if (r1 == 0) goto L34
            r1 = r0
            io.netty.buffer.PooledSlicedByteBuf r1 = (io.netty.buffer.PooledSlicedByteBuf) r1
            int r1 = r1.adjustment
            int r1 = r1 + r2
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
            goto L23
        L34:
            boolean r1 = r0 instanceof io.netty.buffer.DuplicatedByteBuf
            if (r1 != 0) goto L3c
            boolean r1 = r0 instanceof io.netty.buffer.PooledDuplicatedByteBuf
            if (r1 == 0) goto L40
        L3c:
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
        L40:
            r4 = r2
        L41:
            int r1 = r10.capacity()
            if (r1 != r6) goto L49
            r7 = r10
            goto L4b
        L49:
            r1 = 0
            r7 = r1
        L4b:
            io.netty.buffer.CompositeByteBuf$Component r8 = new io.netty.buffer.CompositeByteBuf$Component
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            io.netty.buffer.ByteBuf r10 = r10.order(r1)
            io.netty.buffer.ByteBuf r3 = r0.order(r1)
            r0 = r8
            r1 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L5e:
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.newComponent(io.netty.buffer.ByteBuf, int):io.netty.buffer.CompositeByteBuf$Component");
    }

    private void removeComp(int i11) {
        removeCompRange(i11, i11 + 1);
    }

    private void removeCompRange(int i11, int i12) {
        if (i11 >= i12) {
            return;
        }
        int i13 = this.componentCount;
        if (i12 < i13) {
            Component[] componentArr = this.components;
            System.arraycopy(componentArr, i12, componentArr, i11, i13 - i12);
        }
        int i14 = (i13 - i12) + i11;
        for (int i15 = i14; i15 < i13; i15++) {
            this.components[i15] = null;
        }
        this.componentCount = i14;
    }

    private void shiftComps(int i11, int i12) {
        Component[] componentArr;
        int i13 = this.componentCount;
        int i14 = i13 + i12;
        Component[] componentArr2 = this.components;
        if (i14 > componentArr2.length) {
            int iMax = Math.max((i13 >> 1) + i13, i14);
            if (i11 == i13) {
                componentArr = (Component[]) Arrays.copyOf(this.components, iMax, Component[].class);
            } else {
                Component[] componentArr3 = new Component[iMax];
                if (i11 > 0) {
                    System.arraycopy(this.components, 0, componentArr3, 0, i11);
                }
                if (i11 < i13) {
                    System.arraycopy(this.components, i11, componentArr3, i12 + i11, i13 - i11);
                }
                componentArr = componentArr3;
            }
            this.components = componentArr;
        } else if (i11 < i13) {
            System.arraycopy(componentArr2, i11, componentArr2, i12 + i11, i13 - i11);
        }
        this.componentCount = i14;
    }

    private int toComponentIndex0(int i11) {
        int i12 = this.componentCount;
        int i13 = 0;
        if (i11 == 0) {
            for (int i14 = 0; i14 < i12; i14++) {
                if (this.components[i14].endOffset > 0) {
                    return i14;
                }
            }
        }
        if (i12 <= 2) {
            return (i12 == 1 || i11 < this.components[0].endOffset) ? 0 : 1;
        }
        while (i13 <= i12) {
            int i15 = (i13 + i12) >>> 1;
            Component component = this.components[i15];
            if (i11 >= component.endOffset) {
                i13 = i15 + 1;
            } else {
                if (i11 >= component.offset) {
                    return i15;
                }
                i12 = i15 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private void updateComponentOffsets(int i11) {
        int i12 = this.componentCount;
        if (i12 <= i11) {
            return;
        }
        int i13 = i11 > 0 ? this.components[i11 - 1].endOffset : 0;
        while (i11 < i12) {
            Component component = this.components[i11];
            component.reposition(i13);
            i13 = component.endOffset;
            i11++;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        return componentFindComponent0.buf.getByte(componentFindComponent0.idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 4 <= componentFindComponent0.endOffset) {
            return componentFindComponent0.buf.getInt(componentFindComponent0.idx(i11));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i11 + 2) & 65535) | ((_getShort(i11) & 65535) << 16);
        }
        return ((_getShort(i11 + 2) & 65535) << 16) | (_getShort(i11) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 4 <= componentFindComponent0.endOffset) {
            return componentFindComponent0.buf.getIntLE(componentFindComponent0.idx(i11));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i11 + 2) & 65535) << 16) | (_getShortLE(i11) & 65535);
        }
        return (_getShortLE(i11 + 2) & 65535) | ((_getShortLE(i11) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        return i11 + 8 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getLong(componentFindComponent0.idx(i11)) : order() == ByteOrder.BIG_ENDIAN ? ((((long) _getInt(i11)) & 4294967295L) << 32) | (((long) _getInt(i11 + 4)) & 4294967295L) : (((long) _getInt(i11)) & 4294967295L) | ((4294967295L & ((long) _getInt(i11 + 4))) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        return i11 + 8 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getLongLE(componentFindComponent0.idx(i11)) : order() == ByteOrder.BIG_ENDIAN ? (((long) _getIntLE(i11)) & 4294967295L) | ((4294967295L & ((long) _getIntLE(i11 + 4))) << 32) : ((((long) _getIntLE(i11)) & 4294967295L) << 32) | (((long) _getIntLE(i11 + 4)) & 4294967295L);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 2 <= componentFindComponent0.endOffset) {
            return componentFindComponent0.buf.getShort(componentFindComponent0.idx(i11));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i11 + 1) & 255) | ((_getByte(i11) & 255) << 8));
        }
        return (short) (((_getByte(i11 + 1) & 255) << 8) | (_getByte(i11) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 2 <= componentFindComponent0.endOffset) {
            return componentFindComponent0.buf.getShortLE(componentFindComponent0.idx(i11));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i11 + 1) & 255) << 8) | (_getByte(i11) & 255));
        }
        return (short) ((_getByte(i11 + 1) & 255) | ((_getByte(i11) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 3 <= componentFindComponent0.endOffset) {
            return componentFindComponent0.buf.getUnsignedMedium(componentFindComponent0.idx(i11));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i11 + 2) & 255) | ((_getShort(i11) & 65535) << 8);
        }
        return ((_getByte(i11 + 2) & 255) << 16) | (_getShort(i11) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 3 <= componentFindComponent0.endOffset) {
            return componentFindComponent0.buf.getUnsignedMediumLE(componentFindComponent0.idx(i11));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i11 + 2) & 255) << 16) | (_getShortLE(i11) & 65535);
        }
        return (_getByte(i11 + 2) & 255) | ((_getShortLE(i11) & 65535) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        componentFindComponent0.buf.setByte(componentFindComponent0.idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 4 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setInt(componentFindComponent0.idx(i11), i12);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i11, (short) (i12 >>> 16));
            _setShort(i11 + 2, (short) i12);
        } else {
            _setShort(i11, (short) i12);
            _setShort(i11 + 2, (short) (i12 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 4 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setIntLE(componentFindComponent0.idx(i11), i12);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i11, (short) i12);
            _setShortLE(i11 + 2, (short) (i12 >>> 16));
        } else {
            _setShortLE(i11, (short) (i12 >>> 16));
            _setShortLE(i11 + 2, (short) i12);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 8 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setLong(componentFindComponent0.idx(i11), j11);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setInt(i11, (int) (j11 >>> 32));
            _setInt(i11 + 4, (int) j11);
        } else {
            _setInt(i11, (int) j11);
            _setInt(i11 + 4, (int) (j11 >>> 32));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 8 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setLongLE(componentFindComponent0.idx(i11), j11);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setIntLE(i11, (int) j11);
            _setIntLE(i11 + 4, (int) (j11 >>> 32));
        } else {
            _setIntLE(i11, (int) (j11 >>> 32));
            _setIntLE(i11 + 4, (int) j11);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 3 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setMedium(componentFindComponent0.idx(i11), i12);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i11, (short) (i12 >> 8));
            _setByte(i11 + 2, (byte) i12);
        } else {
            _setShort(i11, (short) i12);
            _setByte(i11 + 2, (byte) (i12 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 3 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setMediumLE(componentFindComponent0.idx(i11), i12);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i11, (short) i12);
            _setByte(i11 + 2, (byte) (i12 >>> 16));
        } else {
            _setShortLE(i11, (short) (i12 >> 8));
            _setByte(i11 + 2, (byte) i12);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 2 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setShort(componentFindComponent0.idx(i11), i12);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i11, (byte) (i12 >>> 8));
            _setByte(i11 + 1, (byte) i12);
        } else {
            _setByte(i11, (byte) i12);
            _setByte(i11 + 1, (byte) (i12 >>> 8));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        Component componentFindComponent0 = findComponent0(i11);
        if (i11 + 2 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setShortLE(componentFindComponent0.idx(i11), i12);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i11, (byte) i12);
            _setByte(i11 + 1, (byte) (i12 >>> 8));
        } else {
            _setByte(i11, (byte) (i12 >>> 8));
            _setByte(i11 + 1, (byte) i12);
        }
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        return addComponent(false, byteBuf);
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        return addComponents(false, byteBufArr);
    }

    public CompositeByteBuf addFlattenedComponents(boolean z11, ByteBuf byteBuf) {
        int i11;
        Component[] componentArr;
        int i12;
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        int i13 = byteBuf.readerIndex();
        int iWriterIndex = byteBuf.writerIndex();
        if (i13 == iWriterIndex) {
            byteBuf.release();
            return this;
        }
        if (!(byteBuf instanceof CompositeByteBuf)) {
            addComponent0(z11, this.componentCount, byteBuf);
            consolidateIfNeeded();
            return this;
        }
        CompositeByteBuf compositeByteBuf = byteBuf instanceof WrappedCompositeByteBuf ? (CompositeByteBuf) byteBuf.unwrap() : (CompositeByteBuf) byteBuf;
        int i14 = iWriterIndex - i13;
        compositeByteBuf.checkIndex(i13, i14);
        Component[] componentArr2 = compositeByteBuf.components;
        int i15 = this.componentCount;
        int i16 = this.writerIndex;
        try {
            int componentIndex0 = compositeByteBuf.toComponentIndex0(i13);
            int iCapacity = capacity();
            while (true) {
                Component component = componentArr2[componentIndex0];
                int iMax = Math.max(i13, component.offset);
                int iMin = Math.min(iWriterIndex, component.endOffset);
                int i17 = iMin - iMax;
                if (i17 > 0) {
                    i11 = i13;
                    componentArr = componentArr2;
                    i12 = iMin;
                    addComp(this.componentCount, new Component(component.srcBuf.retain(), component.srcIdx(iMax), component.buf, component.idx(iMax), iCapacity, i17, null));
                } else {
                    i11 = i13;
                    componentArr = componentArr2;
                    i12 = iMin;
                }
                if (iWriterIndex == i12) {
                    break;
                }
                iCapacity += i17;
                componentIndex0++;
                i13 = i11;
                componentArr2 = componentArr;
            }
            if (z11) {
                this.writerIndex = i14 + i16;
            }
            consolidateIfNeeded();
            byteBuf.release();
            return this;
        } catch (Throwable th2) {
            if (z11) {
                this.writerIndex = i16;
            }
            for (int i18 = this.componentCount - 1; i18 >= i15; i18--) {
                this.components[i18].free();
                removeComp(i18);
            }
            throw th2;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (i11 == 1) {
            return this.components[0].buf.array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return 0;
        }
        if (i11 != 1) {
            throw new UnsupportedOperationException();
        }
        Component component = this.components[0];
        return component.idx(component.buf.arrayOffset());
    }

    public ByteBuf component(int i11) {
        checkComponentIndex(i11);
        return this.components[i11].duplicate();
    }

    public ByteBuf componentAtOffset(int i11) {
        return findComponent(i11).duplicate();
    }

    public CompositeByteBuf consolidate() {
        ensureAccessible();
        consolidate0(0, this.componentCount);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i11, int i12) {
        checkIndex(i11, i12);
        ByteBuf byteBufAllocBuffer = allocBuffer(i12);
        if (i12 != 0) {
            copyTo(i11, i12, toComponentIndex0(i11), byteBufAllocBuffer);
        }
        return byteBufAllocBuffer;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    protected void deallocate() {
        if (this.freed) {
            return;
        }
        this.freed = true;
        int i11 = this.componentCount;
        for (int i12 = 0; i12 < i11; i12++) {
            this.components[i12].free();
        }
    }

    public List<ByteBuf> decompose(int i11, int i12) {
        checkIndex(i11, i12);
        if (i12 == 0) {
            return Collections.emptyList();
        }
        int componentIndex0 = toComponentIndex0(i11);
        Component component = this.components[componentIndex0];
        ByteBuf byteBufSlice = component.buf.slice(component.idx(i11), Math.min(component.endOffset - i11, i12));
        int i13 = i12 - byteBufSlice.readableBytes();
        if (i13 == 0) {
            return Collections.singletonList(byteBufSlice);
        }
        ArrayList arrayList = new ArrayList(this.componentCount - componentIndex0);
        arrayList.add(byteBufSlice);
        do {
            componentIndex0++;
            Component component2 = this.components[componentIndex0];
            ByteBuf byteBufSlice2 = component2.buf.slice(component2.idx(component2.offset), Math.min(component2.length(), i13));
            i13 -= byteBufSlice2.readableBytes();
            arrayList.add(byteBufSlice2);
        } while (i13 > 0);
        return arrayList;
    }

    public CompositeByteBuf discardReadComponents() {
        ensureAccessible();
        int i11 = readerIndex();
        if (i11 == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i11 == iWriterIndex && iWriterIndex == capacity()) {
            int i12 = this.componentCount;
            for (int i13 = 0; i13 < i12; i13++) {
                this.components[i13].free();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(i11);
            return this;
        }
        int i14 = this.componentCount;
        Component component = null;
        int i15 = 0;
        while (i15 < i14) {
            component = this.components[i15];
            if (component.endOffset > i11) {
                break;
            }
            component.free();
            i15++;
        }
        if (i15 == 0) {
            return this;
        }
        Component component2 = this.lastAccessed;
        if (component2 != null && component2.endOffset <= i11) {
            this.lastAccessed = null;
        }
        removeCompRange(0, i15);
        int i16 = component.offset;
        updateComponentOffsets(0);
        setIndex(i11 - i16, iWriterIndex - i16);
        adjustMarkers(i16);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int forEachByteAsc0(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        if (i12 <= i11) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i11);
        int i13 = i12 - i11;
        while (i13 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int iIdx = component.idx(i11);
                int iMin = Math.min(i13, component.endOffset - i11);
                int iForEachByteAsc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteAsc0(iIdx, iIdx + iMin, byteProcessor) : byteBuf.forEachByte(iIdx, iMin, byteProcessor);
                if (iForEachByteAsc0 != -1) {
                    return iForEachByteAsc0 - component.adjustment;
                }
                i11 += iMin;
                i13 -= iMin;
            }
            componentIndex0++;
        }
        return -1;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int forEachByteDesc0(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        if (i12 > i11) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i11);
        int i13 = (i11 + 1) - i12;
        while (i13 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int iIdx = component.idx(i13 + i12);
                int iMin = Math.min(i13, iIdx);
                int i14 = iIdx - iMin;
                int iForEachByteDesc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteDesc0(iIdx - 1, i14, byteProcessor) : byteBuf.forEachByteDesc(i14, iMin, byteProcessor);
                if (iForEachByteDesc0 != -1) {
                    return iForEachByteDesc0 - component.adjustment;
                }
                i13 -= iMin;
            }
            componentIndex0--;
        }
        return -1;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        Component componentFindComponent = findComponent(i11);
        return componentFindComponent.buf.getByte(componentFindComponent.idx(i11));
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return true;
        }
        if (i11 != 1) {
            return false;
        }
        return this.components[0].buf.hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (i11 != 1) {
            return false;
        }
        return this.components[0].buf.hasMemoryAddress();
    }

    public ByteBuf internalComponent(int i11) {
        checkComponentIndex(i11);
        return this.components[i11].slice();
    }

    public ByteBuf internalComponentAtOffset(int i11) {
        return findComponent(i11).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i11, int i12) {
        int i13 = this.componentCount;
        if (i13 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i13 == 1) {
            return this.components[0].internalNioBuffer(i11, i12);
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf
    boolean isAccessible() {
        return !this.freed;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!this.components[i12].buf.isDirect()) {
                return false;
            }
        }
        return true;
    }

    public Iterator<ByteBuf> iterator() {
        ensureAccessible();
        return this.componentCount == 0 ? EMPTY_ITERATOR : new CompositeByteBufIterator();
    }

    public int maxNumComponents() {
        return this.maxNumComponents;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (i11 != 1) {
            throw new UnsupportedOperationException();
        }
        Component component = this.components[0];
        return component.buf.memoryAddress() + ((long) component.adjustment);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i11, int i12) {
        checkIndex(i11, i12);
        int i13 = this.componentCount;
        if (i13 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i13 == 1) {
            Component component = this.components[0];
            ByteBuf byteBuf = component.buf;
            if (byteBuf.nioBufferCount() == 1) {
                return byteBuf.nioBuffer(component.idx(i11), i12);
            }
        }
        ByteBuffer[] byteBufferArrNioBuffers = nioBuffers(i11, i12);
        if (byteBufferArrNioBuffers.length == 1) {
            return byteBufferArrNioBuffers[0];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i12).order(order());
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        int i11 = this.componentCount;
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return this.components[0].buf.nioBufferCount();
        }
        int iNioBufferCount = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iNioBufferCount += this.components[i12].buf.nioBufferCount();
        }
        return iNioBufferCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i11, int i12) {
        checkIndex(i11, i12);
        if (i12 == 0) {
            return new ByteBuffer[]{EMPTY_NIO_BUFFER};
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.componentCount);
        try {
            int componentIndex0 = toComponentIndex0(i11);
            while (i12 > 0) {
                Component component = this.components[componentIndex0];
                ByteBuf byteBuf = component.buf;
                int iMin = Math.min(i12, component.endOffset - i11);
                int iNioBufferCount = byteBuf.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBuf.nioBuffers(component.idx(i11), iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBuf.nioBuffer(component.idx(i11), iMin));
                }
                i11 += iMin;
                i12 -= iMin;
                componentIndex0++;
            }
            return (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[0]);
        } finally {
            recyclableArrayListNewInstance.recycle();
        }
    }

    public int numComponents() {
        return this.componentCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public CompositeByteBuf removeComponent(int i11) {
        checkComponentIndex(i11);
        Component component = this.components[i11];
        if (this.lastAccessed == component) {
            this.lastAccessed = null;
        }
        component.free();
        removeComp(i11);
        if (component.length() > 0) {
            updateComponentOffsets(i11);
        }
        return this;
    }

    public CompositeByteBuf removeComponents(int i11, int i12) {
        checkComponentIndex(i11, i12);
        if (i12 == 0) {
            return this;
        }
        int i13 = i12 + i11;
        boolean z11 = false;
        for (int i14 = i11; i14 < i13; i14++) {
            Component component = this.components[i14];
            if (component.length() > 0) {
                z11 = true;
            }
            if (this.lastAccessed == component) {
                this.lastAccessed = null;
            }
            component.free();
        }
        removeCompRange(i11, i13);
        if (z11) {
            updateComponentOffsets(i11);
        }
        return this;
    }

    public int toByteIndex(int i11) {
        checkComponentIndex(i11);
        return this.components[i11].offset;
    }

    public int toComponentIndex(int i11) {
        checkIndex(i11);
        return toComponentIndex0(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        return super.toString().substring(0, r0.length() - 1) + ", components=" + this.componentCount + ')';
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch() {
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    public CompositeByteBuf addComponent(int i11, ByteBuf byteBuf) {
        return addComponent(false, i11, byteBuf);
    }

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        return addComponents(false, iterable);
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        int i11 = this.componentCount;
        if (i11 > 0) {
            return this.components[i11 - 1].endOffset;
        }
        return 0;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf clear() {
        super.clear();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardReadBytes() {
        ensureAccessible();
        int i11 = readerIndex();
        if (i11 == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i11 == iWriterIndex && iWriterIndex == capacity()) {
            int i12 = this.componentCount;
            for (int i13 = 0; i13 < i12; i13++) {
                this.components[i13].free();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(i11);
            return this;
        }
        int i14 = this.componentCount;
        Component component = null;
        int i15 = 0;
        while (i15 < i14) {
            component = this.components[i15];
            if (component.endOffset > i11) {
                break;
            }
            component.free();
            i15++;
        }
        int i16 = i11 - component.offset;
        component.offset = 0;
        component.endOffset -= i11;
        component.srcAdjustment += i11;
        component.adjustment += i11;
        ByteBuf byteBuf = component.slice;
        if (byteBuf != null) {
            component.slice = byteBuf.slice(i16, component.length());
        }
        Component component2 = this.lastAccessed;
        if (component2 != null && component2.endOffset <= i11) {
            this.lastAccessed = null;
        }
        removeCompRange(0, i15);
        updateComponentOffsets(0);
        setIndex(0, iWriterIndex - i11);
        adjustMarkers(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardSomeReadBytes() {
        return discardReadComponents();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf ensureWritable(int i11) {
        super.ensureWritable(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markReaderIndex() {
        super.markReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markWriterIndex() {
        super.markWriterIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readerIndex(int i11) {
        super.readerIndex(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetReaderIndex() {
        super.resetReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetWriterIndex() {
        super.resetWriterIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBoolean(int i11, boolean z11) {
        return setByte(i11, z11 ? 1 : 0);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setByte(int i11, int i12) {
        Component componentFindComponent = findComponent(i11);
        componentFindComponent.buf.setByte(componentFindComponent.idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setChar(int i11, int i12) {
        return setShort(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setDouble(int i11, double d11) {
        return setLong(i11, Double.doubleToRawLongBits(d11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setFloat(int i11, float f11) {
        return setInt(i11, Float.floatToRawIntBits(f11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setIndex(int i11, int i12) {
        super.setIndex(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setInt(int i11, int i12) {
        checkIndex(i11, 4);
        _setInt(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setLong(int i11, long j11) {
        checkIndex(i11, 8);
        _setLong(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setMedium(int i11, int i12) {
        checkIndex(i11, 3);
        _setMedium(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setShort(int i11, int i12) {
        checkIndex(i11, 2);
        _setShort(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setZero(int i11, int i12) {
        super.setZero(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf skipBytes(int i11) {
        super.skipBytes(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch(Object obj) {
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBoolean(boolean z11) {
        writeByte(z11 ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeByte(int i11) {
        ensureWritable0(1);
        int i12 = this.writerIndex;
        this.writerIndex = i12 + 1;
        _setByte(i12, i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeChar(int i11) {
        super.writeShort(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeDouble(double d11) {
        super.writeLong(Double.doubleToRawLongBits(d11));
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeFloat(float f11) {
        super.writeInt(Float.floatToRawIntBits(f11));
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeInt(int i11) {
        super.writeInt(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeLong(long j11) {
        super.writeLong(j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeMedium(int i11) {
        super.writeMedium(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeShort(int i11) {
        super.writeShort(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeZero(int i11) {
        super.writeZero(i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writerIndex(int i11) {
        super.writerIndex(i11);
        return this;
    }

    public CompositeByteBuf addComponent(boolean z11, ByteBuf byteBuf) {
        return addComponent(z11, this.componentCount, byteBuf);
    }

    public CompositeByteBuf addComponents(boolean z11, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(z11, this.componentCount, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf consolidate(int i11, int i12) {
        checkComponentIndex(i11, i12);
        consolidate0(i11, i12);
        return this;
    }

    public CompositeByteBuf addComponent(boolean z11, int i11, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z11, i11, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf capacity(int i11) {
        checkNewCapacity(i11);
        int i12 = this.componentCount;
        int iCapacity = capacity();
        if (i11 > iCapacity) {
            int i13 = i11 - iCapacity;
            addComponent0(false, i12, allocBuffer(i13).setIndex(0, i13));
            if (this.componentCount >= this.maxNumComponents) {
                consolidateIfNeeded();
            }
        } else if (i11 < iCapacity) {
            this.lastAccessed = null;
            int i14 = i12 - 1;
            int i15 = iCapacity - i11;
            while (true) {
                if (i14 < 0) {
                    break;
                }
                Component component = this.components[i14];
                int length = component.length();
                if (i15 < length) {
                    component.endOffset -= i15;
                    ByteBuf byteBuf = component.slice;
                    if (byteBuf != null) {
                        component.slice = byteBuf.slice(0, component.length());
                    }
                } else {
                    component.free();
                    i15 -= length;
                    i14--;
                }
            }
            removeCompRange(i14 + 1, i12);
            if (readerIndex() > i11) {
                setIndex0(i11, i11);
            } else if (this.writerIndex > i11) {
                this.writerIndex = i11;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain(int i11) {
        super.retain(i11);
        return this;
    }

    private void checkComponentIndex(int i11, int i12) {
        ensureAccessible();
        if (i11 < 0 || i11 + i12 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(this.componentCount)));
        }
    }

    public CompositeByteBuf addComponents(boolean z11, Iterable<ByteBuf> iterable) {
        return addComponents(z11, this.componentCount, iterable);
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain() {
        super.retain();
        return this;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z11, int i11) {
        this(byteBufAllocator, z11, i11, 0);
    }

    public CompositeByteBuf addComponents(int i11, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(false, i11, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i11, byte[] bArr, int i12, int i13) {
        checkSrcIndex(i11, i13, i12, bArr.length);
        if (i13 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (i13 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i13, component.endOffset - i11);
            component.buf.setBytes(component.idx(i11), bArr, i12, iMin);
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf) {
        super.writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z11, int i11, ByteBuf... byteBufArr) {
        this(byteBufAllocator, z11, i11, byteBufArr, 0);
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, byte[] bArr, int i12, int i13) {
        checkDstIndex(i11, i13, i12, bArr.length);
        if (i13 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (i13 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i13, component.endOffset - i11);
            component.buf.getBytes(component.idx(i11), bArr, i12, iMin);
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf) {
        super.readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i11) {
        super.writeBytes(byteBuf, i11);
        return this;
    }

    CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z11, int i11, ByteBuf[] byteBufArr, int i12) {
        this(byteBufAllocator, z11, i11, byteBufArr.length - i12);
        addComponents0(false, 0, byteBufArr, i12);
        consolidateIfNeeded();
        setIndex0(0, capacity());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i11) {
        super.readBytes(byteBuf, i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i11, int i12) {
        super.writeBytes(byteBuf, i11, i12);
        return this;
    }

    public CompositeByteBuf addComponents(int i11, Iterable<ByteBuf> iterable) {
        return addComponents(false, i11, iterable);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i11, int i12) {
        super.readBytes(byteBuf, i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr) {
        super.writeBytes(bArr, 0, bArr.length);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CompositeByteBuf addComponents(boolean z11, int i11, Iterable<ByteBuf> iterable) {
        ByteBuf byteBuf;
        if (iterable instanceof ByteBuf) {
            return addComponent(z11, i11, (ByteBuf) iterable);
        }
        ObjectUtil.checkNotNull(iterable, "buffers");
        Iterator it = iterable.iterator();
        try {
            checkComponentIndex(i11);
            while (it.hasNext() && (byteBuf = (ByteBuf) it.next()) != null) {
                i11 = Math.min(addComponent0(z11, i11, byteBuf) + 1, this.componentCount);
            }
            consolidateIfNeeded();
            return this;
        } finally {
            while (it.hasNext()) {
                ReferenceCountUtil.safeRelease(it.next());
            }
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr) {
        super.readBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr, int i11, int i12) {
        super.writeBytes(bArr, i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr, int i11, int i12) {
        super.readBytes(bArr, i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i11, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i11, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (iRemaining > 0) {
            try {
                Component component = this.components[componentIndex0];
                int iMin = Math.min(iRemaining, component.endOffset - i11);
                byteBuffer.limit(byteBuffer.position() + iMin);
                component.buf.setBytes(component.idx(i11), byteBuffer);
                i11 += iMin;
                iRemaining -= iMin;
                componentIndex0++;
            } finally {
                byteBuffer.limit(iLimit);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuffer byteBuffer) {
        super.writeBytes(byteBuffer);
        return this;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z11, int i11, Iterable<ByteBuf> iterable) {
        this(byteBufAllocator, z11, i11, iterable instanceof Collection ? ((Collection) iterable).size() : 0);
        addComponents(false, 0, iterable);
        setIndex(0, capacity());
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i11, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (iRemaining > 0) {
            try {
                Component component = this.components[componentIndex0];
                int iMin = Math.min(iRemaining, component.endOffset - i11);
                byteBuffer.limit(byteBuffer.position() + iMin);
                component.buf.getBytes(component.idx(i11), byteBuffer);
                i11 += iMin;
                iRemaining -= iMin;
                componentIndex0++;
            } finally {
                byteBuffer.limit(iLimit);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuffer byteBuffer) {
        super.readBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(OutputStream outputStream, int i11) throws IOException {
        super.readBytes(outputStream, i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(readerIndex(), readableBytes());
    }

    <T> CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z11, int i11, ByteWrapper<T> byteWrapper, T[] tArr, int i12) {
        this(byteBufAllocator, z11, i11, tArr.length - i12);
        addComponents0(false, 0, byteWrapper, tArr, i12);
        consolidateIfNeeded();
        setIndex(0, capacity());
    }

    CompositeByteBuf(ByteBufAllocator byteBufAllocator) {
        super(Integer.MAX_VALUE);
        this.alloc = byteBufAllocator;
        this.direct = false;
        this.maxNumComponents = 0;
        this.components = null;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkSrcIndex(i11, i13, i12, byteBuf.capacity());
        if (i13 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (i13 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i13, component.endOffset - i11);
            component.buf.setBytes(component.idx(i11), byteBuf, i12, iMin);
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkDstIndex(i11, i13, i12, byteBuf.capacity());
        if (i13 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (i13 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i13, component.endOffset - i11);
            component.buf.getBytes(component.idx(i11), byteBuf, i12, iMin);
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    private <T> int addComponents0(boolean z11, int i11, ByteWrapper<T> byteWrapper, T[] tArr, int i12) {
        int i13;
        checkComponentIndex(i11);
        int length = tArr.length;
        while (i12 < length) {
            T t11 = tArr[i12];
            if (t11 == null) {
                break;
            }
            if (!byteWrapper.isEmpty(t11) && (i11 = addComponent0(z11, i11, byteWrapper.wrap(t11)) + 1) > (i13 = this.componentCount)) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[PHI: r1 r6 r8
  0x001e: PHI (r1v5 int) = (r1v1 int), (r1v2 int) binds: [B:8:0x001c, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r6v5 int) = (r6v1 int), (r6v3 int) binds: [B:8:0x001c, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r8v4 int) = (r8v1 int), (r8v2 int) binds: [B:8:0x001c, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.netty.buffer.ByteBuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int setBytes(int r6, java.io.InputStream r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            r5.checkIndex(r6, r8)
            if (r8 != 0) goto Lc
            byte[] r6 = io.netty.util.internal.EmptyArrays.EMPTY_BYTES
            int r6 = r7.read(r6)
            return r6
        Lc:
            int r0 = r5.toComponentIndex0(r6)
            r1 = 0
        L11:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r5.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r6
            int r3 = java.lang.Math.min(r8, r3)
            if (r3 != 0) goto L21
        L1e:
            int r0 = r0 + 1
            goto L37
        L21:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r2 = r2.idx(r6)
            int r2 = r4.setBytes(r2, r7, r3)
            if (r2 >= 0) goto L31
            if (r1 != 0) goto L39
            r6 = -1
            return r6
        L31:
            int r6 = r6 + r2
            int r8 = r8 - r2
            int r1 = r1 + r2
            if (r2 != r3) goto L37
            goto L1e
        L37:
            if (r8 > 0) goto L11
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.io.InputStream, int):int");
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i11, i12));
        }
        long jWrite = gatheringByteChannel.write(nioBuffers(i11, i12));
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i11, i12), j11);
        }
        long jWrite = 0;
        for (ByteBuffer byteBuffer : nioBuffers(i11, i12)) {
            jWrite += (long) fileChannel.write(byteBuffer, j11 + jWrite);
        }
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[PHI: r1 r6 r8
  0x001e: PHI (r1v5 int) = (r1v1 int), (r1v2 int) binds: [B:8:0x001c, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r6v5 int) = (r6v1 int), (r6v3 int) binds: [B:8:0x001c, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r8v4 int) = (r8v1 int), (r8v2 int) binds: [B:8:0x001c, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.netty.buffer.ByteBuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int setBytes(int r6, java.nio.channels.ScatteringByteChannel r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            r5.checkIndex(r6, r8)
            if (r8 != 0) goto Lc
            java.nio.ByteBuffer r6 = io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER
            int r6 = r7.read(r6)
            return r6
        Lc:
            int r0 = r5.toComponentIndex0(r6)
            r1 = 0
        L11:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r5.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r6
            int r3 = java.lang.Math.min(r8, r3)
            if (r3 != 0) goto L21
        L1e:
            int r0 = r0 + 1
            goto L3a
        L21:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r2 = r2.idx(r6)
            int r2 = r4.setBytes(r2, r7, r3)
            if (r2 != 0) goto L2e
            goto L3c
        L2e:
            if (r2 >= 0) goto L34
            if (r1 != 0) goto L3c
            r6 = -1
            return r6
        L34:
            int r6 = r6 + r2
            int r8 = r8 - r2
            int r1 = r1 + r2
            if (r2 != r3) goto L3a
            goto L1e
        L3a:
            if (r8 > 0) goto L11
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.nio.channels.ScatteringByteChannel, int):int");
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, OutputStream outputStream, int i12) throws IOException {
        checkIndex(i11, i12);
        if (i12 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i11);
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i12, component.endOffset - i11);
            component.buf.getBytes(component.idx(i11), outputStream, iMin);
            i11 += iMin;
            i12 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[PHI: r1 r11 r15
  0x001e: PHI (r1v5 int) = (r1v1 int), (r1v2 int) binds: [B:8:0x001c, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r11v5 int) = (r11v1 int), (r11v3 int) binds: [B:8:0x001c, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r15v4 int) = (r15v1 int), (r15v2 int) binds: [B:8:0x001c, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.netty.buffer.ByteBuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int setBytes(int r11, java.nio.channels.FileChannel r12, long r13, int r15) throws java.io.IOException {
        /*
            r10 = this;
            r10.checkIndex(r11, r15)
            if (r15 != 0) goto Lc
            java.nio.ByteBuffer r11 = io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER
            int r11 = r12.read(r11, r13)
            return r11
        Lc:
            int r0 = r10.toComponentIndex0(r11)
            r1 = 0
        L11:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r10.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r11
            int r3 = java.lang.Math.min(r15, r3)
            if (r3 != 0) goto L21
        L1e:
            int r0 = r0 + 1
            goto L3f
        L21:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r5 = r2.idx(r11)
            long r6 = (long) r1
            long r7 = r13 + r6
            r6 = r12
            r9 = r3
            int r2 = r4.setBytes(r5, r6, r7, r9)
            if (r2 != 0) goto L33
            goto L41
        L33:
            if (r2 >= 0) goto L39
            if (r1 != 0) goto L41
            r11 = -1
            return r11
        L39:
            int r11 = r11 + r2
            int r15 = r15 - r2
            int r1 = r1 + r2
            if (r2 != r3) goto L3f
            goto L1e
        L3f:
            if (r15 > 0) goto L11
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.nio.channels.FileChannel, long, int):int");
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, ByteBuf byteBuf) {
        return getBytes(i11, byteBuf, byteBuf.writableBytes());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, ByteBuf byteBuf, int i12) {
        getBytes(i11, byteBuf, byteBuf.writerIndex(), i12);
        byteBuf.writerIndex(byteBuf.writerIndex() + i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i11, byte[] bArr) {
        return getBytes(i11, bArr, 0, bArr.length);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i11, ByteBuf byteBuf) {
        super.setBytes(i11, byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i11, ByteBuf byteBuf, int i12) {
        super.setBytes(i11, byteBuf, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i11, byte[] bArr) {
        return setBytes(i11, bArr, 0, bArr.length);
    }
}

package io.netty.buffer;

/* JADX INFO: loaded from: classes7.dex */
public interface ByteBufAllocator {
    public static final ByteBufAllocator DEFAULT = ByteBufUtil.DEFAULT_ALLOCATOR;

    ByteBuf buffer();

    ByteBuf buffer(int i11);

    ByteBuf buffer(int i11, int i12);

    int calculateNewCapacity(int i11, int i12);

    CompositeByteBuf compositeBuffer();

    CompositeByteBuf compositeBuffer(int i11);

    CompositeByteBuf compositeDirectBuffer();

    CompositeByteBuf compositeDirectBuffer(int i11);

    CompositeByteBuf compositeHeapBuffer();

    CompositeByteBuf compositeHeapBuffer(int i11);

    ByteBuf directBuffer();

    ByteBuf directBuffer(int i11);

    ByteBuf directBuffer(int i11, int i12);

    ByteBuf heapBuffer();

    ByteBuf heapBuffer(int i11);

    ByteBuf heapBuffer(int i11, int i12);

    ByteBuf ioBuffer();

    ByteBuf ioBuffer(int i11);

    ByteBuf ioBuffer(int i11, int i12);

    boolean isDirectBufferPooled();
}

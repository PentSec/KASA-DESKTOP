package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkEncoder;
import com.ning.compress.lzf.LZFChunk;
import com.ning.compress.lzf.LZFEncoder;
import com.ning.compress.lzf.util.ChunkEncoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: loaded from: classes7.dex */
public class LzfEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int MIN_BLOCK_TO_COMPRESS = 16;
    private final int compressThreshold;
    private final ChunkEncoder encoder;
    private final BufferRecycler recycler;

    public LzfEncoder() {
        this(false);
    }

    private int encodeCompress(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        return LZFEncoder.appendEncoded(this.encoder, bArr, i11, i12, bArr2, i13) - i13;
    }

    private static int encodeNonCompress(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        return lzfEncodeNonCompress(bArr, i11, i12, bArr2, i13) - i13;
    }

    private static int lzfEncodeNonCompress(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int iMin = Math.min(65535, i12);
        int iAppendNonCompressed = LZFChunk.appendNonCompressed(bArr, i11, iMin, bArr2, i13);
        int i14 = i12 - iMin;
        if (i14 < 1) {
            return iAppendNonCompressed;
        }
        int i15 = i11 + iMin;
        do {
            int iMin2 = Math.min(i14, 65535);
            iAppendNonCompressed = LZFChunk.appendNonCompressed(bArr, i15, iMin2, bArr2, iAppendNonCompressed);
            i15 += iMin2;
            i14 -= iMin2;
        } while (i14 > 0);
        return iAppendNonCompressed;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.encoder.close();
        super.handlerRemoved(channelHandlerContext);
    }

    public LzfEncoder(boolean z11) {
        this(z11, 65535);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        byte[] bArrAllocInputBuffer;
        int iArrayOffset;
        int i11 = byteBuf.readableBytes();
        int i12 = byteBuf.readerIndex();
        if (byteBuf.hasArray()) {
            bArrAllocInputBuffer = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + i12;
        } else {
            bArrAllocInputBuffer = this.recycler.allocInputBuffer(i11);
            iArrayOffset = 0;
            byteBuf.getBytes(i12, bArrAllocInputBuffer, 0, i11);
        }
        byte[] bArr = bArrAllocInputBuffer;
        byteBuf2.ensureWritable(LZFEncoder.estimateMaxWorkspaceSize(i11));
        byte[] bArrArray = byteBuf2.array();
        int iArrayOffset2 = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
        byteBuf2.writerIndex(byteBuf2.writerIndex() + (i11 >= this.compressThreshold ? encodeCompress(bArr, iArrayOffset, i11, bArrArray, iArrayOffset2) : encodeNonCompress(bArr, iArrayOffset, i11, bArrArray, iArrayOffset2)));
        byteBuf.skipBytes(i11);
        if (byteBuf.hasArray()) {
            return;
        }
        this.recycler.releaseInputBuffer(bArr);
    }

    public LzfEncoder(boolean z11, int i11) {
        this(z11, i11, 16);
    }

    public LzfEncoder(int i11) {
        this(false, i11);
    }

    public LzfEncoder(boolean z11, int i11, int i12) {
        ChunkEncoder chunkEncoderOptimalNonAllocatingInstance;
        super(false);
        if (i11 < 16 || i11 > 65535) {
            throw new IllegalArgumentException("totalLength: " + i11 + " (expected: 16-65535)");
        }
        if (i12 >= 16) {
            this.compressThreshold = i12;
            if (z11) {
                chunkEncoderOptimalNonAllocatingInstance = ChunkEncoderFactory.safeNonAllocatingInstance(i11);
            } else {
                chunkEncoderOptimalNonAllocatingInstance = ChunkEncoderFactory.optimalNonAllocatingInstance(i11);
            }
            this.encoder = chunkEncoderOptimalNonAllocatingInstance;
            this.recycler = BufferRecycler.instance();
            return;
        }
        throw new IllegalArgumentException("compressThreshold:" + i12 + " expected >=16");
    }
}

package io.netty.handler.codec.spdy;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.compression.CompressionException;

/* JADX INFO: loaded from: classes7.dex */
class SpdyHeaderBlockJZlibEncoder extends SpdyHeaderBlockRawEncoder {
    private boolean finished;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Deflater f78753z;

    SpdyHeaderBlockJZlibEncoder(SpdyVersion spdyVersion, int i11, int i12, int i13) {
        super(spdyVersion);
        Deflater deflater = new Deflater();
        this.f78753z = deflater;
        if (i11 < 0 || i11 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i11 + " (expected: 0-9)");
        }
        if (i12 < 9 || i12 > 15) {
            throw new IllegalArgumentException("windowBits: " + i12 + " (expected: 9-15)");
        }
        if (i13 < 1 || i13 > 9) {
            throw new IllegalArgumentException("memLevel: " + i13 + " (expected: 1-9)");
        }
        int iDeflateInit = deflater.deflateInit(i11, i12, i13, JZlib.W_ZLIB);
        if (iDeflateInit != 0) {
            throw new CompressionException("failed to initialize an SPDY header block deflater: " + iDeflateInit);
        }
        byte[] bArr = SpdyCodecUtil.SPDY_DICT;
        int iDeflateSetDictionary = deflater.deflateSetDictionary(bArr, bArr.length);
        if (iDeflateSetDictionary == 0) {
            return;
        }
        throw new CompressionException("failed to set the SPDY dictionary: " + iDeflateSetDictionary);
    }

    private ByteBuf encode(ByteBufAllocator byteBufAllocator) throws Throwable {
        ByteBuf byteBufHeapBuffer;
        int i11;
        int i12;
        int iCeil;
        try {
            i11 = this.f78753z.next_in_index;
            i12 = this.f78753z.next_out_index;
            iCeil = ((int) Math.ceil(((double) this.f78753z.next_in.length) * 1.001d)) + 12;
            byteBufHeapBuffer = byteBufAllocator.heapBuffer(iCeil);
        } catch (Throwable th2) {
            th = th2;
            byteBufHeapBuffer = null;
        }
        try {
            this.f78753z.next_out = byteBufHeapBuffer.array();
            this.f78753z.next_out_index = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
            this.f78753z.avail_out = iCeil;
            try {
                int iDeflate = this.f78753z.deflate(2);
                if (iDeflate != 0) {
                    throw new CompressionException("compression failure: " + iDeflate);
                }
                int i13 = this.f78753z.next_out_index - i12;
                if (i13 > 0) {
                    byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i13);
                }
                this.f78753z.next_in = null;
                this.f78753z.next_out = null;
                return byteBufHeapBuffer;
            } finally {
                byteBufHeapBuffer.skipBytes(this.f78753z.next_in_index - i11);
            }
        } catch (Throwable th3) {
            th = th3;
            this.f78753z.next_in = null;
            this.f78753z.next_out = null;
            if (byteBufHeapBuffer != null) {
                byteBufHeapBuffer.release();
            }
            throw th;
        }
    }

    private void setInput(ByteBuf byteBuf) {
        byte[] bArrArray;
        int iArrayOffset;
        int i11 = byteBuf.readableBytes();
        if (byteBuf.hasArray()) {
            bArrArray = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + byteBuf.readerIndex();
        } else {
            bArrArray = new byte[i11];
            byteBuf.getBytes(byteBuf.readerIndex(), bArrArray);
            iArrayOffset = 0;
        }
        this.f78753z.next_in = bArrArray;
        this.f78753z.next_in_index = iArrayOffset;
        this.f78753z.avail_in = i11;
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder, io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder
    public void end() {
        if (this.finished) {
            return;
        }
        this.finished = true;
        this.f78753z.deflateEnd();
        this.f78753z.next_in = null;
        this.f78753z.next_out = null;
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder, io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder
    public ByteBuf encode(ByteBufAllocator byteBufAllocator, SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        if (spdyHeadersFrame != null) {
            if (this.finished) {
                return Unpooled.EMPTY_BUFFER;
            }
            ByteBuf byteBufEncode = super.encode(byteBufAllocator, spdyHeadersFrame);
            try {
                if (!byteBufEncode.isReadable()) {
                    return Unpooled.EMPTY_BUFFER;
                }
                setInput(byteBufEncode);
                return encode(byteBufAllocator);
            } finally {
                byteBufEncode.release();
            }
        }
        throw new IllegalArgumentException("frame");
    }
}

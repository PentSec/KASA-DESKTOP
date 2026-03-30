package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import lzma.sdk.ICodeProgress;
import lzma.sdk.lzma.Encoder;

/* JADX INFO: loaded from: classes7.dex */
public class LzmaFrameEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int DEFAULT_LC = 3;
    private static final int DEFAULT_LP = 0;
    private static final int DEFAULT_MATCH_FINDER = 1;
    private static final int DEFAULT_PB = 2;
    private static final int MAX_FAST_BYTES = 273;
    private static final int MEDIUM_DICTIONARY_SIZE = 65536;
    private static final int MEDIUM_FAST_BYTES = 32;
    private static final int MIN_FAST_BYTES = 5;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) LzmaFrameEncoder.class);
    private static boolean warningLogged;
    private final Encoder encoder;
    private final int littleEndianDictionarySize;
    private final byte properties;

    public LzmaFrameEncoder() {
        this(65536);
    }

    private static int maxOutputBufferLength(int i11) {
        return ((int) (((double) i11) * (i11 < 200 ? 1.5d : i11 < 500 ? 1.2d : i11 < 1000 ? 1.1d : i11 < 10000 ? 1.05d : 1.02d))) + 13;
    }

    public LzmaFrameEncoder(int i11, int i12, int i13) {
        this(i11, i12, i13, 65536);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z11) throws Exception {
        return channelHandlerContext.alloc().ioBuffer(maxOutputBufferLength(byteBuf.readableBytes()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        ByteBufOutputStream byteBufOutputStream;
        ByteBufInputStream byteBufInputStream;
        int i11 = byteBuf.readableBytes();
        ByteBufInputStream byteBufInputStream2 = null;
        try {
            byteBufInputStream = new ByteBufInputStream(byteBuf);
            try {
                byteBufOutputStream = new ByteBufOutputStream(byteBuf2);
            } catch (Throwable th2) {
                th = th2;
                byteBufOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteBufOutputStream = null;
        }
        try {
            byteBufOutputStream.writeByte(this.properties);
            byteBufOutputStream.writeInt(this.littleEndianDictionarySize);
            byteBufOutputStream.writeLong(Long.reverseBytes(i11));
            this.encoder.code(byteBufInputStream, byteBufOutputStream, -1L, -1L, (ICodeProgress) null);
            byteBufInputStream.close();
            byteBufOutputStream.close();
        } catch (Throwable th4) {
            th = th4;
            byteBufInputStream2 = byteBufInputStream;
            if (byteBufInputStream2 != null) {
                byteBufInputStream2.close();
            }
            if (byteBufOutputStream != null) {
                byteBufOutputStream.close();
            }
            throw th;
        }
    }

    public LzmaFrameEncoder(int i11) {
        this(3, 0, 2, i11);
    }

    public LzmaFrameEncoder(int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14, false, 32);
    }

    public LzmaFrameEncoder(int i11, int i12, int i13, int i14, boolean z11, int i15) {
        if (i11 < 0 || i11 > 8) {
            throw new IllegalArgumentException("lc: " + i11 + " (expected: 0-8)");
        }
        if (i12 < 0 || i12 > 4) {
            throw new IllegalArgumentException("lp: " + i12 + " (expected: 0-4)");
        }
        if (i13 >= 0 && i13 <= 4) {
            if (i11 + i12 > 4 && !warningLogged) {
                logger.warn("The latest versions of LZMA libraries (for example, XZ Utils) has an additional requirement: lc + lp <= 4. Data which don't follow this requirement cannot be decompressed with this libraries.");
                warningLogged = true;
            }
            if (i14 < 0) {
                throw new IllegalArgumentException("dictionarySize: " + i14 + " (expected: 0+)");
            }
            if (i15 >= 5 && i15 <= MAX_FAST_BYTES) {
                Encoder encoder = new Encoder();
                this.encoder = encoder;
                encoder.setDictionarySize(i14);
                encoder.setEndMarkerMode(z11);
                encoder.setMatchFinder(1);
                encoder.setNumFastBytes(i15);
                encoder.setLcLpPb(i11, i12, i13);
                this.properties = (byte) ((((i13 * 5) + i12) * 9) + i11);
                this.littleEndianDictionarySize = Integer.reverseBytes(i14);
                return;
            }
            throw new IllegalArgumentException(String.format("numFastBytes: %d (expected: %d-%d)", Integer.valueOf(i15), 5, Integer.valueOf(MAX_FAST_BYTES)));
        }
        throw new IllegalArgumentException("pb: " + i13 + " (expected: 0-4)");
    }
}

package io.netty.handler.codec.http2;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.handler.codec.http2.Http2FrameWriter;
import io.netty.handler.codec.http2.Http2HeadersEncoder;
import io.netty.util.collection.CharObjectMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultHttp2FrameWriter implements Http2FrameWriter, Http2FrameSizePolicy, Http2FrameWriter.Configuration {
    private static final String STREAM_DEPENDENCY = "Stream Dependency";
    private static final String STREAM_ID = "Stream ID";
    private static final ByteBuf ZERO_BUFFER = Unpooled.unreleasableBuffer(Unpooled.directBuffer(255).writeZero(255)).asReadOnly();
    private final Http2HeadersEncoder headersEncoder;
    private int maxFrameSize;

    public DefaultHttp2FrameWriter() {
        this(new DefaultHttp2HeadersEncoder());
    }

    private static int paddingBytes(int i11) {
        return i11 - 1;
    }

    private static void verifyErrorCode(long j11) {
        if (j11 < 0 || j11 > 4294967295L) {
            throw new IllegalArgumentException("Invalid errorCode: " + j11);
        }
    }

    private static void verifyPingPayload(ByteBuf byteBuf) {
        if (byteBuf == null || byteBuf.readableBytes() != 8) {
            throw new IllegalArgumentException("Opaque data must be 8 bytes");
        }
    }

    private static void verifyStreamId(int i11, String str) {
        ObjectUtil.checkPositive(i11, "streamId");
    }

    private static void verifyStreamOrConnectionId(int i11, String str) {
        ObjectUtil.checkPositiveOrZero(i11, "streamId");
    }

    private static void verifyWeight(short s11) {
        if (s11 < 1 || s11 > 256) {
            throw new IllegalArgumentException("Invalid weight: " + ((int) s11));
        }
    }

    private static void verifyWindowSizeIncrement(int i11) {
        ObjectUtil.checkPositiveOrZero(i11, "windowSizeIncrement");
    }

    private ChannelFuture writeContinuationFrames(ChannelHandlerContext channelHandlerContext, int i11, ByteBuf byteBuf, Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator) {
        Http2Flags http2Flags = new Http2Flags();
        if (byteBuf.isReadable()) {
            int iMin = Math.min(byteBuf.readableBytes(), this.maxFrameSize);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(10);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, iMin, (byte) 9, http2Flags, i11);
            do {
                int iMin2 = Math.min(byteBuf.readableBytes(), this.maxFrameSize);
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(iMin2);
                if (byteBuf.isReadable()) {
                    channelHandlerContext.write(byteBufBuffer.retain(), simpleChannelPromiseAggregator.newPromise());
                } else {
                    http2Flags = http2Flags.endOfHeaders(true);
                    byteBufBuffer.release();
                    byteBufBuffer = channelHandlerContext.alloc().buffer(10);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, iMin2, (byte) 9, http2Flags, i11);
                    channelHandlerContext.write(byteBufBuffer, simpleChannelPromiseAggregator.newPromise());
                }
                channelHandlerContext.write(retainedSlice, simpleChannelPromiseAggregator.newPromise());
            } while (byteBuf.isReadable());
        }
        return simpleChannelPromiseAggregator;
    }

    private ChannelFuture writeHeadersInternal(ChannelHandlerContext channelHandlerContext, int i11, Http2Headers http2Headers, int i12, boolean z11, boolean z12, int i13, short s11, boolean z13, ChannelPromise channelPromise) {
        int i14 = i13;
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        ByteBuf byteBufBuffer = null;
        try {
            try {
                verifyStreamId(i11, STREAM_ID);
                if (z12) {
                    verifyStreamOrConnectionId(i14, STREAM_DEPENDENCY);
                    Http2CodecUtil.verifyPadding(i12);
                    verifyWeight(s11);
                }
                byteBufBuffer = channelHandlerContext.alloc().buffer();
                this.headersEncoder.encodeHeaders(i11, http2Headers, byteBufBuffer);
                Http2Flags http2FlagsPaddingPresent = new Http2Flags().endOfStream(z11).priorityPresent(z12).paddingPresent(i12 > 0);
                int numPriorityBytes = http2FlagsPaddingPresent.getNumPriorityBytes() + i12;
                ByteBuf retainedSlice = byteBufBuffer.readRetainedSlice(Math.min(byteBufBuffer.readableBytes(), this.maxFrameSize - numPriorityBytes));
                http2FlagsPaddingPresent.endOfHeaders(!byteBufBuffer.isReadable());
                int i15 = retainedSlice.readableBytes() + numPriorityBytes;
                ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(15);
                Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i15, (byte) 1, http2FlagsPaddingPresent, i11);
                writePaddingLength(byteBufBuffer2, i12);
                if (z12) {
                    if (z13) {
                        i14 = (int) (((long) i14) | 2147483648L);
                    }
                    byteBufBuffer2.writeInt(i14);
                    byteBufBuffer2.writeByte(s11 - 1);
                }
                channelHandlerContext.write(byteBufBuffer2, simpleChannelPromiseAggregator.newPromise());
                channelHandlerContext.write(retainedSlice, simpleChannelPromiseAggregator.newPromise());
                if (paddingBytes(i12) > 0) {
                    channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i12)), simpleChannelPromiseAggregator.newPromise());
                }
                if (!http2FlagsPaddingPresent.endOfHeaders()) {
                    writeContinuationFrames(channelHandlerContext, i11, byteBufBuffer, simpleChannelPromiseAggregator);
                }
            } catch (Http2Exception e11) {
                simpleChannelPromiseAggregator.setFailure((Throwable) e11);
                return simpleChannelPromiseAggregator.doneAllocatingPromises();
            } catch (Throwable th2) {
                simpleChannelPromiseAggregator.setFailure(th2);
                simpleChannelPromiseAggregator.doneAllocatingPromises();
                PlatformDependent.throwException(th2);
                if (byteBufBuffer != null) {
                }
                return simpleChannelPromiseAggregator.doneAllocatingPromises();
            }
            return simpleChannelPromiseAggregator.doneAllocatingPromises();
        } finally {
            if (byteBufBuffer != null) {
                byteBufBuffer.release();
            }
        }
    }

    private static void writePaddingLength(ByteBuf byteBuf, int i11) {
        if (i11 > 0) {
            byteBuf.writeByte(i11 - 1);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter.Configuration
    public Http2HeadersEncoder.Configuration headersConfiguration() {
        return this.headersEncoder.configuration();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameSizePolicy
    public void maxFrameSize(int i11) throws Http2Exception {
        if (!Http2CodecUtil.isMaxFrameSizeValid(i11)) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid MAX_FRAME_SIZE specified in sent settings: %d", Integer.valueOf(i11));
        }
        this.maxFrameSize = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013f A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #2 {all -> 0x0159, blocks: (B:36:0x00d7, B:42:0x00ff, B:46:0x0106, B:49:0x011c, B:54:0x012e, B:55:0x0139, B:57:0x013f), top: B:82:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.netty.handler.codec.http2.Http2DataWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext r17, int r18, io.netty.buffer.ByteBuf r19, int r20, boolean r21, io.netty.channel.ChannelPromise r22) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.writeData(io.netty.channel.ChannelHandlerContext, int, io.netty.buffer.ByteBuf, int, boolean, io.netty.channel.ChannelPromise):io.netty.channel.ChannelFuture");
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeFrame(ChannelHandlerContext channelHandlerContext, byte b11, int i11, Http2Flags http2Flags, ByteBuf byteBuf, ChannelPromise channelPromise) {
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamOrConnectionId(i11, STREAM_ID);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, byteBuf.readableBytes(), b11, http2Flags, i11);
            channelHandlerContext.write(byteBufBuffer, simpleChannelPromiseAggregator.newPromise());
            try {
                channelHandlerContext.write(byteBuf, simpleChannelPromiseAggregator.newPromise());
            } catch (Throwable th2) {
                simpleChannelPromiseAggregator.setFailure(th2);
            }
            return simpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th3) {
            try {
                byteBuf.release();
                return simpleChannelPromiseAggregator;
            } finally {
                simpleChannelPromiseAggregator.setFailure(th3);
                simpleChannelPromiseAggregator.doneAllocatingPromises();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeGoAway(ChannelHandlerContext channelHandlerContext, int i11, long j11, ByteBuf byteBuf, ChannelPromise channelPromise) {
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamOrConnectionId(i11, "Last Stream ID");
            verifyErrorCode(j11);
            int i12 = byteBuf.readableBytes() + 8;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(17);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, i12, (byte) 7, new Http2Flags(), 0);
            byteBufBuffer.writeInt(i11);
            byteBufBuffer.writeInt((int) j11);
            channelHandlerContext.write(byteBufBuffer, simpleChannelPromiseAggregator.newPromise());
            try {
                channelHandlerContext.write(byteBuf, simpleChannelPromiseAggregator.newPromise());
            } catch (Throwable th2) {
                simpleChannelPromiseAggregator.setFailure(th2);
            }
            return simpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th3) {
            try {
                byteBuf.release();
                return simpleChannelPromiseAggregator;
            } finally {
                simpleChannelPromiseAggregator.setFailure(th3);
                simpleChannelPromiseAggregator.doneAllocatingPromises();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i11, Http2Headers http2Headers, int i12, boolean z11, ChannelPromise channelPromise) {
        return writeHeadersInternal(channelHandlerContext, i11, http2Headers, i12, z11, false, 0, (short) 0, false, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePing(ChannelHandlerContext channelHandlerContext, boolean z11, long j11, ChannelPromise channelPromise) {
        Http2Flags http2FlagsAck = z11 ? new Http2Flags().ack(true) : new Http2Flags();
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(17);
        Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 8, (byte) 6, http2FlagsAck, 0);
        byteBufBuffer.writeLong(j11);
        return channelHandlerContext.write(byteBufBuffer, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePriority(ChannelHandlerContext channelHandlerContext, int i11, int i12, short s11, boolean z11, ChannelPromise channelPromise) {
        try {
            verifyStreamId(i11, STREAM_ID);
            verifyStreamId(i12, STREAM_DEPENDENCY);
            verifyWeight(s11);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(14);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 5, (byte) 2, new Http2Flags(), i11);
            if (z11) {
                i12 = (int) (((long) i12) | 2147483648L);
            }
            byteBufBuffer.writeInt(i12);
            byteBufBuffer.writeByte(s11 - 1);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th2) {
            return channelPromise.setFailure(th2);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePushPromise(ChannelHandlerContext channelHandlerContext, int i11, int i12, Http2Headers http2Headers, int i13, ChannelPromise channelPromise) {
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        ByteBuf byteBufBuffer = null;
        try {
            try {
                try {
                    verifyStreamId(i11, STREAM_ID);
                    verifyStreamId(i12, "Promised Stream ID");
                    Http2CodecUtil.verifyPadding(i13);
                    byteBufBuffer = channelHandlerContext.alloc().buffer();
                    this.headersEncoder.encodeHeaders(i11, http2Headers, byteBufBuffer);
                    boolean z11 = true;
                    Http2Flags http2FlagsPaddingPresent = new Http2Flags().paddingPresent(i13 > 0);
                    int i14 = i13 + 4;
                    ByteBuf retainedSlice = byteBufBuffer.readRetainedSlice(Math.min(byteBufBuffer.readableBytes(), this.maxFrameSize - i14));
                    if (byteBufBuffer.isReadable()) {
                        z11 = false;
                    }
                    http2FlagsPaddingPresent.endOfHeaders(z11);
                    int i15 = retainedSlice.readableBytes() + i14;
                    ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(14);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i15, (byte) 5, http2FlagsPaddingPresent, i11);
                    writePaddingLength(byteBufBuffer2, i13);
                    byteBufBuffer2.writeInt(i12);
                    channelHandlerContext.write(byteBufBuffer2, simpleChannelPromiseAggregator.newPromise());
                    channelHandlerContext.write(retainedSlice, simpleChannelPromiseAggregator.newPromise());
                    if (paddingBytes(i13) > 0) {
                        channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i13)), simpleChannelPromiseAggregator.newPromise());
                    }
                    if (!http2FlagsPaddingPresent.endOfHeaders()) {
                        writeContinuationFrames(channelHandlerContext, i11, byteBufBuffer, simpleChannelPromiseAggregator);
                    }
                } catch (Http2Exception e11) {
                    simpleChannelPromiseAggregator.setFailure((Throwable) e11);
                    if (byteBufBuffer != null) {
                    }
                    return simpleChannelPromiseAggregator.doneAllocatingPromises();
                }
            } catch (Throwable th2) {
                simpleChannelPromiseAggregator.setFailure(th2);
                simpleChannelPromiseAggregator.doneAllocatingPromises();
                PlatformDependent.throwException(th2);
                if (byteBufBuffer != null) {
                }
                return simpleChannelPromiseAggregator.doneAllocatingPromises();
            }
            byteBufBuffer.release();
            return simpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th3) {
            if (byteBufBuffer != null) {
                byteBufBuffer.release();
            }
            throw th3;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeRstStream(ChannelHandlerContext channelHandlerContext, int i11, long j11, ChannelPromise channelPromise) {
        try {
            verifyStreamId(i11, STREAM_ID);
            verifyErrorCode(j11);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(13);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 4, (byte) 3, new Http2Flags(), i11);
            byteBufBuffer.writeInt((int) j11);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th2) {
            return channelPromise.setFailure(th2);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettings(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings, ChannelPromise channelPromise) {
        try {
            ObjectUtil.checkNotNull(http2Settings, LocalDBAbstractLightingEffect.SETTINGS);
            int size = http2Settings.size() * 6;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer((http2Settings.size() * 6) + 9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, size, (byte) 4, new Http2Flags(), 0);
            for (CharObjectMap.PrimitiveEntry<Long> primitiveEntry : http2Settings.entries()) {
                byteBufBuffer.writeChar(primitiveEntry.key());
                byteBufBuffer.writeInt(primitiveEntry.value().intValue());
            }
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th2) {
            return channelPromise.setFailure(th2);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettingsAck(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        try {
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 0, (byte) 4, new Http2Flags().ack(true), 0);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th2) {
            return channelPromise.setFailure(th2);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeWindowUpdate(ChannelHandlerContext channelHandlerContext, int i11, int i12, ChannelPromise channelPromise) {
        try {
            verifyStreamOrConnectionId(i11, STREAM_ID);
            verifyWindowSizeIncrement(i12);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(13);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 4, (byte) 8, new Http2Flags(), i11);
            byteBufBuffer.writeInt(i12);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th2) {
            return channelPromise.setFailure(th2);
        }
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder.SensitivityDetector sensitivityDetector) {
        this(new DefaultHttp2HeadersEncoder(sensitivityDetector));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i11, Http2Headers http2Headers, int i12, short s11, boolean z11, int i13, boolean z12, ChannelPromise channelPromise) {
        return writeHeadersInternal(channelHandlerContext, i11, http2Headers, i13, z12, true, i12, s11, z11, channelPromise);
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder.SensitivityDetector sensitivityDetector, boolean z11) {
        this(new DefaultHttp2HeadersEncoder(sensitivityDetector, z11));
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder http2HeadersEncoder) {
        this.headersEncoder = http2HeadersEncoder;
        this.maxFrameSize = 16384;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameSizePolicy
    public int maxFrameSize() {
        return this.maxFrameSize;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public Http2FrameWriter.Configuration configuration() {
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter.Configuration
    public Http2FrameSizePolicy frameSizePolicy() {
        return this;
    }
}

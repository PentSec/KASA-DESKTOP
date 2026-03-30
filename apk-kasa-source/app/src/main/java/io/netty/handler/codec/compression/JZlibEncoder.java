package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class JZlibEncoder extends ZlibEncoder {
    private volatile ChannelHandlerContext ctx;
    private volatile boolean finished;
    private final int wrapperOverhead;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Deflater f78733z;

    public JZlibEncoder() {
        this(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        if (this.finished) {
            channelPromise.setSuccess();
            return channelPromise;
        }
        this.finished = true;
        try {
            this.f78733z.next_in = EmptyArrays.EMPTY_BYTES;
            this.f78733z.next_in_index = 0;
            this.f78733z.avail_in = 0;
            byte[] bArr = new byte[32];
            this.f78733z.next_out = bArr;
            this.f78733z.next_out_index = 0;
            this.f78733z.avail_out = 32;
            int iDeflate = this.f78733z.deflate(4);
            if (iDeflate != 0 && iDeflate != 1) {
                channelPromise.setFailure((Throwable) ZlibUtil.deflaterException(this.f78733z, "compression failure", iDeflate));
                return channelPromise;
            }
            ByteBuf byteBufWrappedBuffer = this.f78733z.next_out_index != 0 ? Unpooled.wrappedBuffer(bArr, 0, this.f78733z.next_out_index) : Unpooled.EMPTY_BUFFER;
            this.f78733z.deflateEnd();
            this.f78733z.next_in = null;
            this.f78733z.next_out = null;
            return channelHandlerContext.writeAndFlush(byteBufWrappedBuffer, channelPromise);
        } finally {
            this.f78733z.deflateEnd();
            this.f78733z.next_in = null;
            this.f78733z.next_out = null;
        }
    }

    @Override // io.netty.handler.codec.compression.ZlibEncoder
    public ChannelFuture close() {
        return close(ctx().channel().newPromise());
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Override // io.netty.handler.codec.compression.ZlibEncoder
    public boolean isClosed() {
        return this.finished;
    }

    public JZlibEncoder(int i11) {
        this(ZlibWrapper.ZLIB, i11);
    }

    @Override // io.netty.handler.codec.compression.ZlibEncoder
    public ChannelFuture close(final ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContextCtx = ctx();
        EventExecutor eventExecutorExecutor = channelHandlerContextCtx.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            return finishEncode(channelHandlerContextCtx, channelPromise);
        }
        final ChannelPromise channelPromiseNewPromise = channelHandlerContextCtx.newPromise();
        eventExecutorExecutor.execute(new Runnable() { // from class: io.netty.handler.codec.compression.JZlibEncoder.1
            @Override // java.lang.Runnable
            public void run() {
                JZlibEncoder jZlibEncoder = JZlibEncoder.this;
                jZlibEncoder.finishEncode(jZlibEncoder.ctx(), channelPromiseNewPromise).addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelPromiseNotifier(channelPromise));
            }
        });
        return channelPromiseNewPromise;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        if (this.finished) {
            byteBuf2.writeBytes(byteBuf);
            return;
        }
        int i11 = byteBuf.readableBytes();
        if (i11 == 0) {
            return;
        }
        try {
            boolean zHasArray = byteBuf.hasArray();
            this.f78733z.avail_in = i11;
            if (zHasArray) {
                this.f78733z.next_in = byteBuf.array();
                this.f78733z.next_in_index = byteBuf.arrayOffset() + byteBuf.readerIndex();
            } else {
                byte[] bArr = new byte[i11];
                byteBuf.getBytes(byteBuf.readerIndex(), bArr);
                this.f78733z.next_in = bArr;
                this.f78733z.next_in_index = 0;
            }
            int i12 = this.f78733z.next_in_index;
            int iCeil = ((int) Math.ceil(((double) i11) * 1.001d)) + 12 + this.wrapperOverhead;
            byteBuf2.ensureWritable(iCeil);
            this.f78733z.avail_out = iCeil;
            this.f78733z.next_out = byteBuf2.array();
            this.f78733z.next_out_index = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
            int i13 = this.f78733z.next_out_index;
            try {
                int iDeflate = this.f78733z.deflate(2);
                if (iDeflate != 0) {
                    ZlibUtil.fail(this.f78733z, "compression failure", iDeflate);
                }
                int i14 = this.f78733z.next_out_index - i13;
                if (i14 > 0) {
                    byteBuf2.writerIndex(byteBuf2.writerIndex() + i14);
                }
            } finally {
                byteBuf.skipBytes(this.f78733z.next_in_index - i12);
            }
        } finally {
            this.f78733z.next_in = null;
            this.f78733z.next_out = null;
        }
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper) {
        this(zlibWrapper, 6);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i11) {
        this(zlibWrapper, i11, 15, 8);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i11, int i12, int i13) {
        Deflater deflater = new Deflater();
        this.f78733z = deflater;
        if (i11 < 0 || i11 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i11 + " (expected: 0-9)");
        }
        if (i12 < 9 || i12 > 15) {
            throw new IllegalArgumentException("windowBits: " + i12 + " (expected: 9-15)");
        }
        if (i13 >= 1 && i13 <= 9) {
            ObjectUtil.checkNotNull(zlibWrapper, "wrapper");
            ZlibWrapper zlibWrapper2 = ZlibWrapper.ZLIB_OR_NONE;
            if (zlibWrapper != zlibWrapper2) {
                int iInit = deflater.init(i11, i12, i13, ZlibUtil.convertWrapperType(zlibWrapper));
                if (iInit != 0) {
                    ZlibUtil.fail(deflater, "initialization failure", iInit);
                }
                this.wrapperOverhead = ZlibUtil.wrapperOverhead(zlibWrapper);
                return;
            }
            throw new IllegalArgumentException("wrapper '" + zlibWrapper2 + "' is not allowed for compression.");
        }
        throw new IllegalArgumentException("memLevel: " + i13 + " (expected: 1-9)");
    }

    @Override // io.netty.channel.ChannelOutboundHandlerAdapter, io.netty.channel.ChannelOutboundHandler
    public void close(final ChannelHandlerContext channelHandlerContext, final ChannelPromise channelPromise) {
        ChannelFuture channelFutureFinishEncode = finishEncode(channelHandlerContext, channelHandlerContext.newPromise());
        channelFutureFinishEncode.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.compression.JZlibEncoder.2
            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                channelHandlerContext.close(channelPromise);
            }
        });
        if (channelFutureFinishEncode.isDone()) {
            return;
        }
        channelHandlerContext.executor().schedule(new Runnable() { // from class: io.netty.handler.codec.compression.JZlibEncoder.3
            @Override // java.lang.Runnable
            public void run() {
                channelHandlerContext.close(channelPromise);
            }
        }, 10L, TimeUnit.SECONDS);
    }

    public JZlibEncoder(byte[] bArr) {
        this(6, bArr);
    }

    public JZlibEncoder(int i11, byte[] bArr) {
        this(i11, 15, 8, bArr);
    }

    public JZlibEncoder(int i11, int i12, int i13, byte[] bArr) {
        Deflater deflater = new Deflater();
        this.f78733z = deflater;
        if (i11 < 0 || i11 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i11 + " (expected: 0-9)");
        }
        if (i12 < 9 || i12 > 15) {
            throw new IllegalArgumentException("windowBits: " + i12 + " (expected: 9-15)");
        }
        if (i13 >= 1 && i13 <= 9) {
            ObjectUtil.checkNotNull(bArr, "dictionary");
            int iDeflateInit = deflater.deflateInit(i11, i12, i13, JZlib.W_ZLIB);
            if (iDeflateInit != 0) {
                ZlibUtil.fail(deflater, "initialization failure", iDeflateInit);
            } else {
                int iDeflateSetDictionary = deflater.deflateSetDictionary(bArr, bArr.length);
                if (iDeflateSetDictionary != 0) {
                    ZlibUtil.fail(deflater, "failed to set the dictionary", iDeflateSetDictionary);
                }
            }
            this.wrapperOverhead = ZlibUtil.wrapperOverhead(ZlibWrapper.ZLIB);
            return;
        }
        throw new IllegalArgumentException("memLevel: " + i13 + " (expected: 1-9)");
    }
}

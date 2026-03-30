package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MessageAggregator<I, S, C extends ByteBufHolder, O extends ByteBufHolder> extends MessageToMessageDecoder<I> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_MAX_COMPOSITEBUFFER_COMPONENTS = 1024;
    private boolean aggregating;
    private ChannelFutureListener continueResponseWriteListener;
    private ChannelHandlerContext ctx;
    private O currentMessage;
    private boolean handlingOversizedMessage;
    private final int maxContentLength;
    private int maxCumulationBufferComponents;

    protected MessageAggregator(int i11) {
        this.maxCumulationBufferComponents = 1024;
        validateMaxContentLength(i11);
        this.maxContentLength = i11;
    }

    private static void appendPartialContent(CompositeByteBuf compositeByteBuf, ByteBuf byteBuf) {
        if (byteBuf.isReadable()) {
            compositeByteBuf.addComponent(true, byteBuf.retain());
        }
    }

    private void finishAggregation0(O o11) throws Exception {
        this.aggregating = false;
        finishAggregation(o11);
    }

    private void invokeHandleOversizedMessage(ChannelHandlerContext channelHandlerContext, S s11) throws Exception {
        this.handlingOversizedMessage = true;
        this.currentMessage = null;
        try {
            handleOversizedMessage(channelHandlerContext, s11);
        } finally {
            ReferenceCountUtil.release(s11);
        }
    }

    private void releaseCurrentMessage() {
        O o11 = this.currentMessage;
        if (o11 != null) {
            o11.release();
            this.currentMessage = null;
            this.handlingOversizedMessage = false;
            this.aggregating = false;
        }
    }

    private static void validateMaxContentLength(int i11) {
        ObjectUtil.checkPositiveOrZero(i11, "maxContentLength");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public boolean acceptInboundMessage(Object obj) throws Exception {
        if (!super.acceptInboundMessage(obj) || isAggregated(obj)) {
            return false;
        }
        if (!isStartMessage(obj)) {
            return this.aggregating && isContentMessage(obj);
        }
        this.aggregating = true;
        return true;
    }

    protected abstract O beginAggregation(S s11, ByteBuf byteBuf) throws Exception;

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            super.channelInactive(channelHandlerContext);
        } finally {
            releaseCurrentMessage();
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.currentMessage != null && !channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    protected abstract boolean closeAfterContinueResponse(Object obj) throws Exception;

    protected final ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline yet");
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    protected void decode(final ChannelHandlerContext channelHandlerContext, I i11, List<Object> list) throws Exception {
        boolean zIsLastContentMessage;
        if (!isStartMessage(i11)) {
            if (!isContentMessage(i11)) {
                throw new MessageAggregationException();
            }
            O o11 = this.currentMessage;
            if (o11 == null) {
                return;
            }
            CompositeByteBuf compositeByteBuf = (CompositeByteBuf) o11.content();
            ByteBufHolder byteBufHolder = (ByteBufHolder) i11;
            if (compositeByteBuf.readableBytes() > this.maxContentLength - byteBufHolder.content().readableBytes()) {
                invokeHandleOversizedMessage(channelHandlerContext, this.currentMessage);
                return;
            }
            appendPartialContent(compositeByteBuf, byteBufHolder.content());
            aggregate(this.currentMessage, byteBufHolder);
            if (byteBufHolder instanceof DecoderResultProvider) {
                DecoderResult decoderResult = ((DecoderResultProvider) byteBufHolder).decoderResult();
                if (decoderResult.isSuccess()) {
                    zIsLastContentMessage = isLastContentMessage(byteBufHolder);
                } else {
                    O o12 = this.currentMessage;
                    if (o12 instanceof DecoderResultProvider) {
                        ((DecoderResultProvider) o12).setDecoderResult(DecoderResult.failure(decoderResult.cause()));
                    }
                    zIsLastContentMessage = true;
                }
            } else {
                zIsLastContentMessage = isLastContentMessage(byteBufHolder);
            }
            if (zIsLastContentMessage) {
                finishAggregation0(this.currentMessage);
                list.add(this.currentMessage);
                this.currentMessage = null;
                return;
            }
            return;
        }
        this.handlingOversizedMessage = false;
        O o13 = this.currentMessage;
        if (o13 != null) {
            o13.release();
            this.currentMessage = null;
            throw new MessageAggregationException();
        }
        Object objNewContinueResponse = newContinueResponse(i11, this.maxContentLength, channelHandlerContext.pipeline());
        if (objNewContinueResponse != null) {
            ChannelFutureListener channelFutureListener = this.continueResponseWriteListener;
            if (channelFutureListener == null) {
                channelFutureListener = new ChannelFutureListener() { // from class: io.netty.handler.codec.MessageAggregator.1
                    @Override // io.netty.util.concurrent.GenericFutureListener
                    public void operationComplete(ChannelFuture channelFuture) throws Exception {
                        if (channelFuture.isSuccess()) {
                            return;
                        }
                        channelHandlerContext.fireExceptionCaught(channelFuture.cause());
                    }
                };
                this.continueResponseWriteListener = channelFutureListener;
            }
            boolean zCloseAfterContinueResponse = closeAfterContinueResponse(objNewContinueResponse);
            this.handlingOversizedMessage = ignoreContentAfterContinueResponse(objNewContinueResponse);
            Future<Void> futureAddListener = channelHandlerContext.writeAndFlush(objNewContinueResponse).addListener((GenericFutureListener<? extends Future<? super Void>>) channelFutureListener);
            if (zCloseAfterContinueResponse) {
                futureAddListener.addListener((GenericFutureListener<? extends Future<? super Void>>) ChannelFutureListener.CLOSE);
                return;
            } else if (this.handlingOversizedMessage) {
                return;
            }
        } else if (isContentLengthInvalid(i11, this.maxContentLength)) {
            invokeHandleOversizedMessage(channelHandlerContext, i11);
            return;
        }
        if ((i11 instanceof DecoderResultProvider) && !((DecoderResultProvider) i11).decoderResult().isSuccess()) {
            ByteBufHolder byteBufHolderBeginAggregation = i11 instanceof ByteBufHolder ? beginAggregation(i11, ((ByteBufHolder) i11).content().retain()) : beginAggregation(i11, Unpooled.EMPTY_BUFFER);
            finishAggregation0(byteBufHolderBeginAggregation);
            list.add(byteBufHolderBeginAggregation);
        } else {
            CompositeByteBuf compositeByteBufCompositeBuffer = channelHandlerContext.alloc().compositeBuffer(this.maxCumulationBufferComponents);
            if (i11 instanceof ByteBufHolder) {
                appendPartialContent(compositeByteBufCompositeBuffer, ((ByteBufHolder) i11).content());
            }
            this.currentMessage = (O) beginAggregation(i11, compositeByteBufCompositeBuffer);
        }
    }

    protected void handleOversizedMessage(ChannelHandlerContext channelHandlerContext, S s11) throws Exception {
        channelHandlerContext.fireExceptionCaught((Throwable) new TooLongFrameException("content length exceeded " + maxContentLength() + " bytes."));
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            super.handlerRemoved(channelHandlerContext);
        } finally {
            releaseCurrentMessage();
        }
    }

    protected abstract boolean ignoreContentAfterContinueResponse(Object obj) throws Exception;

    protected abstract boolean isAggregated(I i11) throws Exception;

    protected abstract boolean isContentLengthInvalid(S s11, int i11) throws Exception;

    protected abstract boolean isContentMessage(I i11) throws Exception;

    @Deprecated
    public final boolean isHandlingOversizedMessage() {
        return this.handlingOversizedMessage;
    }

    protected abstract boolean isLastContentMessage(C c11) throws Exception;

    protected abstract boolean isStartMessage(I i11) throws Exception;

    public final int maxContentLength() {
        return this.maxContentLength;
    }

    public final int maxCumulationBufferComponents() {
        return this.maxCumulationBufferComponents;
    }

    protected abstract Object newContinueResponse(S s11, int i11, ChannelPipeline channelPipeline) throws Exception;

    public final void setMaxCumulationBufferComponents(int i11) {
        if (i11 >= 2) {
            if (this.ctx != null) {
                throw new IllegalStateException("decoder properties cannot be changed once the decoder is added to a pipeline.");
            }
            this.maxCumulationBufferComponents = i11;
        } else {
            throw new IllegalArgumentException("maxCumulationBufferComponents: " + i11 + " (expected: >= 2)");
        }
    }

    protected MessageAggregator(int i11, Class<? extends I> cls) {
        super(cls);
        this.maxCumulationBufferComponents = 1024;
        validateMaxContentLength(i11);
        this.maxContentLength = i11;
    }

    protected void finishAggregation(O o11) throws Exception {
    }

    protected void aggregate(O o11, C c11) throws Exception {
    }
}

package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.PromiseCombiner;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MessageToMessageEncoder<I> extends ChannelOutboundHandlerAdapter {
    private final TypeParameterMatcher matcher;

    protected MessageToMessageEncoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageEncoder.class, "I");
    }

    private static void writePromiseCombiner(ChannelHandlerContext channelHandlerContext, CodecOutputList codecOutputList, ChannelPromise channelPromise) {
        PromiseCombiner promiseCombiner = new PromiseCombiner(channelHandlerContext.executor());
        for (int i11 = 0; i11 < codecOutputList.size(); i11++) {
            promiseCombiner.add(channelHandlerContext.write(codecOutputList.getUnsafe(i11)));
        }
        promiseCombiner.finish(channelPromise);
    }

    private static void writeVoidPromise(ChannelHandlerContext channelHandlerContext, CodecOutputList codecOutputList) {
        ChannelPromise channelPromiseVoidPromise = channelHandlerContext.voidPromise();
        for (int i11 = 0; i11 < codecOutputList.size(); i11++) {
            channelHandlerContext.write(codecOutputList.getUnsafe(i11), channelPromiseVoidPromise);
        }
    }

    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    protected abstract void encode(ChannelHandlerContext channelHandlerContext, I i11, List<Object> list) throws Exception;

    @Override // io.netty.channel.ChannelOutboundHandlerAdapter, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        CodecOutputList codecOutputListNewInstance = null;
        try {
            try {
                try {
                    if (acceptOutboundMessage(obj)) {
                        codecOutputListNewInstance = CodecOutputList.newInstance();
                        try {
                            encode(channelHandlerContext, obj, codecOutputListNewInstance);
                            ReferenceCountUtil.release(obj);
                            if (codecOutputListNewInstance.isEmpty()) {
                                throw new EncoderException(StringUtil.simpleClassName(this) + " must produce at least one message.");
                            }
                        } catch (Throwable th2) {
                            ReferenceCountUtil.release(obj);
                            throw th2;
                        }
                    } else {
                        channelHandlerContext.write(obj, channelPromise);
                    }
                    if (codecOutputListNewInstance != null) {
                        try {
                            int size = codecOutputListNewInstance.size() - 1;
                            if (size == 0) {
                                channelHandlerContext.write(codecOutputListNewInstance.getUnsafe(0), channelPromise);
                            } else if (size > 0) {
                                if (channelPromise == channelHandlerContext.voidPromise()) {
                                    writeVoidPromise(channelHandlerContext, codecOutputListNewInstance);
                                } else {
                                    writePromiseCombiner(channelHandlerContext, codecOutputListNewInstance, channelPromise);
                                }
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th3) {
                    throw new EncoderException(th3);
                }
            } catch (EncoderException e11) {
                throw e11;
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                try {
                    int size2 = codecOutputListNewInstance.size() - 1;
                    if (size2 == 0) {
                        channelHandlerContext.write(codecOutputListNewInstance.getUnsafe(0), channelPromise);
                    } else if (size2 > 0) {
                        if (channelPromise == channelHandlerContext.voidPromise()) {
                            writeVoidPromise(channelHandlerContext, null);
                        } else {
                            writePromiseCombiner(channelHandlerContext, null, channelPromise);
                        }
                    }
                } finally {
                }
            }
            throw th4;
        }
    }

    protected MessageToMessageEncoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }
}

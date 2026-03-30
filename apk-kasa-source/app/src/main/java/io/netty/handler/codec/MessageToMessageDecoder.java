package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MessageToMessageDecoder<I> extends ChannelInboundHandlerAdapter {
    private final TypeParameterMatcher matcher;

    protected MessageToMessageDecoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageDecoder.class, "I");
    }

    public boolean acceptInboundMessage(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        CodecOutputList codecOutputListNewInstance = CodecOutputList.newInstance();
        int i11 = 0;
        try {
            try {
                if (acceptInboundMessage(obj)) {
                    try {
                        decode(channelHandlerContext, obj, codecOutputListNewInstance);
                        ReferenceCountUtil.release(obj);
                    } catch (Throwable th2) {
                        ReferenceCountUtil.release(obj);
                        throw th2;
                    }
                } else {
                    codecOutputListNewInstance.add(obj);
                }
                try {
                    int size = codecOutputListNewInstance.size();
                    while (i11 < size) {
                        channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i11));
                        i11++;
                    }
                } finally {
                }
            } catch (DecoderException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new DecoderException(e12);
            }
        } catch (Throwable th3) {
            try {
                int size2 = codecOutputListNewInstance.size();
                while (i11 < size2) {
                    channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i11));
                    i11++;
                }
                throw th3;
            } finally {
            }
        }
    }

    protected abstract void decode(ChannelHandlerContext channelHandlerContext, I i11, List<Object> list) throws Exception;

    protected MessageToMessageDecoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }
}

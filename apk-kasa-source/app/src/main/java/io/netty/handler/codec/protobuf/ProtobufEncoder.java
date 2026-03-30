package io.netty.handler.codec.protobuf;

import com.google.protobuf.f0;
import com.google.protobuf.g0;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public class ProtobufEncoder extends MessageToMessageEncoder<g0> {
    @Override // io.netty.handler.codec.MessageToMessageEncoder
    protected /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, g0 g0Var, List list) throws Exception {
        encode2(channelHandlerContext, g0Var, (List<Object>) list);
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    protected void encode2(ChannelHandlerContext channelHandlerContext, g0 g0Var, List<Object> list) throws Exception {
        if (g0Var instanceof f0) {
            list.add(Unpooled.wrappedBuffer(((f0) g0Var).toByteArray()));
        } else if (g0Var instanceof f0.a) {
            list.add(Unpooled.wrappedBuffer(((f0.a) g0Var).build().toByteArray()));
        }
    }
}

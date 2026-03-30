package io.netty.handler.codec.protobuf;

import com.google.protobuf.f0;
import com.google.protobuf.q;
import com.google.protobuf.s;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public class ProtobufDecoder extends MessageToMessageDecoder<ByteBuf> {
    private static final boolean HAS_PARSER;
    private final s extensionRegistry;
    private final f0 prototype;

    static {
        boolean z11 = false;
        try {
            f0.class.getDeclaredMethod("getParserForType", new Class[0]);
            z11 = true;
        } catch (Throwable unused) {
        }
        HAS_PARSER = z11;
    }

    public ProtobufDecoder(f0 f0Var) {
        this(f0Var, (q) null);
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    protected /* bridge */ /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List list) throws Exception {
        decode2(channelHandlerContext, byteBuf, (List<Object>) list);
    }

    public ProtobufDecoder(f0 f0Var, q qVar) {
        this(f0Var, (s) qVar);
    }

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    protected void decode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int iArrayOffset;
        byte[] bytes;
        int i11 = byteBuf.readableBytes();
        if (byteBuf.hasArray()) {
            bytes = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + byteBuf.readerIndex();
        } else {
            iArrayOffset = 0;
            bytes = ByteBufUtil.getBytes(byteBuf, byteBuf.readerIndex(), i11, false);
        }
        if (this.extensionRegistry == null) {
            if (HAS_PARSER) {
                list.add(this.prototype.getParserForType().h(bytes, iArrayOffset, i11));
                return;
            } else {
                list.add(this.prototype.newBuilderForType().m(bytes, iArrayOffset, i11).build());
                return;
            }
        }
        if (HAS_PARSER) {
            list.add(this.prototype.getParserForType().o(bytes, iArrayOffset, i11, this.extensionRegistry));
        } else {
            list.add(this.prototype.newBuilderForType().l(bytes, iArrayOffset, i11, this.extensionRegistry).build());
        }
    }

    public ProtobufDecoder(f0 f0Var, s sVar) {
        this.prototype = ((f0) ObjectUtil.checkNotNull(f0Var, "prototype")).getDefaultInstanceForType();
        this.extensionRegistry = sVar;
    }
}

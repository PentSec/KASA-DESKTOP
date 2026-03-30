package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.List;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public class LengthFieldPrepender extends MessageToMessageEncoder<ByteBuf> {
    private final ByteOrder byteOrder;
    private final int lengthAdjustment;
    private final int lengthFieldLength;
    private final boolean lengthIncludesLengthFieldLength;

    public LengthFieldPrepender(int i11) {
        this(i11, false);
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    protected /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List list) throws Exception {
        encode2(channelHandlerContext, byteBuf, (List<Object>) list);
    }

    public LengthFieldPrepender(int i11, boolean z11) {
        this(i11, 0, z11);
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    protected void encode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i11 = byteBuf.readableBytes() + this.lengthAdjustment;
        if (this.lengthIncludesLengthFieldLength) {
            i11 += this.lengthFieldLength;
        }
        ObjectUtil.checkPositiveOrZero(i11, Name.LENGTH);
        int i12 = this.lengthFieldLength;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 == 4) {
                        list.add(channelHandlerContext.alloc().buffer(4).order(this.byteOrder).writeInt(i11));
                    } else {
                        if (i12 != 8) {
                            throw new Error("should not reach here");
                        }
                        list.add(channelHandlerContext.alloc().buffer(8).order(this.byteOrder).writeLong(i11));
                    }
                } else {
                    if (i11 >= 16777216) {
                        throw new IllegalArgumentException("length does not fit into a medium integer: " + i11);
                    }
                    list.add(channelHandlerContext.alloc().buffer(3).order(this.byteOrder).writeMedium(i11));
                }
            } else {
                if (i11 >= 65536) {
                    throw new IllegalArgumentException("length does not fit into a short integer: " + i11);
                }
                list.add(channelHandlerContext.alloc().buffer(2).order(this.byteOrder).writeShort((short) i11));
            }
        } else {
            if (i11 >= 256) {
                throw new IllegalArgumentException("length does not fit into a byte: " + i11);
            }
            list.add(channelHandlerContext.alloc().buffer(1).order(this.byteOrder).writeByte((byte) i11));
        }
        list.add(byteBuf.retain());
    }

    public LengthFieldPrepender(int i11, int i12) {
        this(i11, i12, false);
    }

    public LengthFieldPrepender(int i11, int i12, boolean z11) {
        this(ByteOrder.BIG_ENDIAN, i11, i12, z11);
    }

    public LengthFieldPrepender(ByteOrder byteOrder, int i11, int i12, boolean z11) {
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4 && i11 != 8) {
            throw new IllegalArgumentException("lengthFieldLength must be either 1, 2, 3, 4, or 8: " + i11);
        }
        this.byteOrder = (ByteOrder) ObjectUtil.checkNotNull(byteOrder, "byteOrder");
        this.lengthFieldLength = i11;
        this.lengthIncludesLengthFieldLength = z11;
        this.lengthAdjustment = i12;
    }
}

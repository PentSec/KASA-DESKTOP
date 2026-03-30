package i90;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.ReferenceCountUtil;

/* JADX INFO: compiled from: P2PBaseHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends ChannelInboundHandlerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f77942a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ChannelHandlerContext f77943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected j90.a<byte[]> f77944c;

    /* JADX INFO: compiled from: P2PBaseHandler.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f77945a;

        static {
            int[] iArr = new int[IdleState.values().length];
            f77945a = iArr;
            try {
                iArr[IdleState.READER_IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77945a[IdleState.WRITER_IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void a(Throwable cause) {
        throw null;
    }

    public void b() {
        throw null;
    }

    public void c() throws Exception {
        throw null;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelActive(ChannelHandlerContext ctx) throws Exception {
        this.f77943b = ctx;
        c();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelInactive(ChannelHandlerContext ctx) throws Exception {
        b();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        ByteBuf byteBuf = (ByteBuf) msg;
        byte[] bArr = new byte[byteBuf.readableBytes()];
        byteBuf.getBytes(byteBuf.readerIndex(), bArr);
        e(bArr);
        ReferenceCountUtil.release(msg);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelReadComplete(ChannelHandlerContext ctx) throws Exception {
        super.channelReadComplete(ctx);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelRegistered(ChannelHandlerContext ctx) throws Exception {
        super.channelRegistered(ctx);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
        super.channelUnregistered(ctx);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelWritabilityChanged(ChannelHandlerContext ctx) throws Exception {
        super.channelWritabilityChanged(ctx);
    }

    public void e(byte[] data) {
        throw null;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public final void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        a(cause);
    }

    public final void f(byte[] data) {
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(data);
        ChannelHandlerContext channelHandlerContext = this.f77943b;
        if (channelHandlerContext != null) {
            channelHandlerContext.writeAndFlush(byteBufWrappedBuffer);
        }
    }

    public void g(j90.a<byte[]> handlerCallback) {
        this.f77944c = handlerCallback;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            int i11 = a.f77945a[((IdleStateEvent) evt).state().ordinal()];
            if (i11 == 1) {
                d(0);
            } else if (i11 != 2) {
                d(2);
            } else {
                d(1);
            }
        }
    }

    public void d(int state) {
    }
}

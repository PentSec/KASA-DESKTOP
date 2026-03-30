package ae0;

import com.tplink.ssh2.EnumSSH2Status;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

/* JADX INFO: compiled from: SSH2NioSocketHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class r extends SimpleChannelInboundHandler<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f400a;

    r(a aVar) {
        this.f400a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.channel.SimpleChannelInboundHandler
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void channelRead0(ChannelHandlerContext channelHandlerContext, byte[] bArr) throws Exception {
        a aVar = this.f400a;
        if (aVar != null) {
            aVar.c(bArr);
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.fireChannelActive();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.f400a != null) {
            this.f400a.d(new i(10), EnumSSH2Status.SSH2_STATUS_DISCONNECTED);
        }
        channelHandlerContext.fireChannelInactive();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.fireChannelReadComplete();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        channelHandlerContext.fireExceptionCaught(th2);
        if (this.f400a != null) {
            i iVar = new i(9);
            if (th2 != null) {
                iVar.c(th2.getMessage());
            }
            this.f400a.d(iVar, EnumSSH2Status.SSH2_STATUS_DISCONNECTED);
        }
        channelHandlerContext.channel().close();
    }
}

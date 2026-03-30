package p90;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.util.concurrent.Future;
import v70.d;

/* JADX INFO: compiled from: LocalProxyServer.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ChannelFuture f86355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EventLoopGroup f86356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EventLoopGroup f86357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServerBootstrap f86358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i90.c f86359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j90.a<byte[]> f86360f;

    /* JADX INFO: compiled from: LocalProxyServer.java */
    class a extends ChannelInitializer<SocketChannel> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.netty.channel.ChannelInitializer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void initChannel(SocketChannel ch2) {
            b.this.f86359e = new c();
            b.this.f86359e.g(b.this.f86360f);
            ch2.pipeline().addLast(b.this.f86359e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ChannelFuture future1) throws Exception {
        if (future1.isSuccess()) {
            this.f86360f.c();
            d.c("Local Proxy Server", "LocalServer start successfully");
            return;
        }
        this.f86360f.a();
        d.c("Local Proxy Server", "LocalServer start failure");
        future1.cause().printStackTrace();
        this.f86356b.shutdownGracefully();
        this.f86357c.shutdownGracefully();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [io.netty.channel.ChannelFuture] */
    private boolean i(int port) {
        if (port <= 0) {
            return false;
        }
        try {
            ?? Sync = this.f86358d.bind(port).sync();
            this.f86355a = Sync;
            Sync.addListener(new ChannelFutureListener() { // from class: p90.a
                @Override // io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) throws Exception {
                    this.f86354a.f((ChannelFuture) future);
                }
            });
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public void e() {
        d.c("Local Proxy Server", "close local server");
        ChannelFuture channelFuture = this.f86355a;
        if (channelFuture != null) {
            channelFuture.channel().close();
        }
        EventLoopGroup eventLoopGroup = this.f86357c;
        if (eventLoopGroup != null && !eventLoopGroup.isShutdown() && !this.f86357c.isShuttingDown()) {
            this.f86357c.shutdownGracefully();
        }
        EventLoopGroup eventLoopGroup2 = this.f86356b;
        if (eventLoopGroup2 == null || eventLoopGroup2.isShutdown() || this.f86356b.isShuttingDown()) {
            return;
        }
        this.f86356b.shutdownGracefully();
    }

    public void g(byte[] data) {
        i90.c cVar = this.f86359e;
        if (cVar == null) {
            return;
        }
        ((c) cVar).h(data);
    }

    public void h(j90.a<byte[]> localServerCallback) {
        this.f86360f = localServerCallback;
    }

    public int j() {
        this.f86356b = new NioEventLoopGroup(1);
        this.f86357c = new NioEventLoopGroup(1);
        ServerBootstrap serverBootstrap = new ServerBootstrap();
        this.f86358d = serverBootstrap;
        serverBootstrap.group(this.f86356b, this.f86357c);
        this.f86358d.channel(NioServerSocketChannel.class);
        ServerBootstrap serverBootstrap2 = this.f86358d;
        ChannelOption<Boolean> channelOption = ChannelOption.SO_KEEPALIVE;
        Boolean bool = Boolean.TRUE;
        serverBootstrap2.childOption(channelOption, bool);
        this.f86358d.option(ChannelOption.SO_REUSEADDR, bool);
        this.f86358d.option(ChannelOption.SO_BACKLOG, 4);
        this.f86358d.childOption(ChannelOption.SO_SNDBUF, 131072);
        this.f86358d.childOption(ChannelOption.SO_RCVBUF, 131072);
        this.f86358d.childHandler(new a());
        int i11 = 0;
        int iA = 0;
        while (i11 < 5) {
            iA = n90.c.a(20000, 10000);
            i11++;
            if (i(iA)) {
                break;
            }
            iA = -1;
        }
        return iA;
    }
}

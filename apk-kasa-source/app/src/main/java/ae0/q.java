package ae0;

import androidx.work.Data;
import com.tplink.ssh2.EnumSSH2Status;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.net.InetSocketAddress;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SSH2NioSocket.java */
/* JADX INFO: loaded from: classes6.dex */
public class q implements ae0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bootstrap f394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EventLoopGroup f395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Channel f396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ae0.a f398g;

    /* JADX INFO: compiled from: SSH2NioSocket.java */
    class a extends ChannelInitializer<SocketChannel> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.netty.channel.ChannelInitializer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void initChannel(SocketChannel socketChannel) throws Exception {
            socketChannel.pipeline().addLast(new g()).addLast(new h()).addLast(new r(q.this));
        }
    }

    q(String str, int i11, ae0.a aVar) {
        this.f392a = str;
        this.f393b = i11;
        this.f398g = aVar;
    }

    private i l() {
        ChannelFuture channelFutureConnect = this.f394c.connect(new InetSocketAddress(this.f392a, this.f393b));
        channelFutureConnect.awaitUninterruptibly();
        Channel channel = channelFutureConnect.channel();
        this.f396e = channel;
        channel.config().setRecvByteBufAllocator(new FixedRecvByteBufAllocator(Data.MAX_DATA_BYTES));
        return new i(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bootstrap m() {
        this.f395d = new NioEventLoopGroup();
        Bootstrap bootstrapHandler = new Bootstrap().group(this.f395d).channel(NioSocketChannel.class).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000).option(ChannelOption.RCVBUF_ALLOCATOR, new FixedRecvByteBufAllocator(Data.MAX_DATA_BYTES)).handler(new a());
        this.f394c = bootstrapHandler;
        return bootstrapHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i n() throws Exception {
        EventLoopGroup eventLoopGroup;
        Channel channel = this.f396e;
        if (channel != null) {
            channel.closeFuture().awaitUninterruptibly(1000L);
        }
        if (this.f394c != null && (eventLoopGroup = this.f395d) != null) {
            eventLoopGroup.shutdownGracefully();
        }
        return new i(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i o(Throwable th2) throws Exception {
        return new i(8, th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(i iVar) throws Exception {
        this.f397f = false;
        this.f396e = null;
        this.f394c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i q(Bootstrap bootstrap) throws Exception {
        return l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i r(i iVar) throws Exception {
        this.f397f = iVar.a() == 0;
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i s(byte[] bArr) throws Exception {
        if (!this.f397f) {
            return new i(4, "ssh2 nio socket is disconnected");
        }
        Channel channel = this.f396e;
        if (channel == null) {
            return new i(7, "ssh2 nio socket session is null");
        }
        channel.writeAndFlush(bArr);
        return new i(0);
    }

    @Override // ae0.a
    public void c(byte[] bArr) {
        ae0.a aVar = this.f398g;
        if (aVar != null) {
            aVar.c(bArr);
        }
    }

    @Override // ae0.a
    public void d(i iVar, EnumSSH2Status enumSSH2Status) {
        ae0.a aVar = this.f398g;
        if (aVar != null) {
            aVar.d(iVar, enumSSH2Status);
        }
    }

    ze0.q<i> j() {
        return ze0.q.Z(new Callable() { // from class: ae0.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f389a.n();
            }
        }).s0(new df0.l() { // from class: ae0.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return q.o((Throwable) obj);
            }
        }).G(new df0.g() { // from class: ae0.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f390a.p((i) obj);
            }
        });
    }

    ze0.t<i> k() {
        return ze0.q.Z(new Callable() { // from class: ae0.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f386a.m();
            }
        }).i0(new df0.l() { // from class: ae0.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f387a.q((Bootstrap) obj);
            }
        }).t0(new i(5, "nio socket address connect fail")).i0(new df0.l() { // from class: ae0.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f388a.r((i) obj);
            }
        });
    }

    ze0.t<i> t(byte[] bArr) {
        return ze0.q.h0(bArr).i0(new df0.l() { // from class: ae0.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f391a.s((byte[]) obj);
            }
        });
    }
}

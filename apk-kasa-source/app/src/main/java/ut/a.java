package ut;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

/* JADX INFO: compiled from: TUBPClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramChannel f90964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InetSocketAddress f90965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f90966c;

    public a(InetSocketAddress inetSocketAddress) {
        this.f90965b = inetSocketAddress;
    }

    public void a(int i11, String str) {
        b bVar = new b((byte) 1, (byte) 1, i11, str);
        this.f90966c = bVar;
        try {
            this.f90964a.send(ByteBuffer.wrap(bVar.d()), this.f90965b);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public void b() {
        qb0.a.d("TDP", "DatagramChannel.open");
        try {
            DatagramChannel datagramChannelOpen = DatagramChannel.open();
            this.f90964a = datagramChannelOpen;
            datagramChannelOpen.socket().setReuseAddress(true);
            this.f90964a.socket().setSoTimeout(8000);
            this.f90964a.configureBlocking(false);
            this.f90964a.socket().setBroadcast(true);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}

package com.tplinkra.network.transport.udp;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.transport.SocketProvider;
import com.tplinkra.network.transport.Transport;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes7.dex */
public class UDPClient implements Transport<UDPResponse> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SDKLogger f73450f = SDKLogger.v(AsyncUDPClient.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f73451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SocketProvider<DatagramSocket> f73455e;

    public UDPClient(String str, int i11, byte[] bArr, SocketProvider<DatagramSocket> socketProvider) {
        this.f73452b = str;
        this.f73453c = i11;
        this.f73451a = bArr;
        this.f73455e = socketProvider;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a */
    public UDPResponse call() throws Exception {
        return b();
    }

    public UDPResponse b() {
        boolean z11;
        byte[] bArr;
        int length;
        try {
            DatagramSocket socket = this.f73455e.getSocket();
            InetSocketAddress inetSocketAddress = new InetSocketAddress(InetAddress.getByName(this.f73452b), this.f73453c);
            byte[] bArr2 = this.f73451a;
            socket.send(new DatagramPacket(bArr2, bArr2.length, inetSocketAddress));
            DatagramPacket datagramPacket = new DatagramPacket(new byte[8192], 8192, inetSocketAddress);
            socket.setSoTimeout(this.f73454d);
            try {
                try {
                    socket.receive(datagramPacket);
                    z11 = false;
                } finally {
                    socket.close();
                }
            } catch (Exception e11) {
                f73450f.m(e11.getMessage());
                socket.close();
                z11 = true;
            }
            if (z11 || (length = datagramPacket.getLength()) <= 0) {
                bArr = null;
            } else {
                bArr = new byte[length];
                for (int i11 = 0; i11 < length; i11++) {
                    bArr[i11] = datagramPacket.getData()[i11];
                }
            }
            return new UDPResponse(null, bArr);
        } catch (Exception e12) {
            return new UDPResponse(e12, null);
        }
    }

    public void setTimeout(int i11) {
        this.f73454d = i11;
    }
}

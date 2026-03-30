package com.tplinkra.network.transport.tcp;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.NetworkConfig;
import com.tplinkra.network.transport.SocketProvider;
import com.tplinkra.network.transport.Transport;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class TCPClient<S extends Socket> implements Transport {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static SDKLogger f73436i = SDKLogger.v(TCPClient.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73439c = NetworkConfig.getInstance().a("tcp.client.connection.timeout", 5000);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73440d = NetworkConfig.getInstance().a("tcp.client.read.timeout", 5000);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private S f73441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f73442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f73443g;

    public TCPClient(String str, String str2, int i11, byte[] bArr, SocketProvider<S> socketProvider) {
        this.f73443g = str;
        this.f73437a = str2;
        this.f73438b = i11;
        this.f73442f = bArr;
        this.f73441e = socketProvider.getSocket();
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TCPResponse call() {
        return b();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplinkra.network.transport.tcp.TCPResponse b() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.network.transport.tcp.TCPClient.b():com.tplinkra.network.transport.tcp.TCPResponse");
    }

    public int getConnectionTimeout() {
        return this.f73439c;
    }

    public String getHost() {
        return this.f73437a;
    }

    public int getPort() {
        return this.f73438b;
    }

    public int getReadTimeout() {
        return this.f73440d;
    }

    public void setConnectionTimeout(int i11) {
        this.f73439c = i11;
    }

    public void setHost(String str) {
        this.f73437a = str;
    }

    public void setPort(int i11) {
        this.f73438b = i11;
    }

    public void setReadTimeout(int i11) {
        this.f73440d = i11;
    }
}

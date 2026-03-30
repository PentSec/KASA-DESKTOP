package com.tplinkra.network.transport.udp;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.transport.SocketProvider;
import java.net.DatagramSocket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes7.dex */
public class UDPSocketProvider implements SocketProvider<DatagramSocket> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static volatile SocketProvider<DatagramSocket> f73457b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f73456a = SDKLogger.v(UDPSocketProvider.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Object f73458c = new Object();

    public static SocketProvider<DatagramSocket> getInstance() {
        if (f73457b == null) {
            synchronized (f73458c) {
                f73457b = new UDPSocketProvider();
            }
        }
        return f73457b;
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DatagramSocket getSocket(int i11) {
        try {
            return new DatagramSocket(i11);
        } catch (SocketException e11) {
            f73456a.n(e11.getMessage(), e11);
            throw new RuntimeException(e11);
        }
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    public DatagramSocket getSocket() {
        try {
            return new DatagramSocket();
        } catch (SocketException e11) {
            f73456a.n(e11.getMessage(), e11);
            throw new RuntimeException(e11);
        }
    }
}

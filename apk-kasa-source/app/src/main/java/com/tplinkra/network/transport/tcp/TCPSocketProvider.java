package com.tplinkra.network.transport.tcp;

import com.tplinkra.network.transport.SocketProvider;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class TCPSocketProvider implements SocketProvider<Socket> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static volatile SocketProvider f73446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Object f73447b = new Object();

    protected TCPSocketProvider() {
    }

    public static SocketProvider getInstance() {
        if (f73446a == null) {
            synchronized (f73447b) {
                f73446a = new TCPSocketProvider();
            }
        }
        return f73446a;
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Socket getSocket(int i11) {
        return getSocket();
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    public Socket getSocket() {
        return new Socket();
    }
}

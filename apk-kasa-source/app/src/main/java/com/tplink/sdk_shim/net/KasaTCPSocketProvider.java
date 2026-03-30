package com.tplink.sdk_shim.net;

import android.net.Network;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.transport.SocketProvider;
import java.io.IOException;
import java.net.Socket;
import x7.l;

/* JADX INFO: loaded from: classes6.dex */
public class KasaTCPSocketProvider implements SocketProvider<Socket> {
    protected static volatile SocketProvider INSTANCE;
    private static SDKLogger logger = SDKLogger.v(KasaTCPSocketProvider.class);
    protected static final Object LOCK = new Object();

    public static SocketProvider getInstance() {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new KasaTCPSocketProvider();
            }
        }
        return INSTANCE;
    }

    public boolean isValid(Socket socket) {
        return true;
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    public Socket getSocket() {
        logger.k("getSocket");
        Socket socket = new Socket();
        try {
            synchronized (this) {
                Network networkU = l.x().u();
                if (networkU != null) {
                    networkU.bindSocket(socket);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return socket;
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    public Socket getSocket(int i11) {
        return getSocket();
    }
}

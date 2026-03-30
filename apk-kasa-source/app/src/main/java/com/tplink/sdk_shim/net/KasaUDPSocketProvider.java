package com.tplink.sdk_shim.net;

import android.net.Network;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.transport.SocketProvider;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.SocketException;
import x7.l;

/* JADX INFO: loaded from: classes6.dex */
public class KasaUDPSocketProvider implements SocketProvider<DatagramSocket> {
    protected static volatile SocketProvider INSTANCE;
    private static SDKLogger logger = SDKLogger.v(KasaUDPSocketProvider.class);
    protected static final Object LOCK = new Object();

    private DatagramSocket bindSocketToNetwork(DatagramSocket datagramSocket) {
        try {
            synchronized (this) {
                Network networkU = l.x().u();
                if (networkU != null) {
                    networkU.bindSocket(datagramSocket);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return datagramSocket;
    }

    public static SocketProvider getInstance() {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new KasaUDPSocketProvider();
            }
        }
        return INSTANCE;
    }

    public boolean isValid(DatagramSocket datagramSocket) {
        return true;
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    public DatagramSocket getSocket() {
        DatagramSocket datagramSocket;
        SocketException e11;
        logger.k("getSocket");
        try {
            datagramSocket = new DatagramSocket();
        } catch (SocketException e12) {
            datagramSocket = null;
            e11 = e12;
        }
        try {
            return bindSocketToNetwork(datagramSocket);
        } catch (SocketException e13) {
            e11 = e13;
            e11.printStackTrace();
            return datagramSocket;
        }
    }

    @Override // com.tplinkra.network.transport.SocketProvider
    public DatagramSocket getSocket(int i11) {
        logger.k("getSocket");
        DatagramSocket datagramSocket = null;
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket(i11);
            try {
                return bindSocketToNetwork(datagramSocket2);
            } catch (SocketException e11) {
                e = e11;
                datagramSocket = datagramSocket2;
                e.printStackTrace();
                return datagramSocket;
            }
        } catch (SocketException e12) {
            e = e12;
        }
    }
}

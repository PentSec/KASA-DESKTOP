package com.tplinkra.tpcommon.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.network.transport.SocketProvider;
import com.tplinkra.network.transport.udp.UDPSocketProvider;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes7.dex */
public class TPDeviceUDPBroadcastClient {
    private static final int MAX_LEN = 8192;
    private static final SDKLogger logger = SDKLogger.v(TPDeviceUDPBroadcastClient.class);
    private boolean isOpen;
    private DatagramSocket mDatagramSocket;
    private int mLocalPort;
    private byte[] rBuffer;
    private DatagramPacket rPacket;
    private String requestId;

    public TPDeviceUDPBroadcastClient(String str) {
        this(str, -1);
    }

    private SocketProvider getSocketProvider() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String uDPSocketProvider = Configuration.getConfig().getNetwork().getUDPConfig().getUDPSocketProvider();
        return !Utils.h0(uDPSocketProvider) ? (SocketProvider) Class.forName(uDPSocketProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]) : UDPSocketProvider.getInstance();
    }

    public void broadcast(byte[] bArr, int i11, String str) throws IOException {
        if (this.mDatagramSocket == null) {
            throw new IllegalStateException("must invoke open function first to create socket.");
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.mDatagramSocket.send(new DatagramPacket(bArr, bArr.length, new InetSocketAddress(str, i11)));
    }

    public void close() {
        DatagramSocket datagramSocket = this.mDatagramSocket;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.mDatagramSocket = null;
            this.isOpen = false;
        }
    }

    public String getPeerIp() {
        DatagramPacket datagramPacket = this.rPacket;
        return datagramPacket != null ? datagramPacket.getAddress().getHostAddress() : "";
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void open() throws Exception {
        SocketProvider socketProvider = getSocketProvider();
        close();
        try {
            int i11 = this.mLocalPort;
            if (i11 != -1) {
                this.mDatagramSocket = (DatagramSocket) socketProvider.getSocket(i11);
            } else {
                this.mDatagramSocket = (DatagramSocket) socketProvider.getSocket();
            }
            this.mDatagramSocket.setBroadcast(true);
            this.isOpen = true;
        } catch (Exception e11) {
            this.isOpen = false;
            throw e11;
        }
    }

    public byte[] receive(int i11) {
        if (this.mDatagramSocket == null) {
            throw new IllegalStateException("must invoke open function first to create socket.");
        }
        if (this.rPacket == null) {
            byte[] bArr = this.rBuffer;
            this.rPacket = new DatagramPacket(bArr, bArr.length);
        }
        try {
            this.mDatagramSocket.setSoTimeout(i11);
        } catch (SocketException e11) {
            logger.d(this.requestId, e11);
        }
        try {
            this.mDatagramSocket.receive(this.rPacket);
            int length = this.rPacket.getLength();
            if (length <= 0) {
                return null;
            }
            byte[] bArr2 = new byte[length];
            for (int i12 = 0; i12 < length; i12++) {
                bArr2[i12] = this.rPacket.getData()[i12];
            }
            return bArr2;
        } catch (SocketTimeoutException unused) {
            return null;
        } catch (Exception e12) {
            logger.d(this.requestId, e12);
            return null;
        }
    }

    public TPDeviceUDPBroadcastClient(String str, int i11) {
        this.rBuffer = new byte[8192];
        this.requestId = str;
        this.mLocalPort = i11;
        this.isOpen = false;
    }
}

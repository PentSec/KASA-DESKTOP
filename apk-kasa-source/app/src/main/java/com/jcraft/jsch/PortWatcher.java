package com.jcraft.jsch;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
class PortWatcher implements Runnable {
    private static InetAddress anyLocalAddress;
    private static Vector pool = new Vector();
    InetAddress boundaddress;
    int connectTimeout = 0;
    String host;
    int lport;
    int rport;
    Session session;

    /* JADX INFO: renamed from: ss, reason: collision with root package name */
    ServerSocket f9685ss;
    Runnable thread;

    static {
        anyLocalAddress = null;
        try {
            anyLocalAddress = InetAddress.getByName("0.0.0.0");
        } catch (UnknownHostException unused) {
        }
    }

    PortWatcher(Session session, String str, int i11, String str2, int i12, ServerSocketFactory serverSocketFactory) throws JSchException {
        int localPort;
        this.session = session;
        this.lport = i11;
        this.host = str2;
        this.rport = i12;
        try {
            InetAddress byName = InetAddress.getByName(str);
            this.boundaddress = byName;
            ServerSocket serverSocket = serverSocketFactory == null ? new ServerSocket(i11, 0, this.boundaddress) : serverSocketFactory.createServerSocket(i11, 0, byName);
            this.f9685ss = serverSocket;
            if (i11 != 0 || (localPort = serverSocket.getLocalPort()) == -1) {
                return;
            }
            this.lport = localPort;
        } catch (Exception e11) {
            throw new JSchException("PortForwardingL: local port " + str + SSLClient.COLON + i11 + " cannot be bound.", e11);
        }
    }

    static PortWatcher addPort(Session session, String str, int i11, String str2, int i12, ServerSocketFactory serverSocketFactory) throws JSchException {
        String strNormalize = normalize(str);
        if (getPort(session, strNormalize, i11) == null) {
            PortWatcher portWatcher = new PortWatcher(session, strNormalize, i11, str2, i12, serverSocketFactory);
            pool.addElement(portWatcher);
            return portWatcher;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + SSLClient.COLON + i11 + " is already registered.");
    }

    static void delPort(Session session, String str, int i11) throws JSchException {
        String strNormalize = normalize(str);
        PortWatcher port = getPort(session, strNormalize, i11);
        if (port != null) {
            port.delete();
            pool.removeElement(port);
            return;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + SSLClient.COLON + i11 + " is not registered.");
    }

    static PortWatcher getPort(Session session, String str, int i11) throws JSchException {
        InetAddress inetAddress;
        try {
            InetAddress byName = InetAddress.getByName(str);
            synchronized (pool) {
                for (int i12 = 0; i12 < pool.size(); i12++) {
                    PortWatcher portWatcher = (PortWatcher) pool.elementAt(i12);
                    if (portWatcher.session == session && portWatcher.lport == i11 && (((inetAddress = anyLocalAddress) != null && portWatcher.boundaddress.equals(inetAddress)) || portWatcher.boundaddress.equals(byName))) {
                        return portWatcher;
                    }
                }
                return null;
            }
        } catch (UnknownHostException e11) {
            throw new JSchException("PortForwardingL: invalid address " + str + " specified.", e11);
        }
    }

    static String[] getPortForwarding(Session session) {
        int i11;
        Vector vector = new Vector();
        synchronized (pool) {
            for (int i12 = 0; i12 < pool.size(); i12++) {
                PortWatcher portWatcher = (PortWatcher) pool.elementAt(i12);
                if (portWatcher.session == session) {
                    vector.addElement(portWatcher.lport + SSLClient.COLON + portWatcher.host + SSLClient.COLON + portWatcher.rport);
                }
            }
        }
        String[] strArr = new String[vector.size()];
        for (i11 = 0; i11 < vector.size(); i11++) {
            strArr[i11] = (String) vector.elementAt(i11);
        }
        return strArr;
    }

    private static String normalize(String str) {
        return str != null ? (str.length() == 0 || str.equals("*")) ? "0.0.0.0" : str.equals("localhost") ? "127.0.0.1" : str : str;
    }

    void delete() {
        this.thread = null;
        try {
            ServerSocket serverSocket = this.f9685ss;
            if (serverSocket != null) {
                serverSocket.close();
            }
            this.f9685ss = null;
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.thread = this;
        while (this.thread != null) {
            try {
                Socket socketAccept = this.f9685ss.accept();
                socketAccept.setTcpNoDelay(true);
                InputStream inputStream = socketAccept.getInputStream();
                OutputStream outputStream = socketAccept.getOutputStream();
                ChannelDirectTCPIP channelDirectTCPIP = new ChannelDirectTCPIP();
                channelDirectTCPIP.init();
                channelDirectTCPIP.setInputStream(inputStream);
                channelDirectTCPIP.setOutputStream(outputStream);
                this.session.addChannel(channelDirectTCPIP);
                channelDirectTCPIP.setHost(this.host);
                channelDirectTCPIP.setPort(this.rport);
                channelDirectTCPIP.setOrgIPAddress(socketAccept.getInetAddress().getHostAddress());
                channelDirectTCPIP.setOrgPort(socketAccept.getPort());
                channelDirectTCPIP.connect(this.connectTimeout);
            } catch (Exception unused) {
            }
        }
        delete();
    }

    void setConnectTimeout(int i11) {
        this.connectTimeout = i11;
    }

    static void delPort(Session session) {
        synchronized (pool) {
            PortWatcher[] portWatcherArr = new PortWatcher[pool.size()];
            int i11 = 0;
            for (int i12 = 0; i12 < pool.size(); i12++) {
                PortWatcher portWatcher = (PortWatcher) pool.elementAt(i12);
                if (portWatcher.session == session) {
                    portWatcher.delete();
                    portWatcherArr[i11] = portWatcher;
                    i11++;
                }
            }
            for (int i13 = 0; i13 < i11; i13++) {
                pool.removeElement(portWatcherArr[i13]);
            }
        }
    }
}

package com.jcraft.jsch;

import com.jcraft.jsch.Channel;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.InputStream;
import java.io.PipedOutputStream;
import java.net.Socket;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ChannelForwardedTCPIP extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final int TIMEOUT = 10000;
    private static Vector pool = new Vector();
    private Socket socket = null;
    private ForwardedTCPIPDaemon daemon = null;
    private Config config = null;

    static abstract class Config {
        String address_to_bind;
        int allocated_rport;
        int rport;
        Session session;
        String target;

        Config() {
        }
    }

    static class ConfigDaemon extends Config {
        Object[] arg;

        ConfigDaemon() {
        }
    }

    static class ConfigLHost extends Config {
        SocketFactory factory;
        int lport;

        ConfigLHost() {
        }
    }

    ChannelForwardedTCPIP() {
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
        this.f9663io = new IO();
        this.connected = true;
    }

    static void addPort(Session session, String str, int i11, int i12, String str2, int i13, SocketFactory socketFactory) throws JSchException {
        String strNormalize = normalize(str);
        synchronized (pool) {
            if (getPort(session, strNormalize, i11) != null) {
                throw new JSchException("PortForwardingR: remote port " + i11 + " is already registered.");
            }
            ConfigLHost configLHost = new ConfigLHost();
            configLHost.session = session;
            configLHost.rport = i11;
            configLHost.allocated_rport = i12;
            configLHost.target = str2;
            configLHost.lport = i13;
            configLHost.address_to_bind = strNormalize;
            configLHost.factory = socketFactory;
            pool.addElement(configLHost);
        }
    }

    static void delPort(ChannelForwardedTCPIP channelForwardedTCPIP) {
        Session session;
        Config config;
        try {
            session = channelForwardedTCPIP.getSession();
        } catch (JSchException unused) {
            session = null;
        }
        if (session == null || (config = channelForwardedTCPIP.config) == null) {
            return;
        }
        delPort(session, config.rport);
    }

    private static Config getPort(Session session, String str, int i11) {
        int i12;
        synchronized (pool) {
            for (int i13 = 0; i13 < pool.size(); i13++) {
                Config config = (Config) pool.elementAt(i13);
                if (config.session == session && (((i12 = config.rport) == i11 || (i12 == 0 && config.allocated_rport == i11)) && (str == null || config.address_to_bind.equals(str)))) {
                    return config;
                }
            }
            return null;
        }
    }

    static String[] getPortForwarding(Session session) {
        int i11;
        Vector vector = new Vector();
        synchronized (pool) {
            for (int i12 = 0; i12 < pool.size(); i12++) {
                Config config = (Config) pool.elementAt(i12);
                if (config instanceof ConfigDaemon) {
                    vector.addElement(config.allocated_rport + SSLClient.COLON + config.target + SSLClient.COLON);
                } else {
                    vector.addElement(config.allocated_rport + SSLClient.COLON + config.target + SSLClient.COLON + ((ConfigLHost) config).lport);
                }
            }
        }
        String[] strArr = new String[vector.size()];
        for (i11 = 0; i11 < vector.size(); i11++) {
            strArr[i11] = (String) vector.elementAt(i11);
        }
        return strArr;
    }

    static String normalize(String str) {
        return str == null ? "localhost" : (str.length() == 0 || str.equals("*")) ? "" : str;
    }

    private void setSocketFactory(SocketFactory socketFactory) {
        Config config = this.config;
        if (config == null || !(config instanceof ConfigLHost)) {
            return;
        }
        ((ConfigLHost) config).factory = socketFactory;
    }

    @Override // com.jcraft.jsch.Channel
    void getData(Buffer buffer) {
        Session session;
        setRecipient(buffer.getInt());
        setRemoteWindowSize(buffer.getUInt());
        setRemotePacketSize(buffer.getInt());
        byte[] string = buffer.getString();
        int i11 = buffer.getInt();
        buffer.getString();
        buffer.getInt();
        try {
            session = getSession();
        } catch (JSchException unused) {
            session = null;
        }
        Config port = getPort(session, Util.byte2str(string), i11);
        this.config = port;
        if (port == null) {
            this.config = getPort(session, null, i11);
        }
        if (this.config == null && JSch.getLogger().isEnabled(3)) {
            JSch.getLogger().log(3, "ChannelForwardedTCPIP: " + Util.byte2str(string) + SSLClient.COLON + i11 + " is not registered.");
        }
    }

    public int getRemotePort() {
        Config config = this.config;
        if (config != null) {
            return config.rport;
        }
        return 0;
    }

    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    public void run() {
        IO io2;
        InputStream inputStream;
        try {
            Config config = this.config;
            if (config instanceof ConfigDaemon) {
                ConfigDaemon configDaemon = (ConfigDaemon) config;
                this.daemon = (ForwardedTCPIPDaemon) Class.forName(configDaemon.target).newInstance();
                PipedOutputStream pipedOutputStream = new PipedOutputStream();
                this.f9663io.setInputStream(new Channel.PassiveInputStream(pipedOutputStream, 32768), false);
                this.daemon.setChannel(this, getInputStream(), pipedOutputStream);
                this.daemon.setArg(configDaemon.arg);
                new Thread(this.daemon).start();
            } else {
                ConfigLHost configLHost = (ConfigLHost) config;
                SocketFactory socketFactory = configLHost.factory;
                Socket socketCreateSocket = socketFactory == null ? Util.createSocket(configLHost.target, configLHost.lport, 10000) : socketFactory.createSocket(configLHost.target, configLHost.lport);
                this.socket = socketCreateSocket;
                socketCreateSocket.setTcpNoDelay(true);
                this.f9663io.setInputStream(this.socket.getInputStream());
                this.f9663io.setOutputStream(this.socket.getOutputStream());
            }
            sendOpenConfirmation();
            this.thread = Thread.currentThread();
            Buffer buffer = new Buffer(this.rmpsize);
            Packet packet = new Packet(buffer);
            try {
                Session session = getSession();
                while (true) {
                    if (this.thread == null || (io2 = this.f9663io) == null || (inputStream = io2.f9680in) == null) {
                        break;
                    }
                    int i11 = inputStream.read(buffer.buffer, 14, (r4.length - 14) - 128);
                    if (i11 <= 0) {
                        eof();
                        break;
                    }
                    packet.reset();
                    buffer.putByte((byte) 94);
                    buffer.putInt(this.recipient);
                    buffer.putInt(i11);
                    buffer.skip(i11);
                    synchronized (this) {
                        if (this.close) {
                            break;
                        } else {
                            session.write(packet, this, i11);
                        }
                    }
                }
            } catch (Exception unused) {
            }
            disconnect();
        } catch (Exception unused2) {
            sendOpenFailure(1);
            this.close = true;
            disconnect();
        }
    }

    static void delPort(Session session, int i11) {
        delPort(session, null, i11);
    }

    static void delPort(Session session, String str, int i11) {
        synchronized (pool) {
            Config port = getPort(session, normalize(str), i11);
            if (port == null) {
                port = getPort(session, null, i11);
            }
            if (port == null) {
                return;
            }
            pool.removeElement(port);
            if (str == null) {
                str = port.address_to_bind;
            }
            if (str == null) {
                str = "0.0.0.0";
            }
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            try {
                packet.reset();
                buffer.putByte((byte) 80);
                buffer.putString(Util.str2byte("cancel-tcpip-forward"));
                buffer.putByte((byte) 0);
                buffer.putString(Util.str2byte(str));
                buffer.putInt(i11);
                session.write(packet);
            } catch (Exception unused) {
            }
        }
    }

    static void addPort(Session session, String str, int i11, int i12, String str2, Object[] objArr) throws JSchException {
        String strNormalize = normalize(str);
        synchronized (pool) {
            if (getPort(session, strNormalize, i11) == null) {
                ConfigDaemon configDaemon = new ConfigDaemon();
                configDaemon.session = session;
                configDaemon.rport = i11;
                configDaemon.allocated_rport = i11;
                configDaemon.target = str2;
                configDaemon.arg = objArr;
                configDaemon.address_to_bind = strNormalize;
                pool.addElement(configDaemon);
            } else {
                throw new JSchException("PortForwardingR: remote port " + i11 + " is already registered.");
            }
        }
    }

    static void delPort(Session session) {
        int[] iArr;
        int i11;
        int i12;
        synchronized (pool) {
            iArr = new int[pool.size()];
            i12 = 0;
            for (int i13 = 0; i13 < pool.size(); i13++) {
                Config config = (Config) pool.elementAt(i13);
                if (config.session == session) {
                    iArr[i12] = config.rport;
                    i12++;
                }
            }
        }
        for (i11 = 0; i11 < i12; i11++) {
            delPort(session, iArr[i11]);
        }
    }
}

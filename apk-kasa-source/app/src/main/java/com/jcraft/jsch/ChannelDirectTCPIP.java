package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ChannelDirectTCPIP extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final byte[] _type = Util.str2byte("direct-tcpip");
    String host;
    String originator_IP_address = "127.0.0.1";
    int originator_port = 0;
    int port;

    ChannelDirectTCPIP() {
        this.type = _type;
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
    }

    @Override // com.jcraft.jsch.Channel
    public void connect(int i11) throws JSchException {
        this.connectTimeout = i11;
        try {
            Session session = getSession();
            if (!session.isConnected()) {
                throw new JSchException("session is down");
            }
            if (this.f9663io.f9680in == null) {
                sendChannelOpen();
                return;
            }
            Thread thread = new Thread(this);
            this.thread = thread;
            thread.setName("DirectTCPIP thread " + session.getHost());
            boolean z11 = session.daemon_thread;
            if (z11) {
                this.thread.setDaemon(z11);
            }
            this.thread.start();
        } catch (Exception e11) {
            this.f9663io.close();
            this.f9663io = null;
            Channel.del(this);
            if (e11 instanceof JSchException) {
                throw ((JSchException) e11);
            }
        }
    }

    @Override // com.jcraft.jsch.Channel
    protected Packet genChannelOpenPacket() {
        Buffer buffer = new Buffer(this.host.length() + 50 + this.originator_IP_address.length() + 128);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.f9662id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        buffer.putString(Util.str2byte(this.host));
        buffer.putInt(this.port);
        buffer.putString(Util.str2byte(this.originator_IP_address));
        buffer.putInt(this.originator_port);
        return packet;
    }

    @Override // com.jcraft.jsch.Channel
    void init() {
        this.f9663io = new IO();
    }

    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    public void run() {
        IO io2;
        InputStream inputStream;
        try {
            sendChannelOpen();
            Buffer buffer = new Buffer(this.rmpsize);
            Packet packet = new Packet(buffer);
            Session session = getSession();
            while (true) {
                if (!isConnected() || this.thread == null || (io2 = this.f9663io) == null || (inputStream = io2.f9680in) == null) {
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
            eof();
            disconnect();
        } catch (Exception unused) {
            if (!this.connected) {
                this.connected = true;
            }
            disconnect();
        }
    }

    public void setHost(String str) {
        this.host = str;
    }

    @Override // com.jcraft.jsch.Channel
    public void setInputStream(InputStream inputStream) {
        this.f9663io.setInputStream(inputStream);
    }

    public void setOrgIPAddress(String str) {
        this.originator_IP_address = str;
    }

    public void setOrgPort(int i11) {
        this.originator_port = i11;
    }

    @Override // com.jcraft.jsch.Channel
    public void setOutputStream(OutputStream outputStream) {
        this.f9663io.setOutputStream(outputStream);
    }

    public void setPort(int i11) {
        this.port = i11;
    }
}

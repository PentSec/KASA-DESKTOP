package com.jcraft.jsch;

import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Channel implements Runnable {
    static final int SSH_MSG_CHANNEL_OPEN_CONFIRMATION = 91;
    static final int SSH_MSG_CHANNEL_OPEN_FAILURE = 92;
    static final int SSH_MSG_CHANNEL_WINDOW_ADJUST = 93;
    static final int SSH_OPEN_ADMINISTRATIVELY_PROHIBITED = 1;
    static final int SSH_OPEN_CONNECT_FAILED = 2;
    static final int SSH_OPEN_RESOURCE_SHORTAGE = 4;
    static final int SSH_OPEN_UNKNOWN_CHANNEL_TYPE = 3;
    static int index;
    private static Vector pool = new Vector();

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    int f9662id;
    private Session session;
    volatile int recipient = -1;
    protected byte[] type = Util.str2byte("foo");
    volatile int lwsize_max = 1048576;
    volatile int lwsize = this.lwsize_max;
    volatile int lmpsize = 16384;
    volatile long rwsize = 0;
    volatile int rmpsize = 0;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    IO f9663io = null;
    Thread thread = null;
    volatile boolean eof_local = false;
    volatile boolean eof_remote = false;
    volatile boolean close = false;
    volatile boolean connected = false;
    volatile boolean open_confirmation = false;
    volatile int exitstatus = -1;
    volatile int reply = 0;
    volatile int connectTimeout = 0;
    int notifyme = 0;

    Channel() {
        synchronized (pool) {
            int i11 = index;
            index = i11 + 1;
            this.f9662id = i11;
            pool.addElement(this);
        }
    }

    static void del(Channel channel) {
        synchronized (pool) {
            pool.removeElement(channel);
        }
    }

    static void disconnect(Session session) {
        Channel[] channelArr;
        int i11;
        int i12;
        synchronized (pool) {
            channelArr = new Channel[pool.size()];
            i12 = 0;
            for (int i13 = 0; i13 < pool.size(); i13++) {
                try {
                    Channel channel = (Channel) pool.elementAt(i13);
                    if (channel.session == session) {
                        int i14 = i12 + 1;
                        try {
                            channelArr[i12] = channel;
                        } catch (Exception unused) {
                        }
                        i12 = i14;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        for (i11 = 0; i11 < i12; i11++) {
            channelArr[i11].disconnect();
        }
    }

    static Channel getChannel(String str) {
        if (str.equals("session")) {
            return new ChannelSession();
        }
        if (str.equals("shell")) {
            return new ChannelShell();
        }
        if (str.equals("exec")) {
            return new ChannelExec();
        }
        if (str.equals("x11")) {
            return new ChannelX11();
        }
        if (str.equals("auth-agent@openssh.com")) {
            return new ChannelAgentForwarding();
        }
        if (str.equals("direct-tcpip")) {
            return new ChannelDirectTCPIP();
        }
        if (str.equals("forwarded-tcpip")) {
            return new ChannelForwardedTCPIP();
        }
        if (str.equals("sftp")) {
            return new ChannelSftp();
        }
        if (str.equals("subsystem")) {
            return new ChannelSubsystem();
        }
        return null;
    }

    synchronized void addRemoteWindowSize(long j11) {
        this.rwsize += j11;
        if (this.notifyme > 0) {
            notifyAll();
        }
    }

    void close() {
        if (this.close) {
            return;
        }
        this.close = true;
        this.eof_remote = true;
        this.eof_local = true;
        int recipient = getRecipient();
        if (recipient == -1) {
            return;
        }
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 97);
            buffer.putInt(recipient);
            synchronized (this) {
                getSession().write(packet);
            }
        } catch (Exception unused) {
        }
    }

    public void connect() throws JSchException {
        connect(0);
    }

    void eof() {
        if (this.eof_local) {
            return;
        }
        this.eof_local = true;
        int recipient = getRecipient();
        if (recipient == -1) {
            return;
        }
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 96);
            buffer.putInt(recipient);
            synchronized (this) {
                if (!this.close) {
                    getSession().write(packet);
                }
            }
        } catch (Exception unused) {
        }
    }

    void eof_remote() {
        this.eof_remote = true;
        try {
            this.f9663io.out_close();
        } catch (NullPointerException unused) {
        }
    }

    protected Packet genChannelOpenPacket() {
        Buffer buffer = new Buffer(100);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.f9662id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        return packet;
    }

    void getData(Buffer buffer) {
        setRecipient(buffer.getInt());
        setRemoteWindowSize(buffer.getUInt());
        setRemotePacketSize(buffer.getInt());
    }

    public int getExitStatus() {
        return this.exitstatus;
    }

    public InputStream getExtInputStream() throws IOException {
        int i11;
        try {
            i11 = Integer.parseInt(getSession().getConfig("max_input_buffer_size"));
        } catch (Exception unused) {
            i11 = 32768;
        }
        MyPipedInputStream myPipedInputStream = new MyPipedInputStream(this, 32768, i11);
        this.f9663io.setExtOutputStream(new PassiveOutputStream(myPipedInputStream, 32768 < i11), false);
        return myPipedInputStream;
    }

    public int getId() {
        return this.f9662id;
    }

    public InputStream getInputStream() throws IOException {
        int i11;
        try {
            i11 = Integer.parseInt(getSession().getConfig("max_input_buffer_size"));
        } catch (Exception unused) {
            i11 = 32768;
        }
        MyPipedInputStream myPipedInputStream = new MyPipedInputStream(this, 32768, i11);
        this.f9663io.setOutputStream(new PassiveOutputStream(myPipedInputStream, 32768 < i11), false);
        return myPipedInputStream;
    }

    public OutputStream getOutputStream() throws IOException {
        return new OutputStream() { // from class: com.jcraft.jsch.Channel.1
            private int dataLen = 0;
            private Buffer buffer = null;
            private Packet packet = null;
            private boolean closed = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            byte[] f9664b = new byte[1];

            private synchronized void init() throws IOException {
                this.buffer = new Buffer(Channel.this.rmpsize);
                this.packet = new Packet(this.buffer);
                if ((this.buffer.buffer.length - 14) - 128 <= 0) {
                    this.buffer = null;
                    this.packet = null;
                    throw new IOException("failed to initialize the channel.");
                }
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (this.packet == null) {
                    try {
                        init();
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (this.closed) {
                    return;
                }
                if (this.dataLen > 0) {
                    flush();
                }
                this.eof();
                this.closed = true;
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                if (this.closed) {
                    throw new IOException("Already closed");
                }
                if (this.dataLen == 0) {
                    return;
                }
                this.packet.reset();
                this.buffer.putByte((byte) 94);
                this.buffer.putInt(Channel.this.recipient);
                this.buffer.putInt(this.dataLen);
                this.buffer.skip(this.dataLen);
                try {
                    int i11 = this.dataLen;
                    this.dataLen = 0;
                    synchronized (this) {
                        if (!this.close) {
                            Channel.this.getSession().write(this.packet, this, i11);
                        }
                    }
                } catch (Exception e11) {
                    close();
                    throw new IOException(e11.toString());
                }
            }

            @Override // java.io.OutputStream
            public void write(int i11) throws IOException {
                byte[] bArr = this.f9664b;
                bArr[0] = (byte) i11;
                write(bArr, 0, 1);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i11, int i12) throws IOException {
                if (this.packet == null) {
                    init();
                }
                if (!this.closed) {
                    byte[] bArr2 = this.buffer.buffer;
                    int length = bArr2.length;
                    while (i12 > 0) {
                        int i13 = this.dataLen;
                        int i14 = i12 > (length - (i13 + 14)) + (-128) ? (length - (i13 + 14)) - 128 : i12;
                        if (i14 <= 0) {
                            flush();
                        } else {
                            System.arraycopy(bArr, i11, bArr2, i13 + 14, i14);
                            this.dataLen += i14;
                            i11 += i14;
                            i12 -= i14;
                        }
                    }
                    return;
                }
                throw new IOException("Already closed");
            }
        };
    }

    int getRecipient() {
        return this.recipient;
    }

    public Session getSession() throws JSchException {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        throw new JSchException("session is not available");
    }

    public boolean isClosed() {
        return this.close;
    }

    public boolean isConnected() {
        Session session = this.session;
        return session != null && session.isConnected() && this.connected;
    }

    public boolean isEOF() {
        return this.eof_remote;
    }

    protected void sendChannelOpen() throws Exception {
        Session session = getSession();
        if (!session.isConnected()) {
            throw new JSchException("session is down");
        }
        session.write(genChannelOpenPacket());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.connectTimeout;
        int i11 = j11 != 0 ? 1 : PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
        synchronized (this) {
            while (getRecipient() == -1 && session.isConnected() && i11 > 0) {
                if (j11 <= 0 || System.currentTimeMillis() - jCurrentTimeMillis <= j11) {
                    long j12 = j11 == 0 ? 10L : j11;
                    try {
                        this.notifyme = 1;
                        wait(j12);
                    } catch (InterruptedException unused) {
                    } catch (Throwable th2) {
                        this.notifyme = 0;
                        throw th2;
                    }
                    this.notifyme = 0;
                    i11--;
                } else {
                    i11 = 0;
                }
            }
        }
        if (!session.isConnected()) {
            throw new JSchException("session is down");
        }
        if (getRecipient() == -1) {
            throw new JSchException("channel is not opened.");
        }
        if (!this.open_confirmation) {
            throw new JSchException("channel is not opened.");
        }
        this.connected = true;
    }

    protected void sendOpenConfirmation() throws Exception {
        Buffer buffer = new Buffer(100);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 91);
        buffer.putInt(getRecipient());
        buffer.putInt(this.f9662id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        getSession().write(packet);
    }

    protected void sendOpenFailure(int i11) {
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 92);
            buffer.putInt(getRecipient());
            buffer.putInt(i11);
            buffer.putString(Util.str2byte("open failed"));
            buffer.putString(Util.empty);
            getSession().write(packet);
        } catch (Exception unused) {
        }
    }

    public void sendSignal(String str) throws Exception {
        RequestSignal requestSignal = new RequestSignal();
        requestSignal.setSignal(str);
        requestSignal.request(getSession(), this);
    }

    void setExitStatus(int i11) {
        this.exitstatus = i11;
    }

    public void setExtOutputStream(OutputStream outputStream) {
        this.f9663io.setExtOutputStream(outputStream, false);
    }

    public void setInputStream(InputStream inputStream) {
        this.f9663io.setInputStream(inputStream, false);
    }

    void setLocalPacketSize(int i11) {
        this.lmpsize = i11;
    }

    void setLocalWindowSize(int i11) {
        this.lwsize = i11;
    }

    void setLocalWindowSizeMax(int i11) {
        this.lwsize_max = i11;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.f9663io.setOutputStream(outputStream, false);
    }

    synchronized void setRecipient(int i11) {
        this.recipient = i11;
        if (this.notifyme > 0) {
            notifyAll();
        }
    }

    void setRemotePacketSize(int i11) {
        this.rmpsize = i11;
    }

    synchronized void setRemoteWindowSize(long j11) {
        this.rwsize = j11;
    }

    void setSession(Session session) {
        this.session = session;
    }

    void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    void write_ext(byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.f9663io.put_ext(bArr, i11, i12);
        } catch (NullPointerException unused) {
        }
    }

    public void connect(int i11) throws JSchException {
        this.connectTimeout = i11;
        try {
            sendChannelOpen();
            start();
        } catch (Exception e11) {
            this.connected = false;
            disconnect();
            if (!(e11 instanceof JSchException)) {
                throw new JSchException(e11.toString(), e11);
            }
            throw ((JSchException) e11);
        }
    }

    public void setExtOutputStream(OutputStream outputStream, boolean z11) {
        this.f9663io.setExtOutputStream(outputStream, z11);
    }

    public void setInputStream(InputStream inputStream, boolean z11) {
        this.f9663io.setInputStream(inputStream, z11);
    }

    public void setOutputStream(OutputStream outputStream, boolean z11) {
        this.f9663io.setOutputStream(outputStream, z11);
    }

    void write(byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.f9663io.put(bArr, i11, i12);
        } catch (NullPointerException unused) {
        }
    }

    class MyPipedInputStream extends PipedInputStream {
        private int BUFFER_SIZE;
        private int max_buffer_size;

        MyPipedInputStream() throws IOException {
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
        }

        private int freeSpace() {
            int length = ((PipedInputStream) this).out;
            int i11 = ((PipedInputStream) this).in;
            if (length < i11) {
                length = ((PipedInputStream) this).buffer.length;
            } else {
                if (i11 >= length) {
                    return 0;
                }
                if (i11 == -1) {
                    return ((PipedInputStream) this).buffer.length;
                }
            }
            return length - i11;
        }

        synchronized void checkSpace(int i11) throws IOException {
            int i12;
            int iFreeSpace = freeSpace();
            if (iFreeSpace < i11) {
                byte[] bArr = ((PipedInputStream) this).buffer;
                int length = bArr.length - iFreeSpace;
                int length2 = bArr.length;
                while (length2 - length < i11) {
                    length2 *= 2;
                }
                int i13 = this.max_buffer_size;
                if (length2 > i13) {
                    length2 = i13;
                }
                if (length2 - length < i11) {
                    return;
                }
                byte[] bArr2 = new byte[length2];
                int i14 = ((PipedInputStream) this).out;
                int i15 = ((PipedInputStream) this).in;
                if (i14 < i15) {
                    byte[] bArr3 = ((PipedInputStream) this).buffer;
                    System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
                } else if (i15 < i14) {
                    if (i15 != -1) {
                        System.arraycopy(((PipedInputStream) this).buffer, 0, bArr2, 0, i15);
                        byte[] bArr4 = ((PipedInputStream) this).buffer;
                        int i16 = ((PipedInputStream) this).out;
                        System.arraycopy(bArr4, i16, bArr2, length2 - (bArr4.length - i16), bArr4.length - i16);
                        ((PipedInputStream) this).out = length2 - (((PipedInputStream) this).buffer.length - ((PipedInputStream) this).out);
                    }
                } else if (i15 == i14) {
                    byte[] bArr5 = ((PipedInputStream) this).buffer;
                    System.arraycopy(bArr5, 0, bArr2, 0, bArr5.length);
                    ((PipedInputStream) this).in = ((PipedInputStream) this).buffer.length;
                }
                ((PipedInputStream) this).buffer = bArr2;
            } else if (((PipedInputStream) this).buffer.length == iFreeSpace && iFreeSpace > (i12 = this.BUFFER_SIZE)) {
                int i17 = iFreeSpace / 2;
                if (i17 >= i12) {
                    i12 = i17;
                }
                ((PipedInputStream) this).buffer = new byte[i12];
            }
        }

        public synchronized void updateReadSide() throws IOException {
            if (available() != 0) {
                return;
            }
            ((PipedInputStream) this).out = 0;
            byte[] bArr = ((PipedInputStream) this).buffer;
            ((PipedInputStream) this).in = 0 + 1;
            bArr[0] = 0;
            read();
        }

        MyPipedInputStream(int i11) throws IOException {
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
            ((PipedInputStream) this).buffer = new byte[i11];
            this.BUFFER_SIZE = i11;
            this.max_buffer_size = i11;
        }

        MyPipedInputStream(Channel channel, int i11, int i12) throws IOException {
            this(i11);
            this.max_buffer_size = i12;
        }

        MyPipedInputStream(PipedOutputStream pipedOutputStream) throws IOException {
            super(pipedOutputStream);
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
        }

        MyPipedInputStream(PipedOutputStream pipedOutputStream, int i11) throws IOException {
            super(pipedOutputStream);
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
            ((PipedInputStream) this).buffer = new byte[i11];
            this.BUFFER_SIZE = i11;
        }
    }

    class PassiveInputStream extends MyPipedInputStream {
        PipedOutputStream out;

        PassiveInputStream(PipedOutputStream pipedOutputStream, int i11) throws IOException {
            super(pipedOutputStream, i11);
            this.out = pipedOutputStream;
        }

        @Override // java.io.PipedInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            PipedOutputStream pipedOutputStream = this.out;
            if (pipedOutputStream != null) {
                pipedOutputStream.close();
            }
            this.out = null;
        }

        PassiveInputStream(PipedOutputStream pipedOutputStream) throws IOException {
            super(pipedOutputStream);
            this.out = pipedOutputStream;
        }
    }

    class PassiveOutputStream extends PipedOutputStream {
        private MyPipedInputStream _sink;

        PassiveOutputStream(PipedInputStream pipedInputStream, boolean z11) throws IOException {
            super(pipedInputStream);
            this._sink = null;
            if (z11 && (pipedInputStream instanceof MyPipedInputStream)) {
                this._sink = (MyPipedInputStream) pipedInputStream;
            }
        }

        @Override // java.io.PipedOutputStream, java.io.OutputStream
        public void write(int i11) throws IOException {
            MyPipedInputStream myPipedInputStream = this._sink;
            if (myPipedInputStream != null) {
                myPipedInputStream.checkSpace(1);
            }
            super.write(i11);
        }

        @Override // java.io.PipedOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            MyPipedInputStream myPipedInputStream = this._sink;
            if (myPipedInputStream != null) {
                myPipedInputStream.checkSpace(i12);
            }
            super.write(bArr, i11, i12);
        }
    }

    public void disconnect() {
        try {
            synchronized (this) {
                if (this.connected) {
                    this.connected = false;
                    close();
                    this.eof_local = true;
                    this.eof_remote = true;
                    this.thread = null;
                    try {
                        IO io2 = this.f9663io;
                        if (io2 != null) {
                            io2.close();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } finally {
            del(this);
        }
    }

    void init() throws JSchException {
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    public void start() throws JSchException {
    }

    static Channel getChannel(int i11, Session session) {
        synchronized (pool) {
            for (int i12 = 0; i12 < pool.size(); i12++) {
                Channel channel = (Channel) pool.elementAt(i12);
                if (channel.f9662id == i11 && channel.session == session) {
                    return channel;
                }
            }
            return null;
        }
    }

    public void setXForwarding(boolean z11) {
    }
}

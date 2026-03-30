package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class UdpDataSource extends s3.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f6403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f6404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private Uri f6405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private DatagramSocket f6406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private MulticastSocket f6407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private InetAddress f6408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private InetSocketAddress f6409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6410m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6411n;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable cause, int errorCode) {
            super(cause, errorCode);
        }
    }

    public UdpDataSource() {
        this(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.f6412a;
        this.f6405h = uri;
        String host = uri.getHost();
        int port = this.f6405h.getPort();
        p(dataSpec);
        try {
            this.f6408k = InetAddress.getByName(host);
            this.f6409l = new InetSocketAddress(this.f6408k, port);
            if (this.f6408k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f6409l);
                this.f6407j = multicastSocket;
                multicastSocket.joinGroup(this.f6408k);
                this.f6406i = this.f6407j;
            } else {
                this.f6406i = new DatagramSocket(this.f6409l);
            }
            this.f6406i.setSoTimeout(this.f6402e);
            this.f6410m = true;
            q(dataSpec);
            return -1L;
        } catch (IOException e11) {
            throw new UdpDataSourceException(e11, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
        } catch (SecurityException e12) {
            throw new UdpDataSourceException(e12, PlaybackException.ERROR_CODE_IO_NO_PERMISSION);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        this.f6405h = null;
        MulticastSocket multicastSocket = this.f6407j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f6408k);
            } catch (IOException unused) {
            }
            this.f6407j = null;
        }
        DatagramSocket datagramSocket = this.f6406i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f6406i = null;
        }
        this.f6408k = null;
        this.f6409l = null;
        this.f6411n = 0;
        if (this.f6410m) {
            this.f6410m = false;
            o();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f6405h;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws UdpDataSourceException {
        if (length == 0) {
            return 0;
        }
        if (this.f6411n == 0) {
            try {
                this.f6406i.receive(this.f6404g);
                int length2 = this.f6404g.getLength();
                this.f6411n = length2;
                n(length2);
            } catch (SocketTimeoutException e11) {
                throw new UdpDataSourceException(e11, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT);
            } catch (IOException e12) {
                throw new UdpDataSourceException(e12, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
            }
        }
        int length3 = this.f6404g.getLength();
        int i11 = this.f6411n;
        int iMin = Math.min(i11, length);
        System.arraycopy(this.f6403f, length3 - i11, buffer, offset, iMin);
        this.f6411n -= iMin;
        return iMin;
    }

    public UdpDataSource(int maxPacketSize) {
        this(maxPacketSize, 8000);
    }

    public UdpDataSource(int maxPacketSize, int socketTimeoutMillis) {
        super(true);
        this.f6402e = socketTimeoutMillis;
        byte[] bArr = new byte[maxPacketSize];
        this.f6403f = bArr;
        this.f6404g = new DatagramPacket(bArr, 0, maxPacketSize);
    }
}

package i90;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: MediaSimpleSocket.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLSocket f77935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataInputStream f77936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BufferedOutputStream f77937c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f77939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f77940f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f77938d = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77941g = 0;

    public b(int port) {
        try {
            SSLSocket sSLSocket = (SSLSocket) a.c().getSocketFactory().createSocket();
            this.f77935a = sSLSocket;
            sSLSocket.setKeepAlive(true);
            this.f77935a.bind(new InetSocketAddress(port));
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public void a() {
        BufferedOutputStream bufferedOutputStream;
        DataInputStream dataInputStream;
        if (this.f77938d) {
            return;
        }
        try {
            SSLSocket sSLSocket = this.f77935a;
            if (sSLSocket != null && sSLSocket.isConnected() && (dataInputStream = this.f77936b) != null) {
                dataInputStream.close();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        try {
            SSLSocket sSLSocket2 = this.f77935a;
            if (sSLSocket2 != null && sSLSocket2.isConnected() && (bufferedOutputStream = this.f77937c) != null) {
                bufferedOutputStream.close();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
        try {
            SSLSocket sSLSocket3 = this.f77935a;
            if (sSLSocket3 == null || !sSLSocket3.isConnected()) {
                return;
            }
            this.f77935a.close();
            this.f77938d = true;
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    public boolean b(String host, int port) throws IOException {
        this.f77935a.connect(new InetSocketAddress(host, port), 10000);
        if (!this.f77935a.isConnected()) {
            return false;
        }
        this.f77938d = false;
        this.f77936b = new DataInputStream(this.f77935a.getInputStream());
        this.f77937c = new BufferedOutputStream(this.f77935a.getOutputStream());
        return true;
    }

    public String c() {
        String str = this.f77940f;
        this.f77940f = null;
        return str;
    }

    public int d(byte[] data) throws IOException {
        DataInputStream dataInputStream = this.f77936b;
        if (dataInputStream != null) {
            return dataInputStream.read(data);
        }
        return 0;
    }

    public String e() throws IOException {
        if (this.f77936b == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        boolean zEquals = false;
        int i11 = 0;
        while (true) {
            String line = this.f77936b.readLine();
            if (TextUtils.isEmpty(line)) {
                break;
            }
            sb2.append(line);
            sb2.append(SSLClient.NEW_LINE);
            if (line.contains("Content-Length") || line.contains("content-length")) {
                String str = line.split(": ")[1];
                i11 = "9223372036854775807".equals(str) ? 0 : Integer.parseInt(str);
            }
            if (line.contains("Transfer-Encoding") || line.contains("transfer-encoding")) {
                zEquals = "chunked".equals(line.split(": ")[1]);
            }
        }
        sb2.append(SSLClient.NEW_LINE);
        if (zEquals) {
            while (true) {
                String line2 = this.f77936b.readLine();
                if (TextUtils.isEmpty(line2)) {
                    break;
                }
                int i12 = Integer.parseInt(line2, 16);
                if (i12 > 0) {
                    if (this.f77939e == null) {
                        this.f77939e = new byte[512];
                    }
                    byte[] bArr = new byte[i12];
                    int iMin = Math.min(i12, 512);
                    int i13 = 0;
                    while (i12 > 0) {
                        int i14 = this.f77936b.read(this.f77939e, 0, iMin);
                        if (i14 < 0) {
                            break;
                        }
                        System.arraycopy(this.f77939e, 0, bArr, i13, i14);
                        i13 += i14;
                        i12 -= i14;
                        iMin = Math.min(i12, 512);
                    }
                    sb2.append(new String(bArr));
                    this.f77936b.readLine();
                } else if (i12 == 0) {
                    this.f77936b.readLine();
                }
            }
        } else if (i11 > 0) {
            if (this.f77939e == null) {
                this.f77939e = new byte[512];
            }
            byte[] bArr2 = new byte[i11];
            int iMin2 = Math.min(i11, 512);
            int i15 = 0;
            while (i11 > 0) {
                int i16 = this.f77936b.read(this.f77939e, 0, iMin2);
                if (i16 < 0) {
                    break;
                }
                System.arraycopy(this.f77939e, 0, bArr2, i15, i16);
                i15 += i16;
                i11 -= i16;
                iMin2 = Math.min(i11, 512);
            }
            sb2.append(new String(bArr2));
        }
        return sb2.toString();
    }

    public void f(byte[] data) {
        try {
            BufferedOutputStream bufferedOutputStream = this.f77937c;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.write(data);
                this.f77937c.flush();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f77940f = e11.getMessage();
        }
    }

    public void g(int timeout) {
        try {
            SSLSocket sSLSocket = this.f77935a;
            if (sSLSocket != null) {
                sSLSocket.setSoTimeout(timeout);
            }
        } catch (SocketException e11) {
            e11.printStackTrace();
        }
    }
}

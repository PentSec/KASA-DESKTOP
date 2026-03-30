package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes2.dex */
public class ProxySOCKS5 implements Proxy {
    private static int DEFAULTPORT = 1080;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private InputStream f9688in;
    private OutputStream out;
    private String passwd;
    private String proxy_host;
    private int proxy_port;
    private Socket socket;
    private String user;

    public ProxySOCKS5(String str) {
        int i11 = DEFAULTPORT;
        if (str.indexOf(58) != -1) {
            try {
                String strSubstring = str.substring(0, str.indexOf(58));
                try {
                    i11 = Integer.parseInt(str.substring(str.indexOf(58) + 1));
                } catch (Exception unused) {
                }
                str = strSubstring;
            } catch (Exception unused2) {
            }
        }
        this.proxy_host = str;
        this.proxy_port = i11;
    }

    private void fill(InputStream inputStream, byte[] bArr, int i11) throws IOException, JSchException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i12, i11 - i12);
            if (i13 <= 0) {
                throw new JSchException("ProxySOCKS5: stream is closed");
            }
            i12 += i13;
        }
    }

    public static int getDefaultPort() {
        return DEFAULTPORT;
    }

    @Override // com.jcraft.jsch.Proxy
    public void close() {
        try {
            InputStream inputStream = this.f9688in;
            if (inputStream != null) {
                inputStream.close();
            }
            OutputStream outputStream = this.out;
            if (outputStream != null) {
                outputStream.close();
            }
            Socket socket = this.socket;
            if (socket != null) {
                socket.close();
            }
        } catch (Exception unused) {
        }
        this.f9688in = null;
        this.out = null;
        this.socket = null;
    }

    @Override // com.jcraft.jsch.Proxy
    public void connect(SocketFactory socketFactory, String str, int i11, int i12) throws JSchException {
        boolean z11;
        String str2;
        try {
            if (socketFactory == null) {
                Socket socketCreateSocket = Util.createSocket(this.proxy_host, this.proxy_port, i12);
                this.socket = socketCreateSocket;
                this.f9688in = socketCreateSocket.getInputStream();
                this.out = this.socket.getOutputStream();
            } else {
                Socket socketCreateSocket2 = socketFactory.createSocket(this.proxy_host, this.proxy_port);
                this.socket = socketCreateSocket2;
                this.f9688in = socketFactory.getInputStream(socketCreateSocket2);
                this.out = socketFactory.getOutputStream(this.socket);
            }
            if (i12 > 0) {
                this.socket.setSoTimeout(i12);
            }
            this.socket.setTcpNoDelay(true);
            byte[] bArr = new byte[1024];
            bArr[0] = 5;
            bArr[1] = 2;
            bArr[2] = 0;
            bArr[3] = 2;
            this.out.write(bArr, 0, 4);
            fill(this.f9688in, bArr, 2);
            int i13 = bArr[1] & 255;
            if (i13 == 0) {
                z11 = true;
            } else {
                if (i13 == 2 && (str2 = this.user) != null && this.passwd != null) {
                    bArr[0] = 1;
                    bArr[1] = (byte) str2.length();
                    System.arraycopy(Util.str2byte(this.user), 0, bArr, 2, this.user.length());
                    int length = this.user.length() + 2;
                    int i14 = length + 1;
                    bArr[length] = (byte) this.passwd.length();
                    System.arraycopy(Util.str2byte(this.passwd), 0, bArr, i14, this.passwd.length());
                    this.out.write(bArr, 0, i14 + this.passwd.length());
                    fill(this.f9688in, bArr, 2);
                    if (bArr[1] == 0) {
                        z11 = true;
                    }
                }
                z11 = false;
            }
            if (!z11) {
                try {
                    this.socket.close();
                } catch (Exception unused) {
                }
                throw new JSchException("fail in SOCKS5 proxy");
            }
            bArr[0] = 5;
            bArr[1] = 1;
            bArr[2] = 0;
            byte[] bArrStr2byte = Util.str2byte(str);
            int length2 = bArrStr2byte.length;
            bArr[3] = 3;
            bArr[4] = (byte) length2;
            System.arraycopy(bArrStr2byte, 0, bArr, 5, length2);
            int i15 = 5 + length2;
            int i16 = i15 + 1;
            bArr[i15] = (byte) (i11 >>> 8);
            bArr[i16] = (byte) (i11 & 255);
            this.out.write(bArr, 0, i16 + 1);
            fill(this.f9688in, bArr, 4);
            if (bArr[1] != 0) {
                try {
                    this.socket.close();
                } catch (Exception unused2) {
                }
                throw new JSchException("ProxySOCKS5: server returns " + ((int) bArr[1]));
            }
            int i17 = bArr[3] & 255;
            if (i17 == 1) {
                fill(this.f9688in, bArr, 6);
                return;
            }
            if (i17 == 3) {
                fill(this.f9688in, bArr, 1);
                fill(this.f9688in, bArr, (bArr[0] & 255) + 2);
            } else {
                if (i17 != 4) {
                    return;
                }
                fill(this.f9688in, bArr, 18);
            }
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception e12) {
            try {
                Socket socket = this.socket;
                if (socket != null) {
                    socket.close();
                }
            } catch (Exception unused3) {
            }
            throw new JSchException("ProxySOCKS5: " + e12.toString(), e12);
        }
    }

    @Override // com.jcraft.jsch.Proxy
    public InputStream getInputStream() {
        return this.f9688in;
    }

    @Override // com.jcraft.jsch.Proxy
    public OutputStream getOutputStream() {
        return this.out;
    }

    @Override // com.jcraft.jsch.Proxy
    public Socket getSocket() {
        return this.socket;
    }

    public void setUserPasswd(String str, String str2) {
        this.user = str;
        this.passwd = str2;
    }

    public ProxySOCKS5(String str, int i11) {
        this.proxy_host = str;
        this.proxy_port = i11;
    }
}

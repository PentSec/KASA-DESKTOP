package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes2.dex */
public class ProxySOCKS4 implements Proxy {
    private static int DEFAULTPORT = 1080;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private InputStream f9687in;
    private OutputStream out;
    private String passwd;
    private String proxy_host;
    private int proxy_port;
    private Socket socket;
    private String user;

    public ProxySOCKS4(String str) {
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

    public static int getDefaultPort() {
        return DEFAULTPORT;
    }

    @Override // com.jcraft.jsch.Proxy
    public void close() {
        try {
            InputStream inputStream = this.f9687in;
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
        this.f9687in = null;
        this.out = null;
        this.socket = null;
    }

    @Override // com.jcraft.jsch.Proxy
    public void connect(SocketFactory socketFactory, String str, int i11, int i12) throws JSchException {
        try {
            if (socketFactory == null) {
                Socket socketCreateSocket = Util.createSocket(this.proxy_host, this.proxy_port, i12);
                this.socket = socketCreateSocket;
                this.f9687in = socketCreateSocket.getInputStream();
                this.out = this.socket.getOutputStream();
            } else {
                Socket socketCreateSocket2 = socketFactory.createSocket(this.proxy_host, this.proxy_port);
                this.socket = socketCreateSocket2;
                this.f9687in = socketFactory.getInputStream(socketCreateSocket2);
                this.out = socketFactory.getOutputStream(this.socket);
            }
            if (i12 > 0) {
                this.socket.setSoTimeout(i12);
            }
            this.socket.setTcpNoDelay(true);
            byte[] bArr = new byte[1024];
            int length = 4;
            bArr[0] = 4;
            bArr[1] = 1;
            bArr[2] = (byte) (i11 >>> 8);
            bArr[3] = (byte) (i11 & 255);
            try {
                byte[] address = InetAddress.getByName(str).getAddress();
                int i13 = 0;
                while (i13 < address.length) {
                    int i14 = length + 1;
                    bArr[length] = address[i13];
                    i13++;
                    length = i14;
                }
                String str2 = this.user;
                if (str2 != null) {
                    System.arraycopy(Util.str2byte(str2), 0, bArr, length, this.user.length());
                    length += this.user.length();
                }
                bArr[length] = 0;
                this.out.write(bArr, 0, length + 1);
                int i15 = 0;
                while (i15 < 8) {
                    int i16 = this.f9687in.read(bArr, i15, 8 - i15);
                    if (i16 <= 0) {
                        throw new JSchException("ProxySOCKS4: stream is closed");
                    }
                    i15 += i16;
                }
                if (bArr[0] != 0) {
                    throw new JSchException("ProxySOCKS4: server returns VN " + ((int) bArr[0]));
                }
                if (bArr[1] == 90) {
                    return;
                }
                try {
                    this.socket.close();
                } catch (Exception unused) {
                }
                throw new JSchException("ProxySOCKS4: server returns CD " + ((int) bArr[1]));
            } catch (UnknownHostException e11) {
                throw new JSchException("ProxySOCKS4: " + e11.toString(), e11);
            }
        } catch (RuntimeException e12) {
            throw e12;
        } catch (Exception e13) {
            try {
                Socket socket = this.socket;
                if (socket != null) {
                    socket.close();
                }
            } catch (Exception unused2) {
            }
            throw new JSchException("ProxySOCKS4: " + e13.toString());
        }
    }

    @Override // com.jcraft.jsch.Proxy
    public InputStream getInputStream() {
        return this.f9687in;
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

    public ProxySOCKS4(String str, int i11) {
        this.proxy_host = str;
        this.proxy_port = i11;
    }
}

package com.tplinkra.network.transport.http;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes7.dex */
public class SSLSocketFactoryWrapper extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SSLSocketFactory f73428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SSLParameters f73429b;

    public SSLSocketFactoryWrapper(SSLSocketFactory sSLSocketFactory, SSLParameters sSLParameters) {
        this.f73428a = sSLSocketFactory;
        this.f73429b = sSLParameters;
    }

    private void a(SSLSocket sSLSocket) {
        sSLSocket.setSSLParameters(this.f73429b);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f73428a.createSocket(str, i11);
        a(sSLSocket);
        return sSLSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.f73428a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.f73428a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f73428a.createSocket(str, i11, inetAddress, i12);
        a(sSLSocket);
        return sSLSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f73428a.createSocket(inetAddress, i11);
        a(sSLSocket);
        return sSLSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f73428a.createSocket(inetAddress, i11, inetAddress2, i12);
        a(sSLSocket);
        return sSLSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f73428a.createSocket();
        a(sSLSocket);
        return sSLSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f73428a.createSocket(socket, str, i11, z11);
        a(sSLSocket);
        return sSLSocket;
    }
}

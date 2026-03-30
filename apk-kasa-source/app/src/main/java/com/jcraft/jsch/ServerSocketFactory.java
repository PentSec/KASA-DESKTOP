package com.jcraft.jsch;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;

/* JADX INFO: loaded from: classes2.dex */
public interface ServerSocketFactory {
    ServerSocket createServerSocket(int i11, int i12, InetAddress inetAddress) throws IOException;
}

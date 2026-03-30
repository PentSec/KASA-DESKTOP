package io.netty.handler.codec.http.websocketx.extensions;

/* JADX INFO: loaded from: classes7.dex */
public interface WebSocketClientExtensionHandshaker {
    a handshakeExtension(WebSocketExtensionData webSocketExtensionData);

    WebSocketExtensionData newRequestData();
}

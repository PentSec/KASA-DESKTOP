package io.netty.handler.codec.http.websocketx;

/* JADX INFO: loaded from: classes7.dex */
public class WebSocket07FrameDecoder extends WebSocket08FrameDecoder {
    public WebSocket07FrameDecoder(boolean z11, boolean z12, int i11) {
        this(WebSocketDecoderConfig.newBuilder().expectMaskedFrames(z11).allowExtensions(z12).maxFramePayloadLength(i11).build());
    }

    public WebSocket07FrameDecoder(boolean z11, boolean z12, int i11, boolean z13) {
        this(WebSocketDecoderConfig.newBuilder().expectMaskedFrames(z11).allowExtensions(z12).maxFramePayloadLength(i11).allowMaskMismatch(z13).build());
    }

    public WebSocket07FrameDecoder(WebSocketDecoderConfig webSocketDecoderConfig) {
        super(webSocketDecoderConfig);
    }
}

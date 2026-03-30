package io.netty.handler.codec.http;

/* JADX INFO: loaded from: classes7.dex */
public class HttpRequestDecoder extends HttpObjectDecoder {
    public HttpRequestDecoder() {
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    protected HttpMessage createInvalidMessage() {
        return new DefaultFullHttpRequest(HttpVersion.HTTP_1_0, HttpMethod.GET, "/bad-request", this.validateHeaders);
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    protected HttpMessage createMessage(String[] strArr) throws Exception {
        return new DefaultHttpRequest(HttpVersion.valueOf(strArr[2]), HttpMethod.valueOf(strArr[0]), strArr[1], this.validateHeaders);
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    protected boolean isDecodingRequest() {
        return true;
    }

    public HttpRequestDecoder(int i11, int i12, int i13) {
        super(i11, i12, i13, true);
    }

    public HttpRequestDecoder(int i11, int i12, int i13, boolean z11) {
        super(i11, i12, i13, true, z11);
    }

    public HttpRequestDecoder(int i11, int i12, int i13, boolean z11, int i14) {
        super(i11, i12, i13, true, z11, i14);
    }

    public HttpRequestDecoder(int i11, int i12, int i13, boolean z11, int i14, boolean z12) {
        super(i11, i12, i13, true, z11, i14, z12);
    }
}

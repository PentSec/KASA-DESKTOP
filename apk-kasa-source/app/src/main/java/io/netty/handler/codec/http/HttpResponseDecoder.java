package io.netty.handler.codec.http;

/* JADX INFO: loaded from: classes7.dex */
public class HttpResponseDecoder extends HttpObjectDecoder {
    private static final HttpResponseStatus UNKNOWN_STATUS = new HttpResponseStatus(999, "Unknown");

    public HttpResponseDecoder() {
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    protected HttpMessage createInvalidMessage() {
        return new DefaultFullHttpResponse(HttpVersion.HTTP_1_0, UNKNOWN_STATUS, this.validateHeaders);
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    protected HttpMessage createMessage(String[] strArr) {
        return new DefaultHttpResponse(HttpVersion.valueOf(strArr[0]), HttpResponseStatus.valueOf(Integer.parseInt(strArr[1]), strArr[2]), this.validateHeaders);
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    protected boolean isDecodingRequest() {
        return false;
    }

    public HttpResponseDecoder(int i11, int i12, int i13) {
        super(i11, i12, i13, true);
    }

    public HttpResponseDecoder(int i11, int i12, int i13, boolean z11) {
        super(i11, i12, i13, true, z11);
    }

    public HttpResponseDecoder(int i11, int i12, int i13, boolean z11, int i14) {
        super(i11, i12, i13, true, z11, i14);
    }

    public HttpResponseDecoder(int i11, int i12, int i13, boolean z11, int i14, boolean z12) {
        super(i11, i12, i13, true, z11, i14, z12);
    }
}

package io.netty.handler.codec.http;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.HttpContentEncoder;

/* JADX INFO: loaded from: classes7.dex */
public class HttpContentCompressor extends HttpContentEncoder {
    private final int compressionLevel;
    private final int contentSizeThreshold;
    private ChannelHandlerContext ctx;
    private final int memLevel;
    private final int windowBits;

    /* JADX INFO: renamed from: io.netty.handler.codec.http.HttpContentCompressor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

        static {
            int[] iArr = new int[ZlibWrapper.values().length];
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = iArr;
            try {
                iArr[ZlibWrapper.GZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public HttpContentCompressor() {
        this(6);
    }

    @Override // io.netty.handler.codec.http.HttpContentEncoder
    protected HttpContentEncoder.Result beginEncode(HttpResponse httpResponse, String str) throws Exception {
        ZlibWrapper zlibWrapperDetermineWrapper;
        String str2;
        if ((this.contentSizeThreshold > 0 && (httpResponse instanceof HttpContent) && ((HttpContent) httpResponse).content().readableBytes() < this.contentSizeThreshold) || httpResponse.headers().get(HttpHeaderNames.CONTENT_ENCODING) != null || (zlibWrapperDetermineWrapper = determineWrapper(str)) == null) {
            return null;
        }
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapperDetermineWrapper.ordinal()];
        if (i11 == 1) {
            str2 = "gzip";
        } else {
            if (i11 != 2) {
                throw new Error();
            }
            str2 = "deflate";
        }
        return new HttpContentEncoder.Result(str2, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), ZlibCodecFactory.newZlibEncoder(zlibWrapperDetermineWrapper, this.compressionLevel, this.windowBits, this.memLevel)));
    }

    protected ZlibWrapper determineWrapper(String str) {
        String[] strArrSplit = str.split(SSLClient.COMMA);
        int length = strArrSplit.length;
        int i11 = 0;
        float f11 = -1.0f;
        float f12 = -1.0f;
        float f13 = -1.0f;
        while (true) {
            float f14 = 0.0f;
            if (i11 >= length) {
                break;
            }
            String str2 = strArrSplit[i11];
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf != -1) {
                try {
                    f14 = Float.parseFloat(str2.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f14 = 1.0f;
            }
            if (str2.contains("*")) {
                f13 = f14;
            } else if (str2.contains("gzip") && f14 > f11) {
                f11 = f14;
            } else if (str2.contains("deflate") && f14 > f12) {
                f12 = f14;
            }
            i11++;
        }
        if (f11 > 0.0f || f12 > 0.0f) {
            return f11 >= f12 ? ZlibWrapper.GZIP : ZlibWrapper.ZLIB;
        }
        if (f13 <= 0.0f) {
            return null;
        }
        if (f11 == -1.0f) {
            return ZlibWrapper.GZIP;
        }
        if (f12 == -1.0f) {
            return ZlibWrapper.ZLIB;
        }
        return null;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public HttpContentCompressor(int i11) {
        this(i11, 15, 8, 0);
    }

    public HttpContentCompressor(int i11, int i12, int i13) {
        this(i11, i12, i13, 0);
    }

    public HttpContentCompressor(int i11, int i12, int i13, int i14) {
        if (i11 < 0 || i11 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i11 + " (expected: 0-9)");
        }
        if (i12 < 9 || i12 > 15) {
            throw new IllegalArgumentException("windowBits: " + i12 + " (expected: 9-15)");
        }
        if (i13 < 1 || i13 > 9) {
            throw new IllegalArgumentException("memLevel: " + i13 + " (expected: 1-9)");
        }
        if (i14 >= 0) {
            this.compressionLevel = i11;
            this.windowBits = i12;
            this.memLevel = i13;
            this.contentSizeThreshold = i14;
            return;
        }
        throw new IllegalArgumentException("contentSizeThreshold: " + i14 + " (expected: non negative number)");
    }
}

package io.netty.handler.codec.http;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.AppendableCharSequence;
import io.netty.util.internal.ObjectUtil;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpObjectDecoder extends ByteToMessageDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Pattern COMMA_PATTERN = Pattern.compile(SSLClient.COMMA);
    public static final boolean DEFAULT_ALLOW_DUPLICATE_CONTENT_LENGTHS = false;
    public static final boolean DEFAULT_CHUNKED_SUPPORTED = true;
    public static final int DEFAULT_INITIAL_BUFFER_SIZE = 128;
    public static final int DEFAULT_MAX_CHUNK_SIZE = 8192;
    public static final int DEFAULT_MAX_HEADER_SIZE = 8192;
    public static final int DEFAULT_MAX_INITIAL_LINE_LENGTH = 4096;
    public static final boolean DEFAULT_VALIDATE_HEADERS = true;
    private static final String EMPTY_VALUE = "";
    private final boolean allowDuplicateContentLengths;
    private long chunkSize;
    private final boolean chunkedSupported;
    private long contentLength;
    private State currentState;
    private final HeaderParser headerParser;
    private final LineParser lineParser;
    private final int maxChunkSize;
    private HttpMessage message;
    private CharSequence name;
    private volatile boolean resetRequested;
    private LastHttpContent trailer;
    protected final boolean validateHeaders;
    private CharSequence value;

    /* JADX INFO: renamed from: io.netty.handler.codec.http.HttpObjectDecoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State = iArr;
            try {
                iArr[State.SKIP_CONTROL_CHARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNK_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_INITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_VARIABLE_LENGTH_CONTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_FIXED_LENGTH_CONTENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNKED_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNK_DELIMITER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNK_FOOTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.BAD_MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.UPGRADED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private static class HeaderParser implements ByteProcessor {
        private final int maxLength;
        private final AppendableCharSequence seq;
        private int size;

        HeaderParser(AppendableCharSequence appendableCharSequence, int i11) {
            this.seq = appendableCharSequence;
            this.maxLength = i11;
        }

        protected final void increaseCount() {
            int i11 = this.size + 1;
            this.size = i11;
            int i12 = this.maxLength;
            if (i11 > i12) {
                throw newException(i12);
            }
        }

        protected TooLongFrameException newException(int i11) {
            return new TooLongFrameException("HTTP header is larger than " + i11 + " bytes.");
        }

        public AppendableCharSequence parse(ByteBuf byteBuf) {
            int i11 = this.size;
            this.seq.reset();
            int iForEachByte = byteBuf.forEachByte(this);
            if (iForEachByte == -1) {
                this.size = i11;
                return null;
            }
            byteBuf.readerIndex(iForEachByte + 1);
            return this.seq;
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) throws Exception {
            char c11 = (char) (b11 & 255);
            if (c11 != '\n') {
                increaseCount();
                this.seq.append(c11);
                return true;
            }
            int length = this.seq.length();
            if (length < 1) {
                return false;
            }
            int i11 = length - 1;
            if (this.seq.charAtUnsafe(i11) != '\r') {
                return false;
            }
            this.size--;
            this.seq.setLength(i11);
            return false;
        }

        public void reset() {
            this.size = 0;
        }
    }

    private final class LineParser extends HeaderParser {
        LineParser(AppendableCharSequence appendableCharSequence, int i11) {
            super(appendableCharSequence, i11);
        }

        @Override // io.netty.handler.codec.http.HttpObjectDecoder.HeaderParser
        protected TooLongFrameException newException(int i11) {
            return new TooLongFrameException("An HTTP line is larger than " + i11 + " bytes.");
        }

        @Override // io.netty.handler.codec.http.HttpObjectDecoder.HeaderParser
        public AppendableCharSequence parse(ByteBuf byteBuf) {
            reset();
            return super.parse(byteBuf);
        }

        @Override // io.netty.handler.codec.http.HttpObjectDecoder.HeaderParser, io.netty.util.ByteProcessor
        public boolean process(byte b11) throws Exception {
            if (HttpObjectDecoder.this.currentState == State.SKIP_CONTROL_CHARS) {
                char c11 = (char) (b11 & 255);
                if (Character.isISOControl(c11) || Character.isWhitespace(c11)) {
                    increaseCount();
                    return true;
                }
                HttpObjectDecoder.this.currentState = State.READ_INITIAL;
            }
            return super.process(b11);
        }
    }

    private enum State {
        SKIP_CONTROL_CHARS,
        READ_INITIAL,
        READ_HEADER,
        READ_VARIABLE_LENGTH_CONTENT,
        READ_FIXED_LENGTH_CONTENT,
        READ_CHUNK_SIZE,
        READ_CHUNKED_CONTENT,
        READ_CHUNK_DELIMITER,
        READ_CHUNK_FOOTER,
        BAD_MESSAGE,
        UPGRADED
    }

    protected HttpObjectDecoder() {
        this(4096, 8192, 8192, true);
    }

    private long contentLength() {
        if (this.contentLength == Long.MIN_VALUE) {
            this.contentLength = HttpUtil.getContentLength(this.message, -1L);
        }
        return this.contentLength;
    }

    private static int findEndOfString(AppendableCharSequence appendableCharSequence) {
        for (int length = appendableCharSequence.length() - 1; length > 0; length--) {
            if (!Character.isWhitespace(appendableCharSequence.charAtUnsafe(length))) {
                return length + 1;
            }
        }
        return 0;
    }

    private static int findNonSPLenient(AppendableCharSequence appendableCharSequence, int i11) {
        while (i11 < appendableCharSequence.length()) {
            char cCharAtUnsafe = appendableCharSequence.charAtUnsafe(i11);
            if (!isSPLenient(cCharAtUnsafe)) {
                if (Character.isWhitespace(cCharAtUnsafe)) {
                    throw new IllegalArgumentException("Invalid separator");
                }
                return i11;
            }
            i11++;
        }
        return appendableCharSequence.length();
    }

    private static int findNonWhitespace(AppendableCharSequence appendableCharSequence, int i11, boolean z11) {
        while (i11 < appendableCharSequence.length()) {
            char cCharAtUnsafe = appendableCharSequence.charAtUnsafe(i11);
            if (!Character.isWhitespace(cCharAtUnsafe)) {
                return i11;
            }
            if (z11 && !isOWS(cCharAtUnsafe)) {
                throw new IllegalArgumentException("Invalid separator, only a single space or horizontal tab allowed, but received a '" + cCharAtUnsafe + "'");
            }
            i11++;
        }
        return appendableCharSequence.length();
    }

    private static int findSPLenient(AppendableCharSequence appendableCharSequence, int i11) {
        while (i11 < appendableCharSequence.length()) {
            if (isSPLenient(appendableCharSequence.charAtUnsafe(i11))) {
                return i11;
            }
            i11++;
        }
        return appendableCharSequence.length();
    }

    private static int getChunkSize(String str) {
        String strTrim = str.trim();
        for (int i11 = 0; i11 < strTrim.length(); i11++) {
            char cCharAt = strTrim.charAt(i11);
            if (cCharAt == ';' || Character.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) {
                strTrim = strTrim.substring(0, i11);
                break;
            }
        }
        return Integer.parseInt(strTrim, 16);
    }

    private HttpContent invalidChunk(ByteBuf byteBuf, Exception exc) {
        this.currentState = State.BAD_MESSAGE;
        byteBuf.skipBytes(byteBuf.readableBytes());
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER);
        defaultLastHttpContent.setDecoderResult(DecoderResult.failure(exc));
        this.message = null;
        this.trailer = null;
        return defaultLastHttpContent;
    }

    private HttpMessage invalidMessage(ByteBuf byteBuf, Exception exc) {
        this.currentState = State.BAD_MESSAGE;
        byteBuf.skipBytes(byteBuf.readableBytes());
        if (this.message == null) {
            this.message = createInvalidMessage();
        }
        this.message.setDecoderResult(DecoderResult.failure(exc));
        HttpMessage httpMessage = this.message;
        this.message = null;
        return httpMessage;
    }

    private static boolean isOWS(char c11) {
        return c11 == ' ' || c11 == '\t';
    }

    private static boolean isSPLenient(char c11) {
        return c11 == ' ' || c11 == '\t' || c11 == 11 || c11 == '\f' || c11 == '\r';
    }

    private State readHeaders(ByteBuf byteBuf) {
        HttpMessage httpMessage = this.message;
        HttpHeaders httpHeadersHeaders = httpMessage.headers();
        AppendableCharSequence appendableCharSequence = this.headerParser.parse(byteBuf);
        String str = null;
        if (appendableCharSequence == null) {
            return null;
        }
        if (appendableCharSequence.length() > 0) {
            do {
                char cCharAtUnsafe = appendableCharSequence.charAtUnsafe(0);
                CharSequence charSequence = this.name;
                if (charSequence == null || !(cCharAtUnsafe == ' ' || cCharAtUnsafe == '\t')) {
                    if (charSequence != null) {
                        httpHeadersHeaders.add(charSequence, this.value);
                    }
                    splitHeader(appendableCharSequence);
                } else {
                    this.value = String.valueOf(this.value) + ' ' + appendableCharSequence.toString().trim();
                }
                appendableCharSequence = this.headerParser.parse(byteBuf);
                if (appendableCharSequence == null) {
                    return null;
                }
            } while (appendableCharSequence.length() > 0);
        }
        CharSequence charSequence2 = this.name;
        if (charSequence2 != null) {
            httpHeadersHeaders.add(charSequence2, this.value);
        }
        this.name = null;
        this.value = null;
        List<String> all = httpHeadersHeaders.getAll(HttpHeaderNames.CONTENT_LENGTH);
        if (!all.isEmpty()) {
            boolean z11 = true;
            if (all.size() <= 1 && all.get(0).indexOf(44) < 0) {
                z11 = false;
            }
            if (z11 && httpMessage.protocolVersion() == HttpVersion.HTTP_1_1) {
                if (!this.allowDuplicateContentLengths) {
                    throw new IllegalArgumentException("Multiple Content-Length values found: " + all);
                }
                Iterator<String> it = all.iterator();
                while (it.hasNext()) {
                    for (String str2 : COMMA_PATTERN.split(it.next(), -1)) {
                        String strTrim = str2.trim();
                        if (str == null) {
                            str = strTrim;
                        } else if (!strTrim.equals(str)) {
                            throw new IllegalArgumentException("Multiple Content-Length values found: " + all);
                        }
                    }
                }
                httpHeadersHeaders.set(HttpHeaderNames.CONTENT_LENGTH, str);
                this.contentLength = Long.parseLong(str);
            } else {
                this.contentLength = Long.parseLong(all.get(0));
            }
        }
        if (isContentAlwaysEmpty(httpMessage)) {
            HttpUtil.setTransferEncodingChunked(httpMessage, false);
            return State.SKIP_CONTROL_CHARS;
        }
        if (!HttpUtil.isTransferEncodingChunked(httpMessage)) {
            return contentLength() >= 0 ? State.READ_FIXED_LENGTH_CONTENT : State.READ_VARIABLE_LENGTH_CONTENT;
        }
        if (!all.isEmpty() && httpMessage.protocolVersion() == HttpVersion.HTTP_1_1) {
            handleTransferEncodingChunkedWithContentLength(httpMessage);
        }
        return State.READ_CHUNK_SIZE;
    }

    private LastHttpContent readTrailingHeaders(ByteBuf byteBuf) {
        AppendableCharSequence appendableCharSequence = this.headerParser.parse(byteBuf);
        if (appendableCharSequence == null) {
            return null;
        }
        LastHttpContent defaultLastHttpContent = this.trailer;
        if (appendableCharSequence.length() == 0 && defaultLastHttpContent == null) {
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }
        if (defaultLastHttpContent == null) {
            defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.validateHeaders);
            this.trailer = defaultLastHttpContent;
        }
        CharSequence charSequence = null;
        while (appendableCharSequence.length() > 0) {
            char cCharAtUnsafe = appendableCharSequence.charAtUnsafe(0);
            if (charSequence == null || !(cCharAtUnsafe == ' ' || cCharAtUnsafe == '\t')) {
                splitHeader(appendableCharSequence);
                CharSequence charSequence2 = this.name;
                if (!HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(charSequence2) && !HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(charSequence2) && !HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(charSequence2)) {
                    defaultLastHttpContent.trailingHeaders().add(charSequence2, this.value);
                }
                charSequence = this.name;
                this.name = null;
                this.value = null;
            } else {
                List<String> all = defaultLastHttpContent.trailingHeaders().getAll(charSequence);
                if (!all.isEmpty()) {
                    int size = all.size() - 1;
                    String strTrim = appendableCharSequence.toString().trim();
                    all.set(size, all.get(size) + strTrim);
                }
            }
            appendableCharSequence = this.headerParser.parse(byteBuf);
            if (appendableCharSequence == null) {
                return null;
            }
        }
        this.trailer = null;
        return defaultLastHttpContent;
    }

    private void resetNow() {
        HttpResponse httpResponse;
        HttpMessage httpMessage = this.message;
        this.message = null;
        this.name = null;
        this.value = null;
        this.contentLength = Long.MIN_VALUE;
        this.lineParser.reset();
        this.headerParser.reset();
        this.trailer = null;
        if (!isDecodingRequest() && (httpResponse = (HttpResponse) httpMessage) != null && isSwitchingToNonHttp1Protocol(httpResponse)) {
            this.currentState = State.UPGRADED;
        } else {
            this.resetRequested = false;
            this.currentState = State.SKIP_CONTROL_CHARS;
        }
    }

    private void splitHeader(AppendableCharSequence appendableCharSequence) {
        char cCharAtUnsafe;
        int length = appendableCharSequence.length();
        int iFindNonWhitespace = findNonWhitespace(appendableCharSequence, 0, false);
        int i11 = iFindNonWhitespace;
        while (i11 < length && (cCharAtUnsafe = appendableCharSequence.charAtUnsafe(i11)) != ':' && (isDecodingRequest() || !isOWS(cCharAtUnsafe))) {
            i11++;
        }
        if (i11 == length) {
            throw new IllegalArgumentException("No colon found");
        }
        int i12 = i11;
        while (true) {
            if (i12 >= length) {
                break;
            }
            if (appendableCharSequence.charAtUnsafe(i12) == ':') {
                i12++;
                break;
            }
            i12++;
        }
        this.name = appendableCharSequence.subStringUnsafe(iFindNonWhitespace, i11);
        int iFindNonWhitespace2 = findNonWhitespace(appendableCharSequence, i12, true);
        if (iFindNonWhitespace2 == length) {
            this.value = "";
        } else {
            this.value = appendableCharSequence.subStringUnsafe(iFindNonWhitespace2, findEndOfString(appendableCharSequence));
        }
    }

    private static String[] splitInitialLine(AppendableCharSequence appendableCharSequence) {
        int iFindNonSPLenient = findNonSPLenient(appendableCharSequence, 0);
        int iFindSPLenient = findSPLenient(appendableCharSequence, iFindNonSPLenient);
        int iFindNonSPLenient2 = findNonSPLenient(appendableCharSequence, iFindSPLenient);
        int iFindSPLenient2 = findSPLenient(appendableCharSequence, iFindNonSPLenient2);
        int iFindNonSPLenient3 = findNonSPLenient(appendableCharSequence, iFindSPLenient2);
        int iFindEndOfString = findEndOfString(appendableCharSequence);
        String[] strArr = new String[3];
        strArr[0] = appendableCharSequence.subStringUnsafe(iFindNonSPLenient, iFindSPLenient);
        strArr[1] = appendableCharSequence.subStringUnsafe(iFindNonSPLenient2, iFindSPLenient2);
        strArr[2] = iFindNonSPLenient3 < iFindEndOfString ? appendableCharSequence.subStringUnsafe(iFindNonSPLenient3, iFindEndOfString) : "";
        return strArr;
    }

    protected abstract HttpMessage createInvalidMessage();

    protected abstract HttpMessage createMessage(String[] strArr) throws Exception;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013a A[Catch: Exception -> 0x0197, TryCatch #3 {Exception -> 0x0197, blocks: (B:69:0x0133, B:72:0x013a, B:76:0x0148, B:80:0x0156, B:83:0x015d, B:85:0x0166, B:87:0x0169, B:89:0x0177, B:91:0x017b, B:93:0x0181, B:94:0x0188, B:95:0x0189), top: B:107:0x0133 }] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void decode(io.netty.channel.ChannelHandlerContext r8, io.netty.buffer.ByteBuf r9, java.util.List<java.lang.Object> r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpObjectDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        super.decodeLast(channelHandlerContext, byteBuf, list);
        if (this.resetRequested) {
            resetNow();
        }
        HttpMessage httpMessage = this.message;
        if (httpMessage != null) {
            boolean zIsTransferEncodingChunked = HttpUtil.isTransferEncodingChunked(httpMessage);
            if (this.currentState == State.READ_VARIABLE_LENGTH_CONTENT && !byteBuf.isReadable() && !zIsTransferEncodingChunked) {
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                resetNow();
                return;
            }
            if (this.currentState == State.READ_HEADER) {
                list.add(invalidMessage(Unpooled.EMPTY_BUFFER, new PrematureChannelClosureException("Connection closed before received headers")));
                resetNow();
                return;
            }
            boolean z11 = true;
            if (!isDecodingRequest() && !zIsTransferEncodingChunked && contentLength() <= 0) {
                z11 = false;
            }
            if (!z11) {
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
            }
            resetNow();
        }
    }

    protected void handleTransferEncodingChunkedWithContentLength(HttpMessage httpMessage) {
        httpMessage.headers().remove(HttpHeaderNames.CONTENT_LENGTH);
        this.contentLength = Long.MIN_VALUE;
    }

    protected boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
        if (httpMessage instanceof HttpResponse) {
            HttpResponse httpResponse = (HttpResponse) httpMessage;
            int iCode = httpResponse.status().code();
            if (iCode >= 100 && iCode < 200) {
                return (iCode == 101 && !httpResponse.headers().contains(HttpHeaderNames.SEC_WEBSOCKET_ACCEPT) && httpResponse.headers().contains((CharSequence) HttpHeaderNames.UPGRADE, (CharSequence) HttpHeaderValues.WEBSOCKET, true)) ? false : true;
            }
            if (iCode == 204 || iCode == 304) {
                return true;
            }
        }
        return false;
    }

    protected abstract boolean isDecodingRequest();

    protected boolean isSwitchingToNonHttp1Protocol(HttpResponse httpResponse) {
        if (httpResponse.status().code() != HttpResponseStatus.SWITCHING_PROTOCOLS.code()) {
            return false;
        }
        String str = httpResponse.headers().get(HttpHeaderNames.UPGRADE);
        return str == null || !(str.contains(HttpVersion.HTTP_1_0.text()) || str.contains(HttpVersion.HTTP_1_1.text()));
    }

    public void reset() {
        this.resetRequested = true;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        int i11;
        if ((obj instanceof HttpExpectationFailedEvent) && ((i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()]) == 2 || i11 == 5 || i11 == 6)) {
            reset();
        }
        super.userEventTriggered(channelHandlerContext, obj);
    }

    protected HttpObjectDecoder(int i11, int i12, int i13, boolean z11) {
        this(i11, i12, i13, z11, true);
    }

    protected HttpObjectDecoder(int i11, int i12, int i13, boolean z11, boolean z12) {
        this(i11, i12, i13, z11, z12, 128);
    }

    protected HttpObjectDecoder(int i11, int i12, int i13, boolean z11, boolean z12, int i14) {
        this(i11, i12, i13, z11, z12, i14, false);
    }

    protected HttpObjectDecoder(int i11, int i12, int i13, boolean z11, boolean z12, int i14, boolean z13) {
        this.contentLength = Long.MIN_VALUE;
        this.currentState = State.SKIP_CONTROL_CHARS;
        ObjectUtil.checkPositive(i11, "maxInitialLineLength");
        ObjectUtil.checkPositive(i12, "maxHeaderSize");
        ObjectUtil.checkPositive(i13, "maxChunkSize");
        AppendableCharSequence appendableCharSequence = new AppendableCharSequence(i14);
        this.lineParser = new LineParser(appendableCharSequence, i11);
        this.headerParser = new HeaderParser(appendableCharSequence, i12);
        this.maxChunkSize = i13;
        this.chunkedSupported = z11;
        this.validateHeaders = z12;
        this.allowDuplicateContentLengths = z13;
    }
}

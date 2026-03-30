package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.AppendableCharSequence;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class StompSubframeDecoder extends ReplayingDecoder<State> {
    private static final int DEFAULT_CHUNK_SIZE = 8132;
    private static final int DEFAULT_MAX_LINE_LENGTH = 1024;
    private int alreadyReadChunkSize;
    private final Utf8LineParser commandParser;
    private long contentLength;
    private final HeaderParser headerParser;
    private LastStompContentSubframe lastContent;
    private final int maxChunkSize;

    /* JADX INFO: renamed from: io.netty.handler.codec.stomp.StompSubframeDecoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State = iArr;
            try {
                iArr[State.SKIP_CONTROL_CHARACTERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.READ_HEADERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.BAD_FRAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.READ_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.FINALIZE_FRAME_READ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static final class HeaderParser extends Utf8LineParser {
        private String name;
        private boolean valid;
        private final boolean validateHeaders;

        HeaderParser(AppendableCharSequence appendableCharSequence, int i11, boolean z11) {
            super(appendableCharSequence, i11);
            this.validateHeaders = z11;
        }

        boolean parseHeader(StompHeaders stompHeaders, ByteBuf byteBuf) {
            AppendableCharSequence appendableCharSequence = super.parse(byteBuf);
            if (appendableCharSequence == null) {
                return false;
            }
            if (this.name == null && appendableCharSequence.length() == 0) {
                return false;
            }
            if (this.valid) {
                stompHeaders.add(this.name, appendableCharSequence.toString());
                return true;
            }
            if (!this.validateHeaders) {
                return true;
            }
            if (StringUtil.isNullOrEmpty(this.name)) {
                throw new IllegalArgumentException("received an invalid header line '" + appendableCharSequence.toString() + '\'');
            }
            throw new IllegalArgumentException("a header value or name contains a prohibited character ':', " + (this.name + ':' + appendableCharSequence.toString()));
        }

        @Override // io.netty.handler.codec.stomp.StompSubframeDecoder.Utf8LineParser, io.netty.util.ByteProcessor
        public boolean process(byte b11) throws Exception {
            if (b11 == 58) {
                if (this.name == null) {
                    AppendableCharSequence appendableCharSequenceCharSequence = charSequence();
                    if (appendableCharSequenceCharSequence.length() != 0) {
                        this.name = appendableCharSequenceCharSequence.substring(0, appendableCharSequenceCharSequence.length());
                        appendableCharSequenceCharSequence.reset();
                        this.valid = true;
                        return true;
                    }
                    this.name = "";
                } else {
                    this.valid = false;
                }
            }
            return super.process(b11);
        }

        @Override // io.netty.handler.codec.stomp.StompSubframeDecoder.Utf8LineParser
        protected void reset() {
            this.name = null;
            this.valid = false;
            super.reset();
        }
    }

    enum State {
        SKIP_CONTROL_CHARACTERS,
        READ_HEADERS,
        READ_CONTENT,
        FINALIZE_FRAME_READ,
        BAD_FRAME,
        INVALID_CHUNK
    }

    private static class Utf8LineParser implements ByteProcessor {
        private final AppendableCharSequence charSeq;
        private char interim;
        private int lineLength;
        private final int maxLineLength;
        private boolean nextRead;

        Utf8LineParser(AppendableCharSequence appendableCharSequence, int i11) {
            this.charSeq = (AppendableCharSequence) ObjectUtil.checkNotNull(appendableCharSequence, "charSeq");
            this.maxLineLength = i11;
        }

        AppendableCharSequence charSequence() {
            return this.charSeq;
        }

        AppendableCharSequence parse(ByteBuf byteBuf) {
            reset();
            int iForEachByte = byteBuf.forEachByte(this);
            if (iForEachByte == -1) {
                return null;
            }
            byteBuf.readerIndex(iForEachByte + 1);
            return this.charSeq;
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) throws Exception {
            if (b11 == 13) {
                this.lineLength++;
                return true;
            }
            if (b11 == 10) {
                return false;
            }
            int i11 = this.lineLength + 1;
            this.lineLength = i11;
            if (i11 > this.maxLineLength) {
                throw new TooLongFrameException("An STOMP line is larger than " + this.maxLineLength + " bytes.");
            }
            if (this.nextRead) {
                this.interim = (char) (((b11 & 63) << 6) | this.interim);
                this.nextRead = false;
            } else {
                char c11 = this.interim;
                if (c11 != 0) {
                    this.charSeq.append((char) ((b11 & 63) | c11));
                    this.interim = (char) 0;
                } else if (b11 >= 0) {
                    this.charSeq.append((char) b11);
                } else if ((b11 & 224) == 192) {
                    this.interim = (char) ((b11 & 31) << 6);
                } else {
                    this.interim = (char) ((b11 & BinaryMemcacheOpcodes.PREPEND) << 12);
                    this.nextRead = true;
                }
            }
            return true;
        }

        protected void reset() {
            this.charSeq.reset();
            this.lineLength = 0;
            this.interim = (char) 0;
            this.nextRead = false;
        }
    }

    public StompSubframeDecoder() {
        this(1024, DEFAULT_CHUNK_SIZE);
    }

    private static long getContentLength(StompHeaders stompHeaders) {
        AsciiString asciiString = StompHeaders.CONTENT_LENGTH;
        long j11 = stompHeaders.getLong(asciiString, 0L);
        if (j11 >= 0) {
            return j11;
        }
        throw new DecoderException(((Object) asciiString) + " must be non-negative");
    }

    private StompCommand readCommand(ByteBuf byteBuf) {
        AppendableCharSequence appendableCharSequence = this.commandParser.parse(byteBuf);
        if (appendableCharSequence == null) {
            throw new DecoderException("Failed to read command from channel");
        }
        String string = appendableCharSequence.toString();
        try {
            return StompCommand.valueOf(string);
        } catch (IllegalArgumentException unused) {
            throw new DecoderException("Cannot to parse command " + string);
        }
    }

    private State readHeaders(ByteBuf byteBuf, StompHeaders stompHeaders) {
        while (this.headerParser.parseHeader(stompHeaders, byteBuf)) {
        }
        if (stompHeaders.contains(StompHeaders.CONTENT_LENGTH)) {
            long contentLength = getContentLength(stompHeaders);
            this.contentLength = contentLength;
            if (contentLength == 0) {
                return State.FINALIZE_FRAME_READ;
            }
        }
        return State.READ_CONTENT;
    }

    private void resetDecoder() {
        checkpoint(State.SKIP_CONTROL_CHARACTERS);
        this.contentLength = -1L;
        this.alreadyReadChunkSize = 0;
        this.lastContent = null;
    }

    private static void skipControlCharacters(ByteBuf byteBuf) {
        while (true) {
            byte b11 = byteBuf.readByte();
            if (b11 != 13 && b11 != 10) {
                byteBuf.readerIndex(byteBuf.readerIndex() - 1);
                return;
            }
        }
    }

    private static void skipNullCharacter(ByteBuf byteBuf) {
        byte b11 = byteBuf.readByte();
        if (b11 == 0) {
            return;
        }
        throw new IllegalStateException("unexpected byte in buffer " + ((int) b11) + " while expecting NULL byte");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:15:0x0042, B:45:0x00e2, B:47:0x00e9, B:48:0x00ed, B:20:0x0056, B:23:0x005d, B:26:0x0062, B:28:0x006a, B:31:0x0072, B:33:0x0086, B:34:0x0093, B:36:0x009c, B:38:0x00af, B:40:0x00b7, B:42:0x00c7, B:44:0x00d6, B:49:0x00f6, B:41:0x00be), top: B:61:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e9 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:15:0x0042, B:45:0x00e2, B:47:0x00e9, B:48:0x00ed, B:20:0x0056, B:23:0x005d, B:26:0x0062, B:28:0x006a, B:31:0x0072, B:33:0x0086, B:34:0x0093, B:36:0x009c, B:38:0x00af, B:40:0x00b7, B:42:0x00c7, B:44:0x00d6, B:49:0x00f6, B:41:0x00be), top: B:61:0x0042 }] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void decode(io.netty.channel.ChannelHandlerContext r6, io.netty.buffer.ByteBuf r7, java.util.List<java.lang.Object> r8) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.stomp.StompSubframeDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }

    public StompSubframeDecoder(boolean z11) {
        this(1024, DEFAULT_CHUNK_SIZE, z11);
    }

    public StompSubframeDecoder(int i11, int i12) {
        this(i11, i12, false);
    }

    public StompSubframeDecoder(int i11, int i12, boolean z11) {
        super(State.SKIP_CONTROL_CHARACTERS);
        this.contentLength = -1L;
        ObjectUtil.checkPositive(i11, "maxLineLength");
        ObjectUtil.checkPositive(i12, "maxChunkSize");
        this.maxChunkSize = i12;
        this.commandParser = new Utf8LineParser(new AppendableCharSequence(16), i11);
        this.headerParser = new HeaderParser(new AppendableCharSequence(128), i11, z11);
    }
}

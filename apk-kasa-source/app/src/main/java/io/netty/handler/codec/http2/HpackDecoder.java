package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http2.HpackUtil;
import io.netty.handler.codec.http2.Http2Exception;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;

/* JADX INFO: loaded from: classes7.dex */
final class HpackDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Http2Exception DECODE_ILLEGAL_INDEX_VALUE;
    private static final Http2Exception DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    private static final Http2Exception INVALID_MAX_DYNAMIC_TABLE_SIZE;
    private static final Http2Exception MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
    private static final byte READ_HEADER_REPRESENTATION = 0;
    private static final byte READ_INDEXED_HEADER = 2;
    private static final byte READ_INDEXED_HEADER_NAME = 3;
    private static final byte READ_LITERAL_HEADER_NAME = 6;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH = 5;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH_PREFIX = 4;
    private static final byte READ_LITERAL_HEADER_VALUE = 9;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH = 8;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH_PREFIX = 7;
    private static final byte READ_MAX_DYNAMIC_TABLE_SIZE = 1;
    private static final Http2Exception READ_NAME_ILLEGAL_INDEX_VALUE;
    private long encoderMaxDynamicTableSize;
    private final HpackDynamicTable hpackDynamicTable;
    private final HpackHuffmanDecoder huffmanDecoder;
    private long maxDynamicTableSize;
    private boolean maxDynamicTableSizeChangeRequired;
    private long maxHeaderListSize;

    /* JADX INFO: renamed from: io.netty.handler.codec.http2.HpackDecoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType;

        static {
            int[] iArr = new int[HpackUtil.IndexType.values().length];
            $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType = iArr;
            try {
                iArr[HpackUtil.IndexType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[HpackUtil.IndexType.NEVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[HpackUtil.IndexType.INCREMENTAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private enum HeaderType {
        REGULAR_HEADER,
        REQUEST_PSEUDO_HEADER,
        RESPONSE_PSEUDO_HEADER
    }

    private static final class Http2HeadersSink implements Sink {
        private boolean exceededMaxLength;
        private final Http2Headers headers;
        private long headersLength;
        private final long maxHeaderListSize;
        private HeaderType previousType;
        private final int streamId;
        private final boolean validate;
        private Http2Exception validationException;

        Http2HeadersSink(int i11, Http2Headers http2Headers, long j11, boolean z11) {
            this.headers = http2Headers;
            this.maxHeaderListSize = j11;
            this.streamId = i11;
            this.validate = z11;
        }

        @Override // io.netty.handler.codec.http2.HpackDecoder.Sink
        public void appendToHeaderList(CharSequence charSequence, CharSequence charSequence2) {
            long jSizeOf = this.headersLength + HpackHeaderField.sizeOf(charSequence, charSequence2);
            this.headersLength = jSizeOf;
            boolean z11 = (jSizeOf > this.maxHeaderListSize) | this.exceededMaxLength;
            this.exceededMaxLength = z11;
            if (z11 || this.validationException != null) {
                return;
            }
            if (this.validate) {
                try {
                    this.previousType = HpackDecoder.validate(this.streamId, charSequence, this.previousType);
                } catch (Http2Exception e11) {
                    this.validationException = e11;
                    return;
                }
            }
            this.headers.add(charSequence, charSequence2);
        }

        @Override // io.netty.handler.codec.http2.HpackDecoder.Sink
        public void finish() throws Http2Exception {
            if (this.exceededMaxLength) {
                Http2CodecUtil.headerListSizeExceeded(this.streamId, this.maxHeaderListSize, true);
                return;
            }
            Http2Exception http2Exception = this.validationException;
            if (http2Exception != null) {
                throw http2Exception;
            }
        }
    }

    private interface Sink {
        void appendToHeaderList(CharSequence charSequence, CharSequence charSequence2);

        void finish() throws Http2Exception;
    }

    static {
        Http2Error http2Error = Http2Error.COMPRESSION_ERROR;
        Http2Exception.ShutdownHint shutdownHint = Http2Exception.ShutdownHint.HARD_SHUTDOWN;
        DECODE_ULE_128_DECOMPRESSION_EXCEPTION = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - decompression failure", shutdownHint), HpackDecoder.class, "decodeULE128(..)");
        DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - long overflow", shutdownHint), HpackDecoder.class, "decodeULE128(..)");
        DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - int overflow", shutdownHint), HpackDecoder.class, "decodeULE128ToInt(..)");
        DECODE_ILLEGAL_INDEX_VALUE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - illegal index value", shutdownHint), HpackDecoder.class, "decode(..)");
        INDEX_HEADER_ILLEGAL_INDEX_VALUE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - illegal index value", shutdownHint), HpackDecoder.class, "indexHeader(..)");
        READ_NAME_ILLEGAL_INDEX_VALUE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - illegal index value", shutdownHint), HpackDecoder.class, "readName(..)");
        INVALID_MAX_DYNAMIC_TABLE_SIZE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - invalid max dynamic table size", shutdownHint), HpackDecoder.class, "setDynamicTableSize(..)");
        MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.newStatic(http2Error, "HPACK - max dynamic table size change required", shutdownHint), HpackDecoder.class, "decode(..)");
    }

    HpackDecoder(long j11) {
        this(j11, 4096);
    }

    static int decodeULE128(ByteBuf byteBuf, int i11) throws Http2Exception {
        int i12 = byteBuf.readerIndex();
        long jDecodeULE128 = decodeULE128(byteBuf, i11);
        if (jDecodeULE128 <= 2147483647L) {
            return (int) jDecodeULE128;
        }
        byteBuf.readerIndex(i12);
        throw DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    }

    private HpackHeaderField getIndexedHeader(int i11) throws Http2Exception {
        int i12 = HpackStaticTable.length;
        if (i11 <= i12) {
            return HpackStaticTable.getEntry(i11);
        }
        if (i11 - i12 <= this.hpackDynamicTable.length()) {
            return this.hpackDynamicTable.getEntry(i11 - i12);
        }
        throw INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    }

    private void insertHeader(Sink sink, CharSequence charSequence, CharSequence charSequence2, HpackUtil.IndexType indexType) {
        sink.appendToHeaderList(charSequence, charSequence2);
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[indexType.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return;
        }
        if (i11 != 3) {
            throw new Error("should not reach here");
        }
        this.hpackDynamicTable.add(new HpackHeaderField(charSequence, charSequence2));
    }

    private static IllegalArgumentException notEnoughDataException(ByteBuf byteBuf) {
        return new IllegalArgumentException("decode only works with an entire header block! " + byteBuf);
    }

    private CharSequence readName(int i11) throws Http2Exception {
        int i12 = HpackStaticTable.length;
        if (i11 <= i12) {
            return HpackStaticTable.getEntry(i11).name;
        }
        if (i11 - i12 <= this.hpackDynamicTable.length()) {
            return this.hpackDynamicTable.getEntry(i11 - i12).name;
        }
        throw READ_NAME_ILLEGAL_INDEX_VALUE;
    }

    private CharSequence readStringLiteral(ByteBuf byteBuf, int i11, boolean z11) throws Http2Exception {
        if (z11) {
            return this.huffmanDecoder.decode(byteBuf, i11);
        }
        byte[] bArr = new byte[i11];
        byteBuf.readBytes(bArr);
        return new AsciiString(bArr, false);
    }

    private void setDynamicTableSize(long j11) throws Http2Exception {
        if (j11 > this.maxDynamicTableSize) {
            throw INVALID_MAX_DYNAMIC_TABLE_SIZE;
        }
        this.encoderMaxDynamicTableSize = j11;
        this.maxDynamicTableSizeChangeRequired = false;
        this.hpackDynamicTable.setCapacity(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HeaderType validate(int i11, CharSequence charSequence, HeaderType headerType) throws Http2Exception {
        if (!Http2Headers.PseudoHeaderName.hasPseudoHeaderFormat(charSequence)) {
            return HeaderType.REGULAR_HEADER;
        }
        if (headerType == HeaderType.REGULAR_HEADER) {
            throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "Pseudo-header field '%s' found after regular header.", charSequence);
        }
        Http2Headers.PseudoHeaderName pseudoHeader = Http2Headers.PseudoHeaderName.getPseudoHeader(charSequence);
        if (pseudoHeader == null) {
            throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 pseudo-header '%s' encountered.", charSequence);
        }
        HeaderType headerType2 = pseudoHeader.isRequestOnly() ? HeaderType.REQUEST_PSEUDO_HEADER : HeaderType.RESPONSE_PSEUDO_HEADER;
        if (headerType == null || headerType2 == headerType) {
            return headerType2;
        }
        throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "Mix of request and response pseudo-headers.", new Object[0]);
    }

    public void decode(int i11, ByteBuf byteBuf, Http2Headers http2Headers, boolean z11) throws Http2Exception {
        Http2HeadersSink http2HeadersSink = new Http2HeadersSink(i11, http2Headers, this.maxHeaderListSize, z11);
        decode(byteBuf, http2HeadersSink);
        http2HeadersSink.finish();
    }

    HpackHeaderField getHeaderField(int i11) {
        return this.hpackDynamicTable.getEntry(i11 + 1);
    }

    public long getMaxHeaderListSize() {
        return this.maxHeaderListSize;
    }

    public long getMaxHeaderTableSize() {
        return this.hpackDynamicTable.capacity();
    }

    int length() {
        return this.hpackDynamicTable.length();
    }

    @Deprecated
    public void setMaxHeaderListSize(long j11, long j12) throws Http2Exception {
        setMaxHeaderListSize(j11);
    }

    public void setMaxHeaderTableSize(long j11) throws Http2Exception {
        if (j11 < 0 || j11 > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j11));
        }
        this.maxDynamicTableSize = j11;
        if (j11 < this.encoderMaxDynamicTableSize) {
            this.maxDynamicTableSizeChangeRequired = true;
            this.hpackDynamicTable.setCapacity(j11);
        }
    }

    long size() {
        return this.hpackDynamicTable.size();
    }

    HpackDecoder(long j11, int i11) {
        this.huffmanDecoder = new HpackHuffmanDecoder();
        this.maxHeaderListSize = ObjectUtil.checkPositive(j11, "maxHeaderListSize");
        long j12 = i11;
        this.encoderMaxDynamicTableSize = j12;
        this.maxDynamicTableSize = j12;
        this.maxDynamicTableSizeChangeRequired = false;
        this.hpackDynamicTable = new HpackDynamicTable(j12);
    }

    public void setMaxHeaderListSize(long j11) throws Http2Exception {
        if (j11 < 0 || j11 > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j11));
        }
        this.maxHeaderListSize = j11;
    }

    private void decode(ByteBuf byteBuf, Sink sink) throws Http2Exception {
        HpackUtil.IndexType indexType = HpackUtil.IndexType.NONE;
        CharSequence name = null;
        int i11 = 0;
        int i12 = 0;
        int length = 0;
        int iDecodeULE128 = 0;
        boolean z11 = false;
        while (byteBuf.isReadable()) {
            int i13 = 6;
            switch (i11) {
                case 0:
                    byte b11 = byteBuf.readByte();
                    if (this.maxDynamicTableSizeChangeRequired && (b11 & 224) != 32) {
                        throw MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
                    }
                    if (b11 < 0) {
                        i12 = b11 & 127;
                        if (i12 == 0) {
                            throw DECODE_ILLEGAL_INDEX_VALUE;
                        }
                        if (i12 != 127) {
                            HpackHeaderField indexedHeader = getIndexedHeader(i12);
                            sink.appendToHeaderList(indexedHeader.name, indexedHeader.value);
                        } else {
                            i11 = 2;
                        }
                    } else {
                        i13 = 4;
                        if ((b11 & 64) == 64) {
                            indexType = HpackUtil.IndexType.INCREMENTAL;
                            i12 = b11 & 63;
                            if (i12 == 0) {
                                i11 = i13;
                            } else if (i12 != 63) {
                                name = readName(i12);
                                length = name.length();
                                i11 = 7;
                            } else {
                                i11 = 3;
                            }
                        } else if ((b11 & 32) == 32) {
                            i12 = b11 & 31;
                            if (i12 == 31) {
                                i11 = 1;
                            } else {
                                setDynamicTableSize(i12);
                                i11 = 0;
                            }
                        } else {
                            indexType = (b11 & 16) == 16 ? HpackUtil.IndexType.NEVER : HpackUtil.IndexType.NONE;
                            i12 = b11 & BinaryMemcacheOpcodes.PREPEND;
                            if (i12 == 0) {
                                i11 = i13;
                            } else if (i12 != 15) {
                                name = readName(i12);
                                length = name.length();
                                i11 = 7;
                            } else {
                                i11 = 3;
                            }
                        }
                    }
                    break;
                    break;
                case 1:
                    setDynamicTableSize(decodeULE128(byteBuf, i12));
                    i11 = 0;
                    break;
                case 2:
                    HpackHeaderField indexedHeader2 = getIndexedHeader(decodeULE128(byteBuf, i12));
                    sink.appendToHeaderList(indexedHeader2.name, indexedHeader2.value);
                    i11 = 0;
                    break;
                case 3:
                    name = readName(decodeULE128(byteBuf, i12));
                    length = name.length();
                    i11 = 7;
                    break;
                case 4:
                    byte b12 = byteBuf.readByte();
                    z11 = (b12 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 128;
                    i12 = b12 & 127;
                    if (i12 != 127) {
                        length = i12;
                        i11 = i13;
                    } else {
                        i11 = 5;
                    }
                    break;
                case 5:
                    length = decodeULE128(byteBuf, i12);
                    i11 = i13;
                    break;
                case 6:
                    if (byteBuf.readableBytes() >= length) {
                        name = readStringLiteral(byteBuf, length, z11);
                        i11 = 7;
                    } else {
                        throw notEnoughDataException(byteBuf);
                    }
                    break;
                case 7:
                    byte b13 = byteBuf.readByte();
                    z11 = (b13 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 128;
                    i12 = b13 & 127;
                    if (i12 == 0) {
                        insertHeader(sink, name, AsciiString.EMPTY_STRING, indexType);
                        i11 = 0;
                    } else if (i12 == 127) {
                        i11 = 8;
                    } else {
                        iDecodeULE128 = i12;
                        i11 = 9;
                    }
                    break;
                case 8:
                    iDecodeULE128 = decodeULE128(byteBuf, i12);
                    i11 = 9;
                    break;
                case 9:
                    if (byteBuf.readableBytes() >= iDecodeULE128) {
                        insertHeader(sink, name, readStringLiteral(byteBuf, iDecodeULE128, z11), indexType);
                        i11 = 0;
                    } else {
                        throw notEnoughDataException(byteBuf);
                    }
                    break;
                default:
                    throw new Error("should not reach here state: " + i11);
            }
        }
        if (i11 != 0) {
            throw Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "Incomplete header block fragment.", new Object[0]);
        }
    }

    static long decodeULE128(ByteBuf byteBuf, long j11) throws Http2Exception {
        int i11 = 0;
        boolean z11 = j11 == 0;
        int iWriterIndex = byteBuf.writerIndex();
        int i12 = byteBuf.readerIndex();
        while (i12 < iWriterIndex) {
            byte b11 = byteBuf.getByte(i12);
            if (i11 == 56 && ((b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 || (b11 == 127 && !z11))) {
                throw DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
            }
            if ((b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                byteBuf.readerIndex(i12 + 1);
                return j11 + ((((long) b11) & 127) << i11);
            }
            j11 += (((long) b11) & 127) << i11;
            i12++;
            i11 += 7;
        }
        throw DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    }
}

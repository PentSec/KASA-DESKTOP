package io.netty.handler.codec.json;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class JsonObjectDecoder extends ByteToMessageDecoder {
    private static final int ST_CORRUPTED = -1;
    private static final int ST_DECODING_ARRAY_STREAM = 2;
    private static final int ST_DECODING_NORMAL = 1;
    private static final int ST_INIT = 0;
    private int idx;
    private boolean insideString;
    private int lastReaderIndex;
    private final int maxObjectLength;
    private int openBraces;
    private int state;
    private final boolean streamArrayElements;

    public JsonObjectDecoder() {
        this(1048576);
    }

    private void decodeByte(byte b11, ByteBuf byteBuf, int i11) {
        if ((b11 == 123 || b11 == 91) && !this.insideString) {
            this.openBraces++;
            return;
        }
        if ((b11 == 125 || b11 == 93) && !this.insideString) {
            this.openBraces--;
            return;
        }
        if (b11 == 34) {
            if (!this.insideString) {
                this.insideString = true;
                return;
            }
            int i12 = 0;
            for (int i13 = i11 - 1; i13 >= 0 && byteBuf.getByte(i13) == 92; i13--) {
                i12++;
            }
            if (i12 % 2 == 0) {
                this.insideString = false;
            }
        }
    }

    private void initDecoding(byte b11) {
        this.openBraces = 1;
        if (b11 == 91 && this.streamArrayElements) {
            this.state = 2;
        } else {
            this.state = 1;
        }
    }

    private void reset() {
        this.insideString = false;
        this.state = 0;
        this.openBraces = 0;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i11;
        if (this.state == -1) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        if (this.idx > byteBuf.readerIndex() && this.lastReaderIndex != byteBuf.readerIndex()) {
            this.idx = byteBuf.readerIndex() + (this.idx - this.lastReaderIndex);
        }
        int i12 = this.idx;
        int iWriterIndex = byteBuf.writerIndex();
        if (iWriterIndex > this.maxObjectLength) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            reset();
            throw new TooLongFrameException("object length exceeds " + this.maxObjectLength + ": " + iWriterIndex + " bytes discarded");
        }
        while (i12 < iWriterIndex) {
            byte b11 = byteBuf.getByte(i12);
            int i13 = this.state;
            if (i13 == 1) {
                decodeByte(b11, byteBuf, i12);
                if (this.openBraces == 0) {
                    int i14 = i12 + 1;
                    ByteBuf byteBufExtractObject = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), i14 - byteBuf.readerIndex());
                    if (byteBufExtractObject != null) {
                        list.add(byteBufExtractObject);
                    }
                    byteBuf.readerIndex(i14);
                    reset();
                }
            } else if (i13 == 2) {
                decodeByte(b11, byteBuf, i12);
                if (!this.insideString && (((i11 = this.openBraces) == 1 && b11 == 44) || (i11 == 0 && b11 == 93))) {
                    for (int i15 = byteBuf.readerIndex(); Character.isWhitespace(byteBuf.getByte(i15)); i15++) {
                        byteBuf.skipBytes(1);
                    }
                    int i16 = i12 - 1;
                    while (i16 >= byteBuf.readerIndex() && Character.isWhitespace(byteBuf.getByte(i16))) {
                        i16--;
                    }
                    ByteBuf byteBufExtractObject2 = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), (i16 + 1) - byteBuf.readerIndex());
                    if (byteBufExtractObject2 != null) {
                        list.add(byteBufExtractObject2);
                    }
                    byteBuf.readerIndex(i12 + 1);
                    if (b11 == 93) {
                        reset();
                    }
                }
            } else if (b11 == 123 || b11 == 91) {
                initDecoding(b11);
                if (this.state == 2) {
                    byteBuf.skipBytes(1);
                }
            } else {
                if (!Character.isWhitespace(b11)) {
                    this.state = -1;
                    throw new CorruptedFrameException("invalid JSON received at byte position " + i12 + ": " + ByteBufUtil.hexDump(byteBuf));
                }
                byteBuf.skipBytes(1);
            }
            i12++;
        }
        if (byteBuf.readableBytes() == 0) {
            this.idx = 0;
        } else {
            this.idx = i12;
        }
        this.lastReaderIndex = byteBuf.readerIndex();
    }

    protected ByteBuf extractObject(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i11, int i12) {
        return byteBuf.retainedSlice(i11, i12);
    }

    public JsonObjectDecoder(int i11) {
        this(i11, false);
    }

    public JsonObjectDecoder(boolean z11) {
        this(1048576, z11);
    }

    public JsonObjectDecoder(int i11, boolean z11) {
        if (i11 >= 1) {
            this.maxObjectLength = i11;
            this.streamArrayElements = z11;
            return;
        }
        throw new IllegalArgumentException("maxObjectLength must be a positive int");
    }
}

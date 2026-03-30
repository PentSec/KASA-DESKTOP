package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes7.dex */
final class HpackHuffmanEncoder {
    private final int[] codes;
    private final EncodeProcessor encodeProcessor;
    private final EncodedLengthProcessor encodedLengthProcessor;
    private final byte[] lengths;

    private final class EncodeProcessor implements ByteProcessor {
        private long current;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f78738n;
        ByteBuf out;

        private EncodeProcessor() {
        }

        void end() {
            try {
                int i11 = this.f78738n;
                if (i11 > 0) {
                    long j11 = (this.current << (8 - i11)) | ((long) (255 >>> i11));
                    this.current = j11;
                    this.out.writeByte((int) j11);
                }
            } finally {
                this.out = null;
                this.current = 0L;
                this.f78738n = 0;
            }
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) {
            int i11 = b11 & 255;
            byte b12 = HpackHuffmanEncoder.this.lengths[i11];
            long j11 = this.current << b12;
            this.current = j11;
            this.current = j11 | ((long) HpackHuffmanEncoder.this.codes[i11]);
            this.f78738n += b12;
            while (true) {
                int i12 = this.f78738n;
                if (i12 < 8) {
                    return true;
                }
                int i13 = i12 - 8;
                this.f78738n = i13;
                this.out.writeByte((int) (this.current >> i13));
            }
        }
    }

    private final class EncodedLengthProcessor implements ByteProcessor {
        private long len;

        private EncodedLengthProcessor() {
        }

        int length() {
            return (int) ((this.len + 7) >> 3);
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) {
            this.len += (long) HpackHuffmanEncoder.this.lengths[b11 & 255];
            return true;
        }

        void reset() {
            this.len = 0L;
        }
    }

    HpackHuffmanEncoder() {
        this(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
    }

    private void encodeSlowPath(ByteBuf byteBuf, CharSequence charSequence) {
        long j11 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < charSequence.length(); i12++) {
            int iCharAt = charSequence.charAt(i12) & 255;
            int i13 = this.codes[iCharAt];
            byte b11 = this.lengths[iCharAt];
            j11 = (j11 << b11) | ((long) i13);
            i11 += b11;
            while (i11 >= 8) {
                i11 -= 8;
                byteBuf.writeByte((int) (j11 >> i11));
            }
        }
        if (i11 > 0) {
            byteBuf.writeByte((int) ((j11 << (8 - i11)) | ((long) (255 >>> i11))));
        }
    }

    private int getEncodedLengthSlowPath(CharSequence charSequence) {
        long j11 = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            j11 += (long) this.lengths[charSequence.charAt(i11) & 255];
        }
        return (int) ((j11 + 7) >> 3);
    }

    public void encode(ByteBuf byteBuf, CharSequence charSequence) {
        ObjectUtil.checkNotNull(byteBuf, "out");
        if (!(charSequence instanceof AsciiString)) {
            encodeSlowPath(byteBuf, charSequence);
            return;
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            try {
                EncodeProcessor encodeProcessor = this.encodeProcessor;
                encodeProcessor.out = byteBuf;
                asciiString.forEachByte(encodeProcessor);
            } catch (Exception e11) {
                PlatformDependent.throwException(e11);
            }
        } finally {
            this.encodeProcessor.end();
        }
    }

    int getEncodedLength(CharSequence charSequence) {
        if (!(charSequence instanceof AsciiString)) {
            return getEncodedLengthSlowPath(charSequence);
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            this.encodedLengthProcessor.reset();
            asciiString.forEachByte(this.encodedLengthProcessor);
            return this.encodedLengthProcessor.length();
        } catch (Exception e11) {
            PlatformDependent.throwException(e11);
            return -1;
        }
    }

    private HpackHuffmanEncoder(int[] iArr, byte[] bArr) {
        this.encodedLengthProcessor = new EncodedLengthProcessor();
        this.encodeProcessor = new EncodeProcessor();
        this.codes = iArr;
        this.lengths = bArr;
    }
}

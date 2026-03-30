package com.fasterxml.jackson.core.json;

import androidx.databinding.library.baseAdapters.BR;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.NumberOutput;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class UTF8JsonGenerator extends JsonGeneratorImpl {
    protected boolean _bufferRecyclable;
    protected char[] _charBuffer;
    protected final int _charBufferLength;
    protected byte[] _outputBuffer;
    protected final int _outputEnd;
    protected final int _outputMaxContiguous;
    protected final OutputStream _outputStream;
    protected int _outputTail;
    protected byte _quoteChar;
    private static final byte[] HEX_CHARS = CharTypes.copyHexBytes();
    private static final byte[] NULL_BYTES = {110, 117, 108, 108};
    private static final byte[] TRUE_BYTES = {116, 114, 117, 101};
    private static final byte[] FALSE_BYTES = {102, 97, 108, 115, 101};

    public UTF8JsonGenerator(IOContext iOContext, int i11, ObjectCodec objectCodec, OutputStream outputStream) {
        super(iOContext, i11, objectCodec);
        this._quoteChar = (byte) 34;
        this._outputStream = outputStream;
        this._bufferRecyclable = true;
        byte[] bArrAllocWriteEncodingBuffer = iOContext.allocWriteEncodingBuffer();
        this._outputBuffer = bArrAllocWriteEncodingBuffer;
        int length = bArrAllocWriteEncodingBuffer.length;
        this._outputEnd = length;
        this._outputMaxContiguous = length >> 3;
        char[] cArrAllocConcatBuffer = iOContext.allocConcatBuffer();
        this._charBuffer = cArrAllocConcatBuffer;
        this._charBufferLength = cArrAllocConcatBuffer.length;
        if (isEnabled(JsonGenerator.Feature.ESCAPE_NON_ASCII)) {
            setHighestNonEscapedChar(BR.liveTagVisible);
        }
    }

    private final int _handleLongCustomEscape(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        int length = bArr2.length;
        if (i11 + length > i12) {
            this._outputTail = i11;
            _flushBuffer();
            int i14 = this._outputTail;
            if (length > bArr.length) {
                this._outputStream.write(bArr2, 0, length);
                return i14;
            }
            System.arraycopy(bArr2, 0, bArr, i14, length);
            i11 = i14 + length;
        }
        if ((i13 * 6) + i11 <= i12) {
            return i11;
        }
        _flushBuffer();
        return this._outputTail;
    }

    private final int _outputMultiByteChar(int i11, int i12) throws IOException {
        byte[] bArr = this._outputBuffer;
        if (i11 < 55296 || i11 > 57343) {
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i11 >> 12) | BR.visible);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (((i11 >> 6) & 63) | 128);
            int i15 = i14 + 1;
            bArr[i14] = (byte) ((i11 & 63) | 128);
            return i15;
        }
        int i16 = i12 + 1;
        bArr[i12] = 92;
        int i17 = i16 + 1;
        bArr[i16] = 117;
        int i18 = i17 + 1;
        byte[] bArr2 = HEX_CHARS;
        bArr[i17] = bArr2[(i11 >> 12) & 15];
        int i19 = i18 + 1;
        bArr[i18] = bArr2[(i11 >> 8) & 15];
        int i21 = i19 + 1;
        bArr[i19] = bArr2[(i11 >> 4) & 15];
        int i22 = i21 + 1;
        bArr[i21] = bArr2[i11 & 15];
        return i22;
    }

    private final int _outputRawMultiByteChar(int i11, char[] cArr, int i12, int i13) throws IOException {
        if (i11 >= 55296 && i11 <= 57343) {
            if (i12 >= i13 || cArr == null) {
                _reportError(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i11)));
            }
            _outputSurrogates(i11, cArr[i12]);
            return i12 + 1;
        }
        byte[] bArr = this._outputBuffer;
        int i14 = this._outputTail;
        int i15 = i14 + 1;
        bArr[i14] = (byte) ((i11 >> 12) | BR.visible);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (((i11 >> 6) & 63) | 128);
        this._outputTail = i16 + 1;
        bArr[i16] = (byte) ((i11 & 63) | 128);
        return i12;
    }

    private final int _readMore(InputStream inputStream, byte[] bArr, int i11, int i12, int i13) throws IOException {
        int i14 = 0;
        while (i11 < i12) {
            bArr[i14] = bArr[i11];
            i14++;
            i11++;
        }
        int iMin = Math.min(i13, bArr.length);
        do {
            int i15 = iMin - i14;
            if (i15 == 0) {
                break;
            }
            int i16 = inputStream.read(bArr, i14, i15);
            if (i16 < 0) {
                return i14;
            }
            i14 += i16;
        } while (i14 < 3);
        return i14;
    }

    private final void _writeBytes(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this._outputTail + length > this._outputEnd) {
            _flushBuffer();
            if (length > 512) {
                this._outputStream.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this._outputBuffer, this._outputTail, length);
        this._outputTail += length;
    }

    private final int _writeCustomEscape(byte[] bArr, int i11, SerializableString serializableString, int i12) throws IOException {
        byte[] bArrAsUnquotedUTF8 = serializableString.asUnquotedUTF8();
        int length = bArrAsUnquotedUTF8.length;
        if (length > 6) {
            return _handleLongCustomEscape(bArr, i11, this._outputEnd, bArrAsUnquotedUTF8, i12);
        }
        System.arraycopy(bArrAsUnquotedUTF8, 0, bArr, i11, length);
        return i11 + length;
    }

    private final void _writeCustomStringSegment2(char[] cArr, int i11, int i12) throws IOException {
        if (this._outputTail + ((i12 - i11) * 6) > this._outputEnd) {
            _flushBuffer();
        }
        int i_outputMultiByteChar = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        int i13 = this._maximumNonEscapedChar;
        if (i13 <= 0) {
            i13 = 65535;
        }
        CharacterEscapes characterEscapes = this._characterEscapes;
        while (i11 < i12) {
            int i14 = i11 + 1;
            char c11 = cArr[i11];
            if (c11 <= 127) {
                int i15 = iArr[c11];
                if (i15 == 0) {
                    bArr[i_outputMultiByteChar] = (byte) c11;
                    i11 = i14;
                    i_outputMultiByteChar++;
                } else if (i15 > 0) {
                    int i16 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = 92;
                    i_outputMultiByteChar = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else if (i15 == -2) {
                    SerializableString escapeSequence = characterEscapes.getEscapeSequence(c11);
                    if (escapeSequence == null) {
                        _reportError("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(c11) + ", although was supposed to have one");
                    }
                    i_outputMultiByteChar = _writeCustomEscape(bArr, i_outputMultiByteChar, escapeSequence, i12 - i14);
                } else {
                    i_outputMultiByteChar = _writeGenericEscape(c11, i_outputMultiByteChar);
                }
            } else if (c11 > i13) {
                i_outputMultiByteChar = _writeGenericEscape(c11, i_outputMultiByteChar);
            } else {
                SerializableString escapeSequence2 = characterEscapes.getEscapeSequence(c11);
                if (escapeSequence2 != null) {
                    i_outputMultiByteChar = _writeCustomEscape(bArr, i_outputMultiByteChar, escapeSequence2, i12 - i14);
                } else if (c11 <= 2047) {
                    int i17 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = (byte) ((c11 >> 6) | BR.speedTagValue);
                    i_outputMultiByteChar = i17 + 1;
                    bArr[i17] = (byte) ((c11 & '?') | 128);
                } else {
                    i_outputMultiByteChar = _outputMultiByteChar(c11, i_outputMultiByteChar);
                }
            }
            i11 = i14;
        }
        this._outputTail = i_outputMultiByteChar;
    }

    private int _writeGenericEscape(int i11, int i12) throws IOException {
        int i13;
        byte[] bArr = this._outputBuffer;
        int i14 = i12 + 1;
        bArr[i12] = 92;
        int i15 = i14 + 1;
        bArr[i14] = 117;
        if (i11 > 255) {
            int i16 = 255 & (i11 >> 8);
            int i17 = i15 + 1;
            byte[] bArr2 = HEX_CHARS;
            bArr[i15] = bArr2[i16 >> 4];
            i13 = i17 + 1;
            bArr[i17] = bArr2[i16 & 15];
            i11 &= 255;
        } else {
            int i18 = i15 + 1;
            bArr[i15] = 48;
            i13 = i18 + 1;
            bArr[i18] = 48;
        }
        int i19 = i13 + 1;
        byte[] bArr3 = HEX_CHARS;
        bArr[i13] = bArr3[i11 >> 4];
        int i21 = i19 + 1;
        bArr[i19] = bArr3[i11 & 15];
        return i21;
    }

    private final void _writeNull() throws IOException {
        if (this._outputTail + 4 >= this._outputEnd) {
            _flushBuffer();
        }
        System.arraycopy(NULL_BYTES, 0, this._outputBuffer, this._outputTail, 4);
        this._outputTail += 4;
    }

    private final void _writeQuotedInt(int i11) throws IOException {
        if (this._outputTail + 13 >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i12 = this._outputTail;
        int i13 = i12 + 1;
        this._outputTail = i13;
        bArr[i12] = this._quoteChar;
        int iOutputInt = NumberOutput.outputInt(i11, bArr, i13);
        byte[] bArr2 = this._outputBuffer;
        this._outputTail = iOutputInt + 1;
        bArr2[iOutputInt] = this._quoteChar;
    }

    private final void _writeQuotedLong(long j11) throws IOException {
        if (this._outputTail + 23 >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        int i12 = i11 + 1;
        this._outputTail = i12;
        bArr[i11] = this._quoteChar;
        int iOutputLong = NumberOutput.outputLong(j11, bArr, i12);
        byte[] bArr2 = this._outputBuffer;
        this._outputTail = iOutputLong + 1;
        bArr2[iOutputLong] = this._quoteChar;
    }

    private final void _writeQuotedRaw(String str) throws IOException {
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = this._quoteChar;
        writeRaw(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        bArr2[i12] = this._quoteChar;
    }

    private final void _writeQuotedShort(short s11) throws IOException {
        if (this._outputTail + 8 >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        int i12 = i11 + 1;
        this._outputTail = i12;
        bArr[i11] = this._quoteChar;
        int iOutputInt = NumberOutput.outputInt(s11, bArr, i12);
        byte[] bArr2 = this._outputBuffer;
        this._outputTail = iOutputInt + 1;
        bArr2[iOutputInt] = this._quoteChar;
    }

    private void _writeRawSegment(char[] cArr, int i11, int i12) throws IOException {
        while (i11 < i12) {
            do {
                char c11 = cArr[i11];
                if (c11 > 127) {
                    i11++;
                    if (c11 < 2048) {
                        byte[] bArr = this._outputBuffer;
                        int i13 = this._outputTail;
                        int i14 = i13 + 1;
                        bArr[i13] = (byte) ((c11 >> 6) | BR.speedTagValue);
                        this._outputTail = i14 + 1;
                        bArr[i14] = (byte) ((c11 & '?') | 128);
                    } else {
                        i11 = _outputRawMultiByteChar(c11, cArr, i11, i12);
                    }
                } else {
                    byte[] bArr2 = this._outputBuffer;
                    int i15 = this._outputTail;
                    this._outputTail = i15 + 1;
                    bArr2[i15] = (byte) c11;
                    i11++;
                }
            } while (i11 < i12);
            return;
        }
    }

    private final void _writeSegmentedRaw(char[] cArr, int i11, int i12) throws IOException {
        int i13 = this._outputEnd;
        byte[] bArr = this._outputBuffer;
        int i14 = i12 + i11;
        while (i11 < i14) {
            do {
                char c11 = cArr[i11];
                if (c11 >= 128) {
                    if (this._outputTail + 3 >= this._outputEnd) {
                        _flushBuffer();
                    }
                    int i15 = i11 + 1;
                    char c12 = cArr[i11];
                    if (c12 < 2048) {
                        int i16 = this._outputTail;
                        int i17 = i16 + 1;
                        bArr[i16] = (byte) ((c12 >> 6) | BR.speedTagValue);
                        this._outputTail = i17 + 1;
                        bArr[i17] = (byte) ((c12 & '?') | 128);
                        i11 = i15;
                    } else {
                        i11 = _outputRawMultiByteChar(c12, cArr, i15, i14);
                    }
                } else {
                    if (this._outputTail >= i13) {
                        _flushBuffer();
                    }
                    int i18 = this._outputTail;
                    this._outputTail = i18 + 1;
                    bArr[i18] = (byte) c11;
                    i11++;
                }
            } while (i11 < i14);
            return;
        }
    }

    private final void _writeStringSegment(char[] cArr, int i11, int i12) throws IOException {
        int i13 = i12 + i11;
        int i14 = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        while (i11 < i13) {
            char c11 = cArr[i11];
            if (c11 > 127 || iArr[c11] != 0) {
                break;
            }
            bArr[i14] = (byte) c11;
            i11++;
            i14++;
        }
        this._outputTail = i14;
        if (i11 < i13) {
            if (this._characterEscapes != null) {
                _writeCustomStringSegment2(cArr, i11, i13);
            } else if (this._maximumNonEscapedChar == 0) {
                _writeStringSegment2(cArr, i11, i13);
            } else {
                _writeStringSegmentASCII2(cArr, i11, i13);
            }
        }
    }

    private final void _writeStringSegment2(char[] cArr, int i11, int i12) throws IOException {
        if (this._outputTail + ((i12 - i11) * 6) > this._outputEnd) {
            _flushBuffer();
        }
        int i_outputMultiByteChar = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        while (i11 < i12) {
            int i13 = i11 + 1;
            char c11 = cArr[i11];
            if (c11 <= 127) {
                int i14 = iArr[c11];
                if (i14 == 0) {
                    bArr[i_outputMultiByteChar] = (byte) c11;
                    i11 = i13;
                    i_outputMultiByteChar++;
                } else if (i14 > 0) {
                    int i15 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = 92;
                    i_outputMultiByteChar = i15 + 1;
                    bArr[i15] = (byte) i14;
                } else {
                    i_outputMultiByteChar = _writeGenericEscape(c11, i_outputMultiByteChar);
                }
            } else if (c11 <= 2047) {
                int i16 = i_outputMultiByteChar + 1;
                bArr[i_outputMultiByteChar] = (byte) ((c11 >> 6) | BR.speedTagValue);
                i_outputMultiByteChar = i16 + 1;
                bArr[i16] = (byte) ((c11 & '?') | 128);
            } else {
                i_outputMultiByteChar = _outputMultiByteChar(c11, i_outputMultiByteChar);
            }
            i11 = i13;
        }
        this._outputTail = i_outputMultiByteChar;
    }

    private final void _writeStringSegmentASCII2(char[] cArr, int i11, int i12) throws IOException {
        if (this._outputTail + ((i12 - i11) * 6) > this._outputEnd) {
            _flushBuffer();
        }
        int i_outputMultiByteChar = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        int i13 = this._maximumNonEscapedChar;
        while (i11 < i12) {
            int i14 = i11 + 1;
            char c11 = cArr[i11];
            if (c11 <= 127) {
                int i15 = iArr[c11];
                if (i15 == 0) {
                    bArr[i_outputMultiByteChar] = (byte) c11;
                    i11 = i14;
                    i_outputMultiByteChar++;
                } else if (i15 > 0) {
                    int i16 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = 92;
                    i_outputMultiByteChar = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else {
                    i_outputMultiByteChar = _writeGenericEscape(c11, i_outputMultiByteChar);
                }
            } else if (c11 > i13) {
                i_outputMultiByteChar = _writeGenericEscape(c11, i_outputMultiByteChar);
            } else if (c11 <= 2047) {
                int i17 = i_outputMultiByteChar + 1;
                bArr[i_outputMultiByteChar] = (byte) ((c11 >> 6) | BR.speedTagValue);
                i_outputMultiByteChar = i17 + 1;
                bArr[i17] = (byte) ((c11 & '?') | 128);
            } else {
                i_outputMultiByteChar = _outputMultiByteChar(c11, i_outputMultiByteChar);
            }
            i11 = i14;
        }
        this._outputTail = i_outputMultiByteChar;
    }

    private final void _writeStringSegments(String str, boolean z11) throws IOException {
        if (z11) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = this._quoteChar;
        }
        int length = str.length();
        int i12 = 0;
        while (length > 0) {
            int iMin = Math.min(this._outputMaxContiguous, length);
            if (this._outputTail + iMin > this._outputEnd) {
                _flushBuffer();
            }
            _writeStringSegment(str, i12, iMin);
            i12 += iMin;
            length -= iMin;
        }
        if (z11) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr2 = this._outputBuffer;
            int i13 = this._outputTail;
            this._outputTail = i13 + 1;
            bArr2[i13] = this._quoteChar;
        }
    }

    private final void _writeUnq(SerializableString serializableString) throws IOException {
        int iAppendQuotedUTF8 = serializableString.appendQuotedUTF8(this._outputBuffer, this._outputTail);
        if (iAppendQuotedUTF8 < 0) {
            _writeBytes(serializableString.asQuotedUTF8());
        } else {
            this._outputTail += iAppendQuotedUTF8;
        }
    }

    protected final void _flushBuffer() throws IOException {
        int i11 = this._outputTail;
        if (i11 > 0) {
            this._outputTail = 0;
            this._outputStream.write(this._outputBuffer, 0, i11);
        }
    }

    protected final void _outputSurrogates(int i11, int i12) throws IOException {
        int i_decodeSurrogate = _decodeSurrogate(i11, i12);
        if (this._outputTail + 4 > this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i13 = this._outputTail;
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i_decodeSurrogate >> 18) | 240);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (((i_decodeSurrogate >> 12) & 63) | 128);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (((i_decodeSurrogate >> 6) & 63) | 128);
        this._outputTail = i16 + 1;
        bArr[i16] = (byte) ((i_decodeSurrogate & 63) | 128);
    }

    protected void _releaseBuffers() {
        byte[] bArr = this._outputBuffer;
        if (bArr != null && this._bufferRecyclable) {
            this._outputBuffer = null;
            this._ioContext.releaseWriteEncodingBuffer(bArr);
        }
        char[] cArr = this._charBuffer;
        if (cArr != null) {
            this._charBuffer = null;
            this._ioContext.releaseConcatBuffer(cArr);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    protected final void _verifyValueWrite(String str) throws IOException {
        byte b11;
        int iWriteValue = this._writeContext.writeValue();
        if (this._cfgPrettyPrinter != null) {
            _verifyPrettyValueWrite(str, iWriteValue);
            return;
        }
        if (iWriteValue == 1) {
            b11 = HttpConstants.COMMA;
        } else {
            if (iWriteValue != 2) {
                if (iWriteValue != 3) {
                    if (iWriteValue != 5) {
                        return;
                    }
                    _reportCantWriteValueExpectName(str);
                    return;
                }
                SerializableString serializableString = this._rootValueSeparator;
                if (serializableString != null) {
                    byte[] bArrAsUnquotedUTF8 = serializableString.asUnquotedUTF8();
                    if (bArrAsUnquotedUTF8.length > 0) {
                        _writeBytes(bArrAsUnquotedUTF8);
                        return;
                    }
                    return;
                }
                return;
            }
            b11 = HttpConstants.COLON;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = b11;
    }

    protected final void _writeBinary(Base64Variant base64Variant, byte[] bArr, int i11, int i12) throws IOException {
        int i13 = i12 - 3;
        int i14 = this._outputEnd - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        while (i11 <= i13) {
            if (this._outputTail > i14) {
                _flushBuffer();
            }
            int i15 = i11 + 1;
            int i16 = i15 + 1;
            int i17 = ((bArr[i11] << 8) | (bArr[i15] & 255)) << 8;
            int i18 = i16 + 1;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i17 | (bArr[i16] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                byte[] bArr2 = this._outputBuffer;
                int i19 = iEncodeBase64Chunk + 1;
                bArr2[iEncodeBase64Chunk] = 92;
                this._outputTail = i19 + 1;
                bArr2[i19] = 110;
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
            i11 = i18;
        }
        int i21 = i12 - i11;
        if (i21 > 0) {
            if (this._outputTail > i14) {
                _flushBuffer();
            }
            int i22 = i11 + 1;
            int i23 = bArr[i11] << 16;
            if (i21 == 2) {
                i23 |= (bArr[i22] & 255) << 8;
            }
            this._outputTail = base64Variant.encodeBase64Partial(i23, i21, this._outputBuffer, this._outputTail);
        }
    }

    protected final void _writePPFieldName(String str) throws IOException {
        int iWriteFieldName = this._writeContext.writeFieldName(str);
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (iWriteFieldName == 1) {
            this._cfgPrettyPrinter.writeObjectEntrySeparator(this);
        } else {
            this._cfgPrettyPrinter.beforeObjectEntries(this);
        }
        if (this._cfgUnqNames) {
            _writeStringSegments(str, false);
            return;
        }
        int length = str.length();
        if (length > this._charBufferLength) {
            _writeStringSegments(str, true);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = this._quoteChar;
        str.getChars(0, length, this._charBuffer, 0);
        if (length <= this._outputMaxContiguous) {
            if (this._outputTail + length > this._outputEnd) {
                _flushBuffer();
            }
            _writeStringSegment(this._charBuffer, 0, length);
        } else {
            _writeStringSegments(this._charBuffer, 0, length);
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        bArr2[i12] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this._outputBuffer != null && isEnabled(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                JsonStreamContext outputContext = getOutputContext();
                if (!outputContext.inArray()) {
                    if (!outputContext.inObject()) {
                        break;
                    } else {
                        writeEndObject();
                    }
                } else {
                    writeEndArray();
                }
            }
        }
        _flushBuffer();
        this._outputTail = 0;
        if (this._outputStream != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this._outputStream.close();
            } else if (isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this._outputStream.flush();
            }
        }
        _releaseBuffers();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        _flushBuffer();
        if (this._outputStream == null || !isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this._outputStream.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeBinary(Base64Variant base64Variant, byte[] bArr, int i11, int i12) throws IOException {
        _verifyValueWrite("write a binary value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i13 = this._outputTail;
        this._outputTail = i13 + 1;
        bArr2[i13] = this._quoteChar;
        _writeBinary(base64Variant, bArr, i11, i12 + i11);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr3 = this._outputBuffer;
        int i14 = this._outputTail;
        this._outputTail = i14 + 1;
        bArr3[i14] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeBoolean(boolean z11) throws IOException {
        _verifyValueWrite("write a boolean value");
        if (this._outputTail + 5 >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = z11 ? TRUE_BYTES : FALSE_BYTES;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this._outputBuffer, this._outputTail, length);
        this._outputTail += length;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void writeEndArray() throws IOException {
        if (!this._writeContext.inArray()) {
            _reportError("Current context not Array but " + this._writeContext.typeDesc());
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeEndArray(this, this._writeContext.getEntryCount());
        } else {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = 93;
        }
        this._writeContext = this._writeContext.clearAndGetParent();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void writeEndObject() throws IOException {
        if (!this._writeContext.inObject()) {
            _reportError("Current context not Object but " + this._writeContext.typeDesc());
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeEndObject(this, this._writeContext.getEntryCount());
        } else {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = 125;
        }
        this._writeContext = this._writeContext.clearAndGetParent();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeFieldName(String str) throws IOException {
        if (this._cfgPrettyPrinter != null) {
            _writePPFieldName(str);
            return;
        }
        int iWriteFieldName = this._writeContext.writeFieldName(str);
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (iWriteFieldName == 1) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = HttpConstants.COMMA;
        }
        if (this._cfgUnqNames) {
            _writeStringSegments(str, false);
            return;
        }
        int length = str.length();
        if (length > this._charBufferLength) {
            _writeStringSegments(str, true);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        int i13 = i12 + 1;
        this._outputTail = i13;
        bArr2[i12] = this._quoteChar;
        if (length <= this._outputMaxContiguous) {
            if (i13 + length > this._outputEnd) {
                _flushBuffer();
            }
            _writeStringSegment(str, 0, length);
        } else {
            _writeStringSegments(str, 0, length);
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr3 = this._outputBuffer;
        int i14 = this._outputTail;
        this._outputTail = i14 + 1;
        bArr3[i14] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNull() throws IOException {
        _verifyValueWrite("write a null");
        _writeNull();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(short s11) throws IOException {
        _verifyValueWrite("write a number");
        if (this._outputTail + 6 >= this._outputEnd) {
            _flushBuffer();
        }
        if (this._cfgNumbersAsStrings) {
            _writeQuotedShort(s11);
        } else {
            this._outputTail = NumberOutput.outputInt(s11, this._outputBuffer, this._outputTail);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(String str) throws IOException {
        int length = str.length();
        char[] cArr = this._charBuffer;
        if (length > cArr.length) {
            writeRaw(str, 0, length);
        } else {
            str.getChars(0, length, cArr, 0);
            writeRaw(cArr, 0, length);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public void writeRawValue(SerializableString serializableString) throws IOException {
        _verifyValueWrite("write a raw (unencoded) value");
        byte[] bArrAsUnquotedUTF8 = serializableString.asUnquotedUTF8();
        if (bArrAsUnquotedUTF8.length > 0) {
            _writeBytes(bArrAsUnquotedUTF8);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void writeStartArray() throws IOException {
        _verifyValueWrite("start an array");
        this._writeContext = this._writeContext.createChildArrayContext();
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartArray(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = 91;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void writeStartObject() throws IOException {
        _verifyValueWrite("start an object");
        this._writeContext = this._writeContext.createChildObjectContext();
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartObject(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = 123;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(String str) throws IOException {
        _verifyValueWrite("write a string");
        if (str == null) {
            _writeNull();
            return;
        }
        int length = str.length();
        if (length > this._outputMaxContiguous) {
            _writeStringSegments(str, true);
            return;
        }
        if (this._outputTail + length >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = this._quoteChar;
        _writeStringSegment(str, 0, length);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        bArr2[i12] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(int i11) throws IOException {
        _verifyValueWrite("write a number");
        if (this._outputTail + 11 >= this._outputEnd) {
            _flushBuffer();
        }
        if (this._cfgNumbersAsStrings) {
            _writeQuotedInt(i11);
        } else {
            this._outputTail = NumberOutput.outputInt(i11, this._outputBuffer, this._outputTail);
        }
    }

    public void writeRaw(String str, int i11, int i12) throws IOException {
        char c11;
        char[] cArr = this._charBuffer;
        int length = cArr.length;
        if (i12 <= length) {
            str.getChars(i11, i11 + i12, cArr, 0);
            writeRaw(cArr, 0, i12);
            return;
        }
        int i13 = this._outputEnd;
        int iMin = Math.min(length, (i13 >> 2) + (i13 >> 4));
        int i14 = iMin * 3;
        while (i12 > 0) {
            int iMin2 = Math.min(iMin, i12);
            str.getChars(i11, i11 + iMin2, cArr, 0);
            if (this._outputTail + i14 > this._outputEnd) {
                _flushBuffer();
            }
            if (iMin2 > 1 && (c11 = cArr[iMin2 - 1]) >= 55296 && c11 <= 56319) {
                iMin2--;
            }
            _writeRawSegment(cArr, 0, iMin2);
            i11 += iMin2;
            i12 -= iMin2;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartObject(Object obj) throws IOException {
        _verifyValueWrite("start an object");
        JsonWriteContext jsonWriteContextCreateChildObjectContext = this._writeContext.createChildObjectContext();
        this._writeContext = jsonWriteContextCreateChildObjectContext;
        if (obj != null) {
            jsonWriteContextCreateChildObjectContext.setCurrentValue(obj);
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartObject(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        bArr[i11] = 123;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public int writeBinary(Base64Variant base64Variant, InputStream inputStream, int i11) throws IOException {
        _verifyValueWrite("write a binary value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        bArr[i12] = this._quoteChar;
        byte[] bArrAllocBase64Buffer = this._ioContext.allocBase64Buffer();
        try {
            if (i11 < 0) {
                i11 = _writeBinary(base64Variant, inputStream, bArrAllocBase64Buffer);
            } else {
                int i_writeBinary = _writeBinary(base64Variant, inputStream, bArrAllocBase64Buffer, i11);
                if (i_writeBinary > 0) {
                    _reportError("Too few bytes available: missing " + i_writeBinary + " bytes (out of " + i11 + ")");
                }
            }
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr2 = this._outputBuffer;
            int i13 = this._outputTail;
            this._outputTail = i13 + 1;
            bArr2[i13] = this._quoteChar;
            return i11;
        } catch (Throwable th2) {
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
            throw th2;
        }
    }

    private final void _writeStringSegments(char[] cArr, int i11, int i12) throws IOException {
        do {
            int iMin = Math.min(this._outputMaxContiguous, i12);
            if (this._outputTail + iMin > this._outputEnd) {
                _flushBuffer();
            }
            _writeStringSegment(cArr, i11, iMin);
            i11 += iMin;
            i12 -= iMin;
        } while (i12 > 0);
    }

    private final void _writeStringSegment(String str, int i11, int i12) throws IOException {
        int i13 = i12 + i11;
        int i14 = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        while (i11 < i13) {
            char cCharAt = str.charAt(i11);
            if (cCharAt > 127 || iArr[cCharAt] != 0) {
                break;
            }
            bArr[i14] = (byte) cCharAt;
            i11++;
            i14++;
        }
        this._outputTail = i14;
        if (i11 < i13) {
            if (this._characterEscapes != null) {
                _writeCustomStringSegment2(str, i11, i13);
            } else if (this._maximumNonEscapedChar == 0) {
                _writeStringSegment2(str, i11, i13);
            } else {
                _writeStringSegmentASCII2(str, i11, i13);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(long j11) throws IOException {
        _verifyValueWrite("write a number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedLong(j11);
            return;
        }
        if (this._outputTail + 21 >= this._outputEnd) {
            _flushBuffer();
        }
        this._outputTail = NumberOutput.outputLong(j11, this._outputBuffer, this._outputTail);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(char[] cArr, int i11, int i12) throws IOException {
        _verifyValueWrite("write a string");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i13 = this._outputTail;
        int i14 = i13 + 1;
        this._outputTail = i14;
        bArr[i13] = this._quoteChar;
        if (i12 <= this._outputMaxContiguous) {
            if (i14 + i12 > this._outputEnd) {
                _flushBuffer();
            }
            _writeStringSegment(cArr, i11, i12);
        } else {
            _writeStringSegments(cArr, i11, i12);
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i15 = this._outputTail;
        this._outputTail = i15 + 1;
        bArr2[i15] = this._quoteChar;
    }

    private final void _writeStringSegment2(String str, int i11, int i12) throws IOException {
        if (this._outputTail + ((i12 - i11) * 6) > this._outputEnd) {
            _flushBuffer();
        }
        int i_outputMultiByteChar = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        while (i11 < i12) {
            int i13 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 127) {
                int i14 = iArr[cCharAt];
                if (i14 == 0) {
                    bArr[i_outputMultiByteChar] = (byte) cCharAt;
                    i11 = i13;
                    i_outputMultiByteChar++;
                } else if (i14 > 0) {
                    int i15 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = 92;
                    i_outputMultiByteChar = i15 + 1;
                    bArr[i15] = (byte) i14;
                } else {
                    i_outputMultiByteChar = _writeGenericEscape(cCharAt, i_outputMultiByteChar);
                }
            } else if (cCharAt <= 2047) {
                int i16 = i_outputMultiByteChar + 1;
                bArr[i_outputMultiByteChar] = (byte) ((cCharAt >> 6) | BR.speedTagValue);
                i_outputMultiByteChar = i16 + 1;
                bArr[i16] = (byte) ((cCharAt & '?') | 128);
            } else {
                i_outputMultiByteChar = _outputMultiByteChar(cCharAt, i_outputMultiByteChar);
            }
            i11 = i13;
        }
        this._outputTail = i_outputMultiByteChar;
    }

    private final void _writeStringSegments(String str, int i11, int i12) throws IOException {
        do {
            int iMin = Math.min(this._outputMaxContiguous, i12);
            if (this._outputTail + iMin > this._outputEnd) {
                _flushBuffer();
            }
            _writeStringSegment(str, i11, iMin);
            i11 += iMin;
            i12 -= iMin;
        } while (i12 > 0);
    }

    protected final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i11) throws IOException {
        int i_readMore;
        int i12 = this._outputEnd - 6;
        int i13 = 2;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i14 = -3;
        int i15 = 0;
        int i_readMore2 = 0;
        while (true) {
            if (i11 <= 2) {
                break;
            }
            if (i15 > i14) {
                i_readMore2 = _readMore(inputStream, bArr, i15, i_readMore2, i11);
                if (i_readMore2 < 3) {
                    i15 = 0;
                    break;
                }
                i14 = i_readMore2 - 3;
                i15 = 0;
            }
            if (this._outputTail > i12) {
                _flushBuffer();
            }
            int i16 = i15 + 1;
            int i17 = bArr[i15] << 8;
            int i18 = i16 + 1;
            i15 = i18 + 1;
            i11 -= 3;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk((((bArr[i16] & 255) | i17) << 8) | (bArr[i18] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                byte[] bArr2 = this._outputBuffer;
                int i19 = iEncodeBase64Chunk + 1;
                bArr2[iEncodeBase64Chunk] = 92;
                this._outputTail = i19 + 1;
                bArr2[i19] = 110;
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i11 <= 0 || (i_readMore = _readMore(inputStream, bArr, i15, i_readMore2, i11)) <= 0) {
            return i11;
        }
        if (this._outputTail > i12) {
            _flushBuffer();
        }
        int i21 = bArr[0] << 16;
        if (1 < i_readMore) {
            i21 |= (bArr[1] & 255) << 8;
        } else {
            i13 = 1;
        }
        this._outputTail = base64Variant.encodeBase64Partial(i21, i13, this._outputBuffer, this._outputTail);
        return i11 - i13;
    }

    private final void _writeStringSegmentASCII2(String str, int i11, int i12) throws IOException {
        if (this._outputTail + ((i12 - i11) * 6) > this._outputEnd) {
            _flushBuffer();
        }
        int i_outputMultiByteChar = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        int i13 = this._maximumNonEscapedChar;
        while (i11 < i12) {
            int i14 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 127) {
                int i15 = iArr[cCharAt];
                if (i15 == 0) {
                    bArr[i_outputMultiByteChar] = (byte) cCharAt;
                    i11 = i14;
                    i_outputMultiByteChar++;
                } else if (i15 > 0) {
                    int i16 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = 92;
                    i_outputMultiByteChar = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else {
                    i_outputMultiByteChar = _writeGenericEscape(cCharAt, i_outputMultiByteChar);
                }
            } else if (cCharAt > i13) {
                i_outputMultiByteChar = _writeGenericEscape(cCharAt, i_outputMultiByteChar);
            } else if (cCharAt <= 2047) {
                int i17 = i_outputMultiByteChar + 1;
                bArr[i_outputMultiByteChar] = (byte) ((cCharAt >> 6) | BR.speedTagValue);
                i_outputMultiByteChar = i17 + 1;
                bArr[i17] = (byte) ((cCharAt & '?') | 128);
            } else {
                i_outputMultiByteChar = _outputMultiByteChar(cCharAt, i_outputMultiByteChar);
            }
            i11 = i14;
        }
        this._outputTail = i_outputMultiByteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(SerializableString serializableString) throws IOException {
        byte[] bArrAsUnquotedUTF8 = serializableString.asUnquotedUTF8();
        if (bArrAsUnquotedUTF8.length > 0) {
            _writeBytes(bArrAsUnquotedUTF8);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(BigInteger bigInteger) throws IOException {
        _verifyValueWrite("write a number");
        if (bigInteger == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(bigInteger.toString());
        } else {
            writeRaw(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void writeRaw(char[] cArr, int i11, int i12) throws IOException {
        int i13 = i12 + i12 + i12;
        int i14 = this._outputTail + i13;
        int i15 = this._outputEnd;
        if (i14 > i15) {
            if (i15 < i13) {
                _writeSegmentedRaw(cArr, i11, i12);
                return;
            }
            _flushBuffer();
        }
        int i16 = i12 + i11;
        while (i11 < i16) {
            do {
                char c11 = cArr[i11];
                if (c11 > 127) {
                    i11++;
                    if (c11 < 2048) {
                        byte[] bArr = this._outputBuffer;
                        int i17 = this._outputTail;
                        int i18 = i17 + 1;
                        bArr[i17] = (byte) ((c11 >> 6) | BR.speedTagValue);
                        this._outputTail = i18 + 1;
                        bArr[i18] = (byte) ((c11 & '?') | 128);
                    } else {
                        i11 = _outputRawMultiByteChar(c11, cArr, i11, i16);
                    }
                } else {
                    byte[] bArr2 = this._outputBuffer;
                    int i19 = this._outputTail;
                    this._outputTail = i19 + 1;
                    bArr2[i19] = (byte) c11;
                    i11++;
                }
            } while (i11 < i16);
            return;
        }
    }

    protected final void _writePPFieldName(SerializableString serializableString) throws IOException {
        int iWriteFieldName = this._writeContext.writeFieldName(serializableString.getValue());
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (iWriteFieldName == 1) {
            this._cfgPrettyPrinter.writeObjectEntrySeparator(this);
        } else {
            this._cfgPrettyPrinter.beforeObjectEntries(this);
        }
        boolean z11 = !this._cfgUnqNames;
        if (z11) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = this._quoteChar;
        }
        _writeBytes(serializableString.asQuotedUTF8());
        if (z11) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr2 = this._outputBuffer;
            int i12 = this._outputTail;
            this._outputTail = i12 + 1;
            bArr2[i12] = this._quoteChar;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeFieldName(SerializableString serializableString) throws IOException {
        if (this._cfgPrettyPrinter != null) {
            _writePPFieldName(serializableString);
            return;
        }
        int iWriteFieldName = this._writeContext.writeFieldName(serializableString.getValue());
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (iWriteFieldName == 1) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            byte[] bArr = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = HttpConstants.COMMA;
        }
        if (this._cfgUnqNames) {
            _writeUnq(serializableString);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        int i13 = i12 + 1;
        this._outputTail = i13;
        bArr2[i12] = this._quoteChar;
        int iAppendQuotedUTF8 = serializableString.appendQuotedUTF8(bArr2, i13);
        if (iAppendQuotedUTF8 < 0) {
            _writeBytes(serializableString.asQuotedUTF8());
        } else {
            this._outputTail += iAppendQuotedUTF8;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr3 = this._outputBuffer;
        int i14 = this._outputTail;
        this._outputTail = i14 + 1;
        bArr3[i14] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(double d11) throws IOException {
        if (!this._cfgNumbersAsStrings && ((!Double.isNaN(d11) && !Double.isInfinite(d11)) || !JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this._features))) {
            _verifyValueWrite("write a number");
            writeRaw(String.valueOf(d11));
        } else {
            writeString(String.valueOf(d11));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void writeString(SerializableString serializableString) throws IOException {
        _verifyValueWrite("write a string");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        int i11 = this._outputTail;
        int i12 = i11 + 1;
        this._outputTail = i12;
        bArr[i11] = this._quoteChar;
        int iAppendQuotedUTF8 = serializableString.appendQuotedUTF8(bArr, i12);
        if (iAppendQuotedUTF8 < 0) {
            _writeBytes(serializableString.asQuotedUTF8());
        } else {
            this._outputTail += iAppendQuotedUTF8;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr2 = this._outputBuffer;
        int i13 = this._outputTail;
        this._outputTail = i13 + 1;
        bArr2[i13] = this._quoteChar;
    }

    private final void _writeCustomStringSegment2(String str, int i11, int i12) throws IOException {
        if (this._outputTail + ((i12 - i11) * 6) > this._outputEnd) {
            _flushBuffer();
        }
        int i_outputMultiByteChar = this._outputTail;
        byte[] bArr = this._outputBuffer;
        int[] iArr = this._outputEscapes;
        int i13 = this._maximumNonEscapedChar;
        if (i13 <= 0) {
            i13 = 65535;
        }
        CharacterEscapes characterEscapes = this._characterEscapes;
        while (i11 < i12) {
            int i14 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 127) {
                int i15 = iArr[cCharAt];
                if (i15 == 0) {
                    bArr[i_outputMultiByteChar] = (byte) cCharAt;
                    i11 = i14;
                    i_outputMultiByteChar++;
                } else if (i15 > 0) {
                    int i16 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = 92;
                    i_outputMultiByteChar = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else if (i15 == -2) {
                    SerializableString escapeSequence = characterEscapes.getEscapeSequence(cCharAt);
                    if (escapeSequence == null) {
                        _reportError("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(cCharAt) + ", although was supposed to have one");
                    }
                    i_outputMultiByteChar = _writeCustomEscape(bArr, i_outputMultiByteChar, escapeSequence, i12 - i14);
                } else {
                    i_outputMultiByteChar = _writeGenericEscape(cCharAt, i_outputMultiByteChar);
                }
            } else if (cCharAt > i13) {
                i_outputMultiByteChar = _writeGenericEscape(cCharAt, i_outputMultiByteChar);
            } else {
                SerializableString escapeSequence2 = characterEscapes.getEscapeSequence(cCharAt);
                if (escapeSequence2 != null) {
                    i_outputMultiByteChar = _writeCustomEscape(bArr, i_outputMultiByteChar, escapeSequence2, i12 - i14);
                } else if (cCharAt <= 2047) {
                    int i17 = i_outputMultiByteChar + 1;
                    bArr[i_outputMultiByteChar] = (byte) ((cCharAt >> 6) | BR.speedTagValue);
                    i_outputMultiByteChar = i17 + 1;
                    bArr[i17] = (byte) ((cCharAt & '?') | 128);
                } else {
                    i_outputMultiByteChar = _outputMultiByteChar(cCharAt, i_outputMultiByteChar);
                }
            }
            i11 = i14;
        }
        this._outputTail = i_outputMultiByteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(char c11) throws IOException {
        if (this._outputTail + 3 >= this._outputEnd) {
            _flushBuffer();
        }
        byte[] bArr = this._outputBuffer;
        if (c11 <= 127) {
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            bArr[i11] = (byte) c11;
        } else {
            if (c11 < 2048) {
                int i12 = this._outputTail;
                int i13 = i12 + 1;
                bArr[i12] = (byte) ((c11 >> 6) | BR.speedTagValue);
                this._outputTail = i13 + 1;
                bArr[i13] = (byte) ((c11 & '?') | 128);
                return;
            }
            _outputRawMultiByteChar(c11, null, 0, 0);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(float f11) throws IOException {
        if (!this._cfgNumbersAsStrings && ((!Float.isNaN(f11) && !Float.isInfinite(f11)) || !JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this._features))) {
            _verifyValueWrite("write a number");
            writeRaw(String.valueOf(f11));
        } else {
            writeString(String.valueOf(f11));
        }
    }

    protected final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = this._outputEnd - 6;
        int i12 = 2;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i13 = -3;
        int i14 = 0;
        int i_readMore = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                i_readMore = _readMore(inputStream, bArr, i14, i_readMore, bArr.length);
                if (i_readMore < 3) {
                    break;
                }
                i13 = i_readMore - 3;
                i14 = 0;
            }
            if (this._outputTail > i11) {
                _flushBuffer();
            }
            int i16 = i14 + 1;
            int i17 = bArr[i14] << 8;
            int i18 = i16 + 1;
            i14 = i18 + 1;
            i15 += 3;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk((((bArr[i16] & 255) | i17) << 8) | (bArr[i18] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                byte[] bArr2 = this._outputBuffer;
                int i19 = iEncodeBase64Chunk + 1;
                bArr2[iEncodeBase64Chunk] = 92;
                this._outputTail = i19 + 1;
                bArr2[i19] = 110;
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i_readMore <= 0) {
            return i15;
        }
        if (this._outputTail > i11) {
            _flushBuffer();
        }
        int i21 = bArr[0] << 16;
        if (1 < i_readMore) {
            i21 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        int i22 = i15 + i12;
        this._outputTail = base64Variant.encodeBase64Partial(i21, i12, this._outputBuffer, this._outputTail);
        return i22;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(BigDecimal bigDecimal) throws IOException {
        _verifyValueWrite("write a number");
        if (bigDecimal == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(_asString(bigDecimal));
        } else {
            writeRaw(_asString(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(String str) throws IOException {
        _verifyValueWrite("write a number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(str);
        } else {
            writeRaw(str);
        }
    }
}

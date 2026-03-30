package com.fasterxml.jackson.core.json.async;

import androidx.databinding.library.baseAdapters.BR;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class NonBlockingJsonParser extends NonBlockingJsonParserBase {
    protected byte[] _inputBuffer;
    private static final int[] _icUTF8 = CharTypes.getInputCodeUtf8();
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();

    public NonBlockingJsonParser(IOContext iOContext, int i11, ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
        super(iOContext, i11, byteQuadsCanonicalizer);
        this._inputBuffer = ParserMinimalBase.NO_BYTES;
    }

    private final int _decodeCharEscape() throws IOException {
        return this._inputEnd - this._inputPtr < 5 ? _decodeSplitEscaped(0, -1) : _decodeFastCharEscape();
    }

    private final int _decodeFastCharEscape() throws IOException {
        byte[] bArr = this._inputBuffer;
        int i11 = this._inputPtr;
        int i12 = i11 + 1;
        this._inputPtr = i12;
        byte b11 = bArr[i11];
        if (b11 == 34 || b11 == 47 || b11 == 92) {
            return (char) b11;
        }
        if (b11 == 98) {
            return 8;
        }
        if (b11 == 102) {
            return 12;
        }
        if (b11 == 110) {
            return 10;
        }
        if (b11 == 114) {
            return 13;
        }
        if (b11 == 116) {
            return 9;
        }
        if (b11 != 117) {
            return _handleUnrecognizedCharacterEscape((char) b11);
        }
        this._inputPtr = i12 + 1;
        byte b12 = bArr[i12];
        int iCharToHex = CharTypes.charToHex(b12);
        if (iCharToHex >= 0) {
            byte[] bArr2 = this._inputBuffer;
            int i13 = this._inputPtr;
            this._inputPtr = i13 + 1;
            b12 = bArr2[i13];
            int iCharToHex2 = CharTypes.charToHex(b12);
            if (iCharToHex2 >= 0) {
                int i14 = (iCharToHex << 4) | iCharToHex2;
                byte[] bArr3 = this._inputBuffer;
                int i15 = this._inputPtr;
                this._inputPtr = i15 + 1;
                byte b13 = bArr3[i15];
                int iCharToHex3 = CharTypes.charToHex(b13);
                if (iCharToHex3 >= 0) {
                    int i16 = (i14 << 4) | iCharToHex3;
                    byte[] bArr4 = this._inputBuffer;
                    int i17 = this._inputPtr;
                    this._inputPtr = i17 + 1;
                    b13 = bArr4[i17];
                    int iCharToHex4 = CharTypes.charToHex(b13);
                    if (iCharToHex4 >= 0) {
                        return (i16 << 4) | iCharToHex4;
                    }
                }
                b12 = b13;
            }
        }
        _reportUnexpectedChar(b12 & 255, "expected a hex-digit for character escape sequence");
        return -1;
    }

    private int _decodeSplitEscaped(int i11, int i12) throws IOException {
        int i13 = this._inputPtr;
        int i14 = this._inputEnd;
        if (i13 >= i14) {
            this._quoted32 = i11;
            this._quotedDigits = i12;
            return -1;
        }
        byte[] bArr = this._inputBuffer;
        int i15 = i13 + 1;
        this._inputPtr = i15;
        byte b11 = bArr[i13];
        if (i12 == -1) {
            if (b11 == 34 || b11 == 47 || b11 == 92) {
                return b11;
            }
            if (b11 == 98) {
                return 8;
            }
            if (b11 == 102) {
                return 12;
            }
            if (b11 == 110) {
                return 10;
            }
            if (b11 == 114) {
                return 13;
            }
            if (b11 == 116) {
                return 9;
            }
            if (b11 != 117) {
                return _handleUnrecognizedCharacterEscape((char) b11);
            }
            i12 = 0;
            if (i15 >= i14) {
                this._quotedDigits = 0;
                this._quoted32 = 0;
                return -1;
            }
            this._inputPtr = i15 + 1;
            b11 = bArr[i15];
        }
        while (true) {
            int i16 = b11 & 255;
            int iCharToHex = CharTypes.charToHex(i16);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(i16, "expected a hex-digit for character escape sequence");
            }
            i11 = (i11 << 4) | iCharToHex;
            i12++;
            if (i12 == 4) {
                return i11;
            }
            int i17 = this._inputPtr;
            if (i17 >= this._inputEnd) {
                this._quotedDigits = i12;
                this._quoted32 = i11;
                return -1;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i17 + 1;
            b11 = bArr2[i17];
        }
    }

    private final boolean _decodeSplitMultiByte(int i11, int i12, boolean z11) throws IOException {
        if (i12 == 1) {
            int i_decodeSplitEscaped = _decodeSplitEscaped(0, -1);
            if (i_decodeSplitEscaped < 0) {
                this._minorState = 41;
                return false;
            }
            this._textBuffer.append((char) i_decodeSplitEscaped);
            return true;
        }
        if (i12 == 2) {
            if (!z11) {
                this._minorState = 42;
                this._pending32 = i11;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            int i13 = this._inputPtr;
            this._inputPtr = i13 + 1;
            this._textBuffer.append((char) _decodeUTF8_2(i11, bArr[i13]));
            return true;
        }
        if (i12 == 3) {
            int i14 = i11 & 15;
            if (z11) {
                byte[] bArr2 = this._inputBuffer;
                int i15 = this._inputPtr;
                this._inputPtr = i15 + 1;
                return _decodeSplitUTF8_3(i14, 1, bArr2[i15]);
            }
            this._minorState = 43;
            this._pending32 = i14;
            this._pendingBytes = 1;
            return false;
        }
        if (i12 != 4) {
            if (i11 < 32) {
                _throwUnquotedSpace(i11, "string value");
            } else {
                _reportInvalidChar(i11);
            }
            this._textBuffer.append((char) i11);
            return true;
        }
        int i16 = i11 & 7;
        if (z11) {
            byte[] bArr3 = this._inputBuffer;
            int i17 = this._inputPtr;
            this._inputPtr = i17 + 1;
            return _decodeSplitUTF8_4(i16, 1, bArr3[i17]);
        }
        this._pending32 = i16;
        this._pendingBytes = 1;
        this._minorState = 44;
        return false;
    }

    private final boolean _decodeSplitUTF8_3(int i11, int i12, int i13) throws IOException {
        if (i12 == 1) {
            if ((i13 & BR.speedTagValue) != 128) {
                _reportInvalidOther(i13 & 255, this._inputPtr);
            }
            i11 = (i11 << 6) | (i13 & 63);
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._minorState = 43;
                this._pending32 = i11;
                this._pendingBytes = 2;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i14 + 1;
            i13 = bArr[i14];
        }
        if ((i13 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i13 & 255, this._inputPtr);
        }
        this._textBuffer.append((char) ((i11 << 6) | (i13 & 63)));
        return true;
    }

    private final boolean _decodeSplitUTF8_4(int i11, int i12, int i13) throws IOException {
        if (i12 == 1) {
            if ((i13 & BR.speedTagValue) != 128) {
                _reportInvalidOther(i13 & 255, this._inputPtr);
            }
            i11 = (i11 << 6) | (i13 & 63);
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._minorState = 44;
                this._pending32 = i11;
                this._pendingBytes = 2;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i14 + 1;
            i13 = bArr[i14];
            i12 = 2;
        }
        if (i12 == 2) {
            if ((i13 & BR.speedTagValue) != 128) {
                _reportInvalidOther(i13 & 255, this._inputPtr);
            }
            i11 = (i11 << 6) | (i13 & 63);
            int i15 = this._inputPtr;
            if (i15 >= this._inputEnd) {
                this._minorState = 44;
                this._pending32 = i11;
                this._pendingBytes = 3;
                return false;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i15 + 1;
            i13 = bArr2[i15];
        }
        if ((i13 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i13 & 255, this._inputPtr);
        }
        int i16 = ((i11 << 6) | (i13 & 63)) - 65536;
        this._textBuffer.append((char) ((i16 >> 10) | 55296));
        this._textBuffer.append((char) ((i16 & 1023) | 56320));
        return true;
    }

    private final int _decodeUTF8_2(int i11, int i12) throws IOException {
        if ((i12 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i12 & 255, this._inputPtr);
        }
        return ((i11 & 31) << 6) | (i12 & 63);
    }

    private final int _decodeUTF8_3(int i11, int i12, int i13) throws IOException {
        int i14 = i11 & 15;
        if ((i12 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i12 & 255, this._inputPtr);
        }
        int i15 = (i14 << 6) | (i12 & 63);
        if ((i13 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i13 & 255, this._inputPtr);
        }
        return (i15 << 6) | (i13 & 63);
    }

    private final int _decodeUTF8_4(int i11, int i12, int i13, int i14) throws IOException {
        if ((i12 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i12 & 255, this._inputPtr);
        }
        int i15 = ((i11 & 7) << 6) | (i12 & 63);
        if ((i13 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i13 & 255, this._inputPtr);
        }
        int i16 = (i15 << 6) | (i13 & 63);
        if ((i14 & BR.speedTagValue) != 128) {
            _reportInvalidOther(i14 & 255, this._inputPtr);
        }
        return ((i16 << 6) | (i14 & 63)) - 65536;
    }

    private final String _fastParseName() throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i11 = this._inputPtr;
        int i12 = i11 + 1;
        int i13 = bArr[i11] & 255;
        if (iArr[i13] != 0) {
            if (i13 != 34) {
                return null;
            }
            this._inputPtr = i12;
            return "";
        }
        int i14 = i12 + 1;
        int i15 = bArr[i12] & 255;
        if (iArr[i15] != 0) {
            if (i15 != 34) {
                return null;
            }
            this._inputPtr = i14;
            return _findName(i13, 1);
        }
        int i16 = (i13 << 8) | i15;
        int i17 = i14 + 1;
        int i18 = bArr[i14] & 255;
        if (iArr[i18] != 0) {
            if (i18 != 34) {
                return null;
            }
            this._inputPtr = i17;
            return _findName(i16, 2);
        }
        int i19 = (i16 << 8) | i18;
        int i21 = i17 + 1;
        int i22 = bArr[i17] & 255;
        if (iArr[i22] != 0) {
            if (i22 != 34) {
                return null;
            }
            this._inputPtr = i21;
            return _findName(i19, 3);
        }
        int i23 = (i19 << 8) | i22;
        int i24 = i21 + 1;
        int i25 = bArr[i21] & 255;
        if (iArr[i25] == 0) {
            this._quad1 = i23;
            return _parseMediumName(i24, i25);
        }
        if (i25 != 34) {
            return null;
        }
        this._inputPtr = i24;
        return _findName(i23, 4);
    }

    private JsonToken _finishAposName(int i11, int i12, int i13) throws IOException {
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] iArr = _icLatin1;
        while (true) {
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._quadLength = i11;
                this._pending32 = i12;
                this._pendingBytes = i13;
                this._minorState = 9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i14 + 1;
            int i_decodeCharEscape = bArr[i14] & 255;
            if (i_decodeCharEscape == 39) {
                if (i13 > 0) {
                    if (i11 >= iArrGrowArrayBy.length) {
                        iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                        this._quadBuffer = iArrGrowArrayBy;
                    }
                    iArrGrowArrayBy[i11] = NonBlockingJsonParserBase._padLastQuad(i12, i13);
                    i11++;
                } else if (i11 == 0) {
                    return _fieldComplete("");
                }
                String strFindName = this._symbols.findName(iArrGrowArrayBy, i11);
                if (strFindName == null) {
                    strFindName = _addName(iArrGrowArrayBy, i11, i13);
                }
                return _fieldComplete(strFindName);
            }
            if (i_decodeCharEscape != 34 && iArr[i_decodeCharEscape] != 0) {
                if (i_decodeCharEscape != 92) {
                    _throwUnquotedSpace(i_decodeCharEscape, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i_decodeCharEscape = _decodeCharEscape();
                    if (i_decodeCharEscape < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 9;
                        this._quadLength = i11;
                        this._pending32 = i12;
                        this._pendingBytes = i13;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i_decodeCharEscape > 127) {
                    int i15 = 0;
                    if (i13 >= 4) {
                        if (i11 >= iArrGrowArrayBy.length) {
                            int[] iArrGrowArrayBy2 = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                            this._quadBuffer = iArrGrowArrayBy2;
                            iArrGrowArrayBy = iArrGrowArrayBy2;
                        }
                        iArrGrowArrayBy[i11] = i12;
                        i11++;
                        i12 = 0;
                        i13 = 0;
                    }
                    if (i_decodeCharEscape < 2048) {
                        i12 = (i12 << 8) | (i_decodeCharEscape >> 6) | BR.speedTagValue;
                        i13++;
                    } else {
                        int i16 = (i12 << 8) | (i_decodeCharEscape >> 12) | BR.visible;
                        int i17 = i13 + 1;
                        if (i17 >= 4) {
                            if (i11 >= iArrGrowArrayBy.length) {
                                int[] iArrGrowArrayBy3 = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                                this._quadBuffer = iArrGrowArrayBy3;
                                iArrGrowArrayBy = iArrGrowArrayBy3;
                            }
                            iArrGrowArrayBy[i11] = i16;
                            i11++;
                            i17 = 0;
                        } else {
                            i15 = i16;
                        }
                        i12 = (i15 << 8) | ((i_decodeCharEscape >> 6) & 63) | 128;
                        i13 = i17 + 1;
                    }
                    i_decodeCharEscape = (i_decodeCharEscape & 63) | 128;
                }
            }
            if (i13 < 4) {
                i13++;
                i12 = (i12 << 8) | i_decodeCharEscape;
            } else {
                if (i11 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i11] = i12;
                i11++;
                i12 = i_decodeCharEscape;
                i13 = 1;
            }
        }
    }

    private final JsonToken _finishAposString() throws IOException {
        int i11;
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i12 = this._inputPtr;
        int i13 = this._inputEnd - 5;
        while (i12 < this._inputEnd) {
            int i14 = 0;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int iMin = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i12);
            while (true) {
                if (i12 < iMin) {
                    int i15 = i12 + 1;
                    int i_decodeFastCharEscape = bArr[i12] & 255;
                    int i16 = iArr[i_decodeFastCharEscape];
                    if (i16 == 0 || i_decodeFastCharEscape == 34) {
                        if (i_decodeFastCharEscape == 39) {
                            this._inputPtr = i15;
                            this._textBuffer.setCurrentLength(currentSegmentSize);
                            return _valueComplete(JsonToken.VALUE_STRING);
                        }
                        bufferWithoutReset[currentSegmentSize] = (char) i_decodeFastCharEscape;
                        i12 = i15;
                        currentSegmentSize++;
                    } else if (i15 >= i13) {
                        this._inputPtr = i15;
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        if (!_decodeSplitMultiByte(i_decodeFastCharEscape, iArr[i_decodeFastCharEscape], i15 < this._inputEnd)) {
                            this._minorStateAfterSplit = 45;
                            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                            this._currToken = jsonToken;
                            return jsonToken;
                        }
                        bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                        currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        i12 = this._inputPtr;
                    } else {
                        if (i16 == 1) {
                            this._inputPtr = i15;
                            i_decodeFastCharEscape = _decodeFastCharEscape();
                            i11 = this._inputPtr;
                        } else if (i16 == 2) {
                            i_decodeFastCharEscape = _decodeUTF8_2(i_decodeFastCharEscape, this._inputBuffer[i15]);
                            i11 = i15 + 1;
                        } else if (i16 == 3) {
                            byte[] bArr2 = this._inputBuffer;
                            int i17 = i15 + 1;
                            i_decodeFastCharEscape = _decodeUTF8_3(i_decodeFastCharEscape, bArr2[i15], bArr2[i17]);
                            i11 = i17 + 1;
                        } else if (i16 != 4) {
                            if (i_decodeFastCharEscape < 32) {
                                _throwUnquotedSpace(i_decodeFastCharEscape, "string value");
                            } else {
                                _reportInvalidChar(i_decodeFastCharEscape);
                            }
                            i11 = i15;
                        } else {
                            byte[] bArr3 = this._inputBuffer;
                            int i18 = i15 + 1;
                            int i19 = i18 + 1;
                            int i21 = i19 + 1;
                            int i_decodeUTF8_4 = _decodeUTF8_4(i_decodeFastCharEscape, bArr3[i15], bArr3[i18], bArr3[i19]);
                            int i22 = currentSegmentSize + 1;
                            bufferWithoutReset[currentSegmentSize] = (char) ((i_decodeUTF8_4 >> 10) | 55296);
                            if (i22 >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                currentSegmentSize = 0;
                            } else {
                                currentSegmentSize = i22;
                            }
                            i_decodeFastCharEscape = (i_decodeUTF8_4 & 1023) | 56320;
                            i11 = i21;
                        }
                        if (currentSegmentSize >= bufferWithoutReset.length) {
                            bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                        } else {
                            i14 = currentSegmentSize;
                        }
                        currentSegmentSize = i14 + 1;
                        bufferWithoutReset[i14] = (char) i_decodeFastCharEscape;
                        i12 = i11;
                    }
                }
            }
        }
        this._inputPtr = i12;
        this._minorState = 45;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    private final JsonToken _finishBOM(int i11) throws IOException {
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._pending32 = i11;
                this._minorState = 1;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            int i13 = bArr[i12] & 255;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        this._currInputProcessed -= 3;
                        return _startDocument(i13);
                    }
                } else if (i13 != 191) {
                    _reportError("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(i13));
                }
            } else if (i13 != 187) {
                _reportError("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(i13));
            }
            i11++;
        }
    }

    private final JsonToken _finishCComment(int i11, boolean z11) throws IOException {
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = z11 ? 52 : 53;
                this._pending32 = i11;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i13 = i12 + 1;
            this._inputPtr = i13;
            int i14 = bArr[i12] & 255;
            if (i14 < 32) {
                if (i14 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i13;
                } else if (i14 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = i13;
                } else if (i14 != 9) {
                    _throwInvalidSpace(i14);
                }
            } else if (i14 == 42) {
                z11 = true;
            } else if (i14 == 47 && z11) {
                return _startAfterComment(i11);
            }
            z11 = false;
        }
    }

    private final JsonToken _finishCppComment(int i11) throws IOException {
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 54;
                this._pending32 = i11;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i13 = i12 + 1;
            this._inputPtr = i13;
            int i14 = bArr[i12] & 255;
            if (i14 < 32) {
                if (i14 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i13;
                    break;
                }
                if (i14 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = i13;
                    break;
                }
                if (i14 != 9) {
                    _throwInvalidSpace(i14);
                }
            }
        }
        return _startAfterComment(i11);
    }

    private final JsonToken _finishHashComment(int i11) throws IOException {
        if (!JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this._features)) {
            _reportUnexpectedChar(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 55;
                this._pending32 = i11;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i13 = i12 + 1;
            this._inputPtr = i13;
            int i14 = bArr[i12] & 255;
            if (i14 < 32) {
                if (i14 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i13;
                    break;
                }
                if (i14 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = i13;
                    break;
                }
                if (i14 != 9) {
                    _throwInvalidSpace(i14);
                }
            }
        }
        return _startAfterComment(i11);
    }

    private final JsonToken _finishRegularString() throws IOException {
        int i11;
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i12 = this._inputPtr;
        int i13 = this._inputEnd - 5;
        while (i12 < this._inputEnd) {
            int i14 = 0;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int iMin = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i12);
            while (true) {
                if (i12 < iMin) {
                    int i15 = i12 + 1;
                    int i_decodeFastCharEscape = bArr[i12] & 255;
                    int i16 = iArr[i_decodeFastCharEscape];
                    if (i16 == 0) {
                        bufferWithoutReset[currentSegmentSize] = (char) i_decodeFastCharEscape;
                        i12 = i15;
                        currentSegmentSize++;
                    } else {
                        if (i_decodeFastCharEscape == 34) {
                            this._inputPtr = i15;
                            this._textBuffer.setCurrentLength(currentSegmentSize);
                            return _valueComplete(JsonToken.VALUE_STRING);
                        }
                        if (i15 >= i13) {
                            this._inputPtr = i15;
                            this._textBuffer.setCurrentLength(currentSegmentSize);
                            if (!_decodeSplitMultiByte(i_decodeFastCharEscape, iArr[i_decodeFastCharEscape], i15 < this._inputEnd)) {
                                this._minorStateAfterSplit = 40;
                                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                                this._currToken = jsonToken;
                                return jsonToken;
                            }
                            bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                            currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                            i12 = this._inputPtr;
                        } else {
                            if (i16 == 1) {
                                this._inputPtr = i15;
                                i_decodeFastCharEscape = _decodeFastCharEscape();
                                i11 = this._inputPtr;
                            } else if (i16 == 2) {
                                i_decodeFastCharEscape = _decodeUTF8_2(i_decodeFastCharEscape, this._inputBuffer[i15]);
                                i11 = i15 + 1;
                            } else if (i16 == 3) {
                                byte[] bArr2 = this._inputBuffer;
                                int i17 = i15 + 1;
                                i_decodeFastCharEscape = _decodeUTF8_3(i_decodeFastCharEscape, bArr2[i15], bArr2[i17]);
                                i11 = i17 + 1;
                            } else if (i16 != 4) {
                                if (i_decodeFastCharEscape < 32) {
                                    _throwUnquotedSpace(i_decodeFastCharEscape, "string value");
                                } else {
                                    _reportInvalidChar(i_decodeFastCharEscape);
                                }
                                i11 = i15;
                            } else {
                                byte[] bArr3 = this._inputBuffer;
                                int i18 = i15 + 1;
                                int i19 = i18 + 1;
                                int i21 = i19 + 1;
                                int i_decodeUTF8_4 = _decodeUTF8_4(i_decodeFastCharEscape, bArr3[i15], bArr3[i18], bArr3[i19]);
                                int i22 = currentSegmentSize + 1;
                                bufferWithoutReset[currentSegmentSize] = (char) ((i_decodeUTF8_4 >> 10) | 55296);
                                if (i22 >= bufferWithoutReset.length) {
                                    bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                    currentSegmentSize = 0;
                                } else {
                                    currentSegmentSize = i22;
                                }
                                i_decodeFastCharEscape = (i_decodeUTF8_4 & 1023) | 56320;
                                i11 = i21;
                            }
                            if (currentSegmentSize >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                            } else {
                                i14 = currentSegmentSize;
                            }
                            currentSegmentSize = i14 + 1;
                            bufferWithoutReset[i14] = (char) i_decodeFastCharEscape;
                            i12 = i11;
                        }
                    }
                }
            }
        }
        this._inputPtr = i12;
        this._minorState = 40;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    private JsonToken _finishUnquotedName(int i11, int i12, int i13) throws IOException {
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        while (true) {
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._quadLength = i11;
                this._pending32 = i12;
                this._pendingBytes = i13;
                this._minorState = 10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i15 = this._inputBuffer[i14] & 255;
            if (inputCodeUtf8JsNames[i15] != 0) {
                if (i13 > 0) {
                    if (i11 >= iArrGrowArrayBy.length) {
                        iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                        this._quadBuffer = iArrGrowArrayBy;
                    }
                    iArrGrowArrayBy[i11] = i12;
                    i11++;
                }
                String strFindName = this._symbols.findName(iArrGrowArrayBy, i11);
                if (strFindName == null) {
                    strFindName = _addName(iArrGrowArrayBy, i11, i13);
                }
                return _fieldComplete(strFindName);
            }
            this._inputPtr = i14 + 1;
            if (i13 < 4) {
                i13++;
                i12 = (i12 << 8) | i15;
            } else {
                if (i11 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i11] = i12;
                i12 = i15;
                i13 = 1;
                i11++;
            }
        }
    }

    private JsonToken _handleOddName(int i11) throws IOException {
        if (i11 != 35) {
            if (i11 != 39) {
                if (i11 == 47) {
                    return _startSlashComment(4);
                }
                if (i11 == 93) {
                    return _closeArrayScope();
                }
            } else if (isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
                return _finishAposName(0, 0, 0);
            }
        } else if (JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this._features)) {
            return _finishHashComment(4);
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar((char) i11, "was expecting double-quote to start field name");
        }
        if (CharTypes.getInputCodeUtf8JsNames()[i11] != 0) {
            _reportUnexpectedChar(i11, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return _finishUnquotedName(0, i11, 1);
    }

    private final JsonToken _parseEscapedName(int i11, int i12, int i13) throws IOException {
        int i14;
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] iArr = _icLatin1;
        while (true) {
            int i15 = this._inputPtr;
            if (i15 >= this._inputEnd) {
                this._quadLength = i11;
                this._pending32 = i12;
                this._pendingBytes = i13;
                this._minorState = 7;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i15 + 1;
            int i_decodeCharEscape = bArr[i15] & 255;
            if (iArr[i_decodeCharEscape] == 0) {
                if (i13 < 4) {
                    i13++;
                    i12 = (i12 << 8) | i_decodeCharEscape;
                } else {
                    if (i11 >= iArrGrowArrayBy.length) {
                        int[] iArrGrowArrayBy2 = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                        this._quadBuffer = iArrGrowArrayBy2;
                        iArrGrowArrayBy = iArrGrowArrayBy2;
                    }
                    i14 = i11 + 1;
                    iArrGrowArrayBy[i11] = i12;
                    i11 = i14;
                    i12 = i_decodeCharEscape;
                    i13 = 1;
                }
            } else {
                if (i_decodeCharEscape == 34) {
                    if (i13 > 0) {
                        if (i11 >= iArrGrowArrayBy.length) {
                            iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                            this._quadBuffer = iArrGrowArrayBy;
                        }
                        iArrGrowArrayBy[i11] = NonBlockingJsonParserBase._padLastQuad(i12, i13);
                        i11++;
                    } else if (i11 == 0) {
                        return _fieldComplete("");
                    }
                    String strFindName = this._symbols.findName(iArrGrowArrayBy, i11);
                    if (strFindName == null) {
                        strFindName = _addName(iArrGrowArrayBy, i11, i13);
                    }
                    return _fieldComplete(strFindName);
                }
                if (i_decodeCharEscape != 92) {
                    _throwUnquotedSpace(i_decodeCharEscape, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i_decodeCharEscape = _decodeCharEscape();
                    if (i_decodeCharEscape < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 7;
                        this._quadLength = i11;
                        this._pending32 = i12;
                        this._pendingBytes = i13;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i11 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                if (i_decodeCharEscape > 127) {
                    int i16 = 0;
                    if (i13 >= 4) {
                        iArrGrowArrayBy[i11] = i12;
                        i11++;
                        i12 = 0;
                        i13 = 0;
                    }
                    if (i_decodeCharEscape < 2048) {
                        i12 = (i12 << 8) | (i_decodeCharEscape >> 6) | BR.speedTagValue;
                        i13++;
                    } else {
                        int i17 = (i12 << 8) | (i_decodeCharEscape >> 12) | BR.visible;
                        int i18 = i13 + 1;
                        if (i18 >= 4) {
                            iArrGrowArrayBy[i11] = i17;
                            i11++;
                            i18 = 0;
                        } else {
                            i16 = i17;
                        }
                        i12 = (i16 << 8) | ((i_decodeCharEscape >> 6) & 63) | 128;
                        i13 = i18 + 1;
                    }
                    i_decodeCharEscape = (i_decodeCharEscape & 63) | 128;
                }
                if (i13 < 4) {
                    i13++;
                    i12 = (i12 << 8) | i_decodeCharEscape;
                } else {
                    i14 = i11 + 1;
                    iArrGrowArrayBy[i11] = i12;
                    i11 = i14;
                    i12 = i_decodeCharEscape;
                    i13 = 1;
                }
            }
        }
    }

    private final String _parseMediumName(int i11, int i12) throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i13 = i11 + 1;
        int i14 = bArr[i11] & 255;
        if (iArr[i14] != 0) {
            if (i14 != 34) {
                return null;
            }
            this._inputPtr = i13;
            return _findName(this._quad1, i12, 1);
        }
        int i15 = i14 | (i12 << 8);
        int i16 = i13 + 1;
        int i17 = bArr[i13] & 255;
        if (iArr[i17] != 0) {
            if (i17 != 34) {
                return null;
            }
            this._inputPtr = i16;
            return _findName(this._quad1, i15, 2);
        }
        int i18 = (i15 << 8) | i17;
        int i19 = i16 + 1;
        int i21 = bArr[i16] & 255;
        if (iArr[i21] != 0) {
            if (i21 != 34) {
                return null;
            }
            this._inputPtr = i19;
            return _findName(this._quad1, i18, 3);
        }
        int i22 = (i18 << 8) | i21;
        int i23 = i19 + 1;
        int i24 = bArr[i19] & 255;
        if (iArr[i24] == 0) {
            return _parseMediumName2(i23, i24, i22);
        }
        if (i24 != 34) {
            return null;
        }
        this._inputPtr = i23;
        return _findName(this._quad1, i22, 4);
    }

    private final String _parseMediumName2(int i11, int i12, int i13) throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i14 = i11 + 1;
        int i15 = bArr[i11] & 255;
        if (iArr[i15] != 0) {
            if (i15 != 34) {
                return null;
            }
            this._inputPtr = i14;
            return _findName(this._quad1, i13, i12, 1);
        }
        int i16 = i15 | (i12 << 8);
        int i17 = i14 + 1;
        int i18 = bArr[i14] & 255;
        if (iArr[i18] != 0) {
            if (i18 != 34) {
                return null;
            }
            this._inputPtr = i17;
            return _findName(this._quad1, i13, i16, 2);
        }
        int i19 = (i16 << 8) | i18;
        int i21 = i17 + 1;
        int i22 = bArr[i17] & 255;
        if (iArr[i22] != 0) {
            if (i22 != 34) {
                return null;
            }
            this._inputPtr = i21;
            return _findName(this._quad1, i13, i19, 3);
        }
        int i23 = (i19 << 8) | i22;
        int i24 = i21 + 1;
        if ((bArr[i21] & 255) != 34) {
            return null;
        }
        this._inputPtr = i24;
        return _findName(this._quad1, i13, i23, 4);
    }

    private final int _skipWS(int i11) throws IOException {
        do {
            if (i11 != 32) {
                if (i11 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i11 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i11 != 9) {
                    _throwInvalidSpace(i11);
                }
            }
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._currToken = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            i11 = bArr[i12] & 255;
        } while (i11 <= 32);
        return i11;
    }

    private final JsonToken _startAfterComment(int i11) throws IOException {
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = i11;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i12 + 1;
        int i13 = bArr[i12] & 255;
        if (i11 == 4) {
            return _startFieldName(i13);
        }
        if (i11 == 5) {
            return _startFieldNameAfterComma(i13);
        }
        switch (i11) {
            case 12:
                return _startValue(i13);
            case 13:
                return _startValueExpectComma(i13);
            case 14:
                return _startValueExpectColon(i13);
            case 15:
                return _startValueAfterComma(i13);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }

    private final JsonToken _startDocument(int i11) throws IOException {
        int i12 = i11 & 255;
        if (i12 == 239 && this._minorState != 1) {
            return _finishBOM(1);
        }
        while (i12 <= 32) {
            if (i12 != 32) {
                if (i12 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i12 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i12 != 9) {
                    _throwInvalidSpace(i12);
                }
            }
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._minorState = 3;
                if (this._closed) {
                    return null;
                }
                return this._endOfInput ? _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i13 + 1;
            i12 = bArr[i13] & 255;
        }
        return _startValue(i12);
    }

    private final JsonToken _startFieldName(int i11) throws IOException {
        String str_fastParseName;
        if (i11 > 32 || (i11 = _skipWS(i11)) > 0) {
            _updateTokenLocation();
            return i11 != 34 ? i11 == 125 ? _closeObjectScope() : _handleOddName(i11) : (this._inputPtr + 13 > this._inputEnd || (str_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(str_fastParseName);
        }
        this._minorState = 4;
        return this._currToken;
    }

    private final JsonToken _startFieldNameAfterComma(int i11) throws IOException {
        String str_fastParseName;
        if (i11 <= 32 && (i11 = _skipWS(i11)) <= 0) {
            this._minorState = 5;
            return this._currToken;
        }
        if (i11 != 44) {
            if (i11 == 125) {
                return _closeObjectScope();
            }
            if (i11 == 35) {
                return _finishHashComment(5);
            }
            if (i11 == 47) {
                return _startSlashComment(5);
            }
            _reportUnexpectedChar(i11, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = 4;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i_skipWS = this._inputBuffer[i12];
        this._inputPtr = i12 + 1;
        if (i_skipWS > 32 || (i_skipWS = _skipWS(i_skipWS)) > 0) {
            _updateTokenLocation();
            return i_skipWS != 34 ? (i_skipWS == 125 && JsonParser.Feature.ALLOW_TRAILING_COMMA.enabledIn(this._features)) ? _closeObjectScope() : _handleOddName(i_skipWS) : (this._inputPtr + 13 > this._inputEnd || (str_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(str_fastParseName);
        }
        this._minorState = 4;
        return this._currToken;
    }

    private final JsonToken _startSlashComment(int i11) throws IOException {
        if (!JsonParser.Feature.ALLOW_COMMENTS.enabledIn(this._features)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._pending32 = i11;
            this._minorState = 51;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 == 42) {
            return _finishCComment(i11, false);
        }
        if (b11 == 47) {
            return _finishCppComment(i11);
        }
        _reportUnexpectedChar(b11 & 255, "was expecting either '*' or '/' for a comment");
        return null;
    }

    private final JsonToken _startValue(int i11) throws IOException {
        if (i11 <= 32 && (i11 = _skipWS(i11)) <= 0) {
            this._minorState = 12;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i11 == 34) {
            return _startString();
        }
        if (i11 == 35) {
            return _finishHashComment(12);
        }
        if (i11 == 45) {
            return _startNegativeNumber();
        }
        if (i11 == 91) {
            return _startArrayScope();
        }
        if (i11 == 93) {
            return _closeArrayScope();
        }
        if (i11 == 102) {
            return _startFalseToken();
        }
        if (i11 == 110) {
            return _startNullToken();
        }
        if (i11 == 116) {
            return _startTrueToken();
        }
        if (i11 == 123) {
            return _startObjectScope();
        }
        if (i11 == 125) {
            return _closeObjectScope();
        }
        switch (i11) {
            case 47:
                return _startSlashComment(12);
            case 48:
                return _startNumberLeadingZero();
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
                return _startPositiveNumber(i11);
            default:
                return _startUnexpectedValue(false, i11);
        }
    }

    private final JsonToken _startValueAfterComma(int i11) throws IOException {
        if (i11 <= 32 && (i11 = _skipWS(i11)) <= 0) {
            this._minorState = 15;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i11 == 34) {
            return _startString();
        }
        if (i11 == 35) {
            return _finishHashComment(15);
        }
        if (i11 == 45) {
            return _startNegativeNumber();
        }
        if (i11 == 91) {
            return _startArrayScope();
        }
        if (i11 != 93) {
            if (i11 == 102) {
                return _startFalseToken();
            }
            if (i11 == 110) {
                return _startNullToken();
            }
            if (i11 == 116) {
                return _startTrueToken();
            }
            if (i11 == 123) {
                return _startObjectScope();
            }
            if (i11 != 125) {
                switch (i11) {
                    case 47:
                        return _startSlashComment(15);
                    case 48:
                        return _startNumberLeadingZero();
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        return _startPositiveNumber(i11);
                }
            }
            if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                return _closeObjectScope();
            }
        } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
            return _closeArrayScope();
        }
        return _startUnexpectedValue(true, i11);
    }

    private final JsonToken _startValueExpectColon(int i11) throws IOException {
        if (i11 <= 32 && (i11 = _skipWS(i11)) <= 0) {
            this._minorState = 14;
            return this._currToken;
        }
        if (i11 != 58) {
            if (i11 == 47) {
                return _startSlashComment(14);
            }
            if (i11 == 35) {
                return _finishHashComment(14);
            }
            _reportUnexpectedChar(i11, "was expecting a colon to separate field name and value");
        }
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = 12;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i_skipWS = this._inputBuffer[i12];
        this._inputPtr = i12 + 1;
        if (i_skipWS <= 32 && (i_skipWS = _skipWS(i_skipWS)) <= 0) {
            this._minorState = 12;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i_skipWS == 34) {
            return _startString();
        }
        if (i_skipWS == 35) {
            return _finishHashComment(12);
        }
        if (i_skipWS == 45) {
            return _startNegativeNumber();
        }
        if (i_skipWS == 91) {
            return _startArrayScope();
        }
        if (i_skipWS == 102) {
            return _startFalseToken();
        }
        if (i_skipWS == 110) {
            return _startNullToken();
        }
        if (i_skipWS == 116) {
            return _startTrueToken();
        }
        if (i_skipWS == 123) {
            return _startObjectScope();
        }
        switch (i_skipWS) {
            case 47:
                return _startSlashComment(12);
            case 48:
                return _startNumberLeadingZero();
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
                return _startPositiveNumber(i_skipWS);
            default:
                return _startUnexpectedValue(false, i_skipWS);
        }
    }

    private final JsonToken _startValueExpectComma(int i11) throws IOException {
        if (i11 <= 32 && (i11 = _skipWS(i11)) <= 0) {
            this._minorState = 13;
            return this._currToken;
        }
        if (i11 != 44) {
            if (i11 == 93) {
                return _closeArrayScope();
            }
            if (i11 == 125) {
                return _closeObjectScope();
            }
            if (i11 == 47) {
                return _startSlashComment(13);
            }
            if (i11 == 35) {
                return _finishHashComment(13);
            }
            _reportUnexpectedChar(i11, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = 15;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i_skipWS = this._inputBuffer[i12];
        this._inputPtr = i12 + 1;
        if (i_skipWS <= 32 && (i_skipWS = _skipWS(i_skipWS)) <= 0) {
            this._minorState = 15;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i_skipWS == 34) {
            return _startString();
        }
        if (i_skipWS == 35) {
            return _finishHashComment(15);
        }
        if (i_skipWS == 45) {
            return _startNegativeNumber();
        }
        if (i_skipWS == 91) {
            return _startArrayScope();
        }
        if (i_skipWS != 93) {
            if (i_skipWS == 102) {
                return _startFalseToken();
            }
            if (i_skipWS == 110) {
                return _startNullToken();
            }
            if (i_skipWS == 116) {
                return _startTrueToken();
            }
            if (i_skipWS == 123) {
                return _startObjectScope();
            }
            if (i_skipWS != 125) {
                switch (i_skipWS) {
                    case 47:
                        return _startSlashComment(15);
                    case 48:
                        return _startNumberLeadingZero();
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        return _startPositiveNumber(i_skipWS);
                }
            }
            if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                return _closeObjectScope();
            }
        } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
            return _closeArrayScope();
        }
        return _startUnexpectedValue(true, i_skipWS);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected char _decodeEscaped() throws IOException {
        VersionUtil.throwInternal();
        return ' ';
    }

    protected JsonToken _finishErrorToken() throws IOException {
        do {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            char c11 = (char) bArr[i11];
            if (!Character.isJavaIdentifierPart(c11)) {
                break;
            }
            this._textBuffer.append(c11);
        } while (this._textBuffer.size() < 256);
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    protected JsonToken _finishErrorTokenWithEOF() throws IOException {
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    protected final JsonToken _finishFieldWithEscape() throws IOException {
        int i11;
        int i12;
        int i_decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
        if (i_decodeSplitEscaped < 0) {
            this._minorState = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        int i13 = this._quadLength;
        int[] iArr = this._quadBuffer;
        if (i13 >= iArr.length) {
            this._quadBuffer = ParserBase.growArrayBy(iArr, 32);
        }
        int i14 = this._pending32;
        int i15 = this._pendingBytes;
        int i16 = 1;
        if (i_decodeSplitEscaped > 127) {
            int i17 = 0;
            if (i15 >= 4) {
                int[] iArr2 = this._quadBuffer;
                int i18 = this._quadLength;
                this._quadLength = i18 + 1;
                iArr2[i18] = i14;
                i14 = 0;
                i15 = 0;
            }
            if (i_decodeSplitEscaped < 2048) {
                i11 = i14 << 8;
                i12 = (i_decodeSplitEscaped >> 6) | BR.speedTagValue;
            } else {
                int i19 = (i14 << 8) | (i_decodeSplitEscaped >> 12) | BR.visible;
                i15++;
                if (i15 >= 4) {
                    int[] iArr3 = this._quadBuffer;
                    int i21 = this._quadLength;
                    this._quadLength = i21 + 1;
                    iArr3[i21] = i19;
                    i15 = 0;
                } else {
                    i17 = i19;
                }
                i11 = i17 << 8;
                i12 = ((i_decodeSplitEscaped >> 6) & 63) | 128;
            }
            i14 = i11 | i12;
            i15++;
            i_decodeSplitEscaped = (i_decodeSplitEscaped & 63) | 128;
        }
        if (i15 < 4) {
            i16 = 1 + i15;
            i_decodeSplitEscaped |= i14 << 8;
        } else {
            int[] iArr4 = this._quadBuffer;
            int i22 = this._quadLength;
            this._quadLength = i22 + 1;
            iArr4[i22] = i14;
        }
        return this._minorStateAfterSplit == 9 ? _finishAposName(this._quadLength, i_decodeSplitEscaped, i16) : _parseEscapedName(this._quadLength, i_decodeSplitEscaped, i16);
    }

    protected JsonToken _finishFloatExponent(boolean z11, int i11) throws IOException {
        if (z11) {
            this._minorState = 32;
            if (i11 == 45 || i11 == 43) {
                this._textBuffer.append((char) i11);
                int i12 = this._inputPtr;
                if (i12 >= this._inputEnd) {
                    this._minorState = 32;
                    this._expLength = 0;
                    return JsonToken.NOT_AVAILABLE;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i12 + 1;
                i11 = bArr[i12];
            }
        }
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i13 = this._expLength;
        while (i11 >= 48 && i11 <= 57) {
            i13++;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.expandCurrentSegment();
            }
            int i14 = currentSegmentSize + 1;
            bufferWithoutReset[currentSegmentSize] = (char) i11;
            int i15 = this._inputPtr;
            if (i15 >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i14);
                this._expLength = i13;
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i15 + 1;
            i11 = bArr2[i15];
            currentSegmentSize = i14;
        }
        int i16 = i11 & 255;
        if (i13 == 0) {
            reportUnexpectedNumberChar(i16, "Exponent indicator not followed by a digit");
        }
        this._inputPtr--;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        this._expLength = i13;
        return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        if (r0 != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        reportUnexpectedNumberChar(r3, "Decimal point not followed by a digit");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        r6._fractLength = r0;
        r6._textBuffer.setCurrentLength(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r3 == 101) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r3 != 69) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        r6._inputPtr--;
        r6._textBuffer.setCurrentLength(r2);
        r6._expLength = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        return _valueComplete(com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        r6._textBuffer.append((char) r3);
        r6._expLength = 0;
        r0 = r6._inputPtr;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (r0 < r6._inputEnd) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        r6._minorState = 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        return com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        r6._minorState = 32;
        r1 = r6._inputBuffer;
        r6._inputPtr = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        return _finishFloatExponent(true, r1[r0] & 255);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken _finishFloatFraction() throws java.io.IOException {
        /*
            r6 = this;
            int r0 = r6._fractLength
            com.fasterxml.jackson.core.util.TextBuffer r1 = r6._textBuffer
            char[] r1 = r1.getBufferWithoutReset()
            com.fasterxml.jackson.core.util.TextBuffer r2 = r6._textBuffer
            int r2 = r2.getCurrentSegmentSize()
        Le:
            byte[] r3 = r6._inputBuffer
            int r4 = r6._inputPtr
            int r5 = r4 + 1
            r6._inputPtr = r5
            r3 = r3[r4]
            r4 = 48
            if (r3 < r4) goto L42
            r4 = 57
            if (r3 > r4) goto L42
            int r0 = r0 + 1
            int r4 = r1.length
            if (r2 < r4) goto L2b
            com.fasterxml.jackson.core.util.TextBuffer r1 = r6._textBuffer
            char[] r1 = r1.expandCurrentSegment()
        L2b:
            int r4 = r2 + 1
            char r3 = (char) r3
            r1[r2] = r3
            int r2 = r6._inputPtr
            int r3 = r6._inputEnd
            if (r2 < r3) goto L40
            com.fasterxml.jackson.core.util.TextBuffer r1 = r6._textBuffer
            r1.setCurrentLength(r4)
            r6._fractLength = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            return r0
        L40:
            r2 = r4
            goto Le
        L42:
            if (r0 != 0) goto L49
            java.lang.String r1 = "Decimal point not followed by a digit"
            r6.reportUnexpectedNumberChar(r3, r1)
        L49:
            r6._fractLength = r0
            com.fasterxml.jackson.core.util.TextBuffer r0 = r6._textBuffer
            r0.setCurrentLength(r2)
            r0 = 101(0x65, float:1.42E-43)
            r1 = 0
            r4 = 1
            if (r3 == r0) goto L6e
            r0 = 69
            if (r3 != r0) goto L5b
            goto L6e
        L5b:
            int r0 = r6._inputPtr
            int r0 = r0 - r4
            r6._inputPtr = r0
            com.fasterxml.jackson.core.util.TextBuffer r0 = r6._textBuffer
            r0.setCurrentLength(r2)
            r6._expLength = r1
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.JsonToken r0 = r6._valueComplete(r0)
            return r0
        L6e:
            com.fasterxml.jackson.core.util.TextBuffer r0 = r6._textBuffer
            char r2 = (char) r3
            r0.append(r2)
            r6._expLength = r1
            int r0 = r6._inputPtr
            int r1 = r6._inputEnd
            if (r0 < r1) goto L83
            r0 = 31
            r6._minorState = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            return r0
        L83:
            r1 = 32
            r6._minorState = r1
            byte[] r1 = r6._inputBuffer
            int r2 = r0 + 1
            r6._inputPtr = r2
            r0 = r1[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            com.fasterxml.jackson.core.JsonToken r0 = r6._finishFloatExponent(r4, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishFloatFraction():com.fasterxml.jackson.core.JsonToken");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        r3._minorState = 50;
        r3._textBuffer.resetWithCopy(r4, 0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        return _finishErrorToken();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken _finishKeywordToken(java.lang.String r4, int r5, com.fasterxml.jackson.core.JsonToken r6) throws java.io.IOException {
        /*
            r3 = this;
            int r0 = r4.length()
        L4:
            int r1 = r3._inputPtr
            int r2 = r3._inputEnd
            if (r1 < r2) goto L11
            r3._pending32 = r5
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r3._currToken = r4
            return r4
        L11:
            byte[] r2 = r3._inputBuffer
            r1 = r2[r1]
            if (r5 != r0) goto L28
            r0 = 48
            if (r1 < r0) goto L23
            r0 = 93
            if (r1 == r0) goto L23
            r0 = 125(0x7d, float:1.75E-43)
            if (r1 != r0) goto L2e
        L23:
            com.fasterxml.jackson.core.JsonToken r4 = r3._valueComplete(r6)
            return r4
        L28:
            char r2 = r4.charAt(r5)
            if (r1 == r2) goto L3d
        L2e:
            r6 = 50
            r3._minorState = r6
            com.fasterxml.jackson.core.util.TextBuffer r6 = r3._textBuffer
            r0 = 0
            r6.resetWithCopy(r4, r0, r5)
            com.fasterxml.jackson.core.JsonToken r4 = r3._finishErrorToken()
            return r4
        L3d:
            int r5 = r5 + 1
            int r1 = r3._inputPtr
            int r1 = r1 + 1
            r3._inputPtr = r1
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishKeywordToken(java.lang.String, int, com.fasterxml.jackson.core.JsonToken):com.fasterxml.jackson.core.JsonToken");
    }

    protected JsonToken _finishKeywordTokenWithEOF(String str, int i11, JsonToken jsonToken) throws IOException {
        if (i11 == str.length()) {
            this._currToken = jsonToken;
            return jsonToken;
        }
        this._textBuffer.resetWithCopy(str, 0, i11);
        return _finishErrorTokenWithEOF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r4._minorState = 50;
        r4._textBuffer.resetWithCopy(r0, 0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        return _finishErrorToken();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken _finishNonStdToken(int r5, int r6) throws java.io.IOException {
        /*
            r4 = this;
            java.lang.String r0 = r4._nonStdToken(r5)
            int r1 = r0.length()
        L8:
            int r2 = r4._inputPtr
            int r3 = r4._inputEnd
            if (r2 < r3) goto L1b
            r4._nonStdTokenType = r5
            r4._pending32 = r6
            r5 = 19
            r4._minorState = r5
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r4._currToken = r5
            return r5
        L1b:
            byte[] r3 = r4._inputBuffer
            r2 = r3[r2]
            if (r6 != r1) goto L32
            r1 = 48
            if (r2 < r1) goto L2d
            r1 = 93
            if (r2 == r1) goto L2d
            r1 = 125(0x7d, float:1.75E-43)
            if (r2 != r1) goto L38
        L2d:
            com.fasterxml.jackson.core.JsonToken r5 = r4._valueNonStdNumberComplete(r5)
            return r5
        L32:
            char r3 = r0.charAt(r6)
            if (r2 == r3) goto L47
        L38:
            r5 = 50
            r4._minorState = r5
            com.fasterxml.jackson.core.util.TextBuffer r5 = r4._textBuffer
            r1 = 0
            r5.resetWithCopy(r0, r1, r6)
            com.fasterxml.jackson.core.JsonToken r5 = r4._finishErrorToken()
            return r5
        L47:
            int r6 = r6 + 1
            int r2 = r4._inputPtr
            int r2 = r2 + 1
            r4._inputPtr = r2
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishNonStdToken(int, int):com.fasterxml.jackson.core.JsonToken");
    }

    protected JsonToken _finishNonStdTokenWithEOF(int i11, int i12) throws IOException {
        String str_nonStdToken = _nonStdToken(i11);
        if (i12 == str_nonStdToken.length()) {
            return _valueNonStdNumberComplete(i11);
        }
        this._textBuffer.resetWithCopy(str_nonStdToken, 0, i12);
        return _finishErrorTokenWithEOF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        r4._intLength = r0 + r6;
        r4._textBuffer.setCurrentLength(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        return _valueComplete(com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken _finishNumberIntegralPart(char[] r5, int r6) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r4._numberNegative
            if (r0 == 0) goto L6
            r0 = -1
            goto L7
        L6:
            r0 = 0
        L7:
            int r1 = r4._inputPtr
            int r2 = r4._inputEnd
            if (r1 < r2) goto L1b
            r5 = 26
            r4._minorState = r5
            com.fasterxml.jackson.core.util.TextBuffer r5 = r4._textBuffer
            r5.setCurrentLength(r6)
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r4._currToken = r5
            return r5
        L1b:
            byte[] r2 = r4._inputBuffer
            r2 = r2[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 48
            if (r2 >= r3) goto L35
            r3 = 46
            if (r2 != r3) goto L42
            int r0 = r0 + r6
            r4._intLength = r0
            int r1 = r1 + 1
            r4._inputPtr = r1
            com.fasterxml.jackson.core.JsonToken r5 = r4._startFloat(r5, r6, r2)
            return r5
        L35:
            r3 = 57
            if (r2 <= r3) goto L5d
            r3 = 101(0x65, float:1.42E-43)
            if (r2 == r3) goto L51
            r3 = 69
            if (r2 != r3) goto L42
            goto L51
        L42:
            int r0 = r0 + r6
            r4._intLength = r0
            com.fasterxml.jackson.core.util.TextBuffer r5 = r4._textBuffer
            r5.setCurrentLength(r6)
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT
            com.fasterxml.jackson.core.JsonToken r5 = r4._valueComplete(r5)
            return r5
        L51:
            int r0 = r0 + r6
            r4._intLength = r0
            int r1 = r1 + 1
            r4._inputPtr = r1
            com.fasterxml.jackson.core.JsonToken r5 = r4._startFloat(r5, r6, r2)
            return r5
        L5d:
            int r1 = r1 + 1
            r4._inputPtr = r1
            int r1 = r5.length
            if (r6 < r1) goto L6a
            com.fasterxml.jackson.core.util.TextBuffer r5 = r4._textBuffer
            char[] r5 = r5.expandCurrentSegment()
        L6a:
            int r1 = r6 + 1
            char r2 = (char) r2
            r5[r6] = r2
            r6 = r1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishNumberIntegralPart(char[], int):com.fasterxml.jackson.core.JsonToken");
    }

    protected JsonToken _finishNumberLeadingNegZeroes() throws IOException {
        int i11;
        do {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 25;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            i11 = bArr[i12] & 255;
            if (i11 < 48) {
                if (i11 == 46) {
                    char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment[0] = '-';
                    cArrEmptyAndGetCurrentSegment[1] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, 2, i11);
                }
            } else if (i11 > 57) {
                if (i11 == 101 || i11 == 69) {
                    char[] cArrEmptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment2[0] = '-';
                    cArrEmptyAndGetCurrentSegment2[1] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment2, 2, i11);
                }
                if (i11 != 93 && i11 != 125) {
                    reportUnexpectedNumberChar(i11, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (i11 == 48);
        char[] cArrEmptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment3[0] = '-';
        cArrEmptyAndGetCurrentSegment3[1] = (char) i11;
        this._intLength = 1;
        return _finishNumberIntegralPart(cArrEmptyAndGetCurrentSegment3, 2);
    }

    protected JsonToken _finishNumberLeadingZeroes() throws IOException {
        int i11;
        do {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 24;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            i11 = bArr[i12] & 255;
            if (i11 < 48) {
                if (i11 == 46) {
                    char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment[0] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, 1, i11);
                }
            } else if (i11 > 57) {
                if (i11 == 101 || i11 == 69) {
                    char[] cArrEmptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment2[0] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment2, 1, i11);
                }
                if (i11 != 93 && i11 != 125) {
                    reportUnexpectedNumberChar(i11, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (i11 == 48);
        char[] cArrEmptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment3[0] = (char) i11;
        this._intLength = 1;
        return _finishNumberIntegralPart(cArrEmptyAndGetCurrentSegment3, 1);
    }

    protected JsonToken _finishNumberMinus(int i11) throws IOException {
        if (i11 <= 48) {
            if (i11 == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            reportUnexpectedNumberChar(i11, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i11 > 57) {
            if (i11 == 73) {
                return _finishNonStdToken(3, 2);
            }
            reportUnexpectedNumberChar(i11, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = '-';
        cArrEmptyAndGetCurrentSegment[1] = (char) i11;
        this._intLength = 1;
        return _finishNumberIntegralPart(cArrEmptyAndGetCurrentSegment, 2);
    }

    protected final JsonToken _finishToken() throws IOException {
        int i11 = this._minorState;
        if (i11 == 1) {
            return _finishBOM(this._pending32);
        }
        if (i11 == 4) {
            byte[] bArr = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            return _startFieldName(bArr[i12] & 255);
        }
        if (i11 == 5) {
            byte[] bArr2 = this._inputBuffer;
            int i13 = this._inputPtr;
            this._inputPtr = i13 + 1;
            return _startFieldNameAfterComma(bArr2[i13] & 255);
        }
        switch (i11) {
            case 7:
                return _parseEscapedName(this._quadLength, this._pending32, this._pendingBytes);
            case 8:
                return _finishFieldWithEscape();
            case 9:
                return _finishAposName(this._quadLength, this._pending32, this._pendingBytes);
            case 10:
                return _finishUnquotedName(this._quadLength, this._pending32, this._pendingBytes);
            default:
                switch (i11) {
                    case 12:
                        byte[] bArr3 = this._inputBuffer;
                        int i14 = this._inputPtr;
                        this._inputPtr = i14 + 1;
                        return _startValue(bArr3[i14] & 255);
                    case 13:
                        byte[] bArr4 = this._inputBuffer;
                        int i15 = this._inputPtr;
                        this._inputPtr = i15 + 1;
                        return _startValueExpectComma(bArr4[i15] & 255);
                    case 14:
                        byte[] bArr5 = this._inputBuffer;
                        int i16 = this._inputPtr;
                        this._inputPtr = i16 + 1;
                        return _startValueExpectColon(bArr5[i16] & 255);
                    case 15:
                        byte[] bArr6 = this._inputBuffer;
                        int i17 = this._inputPtr;
                        this._inputPtr = i17 + 1;
                        return _startValueAfterComma(bArr6[i17] & 255);
                    case 16:
                        return _finishKeywordToken("null", this._pending32, JsonToken.VALUE_NULL);
                    case 17:
                        return _finishKeywordToken("true", this._pending32, JsonToken.VALUE_TRUE);
                    case 18:
                        return _finishKeywordToken("false", this._pending32, JsonToken.VALUE_FALSE);
                    case 19:
                        return _finishNonStdToken(this._nonStdTokenType, this._pending32);
                    default:
                        switch (i11) {
                            case 23:
                                byte[] bArr7 = this._inputBuffer;
                                int i18 = this._inputPtr;
                                this._inputPtr = i18 + 1;
                                return _finishNumberMinus(bArr7[i18] & 255);
                            case 24:
                                return _finishNumberLeadingZeroes();
                            case 25:
                                return _finishNumberLeadingNegZeroes();
                            case 26:
                                return _finishNumberIntegralPart(this._textBuffer.getBufferWithoutReset(), this._textBuffer.getCurrentSegmentSize());
                            default:
                                switch (i11) {
                                    case 30:
                                        return _finishFloatFraction();
                                    case 31:
                                        byte[] bArr8 = this._inputBuffer;
                                        int i19 = this._inputPtr;
                                        this._inputPtr = i19 + 1;
                                        return _finishFloatExponent(true, bArr8[i19] & 255);
                                    case 32:
                                        byte[] bArr9 = this._inputBuffer;
                                        int i21 = this._inputPtr;
                                        this._inputPtr = i21 + 1;
                                        return _finishFloatExponent(false, bArr9[i21] & 255);
                                    default:
                                        switch (i11) {
                                            case 40:
                                                return _finishRegularString();
                                            case 41:
                                                int i_decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
                                                if (i_decodeSplitEscaped < 0) {
                                                    return JsonToken.NOT_AVAILABLE;
                                                }
                                                this._textBuffer.append((char) i_decodeSplitEscaped);
                                                return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case 42:
                                                TextBuffer textBuffer = this._textBuffer;
                                                int i22 = this._pending32;
                                                byte[] bArr10 = this._inputBuffer;
                                                int i23 = this._inputPtr;
                                                this._inputPtr = i23 + 1;
                                                textBuffer.append((char) _decodeUTF8_2(i22, bArr10[i23]));
                                                return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case 43:
                                                int i24 = this._pending32;
                                                int i25 = this._pendingBytes;
                                                byte[] bArr11 = this._inputBuffer;
                                                int i26 = this._inputPtr;
                                                this._inputPtr = i26 + 1;
                                                return !_decodeSplitUTF8_3(i24, i25, bArr11[i26]) ? JsonToken.NOT_AVAILABLE : this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case 44:
                                                int i27 = this._pending32;
                                                int i28 = this._pendingBytes;
                                                byte[] bArr12 = this._inputBuffer;
                                                int i29 = this._inputPtr;
                                                this._inputPtr = i29 + 1;
                                                return !_decodeSplitUTF8_4(i27, i28, bArr12[i29]) ? JsonToken.NOT_AVAILABLE : this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case 45:
                                                return _finishAposString();
                                            default:
                                                switch (i11) {
                                                    case 50:
                                                        return _finishErrorToken();
                                                    case 51:
                                                        return _startSlashComment(this._pending32);
                                                    case 52:
                                                        return _finishCComment(this._pending32, true);
                                                    case 53:
                                                        return _finishCComment(this._pending32, false);
                                                    case 54:
                                                        return _finishCppComment(this._pending32);
                                                    case 55:
                                                        return _finishHashComment(this._pending32);
                                                    default:
                                                        VersionUtil.throwInternal();
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected final JsonToken _finishTokenWithEOF() throws IOException {
        JsonToken jsonToken = this._currToken;
        int i11 = this._minorState;
        if (i11 == 3) {
            return _eofAsNextToken();
        }
        if (i11 == 12) {
            return _eofAsNextToken();
        }
        if (i11 == 50) {
            return _finishErrorTokenWithEOF();
        }
        switch (i11) {
            case 16:
                return _finishKeywordTokenWithEOF("null", this._pending32, JsonToken.VALUE_NULL);
            case 17:
                return _finishKeywordTokenWithEOF("true", this._pending32, JsonToken.VALUE_TRUE);
            case 18:
                return _finishKeywordTokenWithEOF("false", this._pending32, JsonToken.VALUE_FALSE);
            case 19:
                return _finishNonStdTokenWithEOF(this._nonStdTokenType, this._pending32);
            default:
                switch (i11) {
                    case 24:
                    case 25:
                        return _valueCompleteInt(0, "0");
                    case 26:
                        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        if (this._numberNegative) {
                            currentSegmentSize--;
                        }
                        this._intLength = currentSegmentSize;
                        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
                    default:
                        switch (i11) {
                            case 30:
                                this._expLength = 0;
                                return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
                            case 31:
                                _reportInvalidEOF(": was expecting fraction after exponent marker", JsonToken.VALUE_NUMBER_FLOAT);
                                _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                return _eofAsNextToken();
                            case 32:
                                return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
                            default:
                                switch (i11) {
                                    case 52:
                                    case 53:
                                        _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                        break;
                                    case 54:
                                    case 55:
                                        break;
                                    default:
                                        _reportInvalidEOF(": was expecting rest of token (internal state: " + this._minorState + ")", this._currToken);
                                        return jsonToken;
                                }
                                return _eofAsNextToken();
                        }
                }
        }
    }

    protected JsonToken _reportErrorToken(String str) throws IOException {
        _reportError("Unrecognized token '%s': was expecting %s", this._textBuffer.contentsAsString(), "'null', 'true' or 'false'");
        return JsonToken.NOT_AVAILABLE;
    }

    protected JsonToken _startAposString() throws IOException {
        int i11 = this._inputPtr;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i11);
        byte[] bArr = this._inputBuffer;
        int i12 = 0;
        while (i11 < iMin) {
            int i13 = bArr[i11] & 255;
            if (i13 == 39) {
                this._inputPtr = i11 + 1;
                this._textBuffer.setCurrentLength(i12);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
            if (iArr[i13] != 0) {
                break;
            }
            i11++;
            cArrEmptyAndGetCurrentSegment[i12] = (char) i13;
            i12++;
        }
        this._textBuffer.setCurrentLength(i12);
        this._inputPtr = i11;
        return _finishAposString();
    }

    protected JsonToken _startFalseToken() throws IOException {
        int i11;
        int i12 = this._inputPtr;
        if (i12 + 4 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i13 = i12 + 1;
            if (bArr[i12] == 97) {
                int i14 = i13 + 1;
                if (bArr[i13] == 108) {
                    int i15 = i14 + 1;
                    if (bArr[i14] == 115) {
                        int i16 = i15 + 1;
                        if (bArr[i15] == 101 && ((i11 = bArr[i16] & 255) < 48 || i11 == 93 || i11 == 125)) {
                            this._inputPtr = i16;
                            return _valueComplete(JsonToken.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this._minorState = 18;
        return _finishKeywordToken("false", 1, JsonToken.VALUE_FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00ec -> B:47:0x00c3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken _startFloat(char[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startFloat(char[], int, int):com.fasterxml.jackson.core.JsonToken");
    }

    protected JsonToken _startNegativeNumber() throws IOException {
        this._numberNegative = true;
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 23;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i11 + 1;
        int i12 = bArr[i11] & 255;
        int i13 = 2;
        if (i12 <= 48) {
            if (i12 == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            reportUnexpectedNumberChar(i12, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i12 > 57) {
            if (i12 == 73) {
                return _finishNonStdToken(3, 2);
            }
            reportUnexpectedNumberChar(i12, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = '-';
        cArrEmptyAndGetCurrentSegment[1] = (char) i12;
        int i14 = this._inputPtr;
        if (i14 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(2);
            this._intLength = 1;
            JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken2;
            return jsonToken2;
        }
        int i15 = this._inputBuffer[i14];
        while (true) {
            if (i15 < 48) {
                if (i15 == 46) {
                    this._intLength = i13 - 1;
                    this._inputPtr++;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, i13, i15);
                }
            } else if (i15 <= 57) {
                if (i13 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                }
                int i16 = i13 + 1;
                cArrEmptyAndGetCurrentSegment[i13] = (char) i15;
                int i17 = this._inputPtr + 1;
                this._inputPtr = i17;
                if (i17 >= this._inputEnd) {
                    this._minorState = 26;
                    this._textBuffer.setCurrentLength(i16);
                    JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken3;
                    return jsonToken3;
                }
                i15 = this._inputBuffer[i17] & 255;
                i13 = i16;
            } else if (i15 == 101 || i15 == 69) {
                this._intLength = i13 - 1;
                this._inputPtr++;
                return _startFloat(cArrEmptyAndGetCurrentSegment, i13, i15);
            }
        }
        this._intLength = i13 - 1;
        this._textBuffer.setCurrentLength(i13);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    protected JsonToken _startNullToken() throws IOException {
        int i11;
        int i12 = this._inputPtr;
        if (i12 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i13 = i12 + 1;
            if (bArr[i12] == 117) {
                int i14 = i13 + 1;
                if (bArr[i13] == 108) {
                    int i15 = i14 + 1;
                    if (bArr[i14] == 108 && ((i11 = bArr[i15] & 255) < 48 || i11 == 93 || i11 == 125)) {
                        this._inputPtr = i15;
                        return _valueComplete(JsonToken.VALUE_NULL);
                    }
                }
            }
        }
        this._minorState = 16;
        return _finishKeywordToken("null", 1, JsonToken.VALUE_NULL);
    }

    protected JsonToken _startNumberLeadingZero() throws IOException {
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i12 = i11 + 1;
        int i13 = this._inputBuffer[i11] & 255;
        if (i13 < 48) {
            if (i13 == 46) {
                this._inputPtr = i12;
                this._intLength = 1;
                char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                cArrEmptyAndGetCurrentSegment[0] = '0';
                return _startFloat(cArrEmptyAndGetCurrentSegment, 1, i13);
            }
        } else {
            if (i13 <= 57) {
                return _finishNumberLeadingZeroes();
            }
            if (i13 == 101 || i13 == 69) {
                this._inputPtr = i12;
                this._intLength = 1;
                char[] cArrEmptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                cArrEmptyAndGetCurrentSegment2[0] = '0';
                return _startFloat(cArrEmptyAndGetCurrentSegment2, 1, i13);
            }
            if (i13 != 93 && i13 != 125) {
                reportUnexpectedNumberChar(i13, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return _valueCompleteInt(0, "0");
    }

    protected JsonToken _startPositiveNumber(int i11) throws IOException {
        this._numberNegative = false;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = (char) i11;
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i13 = this._inputBuffer[i12] & 255;
        int i14 = 1;
        while (true) {
            if (i13 < 48) {
                if (i13 == 46) {
                    this._intLength = i14;
                    this._inputPtr++;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, i14, i13);
                }
            } else if (i13 <= 57) {
                if (i14 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                }
                int i15 = i14 + 1;
                cArrEmptyAndGetCurrentSegment[i14] = (char) i13;
                int i16 = this._inputPtr + 1;
                this._inputPtr = i16;
                if (i16 >= this._inputEnd) {
                    this._minorState = 26;
                    this._textBuffer.setCurrentLength(i15);
                    JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken2;
                    return jsonToken2;
                }
                i13 = this._inputBuffer[i16] & 255;
                i14 = i15;
            } else if (i13 == 101 || i13 == 69) {
                this._intLength = i14;
                this._inputPtr++;
                return _startFloat(cArrEmptyAndGetCurrentSegment, i14, i13);
            }
        }
        this._intLength = i14;
        this._textBuffer.setCurrentLength(i14);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    protected JsonToken _startString() throws IOException {
        int i11 = this._inputPtr;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i11);
        byte[] bArr = this._inputBuffer;
        int i12 = 0;
        while (true) {
            if (i11 >= iMin) {
                break;
            }
            int i13 = bArr[i11] & 255;
            if (iArr[i13] == 0) {
                i11++;
                cArrEmptyAndGetCurrentSegment[i12] = (char) i13;
                i12++;
            } else if (i13 == 34) {
                this._inputPtr = i11 + 1;
                this._textBuffer.setCurrentLength(i12);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
        }
        this._textBuffer.setCurrentLength(i12);
        this._inputPtr = i11;
        return _finishRegularString();
    }

    protected JsonToken _startTrueToken() throws IOException {
        int i11;
        int i12 = this._inputPtr;
        if (i12 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i13 = i12 + 1;
            if (bArr[i12] == 114) {
                int i14 = i13 + 1;
                if (bArr[i13] == 117) {
                    int i15 = i14 + 1;
                    if (bArr[i14] == 101 && ((i11 = bArr[i15] & 255) < 48 || i11 == 93 || i11 == 125)) {
                        this._inputPtr = i15;
                        return _valueComplete(JsonToken.VALUE_TRUE);
                    }
                }
            }
        }
        this._minorState = 17;
        return _finishKeywordToken("true", 1, JsonToken.VALUE_TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken _startUnexpectedValue(boolean r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            r2 = 39
            if (r3 == r2) goto L4c
            r2 = 73
            r0 = 1
            if (r3 == r2) goto L47
            r2 = 78
            if (r3 == r2) goto L41
            r2 = 93
            if (r3 == r2) goto L24
            r2 = 125(0x7d, float:1.75E-43)
            if (r3 == r2) goto L59
            r2 = 43
            if (r3 == r2) goto L1e
            r2 = 44
            if (r3 == r2) goto L2d
            goto L59
        L1e:
            r2 = 2
            com.fasterxml.jackson.core.JsonToken r2 = r1._finishNonStdToken(r2, r0)
            return r2
        L24:
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r1._parsingContext
            boolean r2 = r2.inArray()
            if (r2 != 0) goto L2d
            goto L59
        L2d:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES
            boolean r2 = r1.isEnabled(r2)
            if (r2 == 0) goto L59
            int r2 = r1._inputPtr
            int r2 = r2 - r0
            r1._inputPtr = r2
            com.fasterxml.jackson.core.JsonToken r2 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            com.fasterxml.jackson.core.JsonToken r2 = r1._valueComplete(r2)
            return r2
        L41:
            r2 = 0
            com.fasterxml.jackson.core.JsonToken r2 = r1._finishNonStdToken(r2, r0)
            return r2
        L47:
            com.fasterxml.jackson.core.JsonToken r2 = r1._finishNonStdToken(r0, r0)
            return r2
        L4c:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r2 = r1.isEnabled(r2)
            if (r2 == 0) goto L59
            com.fasterxml.jackson.core.JsonToken r2 = r1._startAposString()
            return r2
        L59:
            java.lang.String r2 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r1._reportUnexpectedChar(r3, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startUnexpectedValue(boolean, int):com.fasterxml.jackson.core.JsonToken");
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public JsonToken nextToken() throws IOException {
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            if (this._closed) {
                return null;
            }
            return this._endOfInput ? this._currToken == JsonToken.NOT_AVAILABLE ? _finishTokenWithEOF() : _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
        }
        if (this._currToken == JsonToken.NOT_AVAILABLE) {
            return _finishToken();
        }
        this._numTypesValid = 0;
        this._tokenInputTotal = this._currInputProcessed + ((long) i11);
        this._binaryValue = null;
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i11 + 1;
        int i12 = bArr[i11] & 255;
        switch (this._majorState) {
            case 0:
                return _startDocument(i12);
            case 1:
                return _startValue(i12);
            case 2:
                return _startFieldName(i12);
            case 3:
                return _startFieldNameAfterComma(i12);
            case 4:
                return _startValueExpectColon(i12);
            case 5:
                return _startValue(i12);
            case 6:
                return _startValueExpectComma(i12);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }
}

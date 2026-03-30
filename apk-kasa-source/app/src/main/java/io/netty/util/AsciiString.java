package io.netty.util;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class AsciiString implements CharSequence, Comparable<CharSequence> {
    public static final int INDEX_NOT_FOUND = -1;
    private static final char MAX_CHAR_VALUE = 255;
    private int hash;
    private final int length;
    private final int offset;
    private String string;
    private final byte[] value;
    public static final AsciiString EMPTY_STRING = cached("");
    public static final HashingStrategy<CharSequence> CASE_INSENSITIVE_HASHER = new HashingStrategy<CharSequence>() { // from class: io.netty.util.AsciiString.1
        @Override // io.netty.util.HashingStrategy
        public boolean equals(CharSequence charSequence, CharSequence charSequence2) {
            return AsciiString.contentEqualsIgnoreCase(charSequence, charSequence2);
        }

        @Override // io.netty.util.HashingStrategy
        public int hashCode(CharSequence charSequence) {
            return AsciiString.hashCode(charSequence);
        }
    };
    public static final HashingStrategy<CharSequence> CASE_SENSITIVE_HASHER = new HashingStrategy<CharSequence>() { // from class: io.netty.util.AsciiString.2
        @Override // io.netty.util.HashingStrategy
        public boolean equals(CharSequence charSequence, CharSequence charSequence2) {
            return AsciiString.contentEquals(charSequence, charSequence2);
        }

        @Override // io.netty.util.HashingStrategy
        public int hashCode(CharSequence charSequence) {
            return AsciiString.hashCode(charSequence);
        }
    };

    private static final class AsciiCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
        static final AsciiCaseInsensitiveCharEqualityComparator INSTANCE = new AsciiCaseInsensitiveCharEqualityComparator();

        private AsciiCaseInsensitiveCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c11, char c12) {
            return AsciiString.equalsIgnoreCase(c11, c12);
        }
    }

    private interface CharEqualityComparator {
        boolean equals(char c11, char c12);
    }

    private static final class DefaultCharEqualityComparator implements CharEqualityComparator {
        static final DefaultCharEqualityComparator INSTANCE = new DefaultCharEqualityComparator();

        private DefaultCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c11, char c12) {
            return c11 == c12;
        }
    }

    private static final class GeneralCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
        static final GeneralCaseInsensitiveCharEqualityComparator INSTANCE = new GeneralCaseInsensitiveCharEqualityComparator();

        private GeneralCaseInsensitiveCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c11, char c12) {
            return Character.toUpperCase(c11) == Character.toUpperCase(c12) || Character.toLowerCase(c11) == Character.toLowerCase(c12);
        }
    }

    public AsciiString(byte[] bArr) {
        this(bArr, true);
    }

    public static char b2c(byte b11) {
        return (char) (b11 & 255);
    }

    public static byte c2b(char c11) {
        if (c11 > 255) {
            c11 = '?';
        }
        return (byte) c11;
    }

    private static byte c2b0(char c11) {
        return (byte) c11;
    }

    public static AsciiString cached(String str) {
        AsciiString asciiString = new AsciiString(str);
        asciiString.string = str;
        return asciiString;
    }

    public static boolean containsAllContentEqualsIgnoreCase(Collection<CharSequence> collection, Collection<CharSequence> collection2) {
        Iterator<CharSequence> it = collection2.iterator();
        while (it.hasNext()) {
            if (!containsContentEqualsIgnoreCase(collection, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean containsContentEqualsIgnoreCase(Collection<CharSequence> collection, CharSequence charSequence) {
        Iterator<CharSequence> it = collection.iterator();
        while (it.hasNext()) {
            if (contentEqualsIgnoreCase(charSequence, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, AsciiCaseInsensitiveCharEqualityComparator.INSTANCE);
    }

    private static boolean equalsIgnoreCase(byte b11, byte b12) {
        return b11 == b12 || toLowerCase(b11) == toLowerCase(b12);
    }

    private int forEachByte0(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        int i13 = this.offset;
        int i14 = i13 + i11 + i12;
        for (int i15 = i13 + i11; i15 < i14; i15++) {
            if (!byteProcessor.process(this.value[i15])) {
                return i15 - this.offset;
            }
        }
        return -1;
    }

    private int forEachByteDesc0(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        int i13 = this.offset;
        int i14 = i13 + i11;
        for (int i15 = ((i13 + i11) + i12) - 1; i15 >= i14; i15--) {
            if (!byteProcessor.process(this.value[i15])) {
                return i15 - this.offset;
            }
        }
        return -1;
    }

    public static int indexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2, int i11) {
        if (charSequence != null && charSequence2 != null) {
            if (i11 < 0) {
                i11 = 0;
            }
            int length = charSequence2.length();
            int length2 = (charSequence.length() - length) + 1;
            if (i11 > length2) {
                return -1;
            }
            if (length == 0) {
                return i11;
            }
            while (i11 < length2) {
                if (regionMatches(charSequence, true, i11, charSequence2, 0, length)) {
                    return i11;
                }
                i11++;
            }
        }
        return -1;
    }

    public static int indexOfIgnoreCaseAscii(CharSequence charSequence, CharSequence charSequence2, int i11) {
        if (charSequence != null && charSequence2 != null) {
            if (i11 < 0) {
                i11 = 0;
            }
            int length = charSequence2.length();
            int length2 = (charSequence.length() - length) + 1;
            if (i11 > length2) {
                return -1;
            }
            if (length == 0) {
                return i11;
            }
            while (i11 < length2) {
                if (regionMatchesAscii(charSequence, true, i11, charSequence2, 0, length)) {
                    return i11;
                }
                i11++;
            }
        }
        return -1;
    }

    private static boolean isLowerCase(byte b11) {
        return b11 >= 97 && b11 <= 122;
    }

    public static boolean isUpperCase(byte b11) {
        return b11 >= 65 && b11 <= 90;
    }

    public static AsciiString of(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? (AsciiString) charSequence : new AsciiString(charSequence);
    }

    public static boolean regionMatchesAscii(CharSequence charSequence, boolean z11, int i11, CharSequence charSequence2, int i12, int i13) {
        if (charSequence == null || charSequence2 == null) {
            return false;
        }
        if (!z11 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(false, i11, (String) charSequence2, i12, i13);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).regionMatches(z11, i11, charSequence2, i12, i13);
        }
        return regionMatchesCharSequences(charSequence, i11, charSequence2, i12, i13, z11 ? AsciiCaseInsensitiveCharEqualityComparator.INSTANCE : DefaultCharEqualityComparator.INSTANCE);
    }

    private static boolean regionMatchesCharSequences(CharSequence charSequence, int i11, CharSequence charSequence2, int i12, int i13, CharEqualityComparator charEqualityComparator) {
        if (i11 < 0 || i13 > charSequence.length() - i11 || i12 < 0 || i13 > charSequence2.length() - i12) {
            return false;
        }
        int i14 = i13 + i11;
        while (i11 < i14) {
            int i15 = i11 + 1;
            int i16 = i12 + 1;
            if (!charEqualityComparator.equals(charSequence.charAt(i11), charSequence2.charAt(i12))) {
                return false;
            }
            i11 = i15;
            i12 = i16;
        }
        return true;
    }

    private static AsciiString[] toAsciiStringArray(String[] strArr) {
        AsciiString[] asciiStringArr = new AsciiString[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            asciiStringArr[i11] = new AsciiString(strArr[i11]);
        }
        return asciiStringArr;
    }

    public static CharSequence trim(CharSequence charSequence) {
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).trim();
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).trim();
        }
        int length = charSequence.length() - 1;
        int i11 = 0;
        while (i11 <= length && charSequence.charAt(i11) <= ' ') {
            i11++;
        }
        int i12 = length;
        while (i12 >= i11 && charSequence.charAt(i12) <= ' ') {
            i12--;
        }
        return (i11 == 0 && i12 == length) ? charSequence : charSequence.subSequence(i11, i12);
    }

    public byte[] array() {
        return this.value;
    }

    public void arrayChanged() {
        this.string = null;
        this.hash = 0;
    }

    public int arrayOffset() {
        return this.offset;
    }

    public byte byteAt(int i11) {
        if (i11 >= 0 && i11 < this.length) {
            return PlatformDependent.hasUnsafe() ? PlatformDependent.getByte(this.value, i11 + this.offset) : this.value[i11 + this.offset];
        }
        throw new IndexOutOfBoundsException("index: " + i11 + " must be in the range [0," + this.length + ")");
    }

    @Override // java.lang.CharSequence
    public char charAt(int i11) {
        return b2c(byteAt(i11));
    }

    public AsciiString concat(CharSequence charSequence) {
        int length = length();
        int length2 = charSequence.length();
        if (length2 == 0) {
            return this;
        }
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            if (isEmpty()) {
                return asciiString;
            }
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length + length2);
            System.arraycopy(this.value, arrayOffset(), bArrAllocateUninitializedArray, 0, length);
            System.arraycopy(asciiString.value, asciiString.arrayOffset(), bArrAllocateUninitializedArray, length, length2);
            return new AsciiString(bArrAllocateUninitializedArray, false);
        }
        if (isEmpty()) {
            return new AsciiString(charSequence);
        }
        byte[] bArrAllocateUninitializedArray2 = PlatformDependent.allocateUninitializedArray(length2 + length);
        System.arraycopy(this.value, arrayOffset(), bArrAllocateUninitializedArray2, 0, length);
        int i11 = 0;
        while (length < bArrAllocateUninitializedArray2.length) {
            bArrAllocateUninitializedArray2[length] = c2b(charSequence.charAt(i11));
            length++;
            i11++;
        }
        return new AsciiString(bArrAllocateUninitializedArray2, false);
    }

    public boolean contains(CharSequence charSequence) {
        return indexOf(charSequence) >= 0;
    }

    public boolean contentEquals(CharSequence charSequence) {
        if (this == charSequence) {
            return true;
        }
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (charSequence instanceof AsciiString) {
            return equals(charSequence);
        }
        int iArrayOffset = arrayOffset();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (b2c(this.value[iArrayOffset]) != charSequence.charAt(i11)) {
                return false;
            }
            iArrayOffset++;
        }
        return true;
    }

    public boolean contentEqualsIgnoreCase(CharSequence charSequence) {
        if (this == charSequence) {
            return true;
        }
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (!(charSequence instanceof AsciiString)) {
            int iArrayOffset = arrayOffset();
            int length = length();
            for (int i11 = 0; i11 < length; i11++) {
                if (!equalsIgnoreCase(b2c(this.value[iArrayOffset]), charSequence.charAt(i11))) {
                    return false;
                }
                iArrayOffset++;
            }
            return true;
        }
        AsciiString asciiString = (AsciiString) charSequence;
        int iArrayOffset2 = arrayOffset();
        int iArrayOffset3 = asciiString.arrayOffset();
        int length2 = length() + iArrayOffset2;
        while (iArrayOffset2 < length2) {
            if (!equalsIgnoreCase(this.value[iArrayOffset2], asciiString.value[iArrayOffset3])) {
                return false;
            }
            iArrayOffset2++;
            iArrayOffset3++;
        }
        return true;
    }

    public void copy(int i11, byte[] bArr, int i12, int i13) {
        if (!MathUtil.isOutOfBounds(i11, i13, length())) {
            System.arraycopy(this.value, i11 + this.offset, ObjectUtil.checkNotNull(bArr, "dst"), i12, i13);
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= srcIdx(" + i11 + ") <= srcIdx + length(" + i13 + ") <= srcLen(" + length() + ')');
    }

    public boolean endsWith(CharSequence charSequence) {
        int length = charSequence.length();
        return regionMatches(length() - length, charSequence, 0, length);
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != AsciiString.class) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        AsciiString asciiString = (AsciiString) obj;
        return length() == asciiString.length() && hashCode() == asciiString.hashCode() && PlatformDependent.equals(array(), arrayOffset(), asciiString.array(), asciiString.arrayOffset(), length());
    }

    public int forEachByte(ByteProcessor byteProcessor) throws Exception {
        return forEachByte0(0, length(), byteProcessor);
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) throws Exception {
        return forEachByteDesc0(0, length(), byteProcessor);
    }

    public int hashCode() {
        int i11 = this.hash;
        if (i11 != 0) {
            return i11;
        }
        int iHashCodeAscii = PlatformDependent.hashCodeAscii(this.value, this.offset, this.length);
        this.hash = iHashCodeAscii;
        return iHashCodeAscii;
    }

    public int indexOf(CharSequence charSequence) {
        return indexOf(charSequence, 0);
    }

    public boolean isEmpty() {
        return this.length == 0;
    }

    public boolean isEntireArrayUsed() {
        return this.offset == 0 && this.length == this.value.length;
    }

    public int lastIndexOf(CharSequence charSequence) {
        return lastIndexOf(charSequence, this.length);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.length;
    }

    public boolean matches(String str) {
        return Pattern.matches(str, this);
    }

    public boolean parseBoolean() {
        return this.length >= 1 && this.value[this.offset] != 0;
    }

    public char parseChar() {
        return parseChar(0);
    }

    public double parseDouble() {
        return parseDouble(0, length());
    }

    public float parseFloat() {
        return parseFloat(0, length());
    }

    public int parseInt() {
        return parseInt(0, length(), 10);
    }

    public long parseLong() {
        return parseLong(0, length(), 10);
    }

    public short parseShort() {
        return parseShort(0, length(), 10);
    }

    public boolean regionMatches(int i11, CharSequence charSequence, int i12, int i13) {
        ObjectUtil.checkNotNull(charSequence, "string");
        if (i12 >= 0 && charSequence.length() - i12 >= i13) {
            int length = length();
            if (i11 >= 0 && length - i11 >= i13) {
                if (i13 <= 0) {
                    return true;
                }
                int i14 = i13 + i12;
                int iArrayOffset = i11 + arrayOffset();
                while (i12 < i14) {
                    if (b2c(this.value[iArrayOffset]) != charSequence.charAt(i12)) {
                        return false;
                    }
                    i12++;
                    iArrayOffset++;
                }
                return true;
            }
        }
        return false;
    }

    public AsciiString replace(char c11, char c12) {
        if (c11 > 255) {
            return this;
        }
        byte bC2b0 = c2b0(c11);
        byte bC2b = c2b(c12);
        int i11 = this.offset;
        int i12 = this.length + i11;
        while (i11 < i12) {
            if (this.value[i11] == bC2b0) {
                byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length());
                byte[] bArr = this.value;
                int i13 = this.offset;
                System.arraycopy(bArr, i13, bArrAllocateUninitializedArray, 0, i11 - i13);
                bArrAllocateUninitializedArray[i11 - this.offset] = bC2b;
                while (true) {
                    i11++;
                    if (i11 >= i12) {
                        return new AsciiString(bArrAllocateUninitializedArray, false);
                    }
                    byte b11 = this.value[i11];
                    int i14 = i11 - this.offset;
                    if (b11 == bC2b0) {
                        b11 = bC2b;
                    }
                    bArrAllocateUninitializedArray[i14] = b11;
                }
            } else {
                i11++;
            }
        }
        return this;
    }

    public AsciiString[] split(String str, int i11) {
        return toAsciiStringArray(Pattern.compile(str).split(this, i11));
    }

    public boolean startsWith(CharSequence charSequence) {
        return startsWith(charSequence, 0);
    }

    public byte[] toByteArray() {
        return toByteArray(0, length());
    }

    public char[] toCharArray() {
        return toCharArray(0, length());
    }

    public AsciiString toLowerCase() {
        boolean z11;
        int length = length() + arrayOffset();
        int iArrayOffset = arrayOffset();
        while (true) {
            if (iArrayOffset >= length) {
                z11 = true;
                break;
            }
            byte b11 = this.value[iArrayOffset];
            if (b11 >= 65 && b11 <= 90) {
                z11 = false;
                break;
            }
            iArrayOffset++;
        }
        if (z11) {
            return this;
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length());
        int iArrayOffset2 = arrayOffset();
        int i11 = 0;
        while (i11 < bArrAllocateUninitializedArray.length) {
            bArrAllocateUninitializedArray[i11] = toLowerCase(this.value[iArrayOffset2]);
            i11++;
            iArrayOffset2++;
        }
        return new AsciiString(bArrAllocateUninitializedArray, false);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.string;
        if (str != null) {
            return str;
        }
        String string = toString(0);
        this.string = string;
        return string;
    }

    public AsciiString toUpperCase() {
        boolean z11;
        int length = length() + arrayOffset();
        int iArrayOffset = arrayOffset();
        while (true) {
            if (iArrayOffset >= length) {
                z11 = true;
                break;
            }
            byte b11 = this.value[iArrayOffset];
            if (b11 >= 97 && b11 <= 122) {
                z11 = false;
                break;
            }
            iArrayOffset++;
        }
        if (z11) {
            return this;
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length());
        int iArrayOffset2 = arrayOffset();
        int i11 = 0;
        while (i11 < bArrAllocateUninitializedArray.length) {
            bArrAllocateUninitializedArray[i11] = toUpperCase(this.value[iArrayOffset2]);
            i11++;
            iArrayOffset2++;
        }
        return new AsciiString(bArrAllocateUninitializedArray, false);
    }

    public AsciiString(byte[] bArr, boolean z11) {
        this(bArr, 0, bArr.length, z11);
    }

    public static boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, DefaultCharEqualityComparator.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalsIgnoreCase(char c11, char c12) {
        return c11 == c12 || toLowerCase(c11) == toLowerCase(c12);
    }

    public static boolean isUpperCase(char c11) {
        return c11 >= 'A' && c11 <= 'Z';
    }

    @Override // java.lang.Comparable
    public int compareTo(CharSequence charSequence) {
        int i11 = 0;
        if (this == charSequence) {
            return 0;
        }
        int length = length();
        int length2 = charSequence.length();
        int iMin = Math.min(length, length2);
        int iArrayOffset = arrayOffset();
        while (i11 < iMin) {
            int iB2c = b2c(this.value[iArrayOffset]) - charSequence.charAt(i11);
            if (iB2c != 0) {
                return iB2c;
            }
            i11++;
            iArrayOffset++;
        }
        return length - length2;
    }

    public int forEachByte(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        if (!MathUtil.isOutOfBounds(i11, i12, length())) {
            return forEachByte0(i11, i12, byteProcessor);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= index(" + i11 + ") <= start + length(" + i12 + ") <= length(" + length() + ')');
    }

    public int forEachByteDesc(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        if (!MathUtil.isOutOfBounds(i11, i12, length())) {
            return forEachByteDesc0(i11, i12, byteProcessor);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= index(" + i11 + ") <= start + length(" + i12 + ") <= length(" + length() + ')');
    }

    public int indexOf(CharSequence charSequence, int i11) {
        char cCharAt;
        int length = charSequence.length();
        if (i11 < 0) {
            i11 = 0;
        }
        if (length <= 0) {
            int i12 = this.length;
            return i11 < i12 ? i11 : i12;
        }
        if (length > this.length - i11 || (cCharAt = charSequence.charAt(0)) > 255) {
            return -1;
        }
        byte bC2b0 = c2b0(cCharAt);
        int i13 = this.offset;
        int i14 = (this.length + i13) - length;
        for (int i15 = i11 + i13; i15 <= i14; i15++) {
            if (this.value[i15] == bC2b0) {
                int i16 = i15;
                int i17 = 0;
                do {
                    i17++;
                    if (i17 >= length) {
                        break;
                    }
                    i16++;
                } while (b2c(this.value[i16]) == charSequence.charAt(i17));
                if (i17 == length) {
                    return i15 - this.offset;
                }
            }
        }
        return -1;
    }

    public int lastIndexOf(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int iMin = Math.min(i11, this.length - length);
        if (iMin < 0) {
            return -1;
        }
        if (length == 0) {
            return iMin;
        }
        char cCharAt = charSequence.charAt(0);
        if (cCharAt > 255) {
            return -1;
        }
        byte bC2b0 = c2b0(cCharAt);
        for (int i12 = this.offset + iMin; i12 >= 0; i12--) {
            if (this.value[i12] == bC2b0) {
                int i13 = 0;
                int i14 = i12;
                do {
                    i13++;
                    if (i13 >= length) {
                        break;
                    }
                    i14++;
                } while (b2c(this.value[i14]) == charSequence.charAt(i13));
                if (i13 == length) {
                    return i12 - this.offset;
                }
            }
        }
        return -1;
    }

    public char parseChar(int i11) {
        if (i11 + 1 < length()) {
            int i12 = i11 + this.offset;
            return (char) (b2c(this.value[i12 + 1]) | (b2c(this.value[i12]) << '\b'));
        }
        throw new IndexOutOfBoundsException("2 bytes required to convert to character. index " + i11 + " would go out of bounds.");
    }

    public double parseDouble(int i11, int i12) {
        return Double.parseDouble(toString(i11, i12));
    }

    public float parseFloat(int i11, int i12) {
        return Float.parseFloat(toString(i11, i12));
    }

    public int parseInt(int i11) {
        return parseInt(0, length(), i11);
    }

    public long parseLong(int i11) {
        return parseLong(0, length(), i11);
    }

    public short parseShort(int i11) {
        return parseShort(0, length(), i11);
    }

    public AsciiString[] split(char c11) {
        ArrayList arrayList = InternalThreadLocalMap.get().arrayList();
        int length = length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (charAt(i12) == c11) {
                if (i11 == i12) {
                    arrayList.add(EMPTY_STRING);
                } else {
                    arrayList.add(new AsciiString(this.value, arrayOffset() + i11, i12 - i11, false));
                }
                i11 = i12 + 1;
            }
        }
        if (i11 == 0) {
            arrayList.add(this);
        } else if (i11 != length) {
            arrayList.add(new AsciiString(this.value, arrayOffset() + i11, length - i11, false));
        } else {
            for (int size = arrayList.size() - 1; size >= 0 && ((AsciiString) arrayList.get(size)).isEmpty(); size--) {
                arrayList.remove(size);
            }
        }
        return (AsciiString[]) arrayList.toArray(new AsciiString[0]);
    }

    public boolean startsWith(CharSequence charSequence, int i11) {
        return regionMatches(i11, charSequence, 0, charSequence.length());
    }

    public AsciiString subSequence(int i11) {
        return subSequence(i11, length());
    }

    public byte[] toByteArray(int i11, int i12) {
        byte[] bArr = this.value;
        int i13 = this.offset;
        return Arrays.copyOfRange(bArr, i11 + i13, i12 + i13);
    }

    public char[] toCharArray(int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 == 0) {
            return EmptyArrays.EMPTY_CHARS;
        }
        if (!MathUtil.isOutOfBounds(i11, i13, length())) {
            char[] cArr = new char[i13];
            int iArrayOffset = i11 + arrayOffset();
            int i14 = 0;
            while (i14 < i13) {
                cArr[i14] = b2c(this.value[iArrayOffset]);
                i14++;
                iArrayOffset++;
            }
            return cArr;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= srcIdx + length(" + i13 + ") <= srcLen(" + length() + ')');
    }

    public AsciiString(byte[] bArr, int i11, int i12, boolean z11) {
        if (z11) {
            this.value = Arrays.copyOfRange(bArr, i11, i11 + i12);
            this.offset = 0;
        } else if (!MathUtil.isOutOfBounds(i11, i12, bArr.length)) {
            this.value = bArr;
            this.offset = i11;
        } else {
            throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= start + length(" + i12 + ") <= value.length(" + bArr.length + ')');
        }
        this.length = i12;
    }

    private static boolean contains(CharSequence charSequence, CharSequence charSequence2, CharEqualityComparator charEqualityComparator) {
        if (charSequence != null && charSequence2 != null && charSequence.length() >= charSequence2.length()) {
            if (charSequence2.length() == 0) {
                return true;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < charSequence.length(); i12++) {
                if (charEqualityComparator.equals(charSequence2.charAt(i11), charSequence.charAt(i12))) {
                    i11++;
                    if (i11 == charSequence2.length()) {
                        return true;
                    }
                } else {
                    if (charSequence.length() - i12 < charSequence2.length()) {
                        return false;
                    }
                    i11 = 0;
                }
            }
        }
        return false;
    }

    public int parseInt(int i11, int i12) {
        return parseInt(i11, i12, 10);
    }

    public long parseLong(int i11, int i12) {
        return parseLong(i11, i12, 10);
    }

    public short parseShort(int i11, int i12) {
        return parseShort(i11, i12, 10);
    }

    @Override // java.lang.CharSequence
    public AsciiString subSequence(int i11, int i12) {
        return subSequence(i11, i12, true);
    }

    public static int hashCode(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        if (charSequence instanceof AsciiString) {
            return charSequence.hashCode();
        }
        return PlatformDependent.hashCodeAscii(charSequence);
    }

    public int parseInt(int i11, int i12, int i13) {
        if (i13 < 2 || i13 > 36) {
            throw new NumberFormatException();
        }
        if (i11 != i12) {
            boolean z11 = byteAt(i11) == 45;
            if (z11) {
                int i14 = i11 + 1;
                if (i14 == i12) {
                    throw new NumberFormatException(subSequence(i11, i12, false).toString());
                }
                i11 = i14;
            }
            return parseInt(i11, i12, i13, z11);
        }
        throw new NumberFormatException();
    }

    public long parseLong(int i11, int i12, int i13) {
        if (i13 < 2 || i13 > 36) {
            throw new NumberFormatException();
        }
        if (i11 != i12) {
            boolean z11 = byteAt(i11) == 45;
            if (z11) {
                int i14 = i11 + 1;
                if (i14 == i12) {
                    throw new NumberFormatException(subSequence(i11, i12, false).toString());
                }
                i11 = i14;
            }
            return parseLong(i11, i12, i13, z11);
        }
        throw new NumberFormatException();
    }

    public short parseShort(int i11, int i12, int i13) {
        int i14 = parseInt(i11, i12, i13);
        short s11 = (short) i14;
        if (s11 == i14) {
            return s11;
        }
        throw new NumberFormatException(subSequence(i11, i12, false).toString());
    }

    public AsciiString subSequence(int i11, int i12, boolean z11) {
        int i13 = i12 - i11;
        if (!MathUtil.isOutOfBounds(i11, i13, length())) {
            if (i11 == 0 && i12 == length()) {
                return this;
            }
            if (i12 == i11) {
                return EMPTY_STRING;
            }
            return new AsciiString(this.value, i11 + this.offset, i13, z11);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= end (" + i12 + ") <= length(" + length() + ')');
    }

    public String toString(int i11) {
        return toString(i11, length());
    }

    public void copy(int i11, char[] cArr, int i12, int i13) {
        ObjectUtil.checkNotNull(cArr, "dst");
        if (!MathUtil.isOutOfBounds(i11, i13, length())) {
            int i14 = i13 + i12;
            int iArrayOffset = i11 + arrayOffset();
            while (i12 < i14) {
                cArr[i12] = b2c(this.value[iArrayOffset]);
                i12++;
                iArrayOffset++;
            }
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= srcIdx(" + i11 + ") <= srcIdx + length(" + i13 + ") <= srcLen(" + length() + ')');
    }

    public String toString(int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 == 0) {
            return "";
        }
        if (!MathUtil.isOutOfBounds(i11, i13, length())) {
            return new String(this.value, 0, i11 + this.offset, i13);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= srcIdx + length(" + i13 + ") <= srcLen(" + length() + ')');
    }

    public static boolean contentEquals(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).contentEquals(charSequence2);
        }
        if (charSequence2 instanceof AsciiString) {
            return ((AsciiString) charSequence2).contentEquals(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (charSequence.charAt(i11) != charSequence2.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    public boolean regionMatches(boolean z11, int i11, CharSequence charSequence, int i12, int i13) {
        if (!z11) {
            return regionMatches(i11, charSequence, i12, i13);
        }
        ObjectUtil.checkNotNull(charSequence, "string");
        int length = length();
        if (i11 < 0 || i13 > length - i11 || i12 < 0 || i13 > charSequence.length() - i12) {
            return false;
        }
        int iArrayOffset = i11 + arrayOffset();
        int i14 = i13 + iArrayOffset;
        while (iArrayOffset < i14) {
            int i15 = iArrayOffset + 1;
            char cB2c = b2c(this.value[iArrayOffset]);
            int i16 = i12 + 1;
            if (!equalsIgnoreCase(cB2c, charSequence.charAt(i12))) {
                return false;
            }
            i12 = i16;
            iArrayOffset = i15;
        }
        return true;
    }

    public static boolean contentEqualsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).contentEqualsIgnoreCase(charSequence2);
        }
        if (charSequence2 instanceof AsciiString) {
            return ((AsciiString) charSequence2).contentEqualsIgnoreCase(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!equalsIgnoreCase(charSequence.charAt(i11), charSequence2.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    private static byte toLowerCase(byte b11) {
        return isUpperCase(b11) ? (byte) (b11 + 32) : b11;
    }

    private static byte toUpperCase(byte b11) {
        return isLowerCase(b11) ? (byte) (b11 - 32) : b11;
    }

    private int parseInt(int i11, int i12, int i13, boolean z11) {
        int i14 = Integer.MIN_VALUE / i13;
        int i15 = i11;
        int i16 = 0;
        while (i15 < i12) {
            int i17 = i15 + 1;
            int iDigit = Character.digit((char) (this.value[i15 + this.offset] & 255), i13);
            if (iDigit == -1) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
            if (i14 > i16) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
            int i18 = (i16 * i13) - iDigit;
            if (i18 > i16) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
            i16 = i18;
            i15 = i17;
        }
        if (z11 || (i16 = -i16) >= 0) {
            return i16;
        }
        throw new NumberFormatException(subSequence(i11, i12, false).toString());
    }

    private long parseLong(int i11, int i12, int i13, boolean z11) {
        long j11 = i13;
        long j12 = Long.MIN_VALUE / j11;
        int i14 = i11;
        long j13 = 0;
        while (i14 < i12) {
            int i15 = i14 + 1;
            int iDigit = Character.digit((char) (this.value[i14 + this.offset] & 255), i13);
            if (iDigit == -1) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
            if (j12 > j13) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
            long j14 = (j13 * j11) - ((long) iDigit);
            if (j14 > j13) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
            j13 = j14;
            i14 = i15;
        }
        if (!z11) {
            j13 = -j13;
            if (j13 < 0) {
                throw new NumberFormatException(subSequence(i11, i12, false).toString());
            }
        }
        return j13;
    }

    public static char toLowerCase(char c11) {
        return isUpperCase(c11) ? (char) (c11 + ' ') : c11;
    }

    public AsciiString trim() {
        int iArrayOffset = arrayOffset();
        int iArrayOffset2 = (arrayOffset() + length()) - 1;
        while (iArrayOffset <= iArrayOffset2 && this.value[iArrayOffset] <= 32) {
            iArrayOffset++;
        }
        int i11 = iArrayOffset2;
        while (i11 >= iArrayOffset && this.value[i11] <= 32) {
            i11--;
        }
        return (iArrayOffset == 0 && i11 == iArrayOffset2) ? this : new AsciiString(this.value, iArrayOffset, (i11 - iArrayOffset) + 1, false);
    }

    public AsciiString(ByteBuffer byteBuffer) {
        this(byteBuffer, true);
    }

    public int indexOf(char c11, int i11) {
        if (c11 > 255) {
            return -1;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        byte bC2b0 = c2b0(c11);
        int i12 = this.offset;
        int i13 = this.length + i12;
        for (int i14 = i11 + i12; i14 < i13; i14++) {
            if (this.value[i14] == bC2b0) {
                return i14 - this.offset;
            }
        }
        return -1;
    }

    public AsciiString(ByteBuffer byteBuffer, boolean z11) {
        this(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), z11);
    }

    public static boolean regionMatches(CharSequence charSequence, boolean z11, int i11, CharSequence charSequence2, int i12, int i13) {
        if (charSequence == null || charSequence2 == null) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(z11, i11, (String) charSequence2, i12, i13);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).regionMatches(z11, i11, charSequence2, i12, i13);
        }
        return regionMatchesCharSequences(charSequence, i11, charSequence2, i12, i13, z11 ? GeneralCaseInsensitiveCharEqualityComparator.INSTANCE : DefaultCharEqualityComparator.INSTANCE);
    }

    public AsciiString(ByteBuffer byteBuffer, int i11, int i12, boolean z11) {
        if (!MathUtil.isOutOfBounds(i11, i12, byteBuffer.capacity())) {
            if (!byteBuffer.hasArray()) {
                byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i12);
                this.value = bArrAllocateUninitializedArray;
                int iPosition = byteBuffer.position();
                byteBuffer.get(bArrAllocateUninitializedArray, 0, i12);
                byteBuffer.position(iPosition);
                this.offset = 0;
            } else if (z11) {
                int iArrayOffset = byteBuffer.arrayOffset() + i11;
                this.value = Arrays.copyOfRange(byteBuffer.array(), iArrayOffset, iArrayOffset + i12);
                this.offset = 0;
            } else {
                this.value = byteBuffer.array();
                this.offset = i11;
            }
            this.length = i12;
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= start + length(" + i12 + ") <= value.capacity(" + byteBuffer.capacity() + ')');
    }

    public static int indexOf(CharSequence charSequence, char c11, int i11) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c11, i11);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).indexOf(c11, i11);
        }
        if (charSequence == null) {
            return -1;
        }
        int length = charSequence.length();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < length) {
            if (charSequence.charAt(i11) == c11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public AsciiString(char[] cArr) {
        this(cArr, 0, cArr.length);
    }

    public AsciiString(char[] cArr, int i11, int i12) {
        if (!MathUtil.isOutOfBounds(i11, i12, cArr.length)) {
            this.value = PlatformDependent.allocateUninitializedArray(i12);
            int i13 = 0;
            while (i13 < i12) {
                this.value[i13] = c2b(cArr[i11]);
                i13++;
                i11++;
            }
            this.offset = 0;
            this.length = i12;
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= start + length(" + i12 + ") <= value.length(" + cArr.length + ')');
    }

    public AsciiString(char[] cArr, Charset charset) {
        this(cArr, charset, 0, cArr.length);
    }

    public AsciiString(char[] cArr, Charset charset, int i11, int i12) {
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i11, i12);
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (charsetEncoderEncoder.maxBytesPerChar() * i12));
        charsetEncoderEncoder.encode(charBufferWrap, byteBufferAllocate, true);
        int iArrayOffset = byteBufferAllocate.arrayOffset();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferAllocate.array(), iArrayOffset, byteBufferAllocate.position() + iArrayOffset);
        this.value = bArrCopyOfRange;
        this.offset = 0;
        this.length = bArrCopyOfRange.length;
    }

    public AsciiString(CharSequence charSequence) {
        this(charSequence, 0, charSequence.length());
    }

    public AsciiString(CharSequence charSequence, int i11, int i12) {
        if (!MathUtil.isOutOfBounds(i11, i12, charSequence.length())) {
            this.value = PlatformDependent.allocateUninitializedArray(i12);
            int i13 = 0;
            while (i13 < i12) {
                this.value[i13] = c2b(charSequence.charAt(i11));
                i13++;
                i11++;
            }
            this.offset = 0;
            this.length = i12;
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= start + length(" + i12 + ") <= value.length(" + charSequence.length() + ')');
    }

    public AsciiString(CharSequence charSequence, Charset charset) {
        this(charSequence, charset, 0, charSequence.length());
    }

    public AsciiString(CharSequence charSequence, Charset charset, int i11, int i12) {
        CharBuffer charBufferWrap = CharBuffer.wrap(charSequence, i11, i11 + i12);
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (charsetEncoderEncoder.maxBytesPerChar() * i12));
        charsetEncoderEncoder.encode(charBufferWrap, byteBufferAllocate, true);
        int iArrayOffset = byteBufferAllocate.arrayOffset();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferAllocate.array(), iArrayOffset, byteBufferAllocate.position() + iArrayOffset);
        this.value = bArrCopyOfRange;
        this.offset = 0;
        this.length = bArrCopyOfRange.length;
    }
}

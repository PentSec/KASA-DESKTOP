package org.apache.commons.lang3.text;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class StrBuilder implements CharSequence, Appendable, Serializable {
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643L;
    protected char[] buffer;
    private String newLine;
    private String nullText;
    protected int size;

    class b extends org.apache.commons.lang3.text.c {
        b() {
        }

        @Override // org.apache.commons.lang3.text.c
        protected List<String> G(char[] cArr, int i11, int i12) {
            if (cArr != null) {
                return super.G(cArr, i11, i12);
            }
            StrBuilder strBuilder = StrBuilder.this;
            return super.G(strBuilder.buffer, 0, strBuilder.size());
        }
    }

    class c extends Writer {
        c() {
        }

        @Override // java.io.Writer
        public void write(int i11) {
            StrBuilder.this.append((char) i11);
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            StrBuilder.this.append(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) {
            StrBuilder.this.append(cArr, i11, i12);
        }

        @Override // java.io.Writer
        public void write(String str) {
            StrBuilder.this.append(str);
        }

        @Override // java.io.Writer
        public void write(String str, int i11, int i12) {
            StrBuilder.this.append(str, i11, i12);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }

    public StrBuilder() {
        this(32);
    }

    private void deleteImpl(int i11, int i12, int i13) {
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i12, cArr, i11, this.size - i12);
        this.size -= i13;
    }

    private void replaceImpl(int i11, int i12, int i13, String str, int i14) {
        int i15 = (this.size - i13) + i14;
        if (i14 != i13) {
            ensureCapacity(i15);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i12, cArr, i11 + i14, this.size - i12);
            this.size = i15;
        }
        if (i14 > 0) {
            str.getChars(0, i14, this.buffer, i11);
        }
    }

    public <T> StrBuilder appendAll(T... tArr) {
        if (tArr != null && tArr.length > 0) {
            for (T t11 : tArr) {
                append(t11);
            }
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadLeft(Object obj, int i11, char c11) {
        if (i11 > 0) {
            ensureCapacity(this.size + i11);
            String nullText = obj == null ? getNullText() : obj.toString();
            if (nullText == null) {
                nullText = "";
            }
            int length = nullText.length();
            if (length >= i11) {
                nullText.getChars(length - i11, length, this.buffer, this.size);
            } else {
                int i12 = i11 - length;
                for (int i13 = 0; i13 < i12; i13++) {
                    this.buffer[this.size + i13] = c11;
                }
                nullText.getChars(0, length, this.buffer, this.size + i12);
            }
            this.size += i11;
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadRight(Object obj, int i11, char c11) {
        if (i11 > 0) {
            ensureCapacity(this.size + i11);
            String nullText = obj == null ? getNullText() : obj.toString();
            if (nullText == null) {
                nullText = "";
            }
            int length = nullText.length();
            if (length >= i11) {
                nullText.getChars(0, i11, this.buffer, this.size);
            } else {
                int i12 = i11 - length;
                nullText.getChars(0, length, this.buffer, this.size);
                for (int i13 = 0; i13 < i12; i13++) {
                    this.buffer[this.size + length + i13] = c11;
                }
            }
            this.size += i11;
        }
        return this;
    }

    public StrBuilder appendNewLine() {
        String str = this.newLine;
        if (str != null) {
            return append(str);
        }
        append(System.lineSeparator());
        return this;
    }

    public StrBuilder appendNull() {
        String str = this.nullText;
        return str == null ? this : append(str);
    }

    public StrBuilder appendPadding(int i11, char c11) {
        if (i11 >= 0) {
            ensureCapacity(this.size + i11);
            for (int i12 = 0; i12 < i11; i12++) {
                char[] cArr = this.buffer;
                int i13 = this.size;
                this.size = i13 + 1;
                cArr[i13] = c11;
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(String str) {
        return appendSeparator(str, (String) null);
    }

    public void appendTo(Appendable appendable) throws IOException {
        if (appendable instanceof Writer) {
            ((Writer) appendable).write(this.buffer, 0, this.size);
            return;
        }
        if (appendable instanceof StringBuilder) {
            ((StringBuilder) appendable).append(this.buffer, 0, this.size);
            return;
        }
        if (appendable instanceof StringBuffer) {
            ((StringBuffer) appendable).append(this.buffer, 0, this.size);
        } else if (appendable instanceof CharBuffer) {
            ((CharBuffer) appendable).put(this.buffer, 0, this.size);
        } else {
            appendable.append(this);
        }
    }

    public StrBuilder appendWithSeparators(Object[] objArr, String str) {
        if (objArr != null && objArr.length > 0) {
            String string = Objects.toString(str, "");
            append(objArr[0]);
            for (int i11 = 1; i11 < objArr.length; i11++) {
                append(string);
                append(objArr[i11]);
            }
        }
        return this;
    }

    public StrBuilder appendln(Object obj) {
        return append(obj).appendNewLine();
    }

    public Reader asReader() {
        return new a();
    }

    public org.apache.commons.lang3.text.c asTokenizer() {
        return new b();
    }

    public Writer asWriter() {
        return new c();
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i11) {
        if (i11 < 0 || i11 >= length()) {
            throw new StringIndexOutOfBoundsException(i11);
        }
        return this.buffer[i11];
    }

    public StrBuilder clear() {
        this.size = 0;
        return this;
    }

    public boolean contains(char c11) {
        char[] cArr = this.buffer;
        for (int i11 = 0; i11 < this.size; i11++) {
            if (cArr[i11] == c11) {
                return true;
            }
        }
        return false;
    }

    public StrBuilder delete(int i11, int i12) {
        int iValidateRange = validateRange(i11, i12);
        int i13 = iValidateRange - i11;
        if (i13 > 0) {
            deleteImpl(i11, iValidateRange, i13);
        }
        return this;
    }

    public StrBuilder deleteAll(char c11) {
        int i11 = 0;
        while (i11 < this.size) {
            if (this.buffer[i11] == c11) {
                int i12 = i11;
                do {
                    i12++;
                    if (i12 >= this.size) {
                        break;
                    }
                } while (this.buffer[i12] == c11);
                int i13 = i12 - i11;
                deleteImpl(i11, i12, i13);
                i11 = i12 - i13;
            }
            i11++;
        }
        return this;
    }

    public StrBuilder deleteCharAt(int i11) {
        if (i11 < 0 || i11 >= this.size) {
            throw new StringIndexOutOfBoundsException(i11);
        }
        deleteImpl(i11, i11 + 1, 1);
        return this;
    }

    public StrBuilder deleteFirst(char c11) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.size) {
                break;
            }
            if (this.buffer[i11] == c11) {
                deleteImpl(i11, i11 + 1, 1);
                break;
            }
            i11++;
        }
        return this;
    }

    public boolean endsWith(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        int i11 = this.size;
        if (length > i11) {
            return false;
        }
        int i12 = i11 - length;
        int i13 = 0;
        while (i13 < length) {
            if (this.buffer[i12] != str.charAt(i13)) {
                return false;
            }
            i13++;
            i12++;
        }
        return true;
    }

    public StrBuilder ensureCapacity(int i11) {
        char[] cArr = this.buffer;
        if (i11 > cArr.length) {
            char[] cArr2 = new char[i11 * 2];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
        }
        return this;
    }

    public boolean equals(StrBuilder strBuilder) {
        int i11;
        if (this == strBuilder) {
            return true;
        }
        if (strBuilder == null || (i11 = this.size) != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (cArr[i12] != cArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    public boolean equalsIgnoreCase(StrBuilder strBuilder) {
        if (this == strBuilder) {
            return true;
        }
        int i11 = this.size;
        if (i11 != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            char c11 = cArr[i12];
            char c12 = cArr2[i12];
            if (c11 != c12 && Character.toUpperCase(c11) != Character.toUpperCase(c12)) {
                return false;
            }
        }
        return true;
    }

    public char[] getChars(char[] cArr) {
        int length = length();
        if (cArr == null || cArr.length < length) {
            cArr = new char[length];
        }
        System.arraycopy(this.buffer, 0, cArr, 0, length);
        return cArr;
    }

    public String getNewLineText() {
        return this.newLine;
    }

    public String getNullText() {
        return this.nullText;
    }

    public int hashCode() {
        char[] cArr = this.buffer;
        int i11 = 0;
        for (int i12 = this.size - 1; i12 >= 0; i12--) {
            i11 = (i11 * 31) + cArr[i12];
        }
        return i11;
    }

    public int indexOf(char c11) {
        return indexOf(c11, 0);
    }

    public StrBuilder insert(int i11, Object obj) {
        return obj == null ? insert(i11, this.nullText) : insert(i11, obj.toString());
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(char c11) {
        return lastIndexOf(c11, this.size - 1);
    }

    public String leftString(int i11) {
        if (i11 <= 0) {
            return "";
        }
        int i12 = this.size;
        return i11 >= i12 ? new String(this.buffer, 0, i12) : new String(this.buffer, 0, i11);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.size;
    }

    public String midString(int i11, int i12) {
        int i13;
        if (i11 < 0) {
            i11 = 0;
        }
        return (i12 <= 0 || i11 >= (i13 = this.size)) ? "" : i13 <= i11 + i12 ? new String(this.buffer, i11, i13 - i11) : new String(this.buffer, i11, i12);
    }

    public StrBuilder minimizeCapacity() {
        if (this.buffer.length > length()) {
            char[] cArr = this.buffer;
            char[] cArr2 = new char[length()];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
        }
        return this;
    }

    public int readFrom(Readable readable) throws IOException {
        int i11 = this.size;
        if (readable instanceof Reader) {
            Reader reader = (Reader) readable;
            ensureCapacity(i11 + 1);
            while (true) {
                char[] cArr = this.buffer;
                int i12 = this.size;
                int i13 = reader.read(cArr, i12, cArr.length - i12);
                if (i13 == -1) {
                    break;
                }
                int i14 = this.size + i13;
                this.size = i14;
                ensureCapacity(i14 + 1);
            }
        } else if (readable instanceof CharBuffer) {
            CharBuffer charBuffer = (CharBuffer) readable;
            int iRemaining = charBuffer.remaining();
            ensureCapacity(this.size + iRemaining);
            charBuffer.get(this.buffer, this.size, iRemaining);
            this.size += iRemaining;
        } else {
            while (true) {
                ensureCapacity(this.size + 1);
                char[] cArr2 = this.buffer;
                int i15 = this.size;
                int i16 = readable.read(CharBuffer.wrap(cArr2, i15, cArr2.length - i15));
                if (i16 == -1) {
                    break;
                }
                this.size += i16;
            }
        }
        return this.size - i11;
    }

    public StrBuilder replace(int i11, int i12, String str) {
        int iValidateRange = validateRange(i11, i12);
        replaceImpl(i11, iValidateRange, iValidateRange - i11, str, str == null ? 0 : str.length());
        return this;
    }

    public StrBuilder replaceAll(char c11, char c12) {
        if (c11 != c12) {
            for (int i11 = 0; i11 < this.size; i11++) {
                char[] cArr = this.buffer;
                if (cArr[i11] == c11) {
                    cArr[i11] = c12;
                }
            }
        }
        return this;
    }

    public StrBuilder replaceFirst(char c11, char c12) {
        if (c11 != c12) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.size) {
                    break;
                }
                char[] cArr = this.buffer;
                if (cArr[i11] == c11) {
                    cArr[i11] = c12;
                    break;
                }
                i11++;
            }
        }
        return this;
    }

    public StrBuilder reverse() {
        int i11 = this.size;
        if (i11 == 0) {
            return this;
        }
        int i12 = i11 / 2;
        char[] cArr = this.buffer;
        int i13 = i11 - 1;
        int i14 = 0;
        while (i14 < i12) {
            char c11 = cArr[i14];
            cArr[i14] = cArr[i13];
            cArr[i13] = c11;
            i14++;
            i13--;
        }
        return this;
    }

    public String rightString(int i11) {
        if (i11 <= 0) {
            return "";
        }
        int i12 = this.size;
        return i11 >= i12 ? new String(this.buffer, 0, i12) : new String(this.buffer, i12 - i11, i11);
    }

    public StrBuilder setCharAt(int i11, char c11) {
        if (i11 < 0 || i11 >= length()) {
            throw new StringIndexOutOfBoundsException(i11);
        }
        this.buffer[i11] = c11;
        return this;
    }

    public StrBuilder setLength(int i11) {
        if (i11 < 0) {
            throw new StringIndexOutOfBoundsException(i11);
        }
        int i12 = this.size;
        if (i11 < i12) {
            this.size = i11;
        } else if (i11 > i12) {
            ensureCapacity(i11);
            this.size = i11;
            for (int i13 = this.size; i13 < i11; i13++) {
                this.buffer[i13] = 0;
            }
        }
        return this;
    }

    public StrBuilder setNewLineText(String str) {
        this.newLine = str;
        return this;
    }

    public StrBuilder setNullText(String str) {
        if (str != null && str.isEmpty()) {
            str = null;
        }
        this.nullText = str;
        return this;
    }

    public int size() {
        return this.size;
    }

    public boolean startsWith(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        if (length > this.size) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (this.buffer[i11] != str.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i11, int i12) {
        if (i11 < 0) {
            throw new StringIndexOutOfBoundsException(i11);
        }
        if (i12 > this.size) {
            throw new StringIndexOutOfBoundsException(i12);
        }
        if (i11 <= i12) {
            return substring(i11, i12);
        }
        throw new StringIndexOutOfBoundsException(i12 - i11);
    }

    public String substring(int i11) {
        return substring(i11, this.size);
    }

    public char[] toCharArray() {
        int i11 = this.size;
        if (i11 == 0) {
            return org.apache.commons.lang3.a.f84730r;
        }
        char[] cArr = new char[i11];
        System.arraycopy(this.buffer, 0, cArr, 0, i11);
        return cArr;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.buffer, 0, this.size);
    }

    public StringBuffer toStringBuffer() {
        StringBuffer stringBuffer = new StringBuffer(this.size);
        stringBuffer.append(this.buffer, 0, this.size);
        return stringBuffer;
    }

    public StringBuilder toStringBuilder() {
        StringBuilder sb2 = new StringBuilder(this.size);
        sb2.append(this.buffer, 0, this.size);
        return sb2;
    }

    public StrBuilder trim() {
        int i11 = this.size;
        if (i11 == 0) {
            return this;
        }
        char[] cArr = this.buffer;
        int i12 = 0;
        while (i12 < i11 && cArr[i12] <= ' ') {
            i12++;
        }
        while (i12 < i11 && cArr[i11 - 1] <= ' ') {
            i11--;
        }
        int i13 = this.size;
        if (i11 < i13) {
            delete(i11, i13);
        }
        if (i12 > 0) {
            delete(0, i12);
        }
        return this;
    }

    protected void validateIndex(int i11) {
        if (i11 < 0 || i11 > this.size) {
            throw new StringIndexOutOfBoundsException(i11);
        }
    }

    protected int validateRange(int i11, int i12) {
        if (i11 < 0) {
            throw new StringIndexOutOfBoundsException(i11);
        }
        int i13 = this.size;
        if (i12 > i13) {
            i12 = i13;
        }
        if (i11 <= i12) {
            return i12;
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    class a extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f84774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84775b;

        a() {
        }

        @Override // java.io.Reader
        public void mark(int i11) {
            this.f84775b = this.f84774a;
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.Reader
        public int read() {
            if (!ready()) {
                return -1;
            }
            StrBuilder strBuilder = StrBuilder.this;
            int i11 = this.f84774a;
            this.f84774a = i11 + 1;
            return strBuilder.charAt(i11);
        }

        @Override // java.io.Reader
        public boolean ready() {
            return this.f84774a < StrBuilder.this.size();
        }

        @Override // java.io.Reader
        public void reset() {
            this.f84774a = this.f84775b;
        }

        @Override // java.io.Reader
        public long skip(long j11) {
            if (((long) this.f84774a) + j11 > StrBuilder.this.size()) {
                j11 = StrBuilder.this.size() - this.f84774a;
            }
            if (j11 < 0) {
                return 0L;
            }
            this.f84774a = (int) (((long) this.f84774a) + j11);
            return j11;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i11, int i12) {
            int i13;
            if (i11 < 0 || i12 < 0 || i11 > cArr.length || (i13 = i11 + i12) > cArr.length || i13 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i12 == 0) {
                return 0;
            }
            if (this.f84774a >= StrBuilder.this.size()) {
                return -1;
            }
            if (this.f84774a + i12 > StrBuilder.this.size()) {
                i12 = StrBuilder.this.size() - this.f84774a;
            }
            StrBuilder strBuilder = StrBuilder.this;
            int i14 = this.f84774a;
            strBuilder.getChars(i14, i14 + i12, cArr, i11);
            this.f84774a += i12;
            return i12;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public StrBuilder(int i11) {
        this.buffer = new char[i11 <= 0 ? 32 : i11];
    }

    public StrBuilder appendSeparator(String str, String str2) {
        if (isEmpty()) {
            str = str2;
        }
        if (str != null) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(String str) {
        return append(str).appendNewLine();
    }

    public String build() {
        return toString();
    }

    public int indexOf(char c11, int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        if (i11 >= this.size) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (i11 < this.size) {
            if (cArr[i11] == c11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public int lastIndexOf(char c11, int i11) {
        int i12 = this.size;
        if (i11 >= i12) {
            i11 = i12 - 1;
        }
        if (i11 < 0) {
            return -1;
        }
        while (i11 >= 0) {
            if (this.buffer[i11] == c11) {
                return i11;
            }
            i11--;
        }
        return -1;
    }

    public String substring(int i11, int i12) {
        return new String(this.buffer, i11, validateRange(i11, i12) - i11);
    }

    public StrBuilder appendln(String str, int i11, int i12) {
        return append(str, i11, i12).appendNewLine();
    }

    public StrBuilder insert(int i11, String str) {
        int length;
        validateIndex(i11);
        if (str == null) {
            str = this.nullText;
        }
        if (str != null && (length = str.length()) > 0) {
            int i12 = this.size + length;
            ensureCapacity(i12);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i11, cArr, i11 + length, this.size - i11);
            this.size = i12;
            str.getChars(0, length, this.buffer, i11);
        }
        return this;
    }

    public StrBuilder(String str) {
        if (str == null) {
            this.buffer = new char[32];
        } else {
            this.buffer = new char[str.length() + 32];
            append(str);
        }
    }

    public StrBuilder append(Object obj) {
        if (obj == null) {
            return appendNull();
        }
        if (obj instanceof CharSequence) {
            return append((CharSequence) obj);
        }
        return append(obj.toString());
    }

    public StrBuilder appendAll(Iterable<?> iterable) {
        if (iterable != null) {
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                append(it.next());
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c11) {
        if (size() > 0) {
            append(c11);
        }
        return this;
    }

    public StrBuilder appendln(String str, Object... objArr) {
        return append(str, objArr).appendNewLine();
    }

    public boolean contains(String str) {
        return indexOf(str, 0) >= 0;
    }

    public StrBuilder deleteFirst(String str) {
        int iIndexOf;
        int length = str == null ? 0 : str.length();
        if (length > 0 && (iIndexOf = indexOf(str, 0)) >= 0) {
            deleteImpl(iIndexOf, iIndexOf + length, length);
        }
        return this;
    }

    public int lastIndexOf(String str) {
        return lastIndexOf(str, this.size - 1);
    }

    public StrBuilder replace(org.apache.commons.lang3.text.b bVar, String str, int i11, int i12, int i13) {
        return replaceImpl(bVar, str, i11, validateRange(i11, i12), i13);
    }

    public StrBuilder replaceAll(String str, String str2) {
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int length2 = str2 == null ? 0 : str2.length();
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                replaceImpl(iIndexOf, iIndexOf + length, length, str2, length2);
                iIndexOf = indexOf(str, iIndexOf + length2);
            }
        }
        return this;
    }

    public StrBuilder replaceFirst(String str, String str2) {
        int iIndexOf;
        int length = str == null ? 0 : str.length();
        if (length > 0 && (iIndexOf = indexOf(str, 0)) >= 0) {
            replaceImpl(iIndexOf, iIndexOf + length, length, str2, str2 != null ? str2.length() : 0);
        }
        return this;
    }

    public StrBuilder appendln(StringBuffer stringBuffer) {
        return append(stringBuffer).appendNewLine();
    }

    public boolean contains(org.apache.commons.lang3.text.b bVar) {
        return indexOf(bVar, 0) >= 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof StrBuilder) && equals((StrBuilder) obj);
    }

    public void getChars(int i11, int i12, char[] cArr, int i13) {
        if (i11 >= 0) {
            if (i12 < 0 || i12 > length()) {
                throw new StringIndexOutOfBoundsException(i12);
            }
            if (i11 <= i12) {
                System.arraycopy(this.buffer, i11, cArr, i13, i12 - i11);
                return;
            }
            throw new StringIndexOutOfBoundsException("end < start");
        }
        throw new StringIndexOutOfBoundsException(i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0036, code lost:
    
        r9 = r9 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int lastIndexOf(java.lang.String r8, int r9) {
        /*
            r7 = this;
            int r0 = r7.size
            r1 = 1
            if (r9 < r0) goto L7
            int r9 = r0 + (-1)
        L7:
            r0 = -1
            if (r8 == 0) goto L40
            if (r9 >= 0) goto Ld
            goto L40
        Ld:
            int r2 = r8.length()
            if (r2 <= 0) goto L3d
            int r3 = r7.size
            if (r2 > r3) goto L3d
            r3 = 0
            if (r2 != r1) goto L23
            char r8 = r8.charAt(r3)
            int r8 = r7.lastIndexOf(r8, r9)
            return r8
        L23:
            int r9 = r9 - r2
            int r9 = r9 + r1
        L25:
            if (r9 < 0) goto L40
            r1 = r3
        L28:
            if (r1 >= r2) goto L3c
            char r4 = r8.charAt(r1)
            char[] r5 = r7.buffer
            int r6 = r9 + r1
            char r5 = r5[r6]
            if (r4 == r5) goto L39
            int r9 = r9 + (-1)
            goto L25
        L39:
            int r1 = r1 + 1
            goto L28
        L3c:
            return r9
        L3d:
            if (r2 != 0) goto L40
            return r9
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.StrBuilder.lastIndexOf(java.lang.String, int):int");
    }

    public char[] toCharArray(int i11, int i12) {
        int iValidateRange = validateRange(i11, i12) - i11;
        if (iValidateRange == 0) {
            return org.apache.commons.lang3.a.f84730r;
        }
        char[] cArr = new char[iValidateRange];
        System.arraycopy(this.buffer, i11, cArr, 0, iValidateRange);
        return cArr;
    }

    private StrBuilder replaceImpl(org.apache.commons.lang3.text.b bVar, String str, int i11, int i12, int i13) {
        if (bVar != null && this.size != 0) {
            int length = str == null ? 0 : str.length();
            int i14 = i11;
            while (i14 < i12 && i13 != 0) {
                int iD = bVar.d(this.buffer, i14, i11, i12);
                if (iD > 0) {
                    replaceImpl(i14, i14 + iD, iD, str, length);
                    i12 = (i12 - iD) + length;
                    i14 = (i14 + length) - 1;
                    if (i13 > 0) {
                        i13--;
                    }
                }
                i14++;
            }
        }
        return this;
    }

    public StrBuilder appendAll(Iterator<?> it) {
        if (it != null) {
            while (it.hasNext()) {
                append(it.next());
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c11, char c12) {
        if (size() > 0) {
            append(c11);
        } else {
            append(c12);
        }
        return this;
    }

    public StrBuilder appendln(StringBuilder sb2) {
        return append(sb2).appendNewLine();
    }

    public StrBuilder deleteAll(String str) {
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                deleteImpl(iIndexOf, iIndexOf + length, length);
                iIndexOf = indexOf(str, iIndexOf);
            }
        }
        return this;
    }

    public int indexOf(String str) {
        return indexOf(str, 0);
    }

    public StrBuilder appendWithSeparators(Iterable<?> iterable, String str) {
        if (iterable != null) {
            String string = Objects.toString(str, "");
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                append(it.next());
                if (it.hasNext()) {
                    append(string);
                }
            }
        }
        return this;
    }

    public StrBuilder appendln(StringBuilder sb2, int i11, int i12) {
        return append(sb2, i11, i12).appendNewLine();
    }

    public StrBuilder deleteFirst(org.apache.commons.lang3.text.b bVar) {
        return replace(bVar, null, 0, this.size, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        r10 = r10 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int indexOf(java.lang.String r9, int r10) {
        /*
            r8 = this;
            r0 = 0
            if (r10 >= 0) goto L4
            r10 = r0
        L4:
            r1 = -1
            if (r9 == 0) goto L3e
            int r2 = r8.size
            if (r10 < r2) goto Lc
            goto L3e
        Lc:
            int r2 = r9.length()
            r3 = 1
            if (r2 != r3) goto L1c
            char r9 = r9.charAt(r0)
            int r9 = r8.indexOf(r9, r10)
            return r9
        L1c:
            if (r2 != 0) goto L1f
            return r10
        L1f:
            int r4 = r8.size
            if (r2 <= r4) goto L24
            return r1
        L24:
            char[] r5 = r8.buffer
            int r4 = r4 - r2
            int r4 = r4 + r3
        L28:
            if (r10 >= r4) goto L3e
            r3 = r0
        L2b:
            if (r3 >= r2) goto L3d
            char r6 = r9.charAt(r3)
            int r7 = r10 + r3
            char r7 = r5[r7]
            if (r6 == r7) goto L3a
            int r10 = r10 + 1
            goto L28
        L3a:
            int r3 = r3 + 1
            goto L2b
        L3d:
            return r10
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.StrBuilder.indexOf(java.lang.String, int):int");
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence charSequence) {
        if (charSequence == null) {
            return appendNull();
        }
        if (charSequence instanceof StrBuilder) {
            return append((StrBuilder) charSequence);
        }
        if (charSequence instanceof StringBuilder) {
            return append((StringBuilder) charSequence);
        }
        if (charSequence instanceof StringBuffer) {
            return append((StringBuffer) charSequence);
        }
        if (charSequence instanceof CharBuffer) {
            return append((CharBuffer) charSequence);
        }
        return append(charSequence.toString());
    }

    public StrBuilder appendFixedWidthPadLeft(int i11, int i12, char c11) {
        return appendFixedWidthPadLeft(String.valueOf(i11), i12, c11);
    }

    public StrBuilder appendFixedWidthPadRight(int i11, int i12, char c11) {
        return appendFixedWidthPadRight(String.valueOf(i11), i12, c11);
    }

    public StrBuilder appendln(StringBuffer stringBuffer, int i11, int i12) {
        return append(stringBuffer, i11, i12).appendNewLine();
    }

    public StrBuilder replaceFirst(org.apache.commons.lang3.text.b bVar, String str) {
        return replace(bVar, str, 0, this.size, 1);
    }

    public StrBuilder appendSeparator(String str, int i11) {
        if (str != null && i11 > 0) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(StrBuilder strBuilder) {
        return append(strBuilder).appendNewLine();
    }

    public StrBuilder replaceAll(org.apache.commons.lang3.text.b bVar, String str) {
        return replace(bVar, str, 0, this.size, -1);
    }

    public StrBuilder appendSeparator(char c11, int i11) {
        if (i11 > 0) {
            append(c11);
        }
        return this;
    }

    public StrBuilder appendln(StrBuilder strBuilder, int i11, int i12) {
        return append(strBuilder, i11, i12).appendNewLine();
    }

    public StrBuilder deleteAll(org.apache.commons.lang3.text.b bVar) {
        return replace(bVar, null, 0, this.size, -1);
    }

    public int lastIndexOf(org.apache.commons.lang3.text.b bVar) {
        return lastIndexOf(bVar, this.size);
    }

    public StrBuilder appendln(char[] cArr) {
        return append(cArr).appendNewLine();
    }

    public StrBuilder insert(int i11, char[] cArr) {
        validateIndex(i11);
        if (cArr == null) {
            return insert(i11, this.nullText);
        }
        int length = cArr.length;
        if (length > 0) {
            ensureCapacity(this.size + length);
            char[] cArr2 = this.buffer;
            System.arraycopy(cArr2, i11, cArr2, i11 + length, this.size - i11);
            System.arraycopy(cArr, 0, this.buffer, i11, length);
            this.size += length;
        }
        return this;
    }

    public int lastIndexOf(org.apache.commons.lang3.text.b bVar, int i11) {
        int i12 = this.size;
        if (i11 >= i12) {
            i11 = i12 - 1;
        }
        if (bVar != null && i11 >= 0) {
            char[] cArr = this.buffer;
            int i13 = i11 + 1;
            while (i11 >= 0) {
                if (bVar.d(cArr, i11, 0, i13) > 0) {
                    return i11;
                }
                i11--;
            }
        }
        return -1;
    }

    public StrBuilder appendln(char[] cArr, int i11, int i12) {
        return append(cArr, i11, i12).appendNewLine();
    }

    public StrBuilder appendWithSeparators(Iterator<?> it, String str) {
        if (it != null) {
            String string = Objects.toString(str, "");
            while (it.hasNext()) {
                append(it.next());
                if (it.hasNext()) {
                    append(string);
                }
            }
        }
        return this;
    }

    public StrBuilder appendln(boolean z11) {
        return append(z11).appendNewLine();
    }

    public int indexOf(org.apache.commons.lang3.text.b bVar) {
        return indexOf(bVar, 0);
    }

    public StrBuilder appendln(char c11) {
        return append(c11).appendNewLine();
    }

    public int indexOf(org.apache.commons.lang3.text.b bVar, int i11) {
        int i12;
        if (i11 < 0) {
            i11 = 0;
        }
        if (bVar != null && i11 < (i12 = this.size)) {
            char[] cArr = this.buffer;
            for (int i13 = i11; i13 < i12; i13++) {
                if (bVar.d(cArr, i13, i11, i12) > 0) {
                    return i13;
                }
            }
        }
        return -1;
    }

    public StrBuilder appendln(int i11) {
        return append(i11).appendNewLine();
    }

    public StrBuilder appendln(long j11) {
        return append(j11).appendNewLine();
    }

    public StrBuilder appendln(float f11) {
        return append(f11).appendNewLine();
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence charSequence, int i11, int i12) {
        if (charSequence == null) {
            return appendNull();
        }
        return append(charSequence.toString(), i11, i12);
    }

    public StrBuilder appendln(double d11) {
        return append(d11).appendNewLine();
    }

    public StrBuilder insert(int i11, char[] cArr, int i12, int i13) {
        validateIndex(i11);
        if (cArr == null) {
            return insert(i11, this.nullText);
        }
        if (i12 >= 0 && i12 <= cArr.length) {
            if (i13 < 0 || i12 + i13 > cArr.length) {
                throw new StringIndexOutOfBoundsException("Invalid length: " + i13);
            }
            if (i13 > 0) {
                ensureCapacity(this.size + i13);
                char[] cArr2 = this.buffer;
                System.arraycopy(cArr2, i11, cArr2, i11 + i13, this.size - i11);
                System.arraycopy(cArr, i12, this.buffer, i11, i13);
                this.size += i13;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("Invalid offset: " + i12);
    }

    public StrBuilder append(String str) {
        if (str == null) {
            return appendNull();
        }
        int length = str.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            str.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(String str, int i11, int i12) {
        int i13;
        if (str == null) {
            return appendNull();
        }
        if (i11 >= 0 && i11 <= str.length()) {
            if (i12 < 0 || (i13 = i11 + i12) > str.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i12 > 0) {
                int length = length();
                ensureCapacity(length + i12);
                str.getChars(i11, i13, this.buffer, length);
                this.size += i12;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder insert(int i11, boolean z11) {
        validateIndex(i11);
        if (z11) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i11, cArr, i11 + 4, this.size - i11);
            char[] cArr2 = this.buffer;
            int i12 = i11 + 1;
            cArr2[i11] = 't';
            int i13 = i12 + 1;
            cArr2[i12] = 'r';
            cArr2[i13] = 'u';
            cArr2[i13 + 1] = 'e';
            this.size += 4;
        } else {
            ensureCapacity(this.size + 5);
            char[] cArr3 = this.buffer;
            System.arraycopy(cArr3, i11, cArr3, i11 + 5, this.size - i11);
            char[] cArr4 = this.buffer;
            int i14 = i11 + 1;
            cArr4[i11] = 'f';
            int i15 = i14 + 1;
            cArr4[i14] = 'a';
            int i16 = i15 + 1;
            cArr4[i15] = 'l';
            cArr4[i16] = 's';
            cArr4[i16 + 1] = 'e';
            this.size += 5;
        }
        return this;
    }

    public StrBuilder append(String str, Object... objArr) {
        return append(String.format(str, objArr));
    }

    public StrBuilder append(CharBuffer charBuffer) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            int length = length();
            ensureCapacity(length + iRemaining);
            System.arraycopy(charBuffer.array(), charBuffer.arrayOffset() + charBuffer.position(), this.buffer, length, iRemaining);
            this.size += iRemaining;
        } else {
            append(charBuffer.toString());
        }
        return this;
    }

    public StrBuilder append(CharBuffer charBuffer, int i11, int i12) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            if (i11 < 0 || i11 > iRemaining) {
                throw new StringIndexOutOfBoundsException("startIndex must be valid");
            }
            if (i12 >= 0 && i11 + i12 <= iRemaining) {
                int length = length();
                ensureCapacity(length + i12);
                System.arraycopy(charBuffer.array(), charBuffer.arrayOffset() + charBuffer.position() + i11, this.buffer, length, i12);
                this.size += i12;
            } else {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
        } else {
            append(charBuffer.toString(), i11, i12);
        }
        return this;
    }

    public StrBuilder insert(int i11, char c11) {
        validateIndex(i11);
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i11, cArr, i11 + 1, this.size - i11);
        this.buffer[i11] = c11;
        this.size++;
        return this;
    }

    public StrBuilder insert(int i11, int i12) {
        return insert(i11, String.valueOf(i12));
    }

    public StrBuilder insert(int i11, long j11) {
        return insert(i11, String.valueOf(j11));
    }

    public StrBuilder insert(int i11, float f11) {
        return insert(i11, String.valueOf(f11));
    }

    public StrBuilder insert(int i11, double d11) {
        return insert(i11, String.valueOf(d11));
    }

    public StrBuilder append(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return appendNull();
        }
        int length = stringBuffer.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            stringBuffer.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StringBuffer stringBuffer, int i11, int i12) {
        int i13;
        if (stringBuffer == null) {
            return appendNull();
        }
        if (i11 >= 0 && i11 <= stringBuffer.length()) {
            if (i12 < 0 || (i13 = i11 + i12) > stringBuffer.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i12 > 0) {
                int length = length();
                ensureCapacity(length + i12);
                stringBuffer.getChars(i11, i13, this.buffer, length);
                this.size += i12;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(StringBuilder sb2) {
        if (sb2 == null) {
            return appendNull();
        }
        int length = sb2.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            sb2.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StringBuilder sb2, int i11, int i12) {
        int i13;
        if (sb2 == null) {
            return appendNull();
        }
        if (i11 >= 0 && i11 <= sb2.length()) {
            if (i12 < 0 || (i13 = i11 + i12) > sb2.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i12 > 0) {
                int length = length();
                ensureCapacity(length + i12);
                sb2.getChars(i11, i13, this.buffer, length);
                this.size += i12;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(StrBuilder strBuilder) {
        if (strBuilder == null) {
            return appendNull();
        }
        int length = strBuilder.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            System.arraycopy(strBuilder.buffer, 0, this.buffer, length2, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StrBuilder strBuilder, int i11, int i12) {
        int i13;
        if (strBuilder == null) {
            return appendNull();
        }
        if (i11 >= 0 && i11 <= strBuilder.length()) {
            if (i12 < 0 || (i13 = i11 + i12) > strBuilder.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i12 > 0) {
                int length = length();
                ensureCapacity(length + i12);
                strBuilder.getChars(i11, i13, this.buffer, length);
                this.size += i12;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(char[] cArr) {
        if (cArr == null) {
            return appendNull();
        }
        int length = cArr.length;
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            System.arraycopy(cArr, 0, this.buffer, length2, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(char[] cArr, int i11, int i12) {
        if (cArr == null) {
            return appendNull();
        }
        if (i11 >= 0 && i11 <= cArr.length) {
            if (i12 < 0 || i11 + i12 > cArr.length) {
                throw new StringIndexOutOfBoundsException("Invalid length: " + i12);
            }
            if (i12 > 0) {
                int length = length();
                ensureCapacity(length + i12);
                System.arraycopy(cArr, i11, this.buffer, length, i12);
                this.size += i12;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("Invalid startIndex: " + i12);
    }

    public StrBuilder append(boolean z11) {
        if (z11) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            int i11 = this.size;
            int i12 = i11 + 1;
            cArr[i11] = 't';
            int i13 = i12 + 1;
            cArr[i12] = 'r';
            int i14 = i13 + 1;
            cArr[i13] = 'u';
            this.size = i14 + 1;
            cArr[i14] = 'e';
        } else {
            ensureCapacity(this.size + 5);
            char[] cArr2 = this.buffer;
            int i15 = this.size;
            int i16 = i15 + 1;
            cArr2[i15] = 'f';
            int i17 = i16 + 1;
            cArr2[i16] = 'a';
            int i18 = i17 + 1;
            cArr2[i17] = 'l';
            int i19 = i18 + 1;
            cArr2[i18] = 's';
            this.size = i19 + 1;
            cArr2[i19] = 'e';
        }
        return this;
    }

    @Override // java.lang.Appendable
    public StrBuilder append(char c11) {
        ensureCapacity(length() + 1);
        char[] cArr = this.buffer;
        int i11 = this.size;
        this.size = i11 + 1;
        cArr[i11] = c11;
        return this;
    }

    public StrBuilder append(int i11) {
        return append(String.valueOf(i11));
    }

    public StrBuilder append(long j11) {
        return append(String.valueOf(j11));
    }

    public StrBuilder append(float f11) {
        return append(String.valueOf(f11));
    }

    public StrBuilder append(double d11) {
        return append(String.valueOf(d11));
    }
}

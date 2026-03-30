package io.netty.util.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class AppendableCharSequence implements CharSequence, Appendable {
    private char[] chars;
    private int pos;

    public AppendableCharSequence(int i11) {
        if (i11 >= 1) {
            this.chars = new char[i11];
            return;
        }
        throw new IllegalArgumentException("length: " + i11 + " (length: >= 1)");
    }

    private static char[] expand(char[] cArr, int i11, int i12) {
        int length = cArr.length;
        do {
            length <<= 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
        } while (i11 > length);
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, 0, cArr2, 0, i12);
        return cArr2;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i11) {
        if (i11 <= this.pos) {
            return this.chars[i11];
        }
        throw new IndexOutOfBoundsException();
    }

    public char charAtUnsafe(int i11) {
        return this.chars[i11];
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.pos;
    }

    public void reset() {
        this.pos = 0;
    }

    public void setLength(int i11) {
        if (i11 >= 0 && i11 <= this.pos) {
            this.pos = i11;
            return;
        }
        throw new IllegalArgumentException("length: " + i11 + " (length: >= 0, <= " + this.pos + ')');
    }

    public String subStringUnsafe(int i11, int i12) {
        return new String(this.chars, i11, i12 - i11);
    }

    public String substring(int i11, int i12) {
        int i13 = i12 - i11;
        int i14 = this.pos;
        if (i11 > i14 || i13 > i14) {
            throw new IndexOutOfBoundsException();
        }
        return new String(this.chars, i11, i13);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.chars, 0, this.pos);
    }

    @Override // java.lang.CharSequence
    public AppendableCharSequence subSequence(int i11, int i12) {
        return i11 == i12 ? new AppendableCharSequence(Math.min(16, this.chars.length)) : new AppendableCharSequence(Arrays.copyOfRange(this.chars, i11, i12));
    }

    private AppendableCharSequence(char[] cArr) {
        if (cArr.length >= 1) {
            this.chars = cArr;
            this.pos = cArr.length;
        } else {
            throw new IllegalArgumentException("length: " + cArr.length + " (length: >= 1)");
        }
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(char c11) {
        int i11 = this.pos;
        char[] cArr = this.chars;
        if (i11 == cArr.length) {
            char[] cArr2 = new char[cArr.length << 1];
            this.chars = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        }
        char[] cArr3 = this.chars;
        int i12 = this.pos;
        this.pos = i12 + 1;
        cArr3[i12] = c11;
        return this;
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(CharSequence charSequence) {
        return append(charSequence, 0, charSequence.length());
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(CharSequence charSequence, int i11, int i12) {
        if (charSequence.length() >= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.chars;
            int length = cArr.length;
            int i14 = this.pos;
            if (i13 > length - i14) {
                this.chars = expand(cArr, i14 + i13, i14);
            }
            if (charSequence instanceof AppendableCharSequence) {
                System.arraycopy(((AppendableCharSequence) charSequence).chars, i11, this.chars, this.pos, i13);
                this.pos += i13;
                return this;
            }
            while (i11 < i12) {
                char[] cArr2 = this.chars;
                int i15 = this.pos;
                this.pos = i15 + 1;
                cArr2[i15] = charSequence.charAt(i11);
                i11++;
            }
            return this;
        }
        throw new IndexOutOfBoundsException();
    }
}

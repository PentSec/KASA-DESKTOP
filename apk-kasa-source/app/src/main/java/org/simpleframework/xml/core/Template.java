package org.simpleframework.xml.core;

/* JADX INFO: loaded from: classes8.dex */
class Template {
    protected char[] buf;
    protected String cache;
    protected int count;

    public Template() {
        this(16);
    }

    public void append(char c11) {
        ensureCapacity(this.count + 1);
        char[] cArr = this.buf;
        int i11 = this.count;
        this.count = i11 + 1;
        cArr[i11] = c11;
    }

    public void clear() {
        this.cache = null;
        this.count = 0;
    }

    protected void ensureCapacity(int i11) {
        char[] cArr = this.buf;
        if (cArr.length < i11) {
            char[] cArr2 = new char[Math.max(i11, cArr.length * 2)];
            System.arraycopy(this.buf, 0, cArr2, 0, this.count);
            this.buf = cArr2;
        }
    }

    public int length() {
        return this.count;
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    public Template(int i11) {
        this.buf = new char[i11];
    }

    public void append(String str) {
        ensureCapacity(this.count + str.length());
        str.getChars(0, str.length(), this.buf, this.count);
        this.count += str.length();
    }

    public void append(Template template) {
        append(template.buf, 0, template.count);
    }

    public void append(char[] cArr, int i11, int i12) {
        ensureCapacity(this.count + i12);
        System.arraycopy(cArr, i11, this.buf, this.count, i12);
        this.count += i12;
    }

    public void append(String str, int i11, int i12) {
        ensureCapacity(this.count + i12);
        str.getChars(i11, i12, this.buf, this.count);
        this.count += i12;
    }

    public void append(Template template, int i11, int i12) {
        append(template.buf, i11, i12);
    }
}

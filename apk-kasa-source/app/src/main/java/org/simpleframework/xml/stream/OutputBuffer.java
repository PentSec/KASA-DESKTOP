package org.simpleframework.xml.stream;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes8.dex */
class OutputBuffer {
    private StringBuilder text = new StringBuilder();

    public void append(char c11) {
        this.text.append(c11);
    }

    public void clear() {
        this.text.setLength(0);
    }

    public void write(Writer writer) throws IOException {
        writer.append((CharSequence) this.text);
    }

    public void append(String str) {
        this.text.append(str);
    }

    public void append(char[] cArr) {
        this.text.append(cArr, 0, cArr.length);
    }

    public void append(char[] cArr, int i11, int i12) {
        this.text.append(cArr, i11, i12);
    }

    public void append(String str, int i11, int i12) {
        this.text.append((CharSequence) str, i11, i12);
    }
}

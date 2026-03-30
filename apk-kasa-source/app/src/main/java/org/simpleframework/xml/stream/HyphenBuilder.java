package org.simpleframework.xml.stream;

/* JADX INFO: loaded from: classes8.dex */
class HyphenBuilder implements Style {

    private class Parser extends Splitter {
        @Override // org.simpleframework.xml.stream.Splitter
        protected void commit(char[] cArr, int i11, int i12) {
            this.builder.append(cArr, i11, i12);
            if (i11 + i12 < this.count) {
                this.builder.append('-');
            }
        }

        @Override // org.simpleframework.xml.stream.Splitter
        protected void parse(char[] cArr, int i11, int i12) {
            cArr[i11] = toLower(cArr[i11]);
        }

        private Parser(String str) {
            super(str);
        }
    }

    HyphenBuilder() {
    }

    @Override // org.simpleframework.xml.stream.Style
    public String getAttribute(String str) {
        if (str != null) {
            return new Parser(str).process();
        }
        return null;
    }

    @Override // org.simpleframework.xml.stream.Style
    public String getElement(String str) {
        if (str != null) {
            return new Parser(str).process();
        }
        return null;
    }
}

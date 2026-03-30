package org.simpleframework.xml.stream;

/* JADX INFO: loaded from: classes8.dex */
class CamelCaseBuilder implements Style {
    protected final boolean attribute;
    protected final boolean element;

    private class Attribute extends Splitter {
        private boolean capital;

        @Override // org.simpleframework.xml.stream.Splitter
        protected void commit(char[] cArr, int i11, int i12) {
            this.builder.append(cArr, i11, i12);
        }

        @Override // org.simpleframework.xml.stream.Splitter
        protected void parse(char[] cArr, int i11, int i12) {
            if (CamelCaseBuilder.this.attribute || this.capital) {
                cArr[i11] = toUpper(cArr[i11]);
            }
            this.capital = true;
        }

        private Attribute(String str) {
            super(str);
        }
    }

    private class Element extends Attribute {
        private boolean capital;

        @Override // org.simpleframework.xml.stream.CamelCaseBuilder.Attribute, org.simpleframework.xml.stream.Splitter
        protected void parse(char[] cArr, int i11, int i12) {
            if (CamelCaseBuilder.this.element || this.capital) {
                cArr[i11] = toUpper(cArr[i11]);
            }
            this.capital = true;
        }

        private Element(String str) {
            super(str);
        }
    }

    public CamelCaseBuilder(boolean z11, boolean z12) {
        this.attribute = z12;
        this.element = z11;
    }

    @Override // org.simpleframework.xml.stream.Style
    public String getAttribute(String str) {
        if (str != null) {
            return new Attribute(str).process();
        }
        return null;
    }

    @Override // org.simpleframework.xml.stream.Style
    public String getElement(String str) {
        if (str != null) {
            return new Element(str).process();
        }
        return null;
    }
}

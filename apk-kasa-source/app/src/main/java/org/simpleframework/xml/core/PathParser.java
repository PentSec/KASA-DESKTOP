package org.simpleframework.xml.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.simpleframework.xml.strategy.Type;
import org.simpleframework.xml.stream.Format;
import org.simpleframework.xml.stream.Style;
import org.simpleframework.xml.util.Cache;
import org.simpleframework.xml.util.ConcurrentCache;

/* JADX INFO: loaded from: classes8.dex */
class PathParser implements Expression {
    protected boolean attribute;
    protected String cache;
    protected int count;
    protected char[] data;
    protected String location;
    protected int off;
    protected String path;
    protected int start;
    protected Style style;
    protected Type type;
    protected Cache<String> attributes = new ConcurrentCache();
    protected Cache<String> elements = new ConcurrentCache();
    protected List<Integer> indexes = new ArrayList();
    protected List<String> prefixes = new ArrayList();
    protected List<String> names = new ArrayList();
    protected StringBuilder builder = new StringBuilder();

    public PathParser(String str, Type type, Format format) throws Exception {
        this.style = format.getStyle();
        this.type = type;
        this.path = str;
        parse(str);
    }

    private void align() throws Exception {
        if (this.names.size() > this.indexes.size()) {
            this.indexes.add(1);
        }
    }

    private void attribute() throws Exception {
        char c11;
        int i11 = this.off + 1;
        this.off = i11;
        do {
            int i12 = this.off;
            if (i12 >= this.count) {
                if (i12 <= i11) {
                    throw new PathException("Attribute reference in '%s' for %s is empty", this.path, this.type);
                }
                this.attribute = true;
                attribute(i11, i12 - i11);
                return;
            }
            char[] cArr = this.data;
            this.off = i12 + 1;
            c11 = cArr[i12];
        } while (isValid(c11));
        throw new PathException("Illegal character '%s' in attribute for '%s' in %s", Character.valueOf(c11), this.path, this.type);
    }

    private void build() {
        int size = this.names.size();
        int i11 = size - 1;
        for (int i12 = 0; i12 < size; i12++) {
            String str = this.prefixes.get(i12);
            String str2 = this.names.get(i12);
            int iIntValue = this.indexes.get(i12).intValue();
            if (i12 > 0) {
                this.builder.append('/');
            }
            if (this.attribute && i12 == i11) {
                this.builder.append('@');
                this.builder.append(str2);
            } else {
                if (str != null) {
                    this.builder.append(str);
                    this.builder.append(':');
                }
                this.builder.append(str2);
                this.builder.append('[');
                this.builder.append(iIntValue);
                this.builder.append(']');
            }
        }
        this.location = this.builder.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        element(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void element() throws java.lang.Exception {
        /*
            r6 = this;
            int r0 = r6.off
            r1 = 0
            r2 = r1
        L4:
            int r3 = r6.off
            int r4 = r6.count
            if (r3 >= r4) goto L4d
            char[] r4 = r6.data
            int r5 = r3 + 1
            r6.off = r5
            char r3 = r4[r3]
            boolean r4 = r6.isValid(r3)
            if (r4 != 0) goto L4a
            r4 = 64
            r5 = 1
            if (r3 != r4) goto L23
            int r1 = r6.off
            int r1 = r1 - r5
            r6.off = r1
            goto L4d
        L23:
            r4 = 91
            if (r3 != r4) goto L2b
            r6.index()
            goto L4d
        L2b:
            r4 = 47
            if (r3 != r4) goto L30
            goto L4d
        L30:
            org.simpleframework.xml.core.PathException r0 = new org.simpleframework.xml.core.PathException
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            r2[r1] = r3
            java.lang.String r1 = r6.path
            r2[r5] = r1
            r1 = 2
            org.simpleframework.xml.strategy.Type r3 = r6.type
            r2[r1] = r3
            java.lang.String r1 = "Illegal character '%s' in element for '%s' in %s"
            r0.<init>(r1, r2)
            throw r0
        L4a:
            int r2 = r2 + 1
            goto L4
        L4d:
            r6.element(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.simpleframework.xml.core.PathParser.element():void");
    }

    private void index() throws Exception {
        int i11;
        if (this.data[this.off - 1] == '[') {
            i11 = 0;
            while (true) {
                int i12 = this.off;
                if (i12 >= this.count) {
                    break;
                }
                char[] cArr = this.data;
                this.off = i12 + 1;
                char c11 = cArr[i12];
                if (!isDigit(c11)) {
                    break;
                } else {
                    i11 = ((i11 * 10) + c11) - 48;
                }
            }
        } else {
            i11 = 0;
        }
        char[] cArr2 = this.data;
        int i13 = this.off;
        this.off = i13 + 1;
        if (cArr2[i13 - 1] != ']') {
            throw new PathException("Invalid index for path '%s' in %s", this.path, this.type);
        }
        this.indexes.add(Integer.valueOf(i11));
    }

    private boolean isDigit(char c11) {
        return Character.isDigit(c11);
    }

    private boolean isLetter(char c11) {
        return Character.isLetterOrDigit(c11);
    }

    private boolean isSpecial(char c11) {
        return c11 == '_' || c11 == '-' || c11 == ':';
    }

    private boolean isValid(char c11) {
        return isLetter(c11) || isSpecial(c11);
    }

    private void parse(String str) throws Exception {
        if (str != null) {
            int length = str.length();
            this.count = length;
            char[] cArr = new char[length];
            this.data = cArr;
            str.getChars(0, length, cArr, 0);
        }
        path();
    }

    private void path() throws Exception {
        char c11 = this.data[this.off];
        if (c11 == '/') {
            throw new PathException("Path '%s' in %s references document root", this.path, this.type);
        }
        if (c11 == '.') {
            skip();
        }
        while (this.off < this.count) {
            if (this.attribute) {
                throw new PathException("Path '%s' in %s references an invalid attribute", this.path, this.type);
            }
            segment();
        }
        truncate();
        build();
    }

    private void segment() throws Exception {
        char c11 = this.data[this.off];
        if (c11 == '/') {
            throw new PathException("Invalid path expression '%s' in %s", this.path, this.type);
        }
        if (c11 == '@') {
            attribute();
        } else {
            element();
        }
        align();
    }

    private void skip() throws Exception {
        char[] cArr = this.data;
        if (cArr.length > 1) {
            int i11 = this.off;
            if (cArr[i11 + 1] != '/') {
                throw new PathException("Path '%s' in %s has an illegal syntax", this.path, this.type);
            }
            this.off = i11 + 1;
        }
        int i12 = this.off + 1;
        this.off = i12;
        this.start = i12;
    }

    private void truncate() throws Exception {
        int i11 = this.off;
        int i12 = i11 - 1;
        char[] cArr = this.data;
        if (i12 >= cArr.length) {
            this.off = i11 - 1;
        } else if (cArr[i11 - 1] == '/') {
            this.off = i11 - 1;
        }
    }

    @Override // org.simpleframework.xml.core.Expression
    public String getAttribute(String str) {
        if (isEmpty(this.location)) {
            return this.style.getAttribute(str);
        }
        String strFetch = this.attributes.fetch(str);
        if (strFetch == null && (strFetch = getAttributePath(this.location, str)) != null) {
            this.attributes.cache(str, strFetch);
        }
        return strFetch;
    }

    protected String getAttributePath(String str, String str2) {
        String attribute = this.style.getAttribute(str2);
        if (isEmpty(str)) {
            return attribute;
        }
        return str + "/@" + attribute;
    }

    @Override // org.simpleframework.xml.core.Expression
    public String getElement(String str) {
        if (isEmpty(this.location)) {
            return this.style.getElement(str);
        }
        String strFetch = this.elements.fetch(str);
        if (strFetch == null && (strFetch = getElementPath(this.location, str)) != null) {
            this.elements.cache(str, strFetch);
        }
        return strFetch;
    }

    protected String getElementPath(String str, String str2) {
        String element = this.style.getElement(str2);
        if (isEmpty(element)) {
            return str;
        }
        if (isEmpty(str)) {
            return element;
        }
        return str + MqttTopic.TOPIC_LEVEL_SEPARATOR + element + "[1]";
    }

    @Override // org.simpleframework.xml.core.Expression
    public String getFirst() {
        return this.names.get(0);
    }

    @Override // org.simpleframework.xml.core.Expression
    public int getIndex() {
        return this.indexes.get(0).intValue();
    }

    @Override // org.simpleframework.xml.core.Expression
    public String getLast() {
        return this.names.get(this.names.size() - 1);
    }

    @Override // org.simpleframework.xml.core.Expression
    public String getPath() {
        return this.location;
    }

    @Override // org.simpleframework.xml.core.Expression
    public String getPrefix() {
        return this.prefixes.get(0);
    }

    @Override // org.simpleframework.xml.core.Expression
    public boolean isAttribute() {
        return this.attribute;
    }

    @Override // org.simpleframework.xml.core.Expression
    public boolean isEmpty() {
        return isEmpty(this.location);
    }

    @Override // org.simpleframework.xml.core.Expression
    public boolean isPath() {
        return this.names.size() > 1;
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.names.iterator();
    }

    @Override // org.simpleframework.xml.core.Expression
    public String toString() {
        int i11 = this.off;
        int i12 = this.start;
        int i13 = i11 - i12;
        if (this.cache == null) {
            this.cache = new String(this.data, i12, i13);
        }
        return this.cache;
    }

    private boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    @Override // org.simpleframework.xml.core.Expression
    public Expression getPath(int i11) {
        return getPath(i11, 0);
    }

    private class PathSection implements Expression {
        private int begin;
        private List<String> cache = new ArrayList();
        private int end;
        private String path;
        private String section;

        public PathSection(int i11, int i12) {
            this.begin = i11;
            this.end = i12;
        }

        private String getCanonicalPath() {
            int i11 = 0;
            int iIndexOf = 0;
            while (i11 < this.begin) {
                iIndexOf = PathParser.this.location.indexOf(47, iIndexOf + 1);
                i11++;
            }
            int iIndexOf2 = iIndexOf;
            while (i11 <= this.end) {
                iIndexOf2 = PathParser.this.location.indexOf(47, iIndexOf2 + 1);
                if (iIndexOf2 == -1) {
                    iIndexOf2 = PathParser.this.location.length();
                }
                i11++;
            }
            return PathParser.this.location.substring(iIndexOf + 1, iIndexOf2);
        }

        private String getFragment() {
            int i11 = PathParser.this.start;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i12 > this.end) {
                    break;
                }
                PathParser pathParser = PathParser.this;
                if (i11 >= pathParser.count) {
                    i11++;
                    break;
                }
                int i14 = i11 + 1;
                if (pathParser.data[i11] == '/' && (i12 = i12 + 1) == this.begin) {
                    i11 = i14;
                    i13 = i11;
                } else {
                    i11 = i14;
                }
            }
            return new String(PathParser.this.data, i13, (i11 - 1) - i13);
        }

        @Override // org.simpleframework.xml.core.Expression
        public String getAttribute(String str) {
            String path = getPath();
            return path != null ? PathParser.this.getAttributePath(path, str) : str;
        }

        @Override // org.simpleframework.xml.core.Expression
        public String getElement(String str) {
            String path = getPath();
            return path != null ? PathParser.this.getElementPath(path, str) : str;
        }

        @Override // org.simpleframework.xml.core.Expression
        public String getFirst() {
            return PathParser.this.names.get(this.begin);
        }

        @Override // org.simpleframework.xml.core.Expression
        public int getIndex() {
            return PathParser.this.indexes.get(this.begin).intValue();
        }

        @Override // org.simpleframework.xml.core.Expression
        public String getLast() {
            return PathParser.this.names.get(this.end);
        }

        @Override // org.simpleframework.xml.core.Expression
        public String getPath() {
            if (this.section == null) {
                this.section = getCanonicalPath();
            }
            return this.section;
        }

        @Override // org.simpleframework.xml.core.Expression
        public String getPrefix() {
            return PathParser.this.prefixes.get(this.begin);
        }

        @Override // org.simpleframework.xml.core.Expression
        public boolean isAttribute() {
            PathParser pathParser = PathParser.this;
            return pathParser.attribute && this.end >= pathParser.names.size() - 1;
        }

        @Override // org.simpleframework.xml.core.Expression
        public boolean isEmpty() {
            return this.begin == this.end;
        }

        @Override // org.simpleframework.xml.core.Expression
        public boolean isPath() {
            return this.end - this.begin >= 1;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            if (this.cache.isEmpty()) {
                for (int i11 = this.begin; i11 <= this.end; i11++) {
                    String str = PathParser.this.names.get(i11);
                    if (str != null) {
                        this.cache.add(str);
                    }
                }
            }
            return this.cache.iterator();
        }

        @Override // org.simpleframework.xml.core.Expression
        public String toString() {
            if (this.path == null) {
                this.path = getFragment();
            }
            return this.path;
        }

        @Override // org.simpleframework.xml.core.Expression
        public Expression getPath(int i11) {
            return getPath(i11, 0);
        }

        @Override // org.simpleframework.xml.core.Expression
        public Expression getPath(int i11, int i12) {
            return PathParser.this.new PathSection(this.begin + i11, this.end - i12);
        }
    }

    @Override // org.simpleframework.xml.core.Expression
    public Expression getPath(int i11, int i12) {
        int size = (this.names.size() - 1) - i12;
        if (size >= i11) {
            return new PathSection(i11, size);
        }
        return new PathSection(i11, i11);
    }

    private void attribute(int i11, int i12) {
        String str = new String(this.data, i11, i12);
        if (i12 > 0) {
            attribute(str);
        }
    }

    private void element(int i11, int i12) {
        String str = new String(this.data, i11, i12);
        if (i12 > 0) {
            element(str);
        }
    }

    private void attribute(String str) {
        String attribute = this.style.getAttribute(str);
        this.prefixes.add(null);
        this.names.add(attribute);
    }

    private void element(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(58);
        if (iIndexOf > 0) {
            strSubstring = str.substring(0, iIndexOf);
            str = str.substring(iIndexOf + 1);
        } else {
            strSubstring = null;
        }
        String element = this.style.getElement(str);
        this.prefixes.add(strSubstring);
        this.names.add(element);
    }
}

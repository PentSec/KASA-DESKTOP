package org.xmlpull.v1;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes8.dex */
public class XmlPullParserException extends Exception {
    protected int column;
    protected Throwable detail;
    protected int row;

    public XmlPullParserException(String str) {
        super(str);
        this.row = -1;
        this.column = -1;
    }

    public int getColumnNumber() {
        return this.column;
    }

    public Throwable getDetail() {
        return this.detail;
    }

    public int getLineNumber() {
        return this.row;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.detail == null) {
            super.printStackTrace();
            return;
        }
        synchronized (System.err) {
            System.err.println(super.getMessage() + "; nested exception is:");
            this.detail.printStackTrace();
        }
    }

    public XmlPullParserException(String str, XmlPullParser xmlPullParser, Throwable th2) {
        String str2;
        String str3;
        StringBuilder sb2 = new StringBuilder();
        String str4 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str + SSLClient.WHITE_SPACE;
        }
        sb2.append(str2);
        if (xmlPullParser == null) {
            str3 = "";
        } else {
            str3 = "(position:" + xmlPullParser.getPositionDescription() + ") ";
        }
        sb2.append(str3);
        if (th2 != null) {
            str4 = "caused by: " + th2;
        }
        sb2.append(str4);
        super(sb2.toString());
        this.row = -1;
        this.column = -1;
        if (xmlPullParser != null) {
            this.row = xmlPullParser.getLineNumber();
            this.column = xmlPullParser.getColumnNumber();
        }
        this.detail = th2;
    }
}

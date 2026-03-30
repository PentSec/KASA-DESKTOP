package com.samskivert.mustache;

/* JADX INFO: loaded from: classes3.dex */
public class MustacheException extends RuntimeException {
    public MustacheException(String str) {
        super(str);
    }

    public MustacheException(Throwable th2) {
        super(th2);
    }

    public static class Context extends MustacheException {
        public final String key;
        public final int lineNo;

        public Context(String str, String str2, int i11) {
            super(str);
            this.key = str2;
            this.lineNo = i11;
        }

        public Context(String str, String str2, int i11, Throwable th2) {
            super(str, th2);
            this.key = str2;
            this.lineNo = i11;
        }
    }

    public MustacheException(String str, Throwable th2) {
        super(str, th2);
    }
}

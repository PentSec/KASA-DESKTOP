package com.samskivert.mustache;

/* JADX INFO: loaded from: classes3.dex */
public class MustacheParseException extends MustacheException {
    public MustacheParseException(String str) {
        super(str);
    }

    public MustacheParseException(String str, int i11) {
        super(str + " @ line " + i11);
    }
}

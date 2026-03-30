package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import k2.y;

/* JADX INFO: loaded from: classes.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final y f4579a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String msg) {
            super(msg, null, false, 1);
        }
    }

    protected TagPayloadReader(y output) {
        this.f4579a = output;
    }

    public final boolean a(d0 data, long timeUs) throws ParserException {
        return b(data) && c(data, timeUs);
    }

    protected abstract boolean b(d0 data) throws ParserException;

    protected abstract boolean c(d0 data, long timeUs) throws ParserException;
}

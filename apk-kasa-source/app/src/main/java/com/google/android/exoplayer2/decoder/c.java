package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public interface c<I, O, E extends DecoderException> {
    @Nullable
    I a() throws DecoderException;

    @Nullable
    O c() throws DecoderException;

    void d(I inputBuffer) throws DecoderException;

    void flush();

    String getName();

    void release();
}

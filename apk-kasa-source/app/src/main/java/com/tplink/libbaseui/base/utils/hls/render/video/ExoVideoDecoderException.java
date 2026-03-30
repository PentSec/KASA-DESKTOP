package com.tplink.libbaseui.base.utils.hls.render.video;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;

/* JADX INFO: loaded from: classes6.dex */
public class ExoVideoDecoderException extends DecoderException {
    public ExoVideoDecoderException(String str) {
        super(str);
    }

    public ExoVideoDecoderException(@Nullable Throwable th2) {
        super(th2);
    }

    public ExoVideoDecoderException(String str, @Nullable Throwable th2) {
        super(str, th2);
    }
}

package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecSelector.java */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f4875a = new n() { // from class: com.google.android.exoplayer2.mediacodec.m
        @Override // com.google.android.exoplayer2.mediacodec.n
        public final List a(String str, boolean z11, boolean z12) {
            return MediaCodecUtil.r(str, z11, z12);
        }
    };

    List<l> a(String mimeType, boolean requiresSecureDecoder, boolean requiresTunnelingDecoder) throws MediaCodecUtil.DecoderQueryException;
}

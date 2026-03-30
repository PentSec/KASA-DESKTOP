package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.d0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.util.Collections;
import k2.y;

/* JADX INFO: compiled from: AudioTagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f4580e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4583d;

    public a(y output) {
        super(output);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(d0 data) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f4581b) {
            data.Q(1);
        } else {
            int iD = data.D();
            int i11 = (iD >> 4) & 15;
            this.f4583d = i11;
            if (i11 == 2) {
                this.f4579a.d(new Format.b().e0(MediaMimeType.AUDIO_MPEG).H(1).f0(f4580e[(iD >> 2) & 3]).E());
                this.f4582c = true;
            } else if (i11 == 7 || i11 == 8) {
                this.f4579a.d(new Format.b().e0(i11 == 7 ? MediaMimeType.AUDIO_G711_ALAW : MediaMimeType.AUDIO_G711_MLAW).H(1).f0(8000).E());
                this.f4582c = true;
            } else if (i11 != 10) {
                int i12 = this.f4583d;
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Audio format not supported: ");
                sb2.append(i12);
                throw new TagPayloadReader.UnsupportedFormatException(sb2.toString());
            }
            this.f4581b = true;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean c(d0 data, long timeUs) throws ParserException {
        if (this.f4583d == 2) {
            int iA = data.a();
            this.f4579a.b(data, iA);
            this.f4579a.a(timeUs, 1, iA, 0, null);
            return true;
        }
        int iD = data.D();
        if (iD != 0 || this.f4582c) {
            if (this.f4583d == 10 && iD != 1) {
                return false;
            }
            int iA2 = data.a();
            this.f4579a.b(data, iA2);
            this.f4579a.a(timeUs, 1, iA2, 0, null);
            return true;
        }
        int iA3 = data.a();
        byte[] bArr = new byte[iA3];
        data.j(bArr, 0, iA3);
        a.b bVarF = com.google.android.exoplayer2.audio.a.f(bArr);
        this.f4579a.d(new Format.b().e0(MediaMimeType.AUDIO_AAC).I(bVarF.f4149c).H(bVarF.f4148b).f0(bVarF.f4147a).T(Collections.singletonList(bArr)).E());
        this.f4582c = true;
        return false;
    }
}

package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.x;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import k2.y;

/* JADX INFO: compiled from: VideoTagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f4604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f4605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4609g;

    public d(y output) {
        super(output);
        this.f4604b = new d0(x.f6693a);
        this.f4605c = new d0(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(d0 data) throws TagPayloadReader.UnsupportedFormatException {
        int iD = data.D();
        int i11 = (iD >> 4) & 15;
        int i12 = iD & 15;
        if (i12 == 7) {
            this.f4609g = i11;
            return i11 != 5;
        }
        StringBuilder sb2 = new StringBuilder(39);
        sb2.append("Video format not supported: ");
        sb2.append(i12);
        throw new TagPayloadReader.UnsupportedFormatException(sb2.toString());
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean c(d0 data, long timeUs) throws ParserException {
        int iD = data.D();
        long jO = timeUs + (((long) data.o()) * 1000);
        if (iD == 0 && !this.f4607e) {
            d0 d0Var = new d0(new byte[data.a()]);
            data.j(d0Var.d(), 0, data.a());
            u3.a aVarB = u3.a.b(d0Var);
            this.f4606d = aVarB.f90466b;
            this.f4579a.d(new Format.b().e0(MediaMimeType.VIDEO_AVC).I(aVarB.f90470f).j0(aVarB.f90467c).Q(aVarB.f90468d).a0(aVarB.f90469e).T(aVarB.f90465a).E());
            this.f4607e = true;
            return false;
        }
        if (iD != 1 || !this.f4607e) {
            return false;
        }
        int i11 = this.f4609g == 1 ? 1 : 0;
        if (!this.f4608f && i11 == 0) {
            return false;
        }
        byte[] bArrD = this.f4605c.d();
        bArrD[0] = 0;
        bArrD[1] = 0;
        bArrD[2] = 0;
        int i12 = 4 - this.f4606d;
        int i13 = 0;
        while (data.a() > 0) {
            data.j(this.f4605c.d(), i12, this.f4606d);
            this.f4605c.P(0);
            int iH = this.f4605c.H();
            this.f4604b.P(0);
            this.f4579a.b(this.f4604b, 4);
            this.f4579a.b(data, iH);
            i13 = i13 + 4 + iH;
        }
        this.f4579a.a(jO, i11, i13, 0, null);
        this.f4608f = true;
        return true;
    }
}

package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k2.v;
import k2.w;
import k2.y;

/* JADX INFO: compiled from: WebvttExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements k2.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f5646g = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f5647h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f5648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f5649b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k2.j f5651d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5653f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f5650c = new d0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f5652e = new byte[1024];

    public r(@Nullable String language, o0 timestampAdjuster) {
        this.f5648a = language;
        this.f5649b = timestampAdjuster;
    }

    private y d(long subsampleOffsetUs) {
        y yVarM = this.f5651d.m(0, 3);
        yVarM.d(new Format.b().e0("text/vtt").V(this.f5648a).i0(subsampleOffsetUs).E());
        this.f5651d.l();
        return yVarM;
    }

    private void e() throws ParserException {
        d0 d0Var = new d0(this.f5652e);
        q3.i.e(d0Var);
        long jF = 0;
        long jD = 0;
        for (String strP = d0Var.p(); !TextUtils.isEmpty(strP); strP = d0Var.p()) {
            if (strP.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f5646g.matcher(strP);
                if (!matcher.find()) {
                    throw ParserException.createForMalformedContainer(strP.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strP) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "), null);
                }
                Matcher matcher2 = f5647h.matcher(strP);
                if (!matcher2.find()) {
                    throw ParserException.createForMalformedContainer(strP.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strP) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "), null);
                }
                jD = q3.i.d((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
                jF = o0.f(Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher2.group(1))));
            }
        }
        Matcher matcherA = q3.i.a(d0Var);
        if (matcherA == null) {
            d(0L);
            return;
        }
        long jD2 = q3.i.d((String) com.google.android.exoplayer2.util.a.e(matcherA.group(1)));
        long jB = this.f5649b.b(o0.j((jF + jD2) - jD));
        y yVarD = d(jB - jD2);
        this.f5650c.N(this.f5652e, this.f5653f);
        yVarD.b(this.f5650c, this.f5653f);
        yVarD.a(jB, 1, this.f5653f, 0, null);
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        throw new IllegalStateException();
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f5651d = output;
        output.g(new w.b(-9223372036854775807L));
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        input.h(this.f5652e, 0, 6, false);
        this.f5650c.N(this.f5652e, 6);
        if (q3.i.b(this.f5650c)) {
            return true;
        }
        input.h(this.f5652e, 6, 3, false);
        this.f5650c.N(this.f5652e, 9);
        return q3.i.b(this.f5650c);
    }

    @Override // k2.h
    public int f(k2.i input, v seekPosition) throws IOException {
        com.google.android.exoplayer2.util.a.e(this.f5651d);
        int length = (int) input.getLength();
        int i11 = this.f5653f;
        byte[] bArr = this.f5652e;
        if (i11 == bArr.length) {
            this.f5652e = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f5652e;
        int i12 = this.f5653f;
        int i13 = input.read(bArr2, i12, bArr2.length - i12);
        if (i13 != -1) {
            int i14 = this.f5653f + i13;
            this.f5653f = i14;
            if (length == -1 || i14 != length) {
                return 0;
            }
        }
        e();
        return -1;
    }

    @Override // k2.h
    public void release() {
    }
}

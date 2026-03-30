package p3;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import h3.a;
import h3.c;
import h3.e;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.List;

/* JADX INFO: compiled from: Tx3gDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d0 f86217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f86218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f86219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f86220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f86221s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f86222t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f86223u;

    public a(List<byte[]> initializationData) {
        super("Tx3gDecoder");
        this.f86217o = new d0();
        if (initializationData.size() != 1 || (initializationData.get(0).length != 48 && initializationData.get(0).length != 53)) {
            this.f86219q = 0;
            this.f86220r = -1;
            this.f86221s = "sans-serif";
            this.f86218p = false;
            this.f86222t = 0.85f;
            this.f86223u = -1;
            return;
        }
        byte[] bArr = initializationData.get(0);
        this.f86219q = bArr[24];
        this.f86220r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f86221s = "Serif".equals(s0.D(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i11 = bArr[25] * BinaryMemcacheOpcodes.DELETEQ;
        this.f86223u = i11;
        boolean z11 = (bArr[0] & 32) != 0;
        this.f86218p = z11;
        if (z11) {
            this.f86222t = s0.p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i11, 0.0f, 0.95f);
        } else {
            this.f86222t = 0.85f;
        }
    }

    private void B(d0 parsableByteArray, SpannableStringBuilder cueText) throws SubtitleDecoderException {
        C(parsableByteArray.a() >= 12);
        int iJ = parsableByteArray.J();
        int iJ2 = parsableByteArray.J();
        parsableByteArray.Q(2);
        int iD = parsableByteArray.D();
        parsableByteArray.Q(1);
        int iN = parsableByteArray.n();
        if (iJ2 > cueText.length()) {
            int length = cueText.length();
            StringBuilder sb2 = new StringBuilder(68);
            sb2.append("Truncating styl end (");
            sb2.append(iJ2);
            sb2.append(") to cueText.length() (");
            sb2.append(length);
            sb2.append(").");
            s.h("Tx3gDecoder", sb2.toString());
            iJ2 = cueText.length();
        }
        if (iJ < iJ2) {
            int i11 = iJ2;
            E(cueText, iD, this.f86219q, iJ, i11, 0);
            D(cueText, iN, this.f86220r, iJ, i11, 0);
            return;
        }
        StringBuilder sb3 = new StringBuilder(60);
        sb3.append("Ignoring styl with start (");
        sb3.append(iJ);
        sb3.append(") >= end (");
        sb3.append(iJ2);
        sb3.append(").");
        s.h("Tx3gDecoder", sb3.toString());
    }

    private static void C(boolean checkValue) throws SubtitleDecoderException {
        if (!checkValue) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    private static void D(SpannableStringBuilder cueText, int colorRgba, int defaultColorRgba, int start, int end, int spanPriority) {
        if (colorRgba != defaultColorRgba) {
            cueText.setSpan(new ForegroundColorSpan((colorRgba >>> 8) | ((colorRgba & 255) << 24)), start, end, spanPriority | 33);
        }
    }

    private static void E(SpannableStringBuilder cueText, int fontFace, int defaultFontFace, int start, int end, int spanPriority) {
        if (fontFace != defaultFontFace) {
            int i11 = spanPriority | 33;
            boolean z11 = (fontFace & 1) != 0;
            boolean z12 = (fontFace & 2) != 0;
            if (z11) {
                if (z12) {
                    cueText.setSpan(new StyleSpan(3), start, end, i11);
                } else {
                    cueText.setSpan(new StyleSpan(1), start, end, i11);
                }
            } else if (z12) {
                cueText.setSpan(new StyleSpan(2), start, end, i11);
            }
            boolean z13 = (fontFace & 4) != 0;
            if (z13) {
                cueText.setSpan(new UnderlineSpan(), start, end, i11);
            }
            if (z13 || z11 || z12) {
                return;
            }
            cueText.setSpan(new StyleSpan(0), start, end, i11);
        }
    }

    private static void F(SpannableStringBuilder cueText, String fontFamily, int start, int end) {
        if (fontFamily != "sans-serif") {
            cueText.setSpan(new TypefaceSpan(fontFamily), start, end, 16711713);
        }
    }

    private static String G(d0 parsableByteArray) throws SubtitleDecoderException {
        char cG;
        C(parsableByteArray.a() >= 2);
        int iJ = parsableByteArray.J();
        return iJ == 0 ? "" : (parsableByteArray.a() < 2 || !((cG = parsableByteArray.g()) == 65279 || cG == 65534)) ? parsableByteArray.B(iJ, com.google.common.base.c.f7131c) : parsableByteArray.B(iJ, com.google.common.base.c.f7134f);
    }

    @Override // h3.c
    protected e A(byte[] bytes, int length, boolean reset) throws SubtitleDecoderException {
        this.f86217o.N(bytes, length);
        String strG = G(this.f86217o);
        if (strG.isEmpty()) {
            return b.f86224b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strG);
        E(spannableStringBuilder, this.f86219q, 0, 0, spannableStringBuilder.length(), 16711680);
        D(spannableStringBuilder, this.f86220r, -1, 0, spannableStringBuilder.length(), 16711680);
        F(spannableStringBuilder, this.f86221s, 0, spannableStringBuilder.length());
        float fP = this.f86222t;
        while (this.f86217o.a() >= 8) {
            int iE = this.f86217o.e();
            int iN = this.f86217o.n();
            int iN2 = this.f86217o.n();
            if (iN2 == 1937013100) {
                C(this.f86217o.a() >= 2);
                int iJ = this.f86217o.J();
                for (int i11 = 0; i11 < iJ; i11++) {
                    B(this.f86217o, spannableStringBuilder);
                }
            } else if (iN2 == 1952608120 && this.f86218p) {
                C(this.f86217o.a() >= 2);
                fP = s0.p(this.f86217o.J() / this.f86223u, 0.0f, 0.95f);
            }
            this.f86217o.P(iE + iN);
        }
        return new b(new a.b().o(spannableStringBuilder).h(fP, 0).i(0).a());
    }
}

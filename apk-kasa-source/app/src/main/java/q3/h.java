package q3;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.d0;
import java.util.ArrayList;

/* JADX INFO: compiled from: WebvttDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends h3.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d0 f86970o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c f86971p;

    public h() {
        super("WebvttDecoder");
        this.f86970o = new d0();
        this.f86971p = new c();
    }

    private static int B(d0 parsableWebvttData) {
        int i11 = -1;
        int iE = 0;
        while (i11 == -1) {
            iE = parsableWebvttData.e();
            String strP = parsableWebvttData.p();
            i11 = strP == null ? 0 : "STYLE".equals(strP) ? 2 : strP.startsWith("NOTE") ? 1 : 3;
        }
        parsableWebvttData.P(iE);
        return i11;
    }

    private static void C(d0 parsableWebvttData) {
        while (!TextUtils.isEmpty(parsableWebvttData.p())) {
        }
    }

    @Override // h3.c
    protected h3.e A(byte[] bytes, int length, boolean reset) throws SubtitleDecoderException {
        e eVarM;
        this.f86970o.N(bytes, length);
        ArrayList arrayList = new ArrayList();
        try {
            i.e(this.f86970o);
            while (!TextUtils.isEmpty(this.f86970o.p())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iB = B(this.f86970o);
                if (iB == 0) {
                    return new k(arrayList2);
                }
                if (iB == 1) {
                    C(this.f86970o);
                } else if (iB == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    this.f86970o.p();
                    arrayList.addAll(this.f86971p.d(this.f86970o));
                } else if (iB == 3 && (eVarM = f.m(this.f86970o, arrayList)) != null) {
                    arrayList2.add(eVarM);
                }
            }
        } catch (ParserException e11) {
            throw new SubtitleDecoderException(e11);
        }
    }
}

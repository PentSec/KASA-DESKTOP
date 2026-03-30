package q3;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import h3.a;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: Mp4WebvttDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h3.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d0 f86920o;

    public a() {
        super("Mp4WebvttDecoder");
        this.f86920o = new d0();
    }

    private static h3.a B(d0 sampleData, int remainingCueBoxBytes) throws SubtitleDecoderException {
        CharSequence charSequenceQ = null;
        a.b bVarO = null;
        while (remainingCueBoxBytes > 0) {
            if (remainingCueBoxBytes < 8) {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
            int iN = sampleData.n();
            int iN2 = sampleData.n();
            int i11 = iN - 8;
            String strD = s0.D(sampleData.d(), sampleData.e(), i11);
            sampleData.Q(i11);
            remainingCueBoxBytes = (remainingCueBoxBytes - 8) - i11;
            if (iN2 == 1937011815) {
                bVarO = f.o(strD);
            } else if (iN2 == 1885436268) {
                charSequenceQ = f.q(null, strD.trim(), Collections.emptyList());
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        return bVarO != null ? bVarO.o(charSequenceQ).a() : f.l(charSequenceQ);
    }

    @Override // h3.c
    protected h3.e A(byte[] bytes, int length, boolean reset) throws SubtitleDecoderException {
        this.f86920o.N(bytes, length);
        ArrayList arrayList = new ArrayList();
        while (this.f86920o.a() > 0) {
            if (this.f86920o.a() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iN = this.f86920o.n();
            if (this.f86920o.n() == 1987343459) {
                arrayList.add(B(this.f86920o, iN - 8));
            } else {
                this.f86920o.Q(iN - 8);
            }
        }
        return new b(arrayList);
    }
}

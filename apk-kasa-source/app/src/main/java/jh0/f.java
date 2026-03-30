package jh0;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: LookupTranslator.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, String> f80021b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet<Character> f80022c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f80023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f80024e;

    public f(CharSequence[]... charSequenceArr) {
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        if (charSequenceArr != null) {
            int i13 = 0;
            for (CharSequence[] charSequenceArr2 : charSequenceArr) {
                this.f80021b.put(charSequenceArr2[0].toString(), charSequenceArr2[1].toString());
                this.f80022c.add(Character.valueOf(charSequenceArr2[0].charAt(0)));
                int length = charSequenceArr2[0].length();
                i11 = length < i11 ? length : i11;
                if (length > i13) {
                    i13 = length;
                }
            }
            i12 = i13;
        }
        this.f80023d = i11;
        this.f80024e = i12;
    }

    @Override // jh0.b
    public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
        if (!this.f80022c.contains(Character.valueOf(charSequence.charAt(i11)))) {
            return 0;
        }
        int length = this.f80024e;
        if (i11 + length > charSequence.length()) {
            length = charSequence.length() - i11;
        }
        while (length >= this.f80023d) {
            String str = this.f80021b.get(charSequence.subSequence(i11, i11 + length).toString());
            if (str != null) {
                writer.write(str);
                return length;
            }
            length--;
        }
        return 0;
    }
}

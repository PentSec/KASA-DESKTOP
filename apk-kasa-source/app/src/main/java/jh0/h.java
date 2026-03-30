package jh0;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: OctalUnescaper.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class h extends b {
    private boolean f(char c11) {
        return c11 >= '0' && c11 <= '7';
    }

    private boolean g(char c11) {
        return c11 >= '0' && c11 <= '3';
    }

    @Override // jh0.b
    public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
        int length = (charSequence.length() - i11) - 1;
        StringBuilder sb2 = new StringBuilder();
        if (charSequence.charAt(i11) != '\\' || length <= 0) {
            return 0;
        }
        int i12 = i11 + 1;
        if (!f(charSequence.charAt(i12))) {
            return 0;
        }
        int i13 = i11 + 2;
        int i14 = i11 + 3;
        sb2.append(charSequence.charAt(i12));
        if (length > 1 && f(charSequence.charAt(i13))) {
            sb2.append(charSequence.charAt(i13));
            if (length > 2 && g(charSequence.charAt(i12)) && f(charSequence.charAt(i14))) {
                sb2.append(charSequence.charAt(i14));
            }
        }
        writer.write(Integer.parseInt(sb2.toString(), 8));
        return sb2.length() + 1;
    }
}

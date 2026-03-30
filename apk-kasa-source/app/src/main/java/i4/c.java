package i4;

import com.google.zxing.common.CharacterSetECI;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ECIEncoderSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<CharsetEncoder> f77788c = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetEncoder[] f77789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77790b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i11 = 0; i11 < 20; i11++) {
            String str = strArr[i11];
            if (CharacterSetECI.getCharacterSetECIByName(str) != null) {
                try {
                    f77788c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    public c(String str, Charset charset, int i11) {
        boolean z11;
        ArrayList<CharsetEncoder> arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i12 = 0;
        boolean z12 = charset != null && charset.name().startsWith("UTF");
        for (int i13 = 0; i13 < str.length(); i13++) {
            for (CharsetEncoder charsetEncoder : arrayList) {
                char cCharAt = str.charAt(i13);
                if (cCharAt == i11 || charsetEncoder.canEncode(cCharAt)) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
            if (!z11) {
                Iterator<CharsetEncoder> it = f77788c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CharsetEncoder next = it.next();
                    if (next.canEncode(str.charAt(i13))) {
                        arrayList.add(next);
                        z11 = true;
                        break;
                    }
                }
            }
            if (!z11) {
                z12 = true;
            }
        }
        if (arrayList.size() != 1 || z12) {
            this.f77789a = new CharsetEncoder[arrayList.size() + 2];
            Iterator it2 = arrayList.iterator();
            int i14 = 0;
            while (it2.hasNext()) {
                this.f77789a[i14] = (CharsetEncoder) it2.next();
                i14++;
            }
            this.f77789a[i14] = StandardCharsets.UTF_8.newEncoder();
            this.f77789a[i14 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.f77789a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.f77789a;
                if (i12 >= charsetEncoderArr.length) {
                    break;
                }
                if (charsetEncoderArr[i12] != null && charset.name().equals(this.f77789a[i12].charset().name())) {
                    break;
                } else {
                    i12++;
                }
            }
        } else {
            i12 = -1;
        }
        this.f77790b = i12;
    }

    public boolean a(char c11, int i11) {
        return this.f77789a[i11].canEncode("" + c11);
    }

    public byte[] b(String str, int i11) {
        return str.getBytes(this.f77789a[i11].charset());
    }

    public Charset c(int i11) {
        return this.f77789a[i11].charset();
    }

    public int d(int i11) {
        return CharacterSetECI.getCharacterSetECI(this.f77789a[i11].charset()).getValue();
    }

    public int e() {
        return this.f77790b;
    }

    public int f() {
        return this.f77789a.length;
    }
}

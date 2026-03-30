package r2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Atom.java */
/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87441a;

    /* JADX INFO: renamed from: r2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Atom.java */
    static final class C0696a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f87442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b> f87443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<C0696a> f87444d;

        public C0696a(int type, long endPosition) {
            super(type);
            this.f87442b = endPosition;
            this.f87443c = new ArrayList();
            this.f87444d = new ArrayList();
        }

        public void d(C0696a atom) {
            this.f87444d.add(atom);
        }

        public void e(b atom) {
            this.f87443c.add(atom);
        }

        @Nullable
        public C0696a f(int type) {
            int size = this.f87444d.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0696a c0696a = this.f87444d.get(i11);
                if (c0696a.f87441a == type) {
                    return c0696a;
                }
            }
            return null;
        }

        @Nullable
        public b g(int type) {
            int size = this.f87443c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f87443c.get(i11);
                if (bVar.f87441a == type) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // r2.a
        public String toString() {
            String strA = a.a(this.f87441a);
            String string = Arrays.toString(this.f87443c.toArray());
            String string2 = Arrays.toString(this.f87444d.toArray());
            StringBuilder sb2 = new StringBuilder(String.valueOf(strA).length() + 22 + String.valueOf(string).length() + String.valueOf(string2).length());
            sb2.append(strA);
            sb2.append(" leaves: ");
            sb2.append(string);
            sb2.append(" containers: ");
            sb2.append(string2);
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Atom.java */
    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d0 f87445b;

        public b(int type, d0 data) {
            super(type);
            this.f87445b = data;
        }
    }

    public a(int type) {
        this.f87441a = type;
    }

    public static String a(int type) {
        StringBuilder sb2 = new StringBuilder(4);
        sb2.append((char) ((type >> 24) & 255));
        sb2.append((char) ((type >> 16) & 255));
        sb2.append((char) ((type >> 8) & 255));
        sb2.append((char) (type & 255));
        return sb2.toString();
    }

    public static int b(int fullAtomInt) {
        return fullAtomInt & 16777215;
    }

    public static int c(int fullAtomInt) {
        return (fullAtomInt >> 24) & 255;
    }

    public String toString() {
        return a(this.f87441a);
    }
}

package k2;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: SeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public interface w {

    /* JADX INFO: compiled from: SeekMap.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f80554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f80555b;

        public a(x point) {
            this(point, point);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f80554a.equals(aVar.f80554a) && this.f80555b.equals(aVar.f80555b);
        }

        public int hashCode() {
            return (this.f80554a.hashCode() * 31) + this.f80555b.hashCode();
        }

        public String toString() {
            String string;
            String strValueOf = String.valueOf(this.f80554a);
            if (this.f80554a.equals(this.f80555b)) {
                string = "";
            } else {
                String strValueOf2 = String.valueOf(this.f80555b);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 2);
                sb2.append(", ");
                sb2.append(strValueOf2);
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 2 + String.valueOf(string).length());
            sb3.append("[");
            sb3.append(strValueOf);
            sb3.append(string);
            sb3.append("]");
            return sb3.toString();
        }

        public a(x first, x second) {
            this.f80554a = (x) com.google.android.exoplayer2.util.a.e(first);
            this.f80555b = (x) com.google.android.exoplayer2.util.a.e(second);
        }
    }

    /* JADX INFO: compiled from: SeekMap.java */
    public static class b implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f80556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f80557b;

        public b(long durationUs) {
            this(durationUs, 0L);
        }

        @Override // k2.w
        public a d(long timeUs) {
            return this.f80557b;
        }

        @Override // k2.w
        public boolean e() {
            return false;
        }

        @Override // k2.w
        public long i() {
            return this.f80556a;
        }

        public b(long durationUs, long startPosition) {
            this.f80556a = durationUs;
            this.f80557b = new a(startPosition == 0 ? x.f80558c : new x(0L, startPosition));
        }
    }

    a d(long timeUs);

    boolean e();

    long i();
}

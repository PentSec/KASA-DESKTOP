package u1;

import com.google.auto.value.AutoValue;
import u1.c;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
abstract class n {

    /* JADX INFO: compiled from: SendRequest.java */
    @AutoValue.Builder
    public static abstract class a {
        public abstract n a();

        abstract a b(s1.b bVar);

        abstract a c(s1.c<?> cVar);

        abstract a d(s1.d<?, byte[]> dVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract s1.b b();

    abstract s1.c<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract s1.d<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}

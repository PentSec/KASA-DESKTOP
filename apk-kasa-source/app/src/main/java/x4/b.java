package x4;

import com.jayway.jsonpath.Option;
import java.util.EnumSet;
import java.util.Set;
import w4.a;

/* JADX INFO: compiled from: DefaultsImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements a.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f92460b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g5.c f92461a = new g5.b();

    private b() {
    }

    @Override // w4.a.c
    public Set<Option> a() {
        return EnumSet.noneOf(Option.class);
    }

    @Override // w4.a.c
    public g5.c b() {
        return this.f92461a;
    }

    @Override // w4.a.c
    public f5.c c() {
        return new f5.d();
    }
}

package k;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f80385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f80386c;

    public i(String str, List<b> list, boolean z11) {
        this.f80384a = str;
        this.f80385b = list;
        this.f80386c = z11;
    }

    @Override // k.b
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new f.d(gVar, aVar, this);
    }

    public List<b> b() {
        return this.f80385b;
    }

    public String c() {
        return this.f80384a;
    }

    public boolean d() {
        return this.f80386c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f80384a + "' Shapes: " + Arrays.toString(this.f80385b.toArray()) + '}';
    }
}

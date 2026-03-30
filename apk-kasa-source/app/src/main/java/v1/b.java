package v1;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f91037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a f91038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f2.a f91039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f91040d;

    b(Context context, f2.a aVar, f2.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f91037a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f91038b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f91039c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f91040d = str;
    }

    @Override // v1.f
    public Context b() {
        return this.f91037a;
    }

    @Override // v1.f
    @NonNull
    public String c() {
        return this.f91040d;
    }

    @Override // v1.f
    public f2.a d() {
        return this.f91039c;
    }

    @Override // v1.f
    public f2.a e() {
        return this.f91038b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f91037a.equals(fVar.b()) && this.f91038b.equals(fVar.e()) && this.f91039c.equals(fVar.d()) && this.f91040d.equals(fVar.c());
    }

    public int hashCode() {
        return ((((((this.f91037a.hashCode() ^ 1000003) * 1000003) ^ this.f91038b.hashCode()) * 1000003) ^ this.f91039c.hashCode()) * 1000003) ^ this.f91040d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f91037a + ", wallClock=" + this.f91038b + ", monotonicClock=" + this.f91039c + ", backendName=" + this.f91040d + "}";
    }
}

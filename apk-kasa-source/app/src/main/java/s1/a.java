package s1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes.dex */
final class a<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f88528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f88529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f88530c;

    a(@Nullable Integer num, T t11, Priority priority) {
        this.f88528a = num;
        if (t11 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f88529b = t11;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f88530c = priority;
    }

    @Override // s1.c
    @Nullable
    public Integer a() {
        return this.f88528a;
    }

    @Override // s1.c
    public T b() {
        return this.f88529b;
    }

    @Override // s1.c
    public Priority c() {
        return this.f88530c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f88528a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f88529b.equals(cVar.b()) && this.f88530c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f88528a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f88529b.hashCode()) * 1000003) ^ this.f88530c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f88528a + ", payload=" + this.f88529b + ", priority=" + this.f88530c + "}";
    }
}

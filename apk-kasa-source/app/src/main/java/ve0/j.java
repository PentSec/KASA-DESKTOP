package ve0;

import de.greenrobot.event.ThreadMode;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: SubscriberMethod.java */
/* JADX INFO: loaded from: classes7.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f91457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f91458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f91459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f91460d;

    j(Method method, ThreadMode threadMode, Class<?> cls) {
        this.f91457a = method;
        this.f91458b = threadMode;
        this.f91459c = cls;
    }

    private synchronized void a() {
        if (this.f91460d == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f91457a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f91457a.getName());
            sb2.append('(');
            sb2.append(this.f91459c.getName());
            this.f91460d = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        a();
        j jVar = (j) obj;
        jVar.a();
        return this.f91460d.equals(jVar.f91460d);
    }

    public int hashCode() {
        return this.f91457a.hashCode();
    }
}

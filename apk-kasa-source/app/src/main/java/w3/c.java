package w3;

import androidx.core.app.NotificationCompat;
import com.google.common.base.l;

/* JADX INFO: compiled from: DeadEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f91918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f91919b;

    public c(Object source, Object event) {
        this.f91918a = l.r(source);
        this.f91919b = l.r(event);
    }

    public String toString() {
        return com.google.common.base.g.b(this).d("source", this.f91918a).d(NotificationCompat.CATEGORY_EVENT, this.f91919b).toString();
    }
}

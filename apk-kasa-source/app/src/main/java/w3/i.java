package w3;

import com.google.common.base.l;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: SubscriberExceptionContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f91940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f91941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f91942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f91943d;

    i(e eventBus, Object event, Object subscriber, Method subscriberMethod) {
        this.f91940a = (e) l.r(eventBus);
        this.f91941b = l.r(event);
        this.f91942c = l.r(subscriber);
        this.f91943d = (Method) l.r(subscriberMethod);
    }

    public Object a() {
        return this.f91941b;
    }

    public e b() {
        return this.f91940a;
    }

    public Object c() {
        return this.f91942c;
    }

    public Method d() {
        return this.f91943d;
    }
}

package ve0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PendingPost.java */
/* JADX INFO: loaded from: classes7.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<g> f91447d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f91448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l f91449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f91450c;

    private g(Object obj, l lVar) {
        this.f91448a = obj;
        this.f91449b = lVar;
    }

    static g a(l lVar, Object obj) {
        List<g> list = f91447d;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                return new g(obj, lVar);
            }
            g gVarRemove = list.remove(size - 1);
            gVarRemove.f91448a = obj;
            gVarRemove.f91449b = lVar;
            gVarRemove.f91450c = null;
            return gVarRemove;
        }
    }

    static void b(g gVar) {
        gVar.f91448a = null;
        gVar.f91449b = null;
        gVar.f91450c = null;
        List<g> list = f91447d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(gVar);
            }
        }
    }
}

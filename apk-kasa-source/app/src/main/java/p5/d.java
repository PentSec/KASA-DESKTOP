package p5;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzf.easyfloat.data.FloatConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import p5.c;
import t5.g;

/* JADX INFO: compiled from: FloatingWindowManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002J%\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006J-\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00188\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lp5/d;", "", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "", "a", "", "tag", "e", "Landroid/content/Context;", "context", "Lpf0/j;", "b", "force", "c", "(Ljava/lang/String;Z)Lpf0/j;", "floatTag", "Lp5/c;", "g", "isShow", "needShow", "h", "(ZLjava/lang/String;Z)Lpf0/j;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "f", "()Ljava/util/concurrent/ConcurrentHashMap;", "windowMap", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f86277a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final ConcurrentHashMap<String, c> windowMap = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: FloatingWindowManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"p5/d$a", "Lp5/c$a;", "", FirebaseAnalytics.Param.SUCCESS, "Lpf0/j;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FloatConfig f86279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f86280b;

        a(FloatConfig floatConfig, c cVar) {
            this.f86279a = floatConfig;
            this.f86280b = cVar;
        }

        @Override // p5.c.a
        public void a(boolean z11) {
            if (z11) {
                ConcurrentHashMap<String, c> concurrentHashMapF = d.f86277a.f();
                String floatTag = this.f86279a.getFloatTag();
                j.e(floatTag);
                concurrentHashMapF.put(floatTag, this.f86280b);
            }
        }
    }

    private d() {
    }

    private final boolean a(FloatConfig config) {
        config.setFloatTag(e(config.getFloatTag()));
        ConcurrentHashMap<String, c> concurrentHashMap = windowMap;
        String floatTag = config.getFloatTag();
        j.e(floatTag);
        return concurrentHashMap.containsKey(floatTag);
    }

    private final String e(String tag) {
        return tag == null ? "default" : tag;
    }

    public static /* synthetic */ pf0.j i(d dVar, boolean z11, String str, boolean z12, int i11, Object obj) {
        FloatConfig config;
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            c cVar = windowMap.get(str);
            z12 = (cVar == null || (config = cVar.getConfig()) == null) ? true : config.getNeedShow$easyfloat_release();
        }
        return dVar.h(z11, str, z12);
    }

    public final void b(Context context, FloatConfig config) {
        j.h(context, "context");
        j.h(config, "config");
        if (!a(config)) {
            c cVar = new c(context, config);
            cVar.k(new a(config, cVar));
            return;
        }
        q5.d callbacks = config.getCallbacks();
        if (callbacks != null) {
            callbacks.c(false, "Tag exception. You need to set different EasyFloat tag.", null);
        }
        config.getFloatCallbacks();
        g.f89921a.e("Tag exception. You need to set different EasyFloat tag.");
    }

    public final pf0.j c(String tag, boolean force) {
        c cVarD = d(tag);
        if (cVarD == null) {
            return null;
        }
        if (force) {
            cVarD.y(force);
        } else {
            cVarD.o();
        }
        return pf0.j.f86523a;
    }

    public final c d(String tag) {
        return windowMap.get(e(tag));
    }

    public final ConcurrentHashMap<String, c> f() {
        return windowMap;
    }

    public final c g(String floatTag) {
        return windowMap.remove(e(floatTag));
    }

    public final pf0.j h(boolean isShow, String tag, boolean needShow) {
        c cVarD = d(tag);
        if (cVarD == null) {
            return null;
        }
        cVarD.E(isShow ? 0 : 8, needShow);
        return pf0.j.f86523a;
    }
}

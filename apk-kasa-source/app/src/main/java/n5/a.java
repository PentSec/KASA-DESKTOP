package n5;

import android.app.Activity;
import android.content.Context;
import com.lzf.easyfloat.data.FloatConfig;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import q5.d;
import q5.f;
import q5.g;
import r5.c;

/* JADX INFO: compiled from: EasyFloat.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Ln5/a;", "", "a", "b", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EasyFloat.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00100\u001a\u00020.¢\u0006\u0004\b4\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u001c\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J$\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000eH\u0007J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eJ\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001dJ\u0010\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 J\u001a\u0010%\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020\u001aJ)\u0010)\u001a\u00020\u00002\u001a\u0010(\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030'0&\"\u0006\u0012\u0002\b\u00030'¢\u0006\u0004\b)\u0010*J\u0006\u0010+\u001a\u00020\u0002J\u0010\u0010-\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u001aH\u0016R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102¨\u00066"}, d2 = {"Ln5/a$a;", "Lq5/g;", "Lpf0/j;", "c", "e", "", "reason", "b", "Lcom/lzf/easyfloat/enums/SidePattern;", "sidePattern", "p", "Lcom/lzf/easyfloat/enums/ShowPattern;", "showPattern", "o", "", "layoutId", "Lq5/f;", "invokeView", "k", "gravity", "offsetX", "offsetY", "i", "m", "floatTag", "q", "", "dragEnable", "g", "Lq5/d;", "callbacks", "d", "Lq5/c;", "floatAnimator", "f", "widthMatch", "heightMatch", "n", "", "Ljava/lang/Class;", "clazz", "h", "([Ljava/lang/Class;)Ln5/a$a;", "r", "isOpen", "a", "Landroid/content/Context;", "Landroid/content/Context;", "activity", "Lcom/lzf/easyfloat/data/FloatConfig;", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "<init>", "(Landroid/content/Context;)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class C0614a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context activity;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final FloatConfig config;

        public C0614a(Context activity) {
            j.h(activity, "activity");
            this.activity = activity;
            this.config = new FloatConfig(null, null, null, false, false, false, false, false, false, null, null, false, false, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, false, 0, 536870911, null);
        }

        private final void b(String str) throws Exception {
            d callbacks = this.config.getCallbacks();
            if (callbacks != null) {
                callbacks.c(false, str, null);
            }
            this.config.getFloatCallbacks();
            t5.g.f89921a.e(str);
            int iHashCode = str.hashCode();
            if (iHashCode != 324317221) {
                if (iHashCode != 832581388) {
                    if (iHashCode != 952571600 || !str.equals("Uninitialized exception. You need to initialize in the application.")) {
                        return;
                    }
                } else if (!str.equals("No layout exception. You need to set up the layout file.")) {
                    return;
                }
            } else if (!str.equals("Context exception. Activity float need to pass in a activity context.")) {
                return;
            }
            throw new Exception(str);
        }

        private final void c() {
            p5.d.f86277a.b(this.activity, this.config);
        }

        private final void e() throws Exception {
            Context context = this.activity;
            if (context instanceof Activity) {
                c.f((Activity) context, this);
            } else {
                b("Context exception. Request Permission need to pass in a activity context.");
            }
        }

        public static /* synthetic */ C0614a l(C0614a c0614a, int i11, f fVar, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                fVar = null;
            }
            return c0614a.k(i11, fVar);
        }

        @Override // q5.g
        public void a(boolean z11) throws Exception {
            if (z11) {
                c();
            } else {
                b("No permission exception. You need to turn on overlay permissions.");
            }
        }

        public final C0614a d(d callbacks) {
            j.h(callbacks, "callbacks");
            this.config.setCallbacks(callbacks);
            return this;
        }

        public final C0614a f(q5.c floatAnimator) {
            this.config.setFloatAnimator(floatAnimator);
            return this;
        }

        public final C0614a g(boolean dragEnable) {
            this.config.setDragEnable(dragEnable);
            return this;
        }

        public final C0614a h(Class<?>... clazz) {
            j.h(clazz, "clazz");
            for (Class<?> cls : clazz) {
                Set<String> filterSet = this.config.getFilterSet();
                String name = cls.getName();
                j.g(name, "it.name");
                filterSet.add(name);
                if ((this.activity instanceof Activity) && j.c(cls.getName(), ((Activity) this.activity).getComponentName().getClassName())) {
                    this.config.setFilterSelf$easyfloat_release(true);
                }
            }
            return this;
        }

        public final C0614a i(int gravity, int offsetX, int offsetY) {
            this.config.setGravity(gravity);
            this.config.setOffsetPair(new Pair<>(Integer.valueOf(offsetX), Integer.valueOf(offsetY)));
            return this;
        }

        public final C0614a j(int i11) {
            return l(this, i11, null, 2, null);
        }

        public final C0614a k(int layoutId, f invokeView) {
            this.config.setLayoutId(Integer.valueOf(layoutId));
            this.config.setInvokeView(invokeView);
            return this;
        }

        public final C0614a m(int gravity) {
            this.config.setLayoutChangedGravity(gravity);
            return this;
        }

        public final C0614a n(boolean widthMatch, boolean heightMatch) {
            this.config.setWidthMatch(widthMatch);
            this.config.setHeightMatch(heightMatch);
            return this;
        }

        public final C0614a o(ShowPattern showPattern) {
            j.h(showPattern, "showPattern");
            this.config.setShowPattern(showPattern);
            return this;
        }

        public final C0614a p(SidePattern sidePattern) {
            j.h(sidePattern, "sidePattern");
            this.config.setSidePattern(sidePattern);
            return this;
        }

        public final C0614a q(String floatTag) {
            this.config.setFloatTag(floatTag);
            return this;
        }

        public final void r() throws Exception {
            if (this.config.getLayoutId() == null && this.config.getLayoutView() == null) {
                b("No layout exception. You need to set up the layout file.");
                return;
            }
            if (this.config.getShowPattern() == ShowPattern.CURRENT_ACTIVITY) {
                c();
            } else if (c.a(this.activity)) {
                c();
            } else {
                e();
            }
        }
    }

    /* JADX INFO: renamed from: n5.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EasyFloat.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J'\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\u0012"}, d2 = {"Ln5/a$b;", "", "", "tag", "Lcom/lzf/easyfloat/data/FloatConfig;", "d", "Landroid/content/Context;", "activity", "Ln5/a$a;", "f", "", "force", "Lpf0/j;", "b", "(Ljava/lang/String;Z)Lpf0/j;", "e", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ pf0.j c(Companion companion, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = null;
            }
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            return companion.b(str, z11);
        }

        private final FloatConfig d(String tag) {
            p5.c cVarD = p5.d.f86277a.d(tag);
            if (cVarD == null) {
                return null;
            }
            return cVarD.getConfig();
        }

        public final pf0.j a(String str) {
            return c(this, str, false, 2, null);
        }

        public final pf0.j b(String tag, boolean force) {
            return p5.d.f86277a.c(tag, force);
        }

        public final boolean e(String tag) {
            FloatConfig floatConfigD = d(tag);
            if (floatConfigD == null) {
                return false;
            }
            return floatConfigD.isShow();
        }

        public final C0614a f(Context activity) {
            j.h(activity, "activity");
            if (activity instanceof Activity) {
                return new C0614a(activity);
            }
            Activity activityI = t5.f.f89917a.i();
            if (activityI != null) {
                activity = activityI;
            }
            return new C0614a(activity);
        }

        private Companion() {
        }
    }

    public static final pf0.j a(String str) {
        return INSTANCE.a(str);
    }

    public static final pf0.j b(String str, boolean z11) {
        return INSTANCE.b(str, z11);
    }

    public static final boolean c(String str) {
        return INSTANCE.e(str);
    }

    public static final C0614a d(Context context) {
        return INSTANCE.f(context);
    }
}

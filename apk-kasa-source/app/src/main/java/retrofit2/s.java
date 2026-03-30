package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;
import retrofit2.f;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes8.dex */
class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f88175c = e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Constructor<MethodHandles.Lookup> f88177b;

    /* JADX INFO: compiled from: Platform.java */
    static final class a extends s {

        /* JADX INFO: renamed from: retrofit2.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Platform.java */
        static final class ExecutorC0708a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Handler f88178a = new Handler(Looper.getMainLooper());

            ExecutorC0708a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f88178a.post(runnable);
            }
        }

        a() {
            super(true);
        }

        @Override // retrofit2.s
        public Executor b() {
            return new ExecutorC0708a();
        }

        @Override // retrofit2.s
        Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    s(boolean z11) {
        this.f88176a = z11;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z11) {
            try {
                declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f88177b = declaredConstructor;
    }

    private static s e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new a() : new s(true);
    }

    static s f() {
        return f88175c;
    }

    List<? extends c.a> a(Executor executor) {
        g gVar = new g(executor);
        return this.f88176a ? Arrays.asList(e.f88081a, gVar) : Collections.singletonList(gVar);
    }

    Executor b() {
        return null;
    }

    List<? extends f.a> c() {
        return this.f88176a ? Collections.singletonList(m.f88128a) : Collections.emptyList();
    }

    int d() {
        return this.f88176a ? 1 : 0;
    }

    @IgnoreJRERequirement
    Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.f88177b;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    @IgnoreJRERequirement
    boolean h(Method method) {
        return this.f88176a && method.isDefault();
    }
}

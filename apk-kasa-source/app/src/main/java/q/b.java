package q;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.util.concurrent.ThreadPoolExecutor;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import s.e;

/* JADX INFO: compiled from: _ARouter.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ILogger f86822a = new s.b(ILogger.defaultTag);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f86823b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f86824c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f86825d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile b f86826e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile boolean f86827f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f86828g = r.b.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Handler f86829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Context f86830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static InterceptorService f86831j;

    /* JADX INFO: compiled from: _ARouter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Postcard f86832a;

        a(Postcard postcard) {
            this.f86832a = postcard;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(b.f86830i, "There's no route matched!\n Path = [" + this.f86832a.getPath() + "]\n Group = [" + this.f86832a.getGroup() + "]", 1).show();
        }
    }

    /* JADX INFO: renamed from: q.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: _ARouter.java */
    class C0683b implements InterceptorCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f86834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NavigationCallback f86835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Postcard f86836c;

        C0683b(int i11, NavigationCallback navigationCallback, Postcard postcard) {
            this.f86834a = i11;
            this.f86835b = navigationCallback;
            this.f86836c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            b.this.a(postcard, this.f86834a, this.f86835b);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th2) {
            NavigationCallback navigationCallback = this.f86835b;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f86836c);
            }
            b.f86822a.info(ILogger.defaultTag, "Navigation failed, termination by interceptor : " + th2.getMessage());
        }
    }

    /* JADX INFO: compiled from: _ARouter.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f86838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f86839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Intent f86840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Postcard f86841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ NavigationCallback f86842e;

        c(int i11, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.f86838a = i11;
            this.f86839b = context;
            this.f86840c = intent;
            this.f86841d = postcard;
            this.f86842e = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.r(this.f86838a, this.f86839b, this.f86840c, this.f86841d, this.f86842e);
        }
    }

    /* JADX INFO: compiled from: _ARouter.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86844a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f86844a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86844a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86844a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86844a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86844a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86844a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86844a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(Postcard postcard, int i11, NavigationCallback navigationCallback) {
        Context context = postcard.getContext();
        int i12 = d.f86844a[postcard.getType().ordinal()];
        if (i12 == 1) {
            Intent intent = new Intent(context, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            int flags = postcard.getFlags();
            if (flags != 0) {
                intent.setFlags(flags);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            String action = postcard.getAction();
            if (!e.b(action)) {
                intent.setAction(action);
            }
            q(new c(i11, context, intent, postcard, navigationCallback));
            return null;
        }
        if (i12 == 2) {
            return postcard.getProvider();
        }
        if (i12 == 3 || i12 == 4 || i12 == 5) {
            try {
                Object objNewInstance = postcard.getDestination().getConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance instanceof Fragment) {
                    ((Fragment) objNewInstance).setArguments(postcard.getExtras());
                } else if (objNewInstance instanceof androidx.fragment.app.Fragment) {
                    ((androidx.fragment.app.Fragment) objNewInstance).setArguments(postcard.getExtras());
                }
                return objNewInstance;
            } catch (Exception e11) {
                f86822a.error(ILogger.defaultTag, "Fetch fragment instance error, " + e.a(e11.getStackTrace()));
            }
        }
        return null;
    }

    static void e() {
        f86831j = (InterceptorService) q.a.d().a("/arouter/service/interceptor").navigation();
    }

    static boolean h() {
        return f86824c;
    }

    static synchronized void i() {
        if (h()) {
            f86827f = false;
            p.c.l();
            f86822a.info(ILogger.defaultTag, "ARouter destroy success!");
        } else {
            f86822a.error(ILogger.defaultTag, "Destroy can be used in debug mode only!");
        }
    }

    private String j(String str) {
        if (e.b(str) || !str.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
            throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
        }
        try {
            String strSubstring = str.substring(1, str.indexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR, 1));
            if (e.b(strSubstring)) {
                throw new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
            }
            return strSubstring;
        } catch (Exception e11) {
            f86822a.warning(ILogger.defaultTag, "Failed to extract default group! " + e11.getMessage());
            return null;
        }
    }

    protected static b k() {
        if (!f86827f) {
            throw new InitException("ARouterCore::Init::Invoke init(context) first!");
        }
        if (f86826e == null) {
            synchronized (b.class) {
                if (f86826e == null) {
                    f86826e = new b();
                }
            }
        }
        return f86826e;
    }

    protected static synchronized boolean l(Application application) {
        f86830i = application;
        p.c.d(application, f86828g);
        f86822a.info(ILogger.defaultTag, "ARouter init success!");
        f86827f = true;
        f86829h = new Handler(Looper.getMainLooper());
        return true;
    }

    static synchronized void o() {
        f86824c = true;
        f86822a.info(ILogger.defaultTag, "ARouter openDebug");
    }

    static synchronized void p() {
        f86822a.showLog(true);
        f86822a.info(ILogger.defaultTag, "ARouter openLog");
    }

    private void q(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f86829h.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i11, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i11 < 0) {
            ContextCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity) context, intent, i11, postcard.getOptionsBundle());
        } else {
            f86822a.warning(ILogger.defaultTag, "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (-1 != postcard.getEnterAnim() && -1 != postcard.getExitAnim() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }

    protected Postcard f(String str) {
        if (e.b(str)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) q.a.d().g(PathReplaceService.class);
        if (pathReplaceService != null) {
            str = pathReplaceService.forString(str);
        }
        return g(str, j(str), Boolean.TRUE);
    }

    protected Postcard g(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (e.b(str) || e.b(str2)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) q.a.d().g(PathReplaceService.class)) != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    protected Object m(Context context, Postcard postcard, int i11, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) q.a.d().g(PretreatmentService.class);
        if (pretreatmentService != null && !pretreatmentService.onPretreatment(context, postcard)) {
            return null;
        }
        postcard.setContext(context == null ? f86830i : context);
        try {
            p.c.c(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (postcard.isGreenChannel()) {
                return a(postcard, i11, navigationCallback);
            }
            f86831j.doInterceptions(postcard, new C0683b(i11, navigationCallback, postcard));
            return null;
        } catch (NoRouteFoundException e11) {
            f86822a.warning(ILogger.defaultTag, e11.getMessage());
            if (h()) {
                q(new a(postcard));
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) q.a.d().g(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    protected <T> T n(Class<? extends T> cls) {
        try {
            Postcard postcardB = p.c.b(cls.getName());
            if (postcardB == null) {
                postcardB = p.c.b(cls.getSimpleName());
            }
            if (postcardB == null) {
                return null;
            }
            postcardB.setContext(f86830i);
            p.c.c(postcardB);
            return (T) postcardB.getProvider();
        } catch (NoRouteFoundException e11) {
            f86822a.warning(ILogger.defaultTag, e11.getMessage());
            return null;
        }
    }
}

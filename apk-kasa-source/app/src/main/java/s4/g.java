package s4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: PresenterManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f88727a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Activity, String> f88728b = new ArrayMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, c> f88729c = new ArrayMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Application.ActivityLifecycleCallbacks f88730d = new a();

    @NonNull
    public static Activity c(@NonNull Context context) {
        if (context == null) {
            throw new NullPointerException("context == null");
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        throw new IllegalStateException("Could not find the surrounding Activity");
    }

    @Nullable
    @MainThread
    static c d(@NonNull Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Activity is null");
        }
        String str = f88728b.get(activity);
        if (str == null) {
            return null;
        }
        return f88729c.get(str);
    }

    @NonNull
    @MainThread
    static c e(@NonNull Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Activity is null");
        }
        Map<Activity, String> map = f88728b;
        String string = map.get(activity);
        if (string == null) {
            string = UUID.randomUUID().toString();
            map.put(activity, string);
            if (map.size() == 1) {
                activity.getApplication().registerActivityLifecycleCallbacks(f88730d);
                if (f88727a) {
                    Log.d("PresenterManager", "Registering ActivityLifecycleCallbacks");
                }
            }
        }
        Map<String, c> map2 = f88729c;
        c cVar = map2.get(string);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        map2.put(string, cVar2);
        return cVar2;
    }

    @Nullable
    public static <P> P f(@NonNull Activity activity, @NonNull String str) {
        if (activity == null) {
            throw new NullPointerException("Activity is null");
        }
        if (str == null) {
            throw new NullPointerException("View id is null");
        }
        c cVarD = d(activity);
        if (cVarD == null) {
            return null;
        }
        return (P) cVarD.b(str);
    }

    public static void g(@NonNull Activity activity, @NonNull String str, @NonNull u4.a<? extends u4.b> aVar) {
        if (activity == null) {
            throw new NullPointerException("Activity is null");
        }
        e(activity).c(str, aVar);
    }

    public static void h(@NonNull Activity activity, @NonNull String str) {
        if (activity == null) {
            throw new NullPointerException("Activity is null");
        }
        c cVarD = d(activity);
        if (cVarD != null) {
            cVarD.d(str);
        }
    }

    /* JADX INFO: compiled from: PresenterManager.java */
    static class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            String string;
            if (bundle == null || (string = bundle.getString("com.hannesdorfmann.mosby3.MosbyPresenterManagerActivityId")) == null) {
                return;
            }
            g.f88728b.put(activity, string);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            String str;
            if (!activity.isChangingConfigurations() && (str = (String) g.f88728b.get(activity)) != null) {
                c cVar = (c) g.f88729c.get(str);
                if (cVar != null) {
                    cVar.a();
                    g.f88729c.remove(str);
                }
                if (g.f88729c.isEmpty()) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks(g.f88730d);
                    if (g.f88727a) {
                        Log.d("PresenterManager", "Unregistering ActivityLifecycleCallbacks");
                    }
                }
            }
            g.f88728b.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            String str = (String) g.f88728b.get(activity);
            if (str != null) {
                bundle.putString("com.hannesdorfmann.mosby3.MosbyPresenterManagerActivityId", str);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }
}

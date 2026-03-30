package g80;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: LiveDataUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Application f76470a;

    public static <T extends CharSequence> boolean b(MutableLiveData<p20.a<T>> mutableLiveData, @StringRes int i11) {
        if (mutableLiveData.getValue() == null) {
            return false;
        }
        return TextUtils.equals(mutableLiveData.getValue().c(), f76470a.getString(i11));
    }

    public static <T> boolean c(MutableLiveData<T> mutableLiveData, T t11) {
        if (mutableLiveData.getValue() == null && t11 == null) {
            return true;
        }
        if (mutableLiveData.getValue() == null || t11 == null) {
            return false;
        }
        return mutableLiveData.getValue().equals(t11);
    }

    public static <T> void d(LiveData<p20.a<T>> liveData, LifecycleOwner lifecycleOwner, h80.b<T> bVar) {
        e(liveData, lifecycleOwner, bVar, null);
    }

    public static <T> void e(LiveData<p20.a<T>> liveData, LifecycleOwner lifecycleOwner, final h80.b<T> bVar, final Runnable runnable) {
        liveData.observe(lifecycleOwner, new Observer() { // from class: g80.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                i.k(bVar, runnable, (p20.a) obj);
            }
        });
    }

    @NonNull
    public static <T> T f(MutableLiveData<T> mutableLiveData, @NonNull T t11) {
        return mutableLiveData.getValue() == null ? t11 : mutableLiveData.getValue();
    }

    public static boolean g(MutableLiveData<String> mutableLiveData) {
        if (mutableLiveData == null || mutableLiveData.getValue() == null) {
            return true;
        }
        return TextUtils.isEmpty(mutableLiveData.getValue());
    }

    public static boolean h(MutableLiveData<Boolean> mutableLiveData) {
        return (mutableLiveData.getValue() == null || mutableLiveData.getValue().booleanValue()) ? false : true;
    }

    public static boolean i(MutableLiveData<Boolean> mutableLiveData) {
        return mutableLiveData.getValue() == null || !mutableLiveData.getValue().booleanValue();
    }

    public static boolean j(MutableLiveData<Boolean> mutableLiveData) {
        return mutableLiveData.getValue() != null && mutableLiveData.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(h80.b bVar, Runnable runnable, p20.a aVar) {
        if (aVar == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        Object objA = aVar.a();
        if (objA != null) {
            bVar.a(objA);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public static void l(Application application) {
        f76470a = application;
    }
}

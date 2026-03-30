package com.tplink.iot.viewmodel.iotplug.factory;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
public class IoTKasaViewModelFactory extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f58871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KasaDeviceContext f58872b;

    public IoTKasaViewModelFactory(@NonNull FragmentActivity fragmentActivity, String str) {
        this.f58871a = b(fragmentActivity);
        this.f58872b = TPIoTClientManager.C1(str);
    }

    private static Activity a(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create IoTKasaViewModelFactory for detached fragment");
    }

    private static Application b(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public <T extends ViewModel> T create(@NonNull Class<T> cls) {
        try {
            return cls.getConstructor(Application.class, KasaDeviceContext.class).newInstance(this.f58871a, this.f58872b);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException("Cannot create an instance of " + cls, e13);
        } catch (InvocationTargetException e14) {
            throw new RuntimeException("Cannot create an instance of " + cls, e14);
        }
    }

    public IoTKasaViewModelFactory(@NonNull Fragment fragment, String str) {
        this.f58871a = b(a(fragment));
        this.f58872b = TPIoTClientManager.C1(str);
    }
}

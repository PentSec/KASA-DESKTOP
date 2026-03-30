package com.tplink.iot.viewmodel.ipcamera.factory;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
public class CameraViewModelFactory extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f58905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPCameraDeviceContext f58906b;

    public CameraViewModelFactory(@NonNull FragmentActivity fragmentActivity, String str) {
        this.f58905a = b(fragmentActivity);
        this.f58906b = TPIoTClientManager.Y0(str);
    }

    private static Activity a(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create IoTViewModelFactory for detached fragment");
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
            return cls.getConstructor(Application.class, TPCameraDeviceContext.class).newInstance(this.f58905a, this.f58906b);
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

    public CameraViewModelFactory(@NonNull Fragment fragment, String str) {
        this.f58905a = b(a(fragment));
        this.f58906b = TPIoTClientManager.Y0(str);
    }
}

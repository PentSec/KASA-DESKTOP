package com.tplink.iot.viewmodel.iotplug.factory;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
public class TPBaseDeviceViewModelFactory extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f58875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPBaseDeviceContext f58876b;

    public TPBaseDeviceViewModelFactory(@NonNull FragmentActivity fragmentActivity, String str) {
        this.f58875a = b(fragmentActivity);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            this.f58876b = TPIoTClientManager.C1(str);
            return;
        }
        if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
            this.f58876b = TPIoTClientManager.Y0(str);
        } else if (baseALIoTDeviceW0 instanceof ALRobotDevice) {
            this.f58876b = TPIoTClientManager.I1(str);
        } else {
            this.f58876b = TPIoTClientManager.M1(str);
        }
    }

    private static Activity a(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create TPBaseDeviceViewModelFactory for detached fragment");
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
            return cls.getConstructor(Application.class, TPBaseDeviceContext.class).newInstance(this.f58875a, this.f58876b);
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

    public TPBaseDeviceViewModelFactory(@NonNull Fragment fragment, String str) {
        this.f58875a = b(a(fragment));
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            this.f58876b = TPIoTClientManager.C1(str);
            return;
        }
        if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
            this.f58876b = TPIoTClientManager.Y0(str);
        } else if (baseALIoTDeviceW0 instanceof ALRobotDevice) {
            this.f58876b = TPIoTClientManager.I1(str);
        } else {
            this.f58876b = TPIoTClientManager.M1(str);
        }
    }
}

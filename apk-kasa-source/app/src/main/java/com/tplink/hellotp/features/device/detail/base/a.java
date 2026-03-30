package com.tplink.hellotp.features.device.detail.base;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.c;
import com.tplink.hellotp.features.device.detail.common.image.DeviceDetailImageResolver;
import com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.lang.ref.WeakReference;
import x7.i;

/* JADX INFO: compiled from: DetailFragmentDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Fragment> f12745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f12746b;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.base.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DetailFragmentDelegate.java */
    public static class AsyncTaskC0247a extends AsyncTask<DeviceContext, Void, StateListDrawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f12747a;

        protected AsyncTaskC0247a(a aVar) {
            this.f12747a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StateListDrawable doInBackground(DeviceContext... deviceContextArr) {
            if (deviceContextArr.length < 1) {
                return null;
            }
            DeviceContext deviceContext = deviceContextArr[0];
            Fragment fragment = (Fragment) this.f12747a.f12745a.get();
            if (fragment == null || fragment.getContext() == null) {
                return null;
            }
            return this.f12747a.f(fragment.getContext(), deviceContext);
        }

        @Nullable
        public Fragment b() {
            return this.f12747a.e();
        }
    }

    public a(Fragment fragment) {
        this.f12745a = new WeakReference<>(fragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment e() {
        return this.f12745a.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StateListDrawable f(Context context, DeviceContext deviceContext) {
        if (this.f12746b == null) {
            this.f12746b = new DeviceDetailImageResolver(context, new DevicePortraitRepository(context));
        }
        return this.f12746b.a(deviceContext);
    }

    @NonNull
    public DeviceContext d() {
        Fragment fragmentE = e();
        if (fragmentE == null) {
            return new DeviceContextImpl();
        }
        if (fragmentE.getArguments() != null) {
            String string = fragmentE.getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                if (fragmentE.getContext() == null) {
                    return new DeviceContextImpl();
                }
                i iVarU = i.u();
                if (iVarU != null && iVarU.c() != null) {
                    DeviceContext deviceContextZ = iVarU.c().z(string);
                    return deviceContextZ == null ? new DeviceContextImpl() : deviceContextZ;
                }
            }
        }
        return new DeviceContextImpl();
    }
}

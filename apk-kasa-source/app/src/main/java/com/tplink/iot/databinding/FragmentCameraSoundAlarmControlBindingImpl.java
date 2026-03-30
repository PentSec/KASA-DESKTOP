package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraSoundAlarmControlBindingImpl extends FragmentCameraSoundAlarmControlBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31841g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31842i = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f31844f;

    public FragmentCameraSoundAlarmControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f31841g, f31842i));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31844f |= 2;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31844f |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCameraSoundAlarmControlBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31839c = onClickListener;
        synchronized (this) {
            this.f31844f |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentCameraSoundAlarmControlBinding
    public void e(@Nullable CameraControlViewModel cameraControlViewModel) {
        this.f31840d = cameraControlViewModel;
        synchronized (this) {
            this.f31844f |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f31844f     // Catch: java.lang.Throwable -> L78
            r2 = 0
            r15.f31844f = r2     // Catch: java.lang.Throwable -> L78
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L78
            android.view.View$OnClickListener r4 = r15.f31839c
            com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel r5 = r15.f31840d
            r6 = 20
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 27
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 26
            r10 = 25
            r12 = 0
            if (r7 == 0) goto L55
            long r13 = r0 & r10
            int r7 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r7 == 0) goto L38
            if (r5 == 0) goto L2a
            androidx.databinding.ObservableField r7 = r5.A()
            goto L2b
        L2a:
            r7 = r12
        L2b:
            r13 = 0
            r15.updateRegistration(r13, r7)
            if (r7 == 0) goto L38
            java.lang.Object r7 = r7.get()
            java.lang.String r7 = (java.lang.String) r7
            goto L39
        L38:
            r7 = r12
        L39:
            long r13 = r0 & r8
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L56
            if (r5 == 0) goto L46
            androidx.databinding.ObservableField r5 = r5.y()
            goto L47
        L46:
            r5 = r12
        L47:
            r13 = 1
            r15.updateRegistration(r13, r5)
            if (r5 == 0) goto L56
            java.lang.Object r5 = r5.get()
            r12 = r5
            java.lang.String r12 = (java.lang.String) r12
            goto L56
        L55:
            r7 = r12
        L56:
            if (r6 == 0) goto L62
            com.tplink.libbaseui.base.widget.ItemSettingLayout r5 = r15.f31837a
            r5.setOnClickListener(r4)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r5 = r15.f31838b
            r5.setOnClickListener(r4)
        L62:
            long r4 = r0 & r8
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L6d
            com.tplink.libbaseui.base.widget.ItemSettingLayout r4 = r15.f31837a
            com.tplink.iot.Utils.extension.b.h(r4, r12)
        L6d:
            long r0 = r0 & r10
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L77
            com.tplink.libbaseui.base.widget.ItemSettingLayout r0 = r15.f31838b
            com.tplink.iot.Utils.extension.b.h(r0, r7)
        L77:
            return
        L78:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L78
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraSoundAlarmControlBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31844f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31844f = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((CameraControlViewModel) obj);
        }
        return true;
    }

    private FragmentCameraSoundAlarmControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[1]);
        this.f31844f = -1L;
        this.f31837a.setTag(null);
        this.f31838b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31843e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

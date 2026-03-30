package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraLightingControlBindingImpl extends FragmentCameraLightingControlBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31779v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31780w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f31781r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f31782s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31780w = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 4);
        sparseIntArray.put(R.id.rb_turn_on, 5);
        sparseIntArray.put(R.id.rb_turn_off, 6);
        sparseIntArray.put(R.id.rb_turn_reverse, 7);
        sparseIntArray.put(R.id.rb_increase_brightness, 8);
        sparseIntArray.put(R.id.rb_decrease_brightness, 9);
        sparseIntArray.put(R.id.ll_turn_on_setting, 10);
    }

    public FragmentCameraLightingControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f31779v, f31780w));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31782s |= 1;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31782s |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCameraLightingControlBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31777p = onClickListener;
        synchronized (this) {
            this.f31782s |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentCameraLightingControlBinding
    public void e(@Nullable CameraControlViewModel cameraControlViewModel) {
        this.f31778q = cameraControlViewModel;
        synchronized (this) {
            this.f31782s |= 8;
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
            long r0 = r15.f31782s     // Catch: java.lang.Throwable -> L7d
            r2 = 0
            r15.f31782s = r2     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L7d
            android.view.View$OnClickListener r4 = r15.f31777p
            com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel r5 = r15.f31778q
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
            androidx.databinding.ObservableField r7 = r5.H()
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
            androidx.databinding.ObservableField r5 = r5.I()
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
            if (r6 == 0) goto L67
            com.tplink.libbaseui.base.widget.ItemSettingLayout r5 = r15.f31767a
            r5.setOnClickListener(r4)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r5 = r15.f31768b
            r5.setOnClickListener(r4)
            android.widget.LinearLayout r5 = r15.f31769c
            r5.setOnClickListener(r4)
        L67:
            long r4 = r0 & r8
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L72
            com.tplink.libbaseui.base.widget.ItemSettingLayout r4 = r15.f31767a
            com.tplink.iot.Utils.extension.b.h(r4, r12)
        L72:
            long r0 = r0 & r10
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L7c
            com.tplink.libbaseui.base.widget.ItemSettingLayout r0 = r15.f31768b
            com.tplink.iot.Utils.extension.b.h(r0, r7)
        L7c:
            return
        L7d:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L7d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraLightingControlBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31782s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31782s = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableField) obj, i12);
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

    private FragmentCameraLightingControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[3], (LinearLayout) objArr[1], (LinearLayout) objArr[10], (RadioGroup) objArr[4], (RadioButton) objArr[9], (RadioButton) objArr[8], (RadioButton) objArr[6], (RadioButton) objArr[5], (RadioButton) objArr[7]);
        this.f31782s = -1L;
        this.f31767a.setTag(null);
        this.f31768b.setTag(null);
        this.f31769c.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f31781r = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

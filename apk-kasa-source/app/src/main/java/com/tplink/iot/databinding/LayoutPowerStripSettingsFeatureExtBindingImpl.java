package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutPowerStripSettingsFeatureExtBindingImpl extends LayoutPowerStripSettingsFeatureExtBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37759k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37760o = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37761g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f37762i;

    public LayoutPowerStripSettingsFeatureExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f37759k, f37760o));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37762i |= 2;
        }
        return true;
    }

    private boolean e(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37762i |= 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f37762i     // Catch: java.lang.Throwable -> Lc4
            r4 = 0
            r1.f37762i = r4     // Catch: java.lang.Throwable -> Lc4
            monitor-exit(r17)     // Catch: java.lang.Throwable -> Lc4
            com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel r0 = r1.f37758f
            android.view.View$OnClickListener r6 = r1.f37757e
            r7 = 23
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 22
            r10 = 21
            r12 = 0
            r13 = 0
            r14 = 0
            if (r7 == 0) goto L72
            long r15 = r2 & r10
            int r7 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r7 == 0) goto L36
            if (r0 == 0) goto L29
            androidx.lifecycle.LiveData r7 = r0.a0()
            goto L2a
        L29:
            r7 = r13
        L2a:
            r1.updateLiveDataRegistration(r12, r7)
            if (r7 == 0) goto L36
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            goto L37
        L36:
            r7 = r13
        L37:
            long r15 = r2 & r8
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L71
            if (r0 == 0) goto L44
            androidx.lifecycle.LiveData r0 = r0.h0()
            goto L45
        L44:
            r0 = r13
        L45:
            r12 = 1
            r1.updateLiveDataRegistration(r12, r0)
            if (r0 == 0) goto L52
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            java.lang.Boolean r13 = (java.lang.Boolean) r13
        L52:
            boolean r0 = androidx.databinding.ViewDataBinding.safeUnbox(r13)
            if (r15 == 0) goto L60
            if (r0 == 0) goto L5d
            r13 = 64
            goto L5f
        L5d:
            r13 = 32
        L5f:
            long r2 = r2 | r13
        L60:
            if (r0 == 0) goto L65
            r13 = 1056964608(0x3f000000, float:0.5)
            goto L67
        L65:
            r13 = 1065353216(0x3f800000, float:1.0)
        L67:
            r14 = r13
            r0 = r0 ^ r12
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r12 = androidx.databinding.ViewDataBinding.safeUnbox(r0)
        L71:
            r13 = r7
        L72:
            r15 = 24
            long r15 = r15 & r2
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            long r7 = r2 & r8
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto Lad
            com.tplink.libbaseui.base.widget.ItemSettingLayout r7 = r1.f37753a
            r7.setEnabled(r12)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r7 = r1.f37754b
            r7.setEnabled(r12)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r7 = r1.f37755c
            r7.setEnabled(r12)
            androidx.recyclerview.widget.RecyclerView r7 = r1.f37756d
            r7.setEnabled(r12)
            int r7 = androidx.databinding.ViewDataBinding.getBuildSdkInt()
            r8 = 11
            if (r7 < r8) goto Lad
            com.tplink.libbaseui.base.widget.ItemSettingLayout r7 = r1.f37753a
            r7.setAlpha(r14)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r7 = r1.f37754b
            r7.setAlpha(r14)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r7 = r1.f37755c
            r7.setAlpha(r14)
            androidx.recyclerview.widget.RecyclerView r7 = r1.f37756d
            r7.setAlpha(r14)
        Lad:
            if (r0 == 0) goto Lb9
            com.tplink.libbaseui.base.widget.ItemSettingLayout r0 = r1.f37753a
            r0.setOnClickListener(r6)
            com.tplink.libbaseui.base.widget.ItemSettingLayout r0 = r1.f37755c
            r0.setOnClickListener(r6)
        Lb9:
            long r2 = r2 & r10
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lc3
            com.tplink.libbaseui.base.widget.ItemSettingLayout r0 = r1.f37755c
            com.tplink.iot.Utils.extension.b.h(r0, r13)
        Lc3:
            return
        Lc4:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> Lc4
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutPowerStripSettingsFeatureExtBindingImpl.executeBindings():void");
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f37757e = onClickListener;
        synchronized (this) {
            this.f37762i |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void h(@Nullable PowerStripSettingsViewModel powerStripSettingsViewModel) {
        this.f37758f = powerStripSettingsViewModel;
        synchronized (this) {
            this.f37762i |= 4;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37762i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37762i = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            h((PowerStripSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutPowerStripSettingsFeatureExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ItemSettingLayout) objArr[4], (ItemSettingLayout) objArr[3], (ItemSettingLayout) objArr[2], (RecyclerView) objArr[1]);
        this.f37762i = -1L;
        this.f37753a.setTag(null);
        this.f37754b.setTag(null);
        this.f37755c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37761g = linearLayout;
        linearLayout.setTag(null);
        this.f37756d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

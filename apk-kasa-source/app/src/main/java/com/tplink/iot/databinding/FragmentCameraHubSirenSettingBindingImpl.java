package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.b;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraHubSirenSettingBindingImpl extends FragmentCameraHubSirenSettingBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31703g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31704i = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f31706f;

    public FragmentCameraHubSirenSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f31703g, f31704i));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraHubSirenSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31701c = onClickListener;
        synchronized (this) {
            this.f31706f |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentCameraHubSirenSettingBinding
    public void e(@Nullable String str) {
        this.f31702d = str;
        synchronized (this) {
            this.f31706f |= 2;
        }
        notifyPropertyChanged(BR.sirenDuration);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31706f;
            this.f31706f = 0L;
        }
        View.OnClickListener onClickListener = this.f31701c;
        String str = this.f31702d;
        long j12 = 5 & j11;
        long j13 = j11 & 6;
        if (j12 != 0) {
            this.f31699a.setOnClickListener(onClickListener);
            this.f31700b.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.h(this.f31700b, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31706f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31706f = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (186 != i11) {
                return false;
            }
            e((String) obj);
        }
        return true;
    }

    private FragmentCameraHubSirenSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayout) objArr[1], (ItemSettingLayout) objArr[2]);
        this.f31706f = -1L;
        this.f31699a.setTag(null);
        this.f31700b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31705e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

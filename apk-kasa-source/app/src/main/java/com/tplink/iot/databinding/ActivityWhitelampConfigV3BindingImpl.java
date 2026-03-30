package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWhitelampConfigV3BindingImpl extends ActivityWhitelampConfigV3Binding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30631k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30632o = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30634g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30635i;

    public ActivityWhitelampConfigV3BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30631k, f30632o));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30635i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampConfigV3Binding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30630e = onClickListener;
        synchronized (this) {
            this.f30635i |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampConfigV3Binding
    public void e(@Nullable WhitelampConfigV3ViewModel whitelampConfigV3ViewModel) {
        this.f30629d = whitelampConfigV3ViewModel;
        synchronized (this) {
            this.f30635i |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30635i;
            this.f30635i = 0L;
        }
        View.OnClickListener onClickListener = this.f30630e;
        WhitelampConfigV3ViewModel whitelampConfigV3ViewModel = this.f30629d;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        if (j13 != 0) {
            ObservableBoolean observableBoolean = whitelampConfigV3ViewModel != null ? whitelampConfigV3ViewModel.f60356e : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j13 != 0) {
            b.V(this.f30626a, Boolean.valueOf(zSafeUnbox));
        }
        if (j12 != 0) {
            this.f30627b.setOnClickListener(onClickListener);
            this.f30628c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30635i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30635i = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((WhitelampConfigV3ViewModel) obj);
        }
        return true;
    }

    private ActivityWhitelampConfigV3BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CameraLoadingView) objArr[4], (RelativeLayout) objArr[2], (RelativeLayout) objArr[3]);
        this.f30635i = -1L;
        this.f30626a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30633f = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f30634g = linearLayout;
        linearLayout.setTag(null);
        this.f30627b.setTag(null);
        this.f30628c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

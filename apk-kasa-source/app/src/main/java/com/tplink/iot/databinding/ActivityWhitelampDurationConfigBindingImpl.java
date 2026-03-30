package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWhitelampDurationConfigBindingImpl extends ActivityWhitelampDurationConfigBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30641k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30642o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30644g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30645i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30642o = sparseIntArray;
        sparseIntArray.put(R.id.tv_whitelamp_duration_divider, 3);
        sparseIntArray.put(R.id.duration_list, 4);
    }

    public ActivityWhitelampDurationConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30641k, f30642o));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30645i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampDurationConfigBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30640e = onClickListener;
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampDurationConfigBinding
    public void e(@Nullable WhitelampConfigV3ViewModel whitelampConfigV3ViewModel) {
        this.f30639d = whitelampConfigV3ViewModel;
        synchronized (this) {
            this.f30645i |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30645i;
            this.f30645i = 0L;
        }
        WhitelampConfigV3ViewModel whitelampConfigV3ViewModel = this.f30639d;
        long j12 = j11 & 13;
        if (j12 != 0) {
            ObservableBoolean observableBoolean = whitelampConfigV3ViewModel != null ? whitelampConfigV3ViewModel.f60356e : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            b.V(this.f30637b, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30645i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30645i = 8L;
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

    private ActivityWhitelampDurationConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RecyclerView) objArr[4], (CameraLoadingView) objArr[2], (TextView) objArr[3]);
        this.f30645i = -1L;
        this.f30637b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30643f = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f30644g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

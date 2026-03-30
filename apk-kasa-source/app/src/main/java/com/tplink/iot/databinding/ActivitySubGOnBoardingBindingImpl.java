package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySubGOnBoardingBindingImpl extends ActivitySubGOnBoardingBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29889e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29890f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f29891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f29892d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29890f = sparseIntArray;
        sparseIntArray.put(R.id.content, 1);
    }

    public ActivitySubGOnBoardingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f29889e, f29890f));
    }

    @Override // com.tplink.iot.databinding.ActivitySubGOnBoardingBinding
    public void d(@Nullable SubGViewModel subGViewModel) {
        this.f29888b = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29892d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29892d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29892d = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SubGViewModel) obj);
        return true;
    }

    private ActivitySubGOnBoardingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[1]);
        this.f29892d = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f29891c = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

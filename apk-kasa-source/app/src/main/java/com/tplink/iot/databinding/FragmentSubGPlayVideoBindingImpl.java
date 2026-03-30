package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.ui.PlayerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGPlayVideoBindingImpl extends FragmentSubGPlayVideoBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35259i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35260k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f35261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f35262g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35260k = sparseIntArray;
        sparseIntArray.put(R.id.palyer_view, 3);
        sparseIntArray.put(R.id.rl_network_unstable, 4);
    }

    public FragmentSubGPlayVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f35259i, f35260k));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35258e = onClickListener;
        synchronized (this) {
            this.f35262g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35262g;
            this.f35262g = 0L;
        }
        View.OnClickListener onClickListener = this.f35258e;
        if ((j11 & 3) != 0) {
            this.f35254a.setOnClickListener(onClickListener);
            this.f35255b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35262g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35262g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private FragmentSubGPlayVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[2], (PlayerView) objArr[3], (RelativeLayout) objArr[4]);
        this.f35262g = -1L;
        this.f35254a.setTag(null);
        this.f35255b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f35261f = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

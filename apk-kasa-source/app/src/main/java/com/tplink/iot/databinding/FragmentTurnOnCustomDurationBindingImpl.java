package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.time.TimeMinSecSelectView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTurnOnCustomDurationBindingImpl extends FragmentTurnOnCustomDurationBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35965i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35966k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f35968g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35966k = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.rv_durations, 3);
        sparseIntArray.put(R.id.time_min_sec_select, 4);
    }

    public FragmentTurnOnCustomDurationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f35965i, f35966k));
    }

    @Override // com.tplink.iot.databinding.FragmentTurnOnCustomDurationBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35964e = onClickListener;
        synchronized (this) {
            this.f35968g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35968g;
            this.f35968g = 0L;
        }
        View.OnClickListener onClickListener = this.f35964e;
        if ((j11 & 3) != 0) {
            this.f35960a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35968g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35968g = 2L;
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

    private FragmentTurnOnCustomDurationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (RecyclerView) objArr[3], (TimeMinSecSelectView) objArr[4], (TextView) objArr[2]);
        this.f35968g = -1L;
        this.f35960a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35967f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

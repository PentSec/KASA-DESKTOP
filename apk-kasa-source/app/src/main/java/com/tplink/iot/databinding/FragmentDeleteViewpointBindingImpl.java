package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDeleteViewpointBindingImpl extends FragmentDeleteViewpointBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32565i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32566k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f32568g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32566k = sparseIntArray;
        sparseIntArray.put(R.id.tv_bottom_dialog_title, 4);
    }

    public FragmentDeleteViewpointBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32565i, f32566k));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32564e = onClickListener;
        synchronized (this) {
            this.f32568g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32568g;
            this.f32568g = 0L;
        }
        View.OnClickListener onClickListener = this.f32564e;
        if ((j11 & 3) != 0) {
            this.f32560a.setOnClickListener(onClickListener);
            this.f32562c.setOnClickListener(onClickListener);
            this.f32563d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32568g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32568g = 2L;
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

    private FragmentDeleteViewpointBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.f32568g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32567f = linearLayout;
        linearLayout.setTag(null);
        this.f32560a.setTag(null);
        this.f32562c.setTag(null);
        this.f32563d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

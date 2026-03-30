package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraPatrolModeControlBindingImpl extends FragmentCameraPatrolModeControlBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31809k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31810o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31811g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31812i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31810o = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 2);
        sparseIntArray.put(R.id.rb_enable_patrol_mode, 3);
        sparseIntArray.put(R.id.rb_disable_patrol_mode, 4);
        sparseIntArray.put(R.id.rb_reverse_patrol_mode, 5);
    }

    public FragmentCameraPatrolModeControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31809k, f31810o));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraPatrolModeControlBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31808f = onClickListener;
        synchronized (this) {
            this.f31812i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31812i;
            this.f31812i = 0L;
        }
        View.OnClickListener onClickListener = this.f31808f;
        if ((j11 & 3) != 0) {
            this.f31803a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31812i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31812i = 2L;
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

    private FragmentCameraPatrolModeControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[1], (RadioGroup) objArr[2], (RadioButton) objArr[4], (RadioButton) objArr[3], (RadioButton) objArr[5]);
        this.f31812i = -1L;
        this.f31803a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31811g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

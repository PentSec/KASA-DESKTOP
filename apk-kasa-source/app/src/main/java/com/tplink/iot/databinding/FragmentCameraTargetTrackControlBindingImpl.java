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
public class FragmentCameraTargetTrackControlBindingImpl extends FragmentCameraTargetTrackControlBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31865k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31866o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31867g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31868i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31866o = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 2);
        sparseIntArray.put(R.id.rb_enable_target_track, 3);
        sparseIntArray.put(R.id.rb_disable_target_track, 4);
        sparseIntArray.put(R.id.rb_reverse_target_track, 5);
    }

    public FragmentCameraTargetTrackControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31865k, f31866o));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraTargetTrackControlBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31864f = onClickListener;
        synchronized (this) {
            this.f31868i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31868i;
            this.f31868i = 0L;
        }
        View.OnClickListener onClickListener = this.f31864f;
        if ((j11 & 3) != 0) {
            this.f31859a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31868i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31868i = 2L;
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

    private FragmentCameraTargetTrackControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[1], (RadioGroup) objArr[2], (RadioButton) objArr[4], (RadioButton) objArr[3], (RadioButton) objArr[5]);
        this.f31868i = -1L;
        this.f31859a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31867g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

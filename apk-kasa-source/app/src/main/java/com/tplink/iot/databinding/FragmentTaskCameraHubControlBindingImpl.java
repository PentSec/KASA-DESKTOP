package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTaskCameraHubControlBindingImpl extends FragmentTaskCameraHubControlBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35726p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35727q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final FrameLayout f35728k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35729o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35727q = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 3);
        sparseIntArray.put(R.id.rb_mute_ring, 4);
        sparseIntArray.put(R.id.rb_ring, 5);
        sparseIntArray.put(R.id.ll_siren_setting, 6);
        sparseIntArray.put(R.id.fragment_container, 7);
    }

    public FragmentTaskCameraHubControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35726p, f35727q));
    }

    @Override // com.tplink.iot.databinding.FragmentTaskCameraHubControlBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35725i = onClickListener;
        synchronized (this) {
            this.f35729o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35729o;
            this.f35729o = 0L;
        }
        View.OnClickListener onClickListener = this.f35725i;
        if ((j11 & 3) != 0) {
            this.f35719b.setOnClickListener(onClickListener);
            this.f35720c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35729o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35729o = 2L;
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

    private FragmentTaskCameraHubControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[7], (ItemSettingLayout) objArr[1], (ItemSettingLayout) objArr[2], (LinearLayout) objArr[6], (RadioGroup) objArr[3], (RadioButton) objArr[4], (RadioButton) objArr[5]);
        this.f35729o = -1L;
        this.f35719b.setTag(null);
        this.f35720c.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f35728k = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

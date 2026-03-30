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
public class FragmentTaskHubControlBindingImpl extends FragmentTaskHubControlBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35748p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35749q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final FrameLayout f35750k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35751o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35749q = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 3);
        sparseIntArray.put(R.id.rb_mute_ring, 4);
        sparseIntArray.put(R.id.rb_ring, 5);
        sparseIntArray.put(R.id.ll_alarm_config, 6);
        sparseIntArray.put(R.id.fragment_container, 7);
    }

    public FragmentTaskHubControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35748p, f35749q));
    }

    @Override // com.tplink.iot.databinding.FragmentTaskHubControlBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35747i = onClickListener;
        synchronized (this) {
            this.f35751o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35751o;
            this.f35751o = 0L;
        }
        View.OnClickListener onClickListener = this.f35747i;
        if ((j11 & 3) != 0) {
            this.f35740a.setOnClickListener(onClickListener);
            this.f35741b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35751o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35751o = 2L;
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

    private FragmentTaskHubControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[1], (FrameLayout) objArr[7], (LinearLayout) objArr[6], (RadioGroup) objArr[3], (RadioButton) objArr[4], (RadioButton) objArr[5]);
        this.f35751o = -1L;
        this.f35740a.setTag(null);
        this.f35741b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f35750k = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

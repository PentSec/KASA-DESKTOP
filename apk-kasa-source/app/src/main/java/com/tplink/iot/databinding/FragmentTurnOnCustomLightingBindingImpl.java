package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.BulbBrightnessViewV2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTurnOnCustomLightingBindingImpl extends FragmentTurnOnCustomLightingBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35977o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35978p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35979k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35978p = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.rb_last_states, 3);
        sparseIntArray.put(R.id.rb_light_setting, 4);
        sparseIntArray.put(R.id.layout_light_setting, 5);
        sparseIntArray.put(R.id.set_lighting_brightness_view, 6);
    }

    public FragmentTurnOnCustomLightingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35977o, f35978p));
    }

    @Override // com.tplink.iot.databinding.FragmentTurnOnCustomLightingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35976i = onClickListener;
        synchronized (this) {
            this.f35979k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35979k;
            this.f35979k = 0L;
        }
        View.OnClickListener onClickListener = this.f35976i;
        if ((j11 & 3) != 0) {
            this.f35969a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35979k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35979k = 2L;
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

    private FragmentTurnOnCustomLightingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (LinearLayout) objArr[5], (RadioGroup) objArr[0], (RadioButton) objArr[3], (RadioButton) objArr[4], (BulbBrightnessViewV2) objArr[6], (TextView) objArr[2]);
        this.f35979k = -1L;
        this.f35969a.setTag(null);
        this.f35971c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

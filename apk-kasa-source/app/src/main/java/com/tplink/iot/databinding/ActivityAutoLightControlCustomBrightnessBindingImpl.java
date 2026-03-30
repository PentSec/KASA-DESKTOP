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
import com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAutoLightControlCustomBrightnessBindingImpl extends ActivityAutoLightControlCustomBrightnessBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25626r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25627s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25628p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25629q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25627s = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 6);
        sparseIntArray.put(R.id.seekbar_luminance, 7);
        sparseIntArray.put(R.id.tv_luminance_title, 8);
        sparseIntArray.put(R.id.tv_current_luminance, 9);
    }

    public ActivityAutoLightControlCustomBrightnessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f25626r, f25627s));
    }

    @Override // com.tplink.iot.databinding.ActivityAutoLightControlCustomBrightnessBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25625o = onClickListener;
        synchronized (this) {
            this.f25629q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25629q;
            this.f25629q = 0L;
        }
        View.OnClickListener onClickListener = this.f25625o;
        if ((j11 & 3) != 0) {
            this.f25616a.setOnClickListener(onClickListener);
            this.f25618c.setOnClickListener(onClickListener);
            this.f25619d.setOnClickListener(onClickListener);
            this.f25620e.setOnClickListener(onClickListener);
            this.f25621f.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25629q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25629q = 2L;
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

    private ActivityAutoLightControlCustomBrightnessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (RadioGroup) objArr[6], (RadioButton) objArr[4], (RadioButton) objArr[3], (RadioButton) objArr[1], (RadioButton) objArr[2], (RangeableLabelSeekbar) objArr[7], (TextView) objArr[9], (TextView) objArr[8]);
        this.f25629q = -1L;
        this.f25616a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25628p = linearLayout;
        linearLayout.setTag(null);
        this.f25618c.setTag(null);
        this.f25619d.setTag(null);
        this.f25620e.setTag(null);
        this.f25621f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

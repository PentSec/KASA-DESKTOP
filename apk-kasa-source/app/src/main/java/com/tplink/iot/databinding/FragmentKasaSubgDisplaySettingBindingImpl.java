package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSubgDisplaySettingBindingImpl extends FragmentKasaSubgDisplaySettingBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33114w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33115x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33116s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f33117v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33115x = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 10);
        sparseIntArray.put(R.id.ll_low_battery, 11);
        sparseIntArray.put(R.id.trv_display_choose_tip_tv, 12);
    }

    public FragmentKasaSubgDisplaySettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f33114w, f33115x));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaSubgDisplaySettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33113r = onClickListener;
        synchronized (this) {
            this.f33117v |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33117v;
            this.f33117v = 0L;
        }
        View.OnClickListener onClickListener = this.f33113r;
        if ((j11 & 3) != 0) {
            this.f33101a.setOnClickListener(onClickListener);
            this.f33102b.setOnClickListener(onClickListener);
            this.f33103c.setOnClickListener(onClickListener);
            this.f33104d.setOnClickListener(onClickListener);
            this.f33105e.setOnClickListener(onClickListener);
            this.f33106f.setOnClickListener(onClickListener);
            this.f33107g.setOnClickListener(onClickListener);
            this.f33108i.setOnClickListener(onClickListener);
            this.f33112q.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33117v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33117v = 2L;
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

    private FragmentKasaSubgDisplaySettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[7], (Button) objArr[8], (TextView) objArr[9], (ImageView) objArr[5], (ImageView) objArr[1], (TextViewPlus) objArr[3], (ImageView) objArr[2], (TextViewPlus) objArr[4], (LinearLayout) objArr[11], (TextViewPlus) objArr[10], (TextViewPlus) objArr[12], (ImageView) objArr[6]);
        this.f33117v = -1L;
        this.f33101a.setTag(null);
        this.f33102b.setTag(null);
        this.f33103c.setTag(null);
        this.f33104d.setTag(null);
        this.f33105e.setTag(null);
        this.f33106f.setTag(null);
        this.f33107g.setTag(null);
        this.f33108i.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33116s = constraintLayout;
        constraintLayout.setTag(null);
        this.f33112q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

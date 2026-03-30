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
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSelectCustomTimeBindingImpl extends FragmentSelectCustomTimeBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34685q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34686r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34688p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34686r = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.inner_time_select_view, 8);
    }

    public FragmentSelectCustomTimeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f34685q, f34686r));
    }

    @Override // com.tplink.iot.databinding.FragmentSelectCustomTimeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34684k = onClickListener;
        synchronized (this) {
            this.f34688p |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34688p;
            this.f34688p = 0L;
        }
        View.OnClickListener onClickListener = this.f34684k;
        if ((j11 & 3) != 0) {
            this.f34677b.setOnClickListener(onClickListener);
            this.f34678c.setOnClickListener(onClickListener);
            this.f34679d.setOnClickListener(onClickListener);
            this.f34680e.setOnClickListener(onClickListener);
            this.f34681f.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34688p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34688p = 2L;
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

    private FragmentSelectCustomTimeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (InnerTimePicker) objArr[8], (ItemSunriseSunsetSetting) objArr[5], (ItemSunriseSunsetSetting) objArr[3], (ItemSunriseSunsetSetting) objArr[4], (ImageView) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[6], (TextView) objArr[7]);
        this.f34688p = -1L;
        this.f34677b.setTag(null);
        this.f34678c.setTag(null);
        this.f34679d.setTag(null);
        this.f34680e.setTag(null);
        this.f34681f.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34687o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

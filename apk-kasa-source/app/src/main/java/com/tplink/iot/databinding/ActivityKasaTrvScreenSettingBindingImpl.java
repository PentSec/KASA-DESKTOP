package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvScreenSettingBindingImpl extends ActivityKasaTrvScreenSettingBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27746q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27747r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f27749p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27747r = sparseIntArray;
        sparseIntArray.put(R.id.trv_display_choose_tip_tv, 7);
    }

    public ActivityKasaTrvScreenSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f27746q, f27747r));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27744i = onClickListener;
        synchronized (this) {
            this.f27749p |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void e(@Nullable TRVSettingsViewModel tRVSettingsViewModel) {
        this.f27745k = tRVSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27749p;
            this.f27749p = 0L;
        }
        View.OnClickListener onClickListener = this.f27744i;
        if ((j11 & 6) != 0) {
            this.f27737a.setOnClickListener(onClickListener);
            this.f27738b.setOnClickListener(onClickListener);
            this.f27739c.setOnClickListener(onClickListener);
            this.f27740d.setOnClickListener(onClickListener);
            this.f27741e.setOnClickListener(onClickListener);
            this.f27743g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27749p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27749p = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (178 == i11) {
            e((TRVSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaTrvScreenSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (ImageView) objArr[1], (TextViewPlus) objArr[3], (ImageView) objArr[2], (TextViewPlus) objArr[4], (TextViewPlus) objArr[7], (ImageView) objArr[6]);
        this.f27749p = -1L;
        this.f27737a.setTag(null);
        this.f27738b.setTag(null);
        this.f27739c.setTag(null);
        this.f27740d.setTag(null);
        this.f27741e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27748o = linearLayout;
        linearLayout.setTag(null);
        this.f27743g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

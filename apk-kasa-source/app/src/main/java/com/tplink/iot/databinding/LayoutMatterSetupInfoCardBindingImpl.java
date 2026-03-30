package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutMatterSetupInfoCardBindingImpl extends LayoutMatterSetupInfoCardBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37599v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37600w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f37601s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37600w = sparseIntArray;
        sparseIntArray.put(R.id.barrier_divider_1, 5);
        sparseIntArray.put(R.id.divider1, 6);
        sparseIntArray.put(R.id.tv_expire_time_1, 7);
        sparseIntArray.put(R.id.layout_matter_info_1, 8);
        sparseIntArray.put(R.id.iv_matter_logo_1, 9);
        sparseIntArray.put(R.id.iv_qr_code_1, 10);
        sparseIntArray.put(R.id.tv_numeric_code_1, 11);
    }

    public LayoutMatterSetupInfoCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f37599v, f37600w));
    }

    @Override // com.tplink.iot.databinding.LayoutMatterSetupInfoCardBinding
    public void d(@Nullable MatterSetupCodeViewModel matterSetupCodeViewModel) {
        this.f37598r = matterSetupCodeViewModel;
        synchronized (this) {
            this.f37601s |= 1;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String strT;
        int iQ;
        String strR;
        String strS;
        synchronized (this) {
            j11 = this.f37601s;
            this.f37601s = 0L;
        }
        MatterSetupCodeViewModel matterSetupCodeViewModel = this.f37598r;
        long j12 = j11 & 3;
        if (j12 == 0 || matterSetupCodeViewModel == null) {
            strT = null;
            iQ = 0;
            strR = null;
            strS = null;
        } else {
            strT = matterSetupCodeViewModel.t();
            strR = matterSetupCodeViewModel.r();
            strS = matterSetupCodeViewModel.s();
            iQ = matterSetupCodeViewModel.q();
        }
        if (j12 != 0) {
            this.f37589d.setImageResource(iQ);
            TextViewBindingAdapter.setText(this.f37593i, strT);
            TextViewBindingAdapter.setText(this.f37595o, strR);
            TextViewBindingAdapter.setText(this.f37596p, strS);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37601s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37601s = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((MatterSetupCodeViewModel) obj);
        return true;
    }

    private LayoutMatterSetupInfoCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Barrier) objArr[5], (CardView) objArr[0], (View) objArr[6], (ImageView) objArr[1], (ImageView) objArr[9], (ImageView) objArr[10], (ConstraintLayout) objArr[8], (TextView) objArr[3], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[11]);
        this.f37601s = -1L;
        this.f37587b.setTag(null);
        this.f37589d.setTag(null);
        this.f37593i.setTag(null);
        this.f37595o.setTag(null);
        this.f37596p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentMatterSetupCodeBindingImpl extends FragmentMatterSetupCodeBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L;

    @Nullable
    private static final SparseIntArray M;

    @NonNull
    private final LinearLayout B;

    @NonNull
    private final ConstraintLayout H;
    private long I;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(20);
        L = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_matter_setup_info_card"}, new int[]{9}, new int[]{R.layout.layout_matter_setup_info_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.card_info, 10);
        sparseIntArray.put(R.id.barrier_divider, 11);
        sparseIntArray.put(R.id.divider, 12);
        sparseIntArray.put(R.id.layout_content, 13);
        sparseIntArray.put(R.id.iv_matter_logo, 14);
        sparseIntArray.put(R.id.iv_qr_code, 15);
        sparseIntArray.put(R.id.rect_loading_view, 16);
        sparseIntArray.put(R.id.tv_numeric_code, 17);
        sparseIntArray.put(R.id.tv_note, 18);
        sparseIntArray.put(R.id.toast_tip_bar, 19);
    }

    public FragmentMatterSetupCodeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, L, M));
    }

    private boolean f(LayoutMatterSetupInfoCardBinding layoutMatterSetupInfoCardBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentMatterSetupCodeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.A = onClickListener;
        synchronized (this) {
            this.I |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentMatterSetupCodeBinding
    public void e(@Nullable MatterSetupCodeViewModel matterSetupCodeViewModel) {
        this.f33505z = matterSetupCodeViewModel;
        synchronized (this) {
            this.I |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String str;
        int i11;
        int i12;
        boolean z11;
        String str2;
        String str3;
        String strS;
        int iQ;
        String strT;
        String strR;
        synchronized (this) {
            j11 = this.I;
            this.I = 0L;
        }
        View.OnClickListener onClickListener = this.A;
        MatterSetupCodeViewModel matterSetupCodeViewModel = this.f33505z;
        long j12 = j11 & 26;
        if (j12 != 0) {
            if ((j11 & 24) == 0 || matterSetupCodeViewModel == null) {
                strS = null;
                iQ = 0;
                strT = null;
                strR = null;
            } else {
                strS = matterSetupCodeViewModel.s();
                iQ = matterSetupCodeViewModel.q();
                strT = matterSetupCodeViewModel.t();
                strR = matterSetupCodeViewModel.r();
            }
            LiveData<Boolean> liveDataW = matterSetupCodeViewModel != null ? matterSetupCodeViewModel.w() : null;
            updateLiveDataRegistration(1, liveDataW);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(liveDataW != null ? liveDataW.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 64L : 32L;
            }
            int i13 = zSafeUnbox ? 0 : 4;
            z11 = zSafeUnbox;
            str = strS;
            i12 = iQ;
            str2 = strT;
            str3 = strR;
            i11 = i13;
        } else {
            str = null;
            i11 = 0;
            i12 = 0;
            z11 = false;
            str2 = null;
            str3 = null;
        }
        if ((24 & j11) != 0) {
            this.f33489c.d(matterSetupCodeViewModel);
            this.f33493g.setImageResource(i12);
            TextViewBindingAdapter.setText(this.f33499r, str2);
            TextViewBindingAdapter.setText(this.f33500s, str3);
            TextViewBindingAdapter.setText(this.f33501v, str);
        }
        if ((26 & j11) != 0) {
            this.f33491e.setVisibility(i11);
            b.k(this.f33504y, z11);
        }
        if ((j11 & 20) != 0) {
            this.f33492f.setOnClickListener(onClickListener);
            this.f33504y.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f33489c);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return this.f33489c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I = 16L;
        }
        this.f33489c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LayoutMatterSetupInfoCardBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33489c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((MatterSetupCodeViewModel) obj);
        }
        return true;
    }

    private FragmentMatterSetupCodeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Barrier) objArr[11], (CardView) objArr[10], (LayoutMatterSetupInfoCardBinding) objArr[9], (View) objArr[12], (Group) objArr[6], (ImageView) objArr[7], (ImageView) objArr[2], (ImageView) objArr[14], (ImageView) objArr[15], (ConstraintLayout) objArr[13], (RectLoadingView) objArr[16], (ToastTipBarView) objArr[19], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[18], (TextView) objArr[17], (TextView) objArr[8]);
        this.I = -1L;
        setContainedBinding(this.f33489c);
        this.f33491e.setTag(null);
        this.f33492f.setTag(null);
        this.f33493g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.B = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        this.f33499r.setTag(null);
        this.f33500s.setTag(null);
        this.f33501v.setTag(null);
        this.f33504y.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

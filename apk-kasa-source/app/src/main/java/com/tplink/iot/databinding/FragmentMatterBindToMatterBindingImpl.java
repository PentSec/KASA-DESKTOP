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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentMatterBindToMatterBindingImpl extends FragmentMatterBindToMatterBinding {

    @Nullable
    private static final SparseIntArray M1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33483y1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33484p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33485v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private long f33486x1;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(34);
        f33483y1 = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_matter_setup_info_card"}, new int[]{10}, new int[]{R.layout.layout_matter_setup_info_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M1 = sparseIntArray;
        sparseIntArray.put(R.id.tv_bound_title, 11);
        sparseIntArray.put(R.id.cv_bind_platforms, 12);
        sparseIntArray.put(R.id.rv_bind_platforms, 13);
        sparseIntArray.put(R.id.tv_bind_title, 14);
        sparseIntArray.put(R.id.tv_hint, 15);
        sparseIntArray.put(R.id.tv_number1, 16);
        sparseIntArray.put(R.id.tv_step1, 17);
        sparseIntArray.put(R.id.barrier, 18);
        sparseIntArray.put(R.id.tv_number2, 19);
        sparseIntArray.put(R.id.tv_step2, 20);
        sparseIntArray.put(R.id.barrier1, 21);
        sparseIntArray.put(R.id.card_info, 22);
        sparseIntArray.put(R.id.barrier_divider, 23);
        sparseIntArray.put(R.id.divider, 24);
        sparseIntArray.put(R.id.tv_expire_time, 25);
        sparseIntArray.put(R.id.tv_expire_hint, 26);
        sparseIntArray.put(R.id.layout_matter_info, 27);
        sparseIntArray.put(R.id.iv_matter_logo, 28);
        sparseIntArray.put(R.id.iv_qr_code, 29);
        sparseIntArray.put(R.id.rect_loading_view, 30);
        sparseIntArray.put(R.id.tv_numeric_code, 31);
        sparseIntArray.put(R.id.tv_failed_hint, 32);
        sparseIntArray.put(R.id.toast_tip_bar, 33);
    }

    public FragmentMatterBindToMatterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 34, f33483y1, M1));
    }

    private boolean f(LayoutMatterSetupInfoCardBinding layoutMatterSetupInfoCardBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33486x1 |= 2;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33486x1 |= 1;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33486x1 |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentMatterBindToMatterBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33470i1 = onClickListener;
        synchronized (this) {
            this.f33486x1 |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentMatterBindToMatterBinding
    public void e(@Nullable MatterSetupCodeViewModel matterSetupCodeViewModel) {
        this.f33463b1 = matterSetupCodeViewModel;
        synchronized (this) {
            this.f33486x1 |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        boolean zSafeUnbox;
        String str;
        String str2;
        String str3;
        int i12;
        boolean zSafeUnbox2;
        int iQ;
        String strT;
        String strR;
        String strS;
        synchronized (this) {
            j11 = this.f33486x1;
            this.f33486x1 = 0L;
        }
        View.OnClickListener onClickListener = this.f33470i1;
        MatterSetupCodeViewModel matterSetupCodeViewModel = this.f33463b1;
        if ((53 & j11) != 0) {
            if ((j11 & 48) == 0 || matterSetupCodeViewModel == null) {
                iQ = 0;
                strT = null;
                strR = null;
                strS = null;
            } else {
                strT = matterSetupCodeViewModel.t();
                strR = matterSetupCodeViewModel.r();
                strS = matterSetupCodeViewModel.s();
                iQ = matterSetupCodeViewModel.q();
            }
            if ((j11 & 49) != 0) {
                LiveData<Boolean> liveDataU = matterSetupCodeViewModel != null ? matterSetupCodeViewModel.u() : null;
                updateLiveDataRegistration(0, liveDataU);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(liveDataU != null ? liveDataU.getValue() : null);
            } else {
                zSafeUnbox2 = false;
            }
            long j12 = j11 & 52;
            if (j12 != 0) {
                LiveData<Boolean> liveDataW = matterSetupCodeViewModel != null ? matterSetupCodeViewModel.w() : null;
                updateLiveDataRegistration(2, liveDataW);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveDataW != null ? liveDataW.getValue() : null);
                if (j12 != 0) {
                    j11 |= zSafeUnbox ? 128L : 64L;
                }
                str = strT;
                i11 = zSafeUnbox ? 0 : 4;
                str2 = strR;
                str3 = strS;
                i12 = iQ;
            } else {
                str = strT;
                str2 = strR;
                str3 = strS;
                i12 = iQ;
                i11 = 0;
                zSafeUnbox = false;
            }
        } else {
            i11 = 0;
            zSafeUnbox = false;
            str = null;
            str2 = null;
            str3 = null;
            i12 = 0;
            zSafeUnbox2 = false;
        }
        if ((48 & j11) != 0) {
            this.f33466e.d(matterSetupCodeViewModel);
            this.f33473p.setImageResource(i12);
            TextViewBindingAdapter.setText(this.A, str);
            TextViewBindingAdapter.setText(this.M, str2);
            TextViewBindingAdapter.setText(this.P, str3);
        }
        if ((49 & j11) != 0) {
            b.k(this.f33469i, zSafeUnbox2);
        }
        if ((52 & j11) != 0) {
            this.f33471k.setVisibility(i11);
            b.k(this.Y, zSafeUnbox);
        }
        if ((j11 & 40) != 0) {
            this.f33472o.setOnClickListener(onClickListener);
            this.Y.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f33466e);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f33486x1 != 0) {
                return true;
            }
            return this.f33466e.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33486x1 = 32L;
        }
        this.f33466e.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return f((LayoutMatterSetupInfoCardBinding) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33466e.setLifecycleOwner(lifecycleOwner);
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

    private FragmentMatterBindToMatterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (Barrier) objArr[18], (Barrier) objArr[21], (Barrier) objArr[23], (CardView) objArr[22], (LayoutMatterSetupInfoCardBinding) objArr[10], (CardView) objArr[12], (View) objArr[24], (Group) objArr[2], (Group) objArr[7], (ImageView) objArr[8], (ImageView) objArr[3], (ImageView) objArr[28], (ImageView) objArr[29], (ConstraintLayout) objArr[27], (RectLoadingView) objArr[30], (RecyclerView) objArr[13], (ToastTipBarView) objArr[33], (TextView) objArr[14], (TextView) objArr[11], (TextView) objArr[5], (TextView) objArr[26], (TextView) objArr[25], (TextView) objArr[32], (TextView) objArr[15], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[16], (TextView) objArr[19], (TextView) objArr[31], (TextView) objArr[9], (TextView) objArr[17], (TextView) objArr[20]);
        this.f33486x1 = -1L;
        setContainedBinding(this.f33466e);
        this.f33469i.setTag(null);
        this.f33471k.setTag(null);
        this.f33472o.setTag(null);
        this.f33473p.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33484p1 = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f33485v1 = constraintLayout;
        constraintLayout.setTag(null);
        this.A.setTag(null);
        this.M.setTag(null);
        this.P.setTag(null);
        this.Y.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

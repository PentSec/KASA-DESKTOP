package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.mfa.accountsetting.view.RefreshSendCodeView;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityVerifyLoginCodeBindingImpl extends ActivityVerifyLoginCodeBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30505y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30506z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30507v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30508w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f30509x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30506z = sparseIntArray;
        sparseIntArray.put(R.id.input_code_view, 5);
        sparseIntArray.put(R.id.abl_home_bar, 6);
        sparseIntArray.put(R.id.collapsing_toolbar_layout, 7);
        sparseIntArray.put(R.id.toolbar, 8);
        sparseIntArray.put(R.id.nested_scroll_view, 9);
        sparseIntArray.put(R.id.verify_code_subtitle, 10);
        sparseIntArray.put(R.id.bottom_layout, 11);
    }

    public ActivityVerifyLoginCodeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f30505y, f30506z));
    }

    @Override // com.tplink.iot.databinding.ActivityVerifyLoginCodeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30501p = onClickListener;
        synchronized (this) {
            this.f30509x |= 2;
        }
        notifyPropertyChanged(16);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityVerifyLoginCodeBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f30502q = onClickListener;
        synchronized (this) {
            this.f30509x |= 4;
        }
        notifyPropertyChanged(55);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int colorFromResource;
        TextView textView;
        int i11;
        synchronized (this) {
            j11 = this.f30509x;
            this.f30509x = 0L;
        }
        View.OnClickListener onClickListener = this.f30503r;
        View.OnClickListener onClickListener2 = this.f30501p;
        View.OnClickListener onClickListener3 = this.f30502q;
        Boolean bool = this.f30504s;
        long j12 = j11 & 24;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 64L : 32L;
            }
            if (zSafeUnbox) {
                textView = this.f30499k;
                i11 = R.color.common_iot_main_blue;
            } else {
                textView = this.f30499k;
                i11 = R.color.color_3742FA;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(textView, i11);
        } else {
            colorFromResource = 0;
        }
        if ((20 & j11) != 0) {
            this.f30493c.setOnClickListener(onClickListener3);
        }
        if ((17 & j11) != 0) {
            this.f30494d.setOnClickListener(onClickListener);
        }
        if ((24 & j11) != 0) {
            this.f30499k.setTextColor(colorFromResource);
        }
        if ((j11 & 18) != 0) {
            this.f30499k.setOnClickListener(onClickListener2);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityVerifyLoginCodeBinding
    public void f(@Nullable Boolean bool) {
        this.f30504s = bool;
        synchronized (this) {
            this.f30509x |= 8;
        }
        notifyPropertyChanged(83);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityVerifyLoginCodeBinding
    public void h(@Nullable View.OnClickListener onClickListener) {
        this.f30503r = onClickListener;
        synchronized (this) {
            this.f30509x |= 1;
        }
        notifyPropertyChanged(BR.verifyClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30509x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30509x = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (215 == i11) {
            h((View.OnClickListener) obj);
        } else if (16 == i11) {
            d((View.OnClickListener) obj);
        } else if (55 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (83 != i11) {
                return false;
            }
            f((Boolean) obj);
        }
        return true;
    }

    private ActivityVerifyLoginCodeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppBarLayout) objArr[6], (LinearLayout) objArr[11], (RefreshSendCodeView) objArr[2], (TPRefreshableButtonFullScreenWidth) objArr[4], (CollapsingToolbarLayout) objArr[7], (View) objArr[5], (NestedScrollView) objArr[9], (Toolbar) objArr[8], (TextView) objArr[3], (TextView) objArr[10]);
        this.f30509x = -1L;
        this.f30493c.setTag(null);
        this.f30494d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30507v = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f30508w = linearLayout;
        linearLayout.setTag(null);
        this.f30499k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

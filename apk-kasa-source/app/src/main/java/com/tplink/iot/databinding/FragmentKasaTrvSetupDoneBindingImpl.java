package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvSetupDoneBindingImpl extends FragmentKasaTrvSetupDoneBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33377q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33378r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33379o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f33380p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33378r = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 4);
        sparseIntArray.put(R.id.view_animation, 5);
        sparseIntArray.put(R.id.image_svg_foreground, 6);
        sparseIntArray.put(R.id.text_title, 7);
        sparseIntArray.put(R.id.text_subtitle, 8);
    }

    public FragmentKasaTrvSetupDoneBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f33377q, f33378r));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaTrvSetupDoneBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33376k = onClickListener;
        synchronized (this) {
            this.f33380p |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33380p;
            this.f33380p = 0L;
        }
        View.OnClickListener onClickListener = this.f33376k;
        if ((j11 & 3) != 0) {
            this.f33368a.setOnClickListener(onClickListener);
            this.f33369b.setOnClickListener(onClickListener);
            this.f33372e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33380p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33380p = 2L;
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

    private FragmentKasaTrvSetupDoneBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (TextView) objArr[3], (AppSVGImageView) objArr[4], (AppSVGImageView) objArr[6], (ImageView) objArr[1], (TextViewPlus) objArr[8], (TextViewPlus) objArr[7], (KasaLottieAnimationView) objArr[5]);
        this.f33380p = -1L;
        this.f33368a.setTag(null);
        this.f33369b.setTag(null);
        this.f33372e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33379o = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

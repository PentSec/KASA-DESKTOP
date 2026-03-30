package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutKasaOnboardingQsAvatarBindingImpl extends LayoutKasaOnboardingQsAvatarBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37374x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37375y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f37377w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37375y = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 3);
        sparseIntArray.put(R.id.text_subtitle, 4);
        sparseIntArray.put(R.id.rv_image_icons, 5);
        sparseIntArray.put(R.id.layout_custom_icon_panel, 6);
        sparseIntArray.put(R.id.layout_image_album_container, 7);
        sparseIntArray.put(R.id.image_album_photo, 8);
        sparseIntArray.put(R.id.layout_image_camera_container, 9);
        sparseIntArray.put(R.id.image_camera_photo, 10);
        sparseIntArray.put(R.id.button_primary, 11);
        sparseIntArray.put(R.id.progress_indicator, 12);
        sparseIntArray.put(R.id.button_skip, 13);
    }

    public LayoutKasaOnboardingQsAvatarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f37374x, f37375y));
    }

    @Override // com.tplink.iot.databinding.LayoutKasaOnboardingQsAvatarBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37373s = onClickListener;
        synchronized (this) {
            this.f37377w |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37377w;
            this.f37377w = 0L;
        }
        View.OnClickListener onClickListener = this.f37373s;
        if ((j11 & 3) != 0) {
            this.f37362c.setOnClickListener(onClickListener);
            this.f37365f.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37377w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37377w = 2L;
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

    private LayoutKasaOnboardingQsAvatarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[11], (TextViewPlus) objArr[13], (ButtonWithProgress) objArr[2], (ImageView) objArr[8], (ImageView) objArr[10], (ImageView) objArr[1], (ConstraintLayout) objArr[6], (LinearLayout) objArr[7], (LinearLayout) objArr[9], (CircularProgressView) objArr[12], (RecyclerView) objArr[5], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3]);
        this.f37377w = -1L;
        this.f37362c.setTag(null);
        this.f37365f.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37376v = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

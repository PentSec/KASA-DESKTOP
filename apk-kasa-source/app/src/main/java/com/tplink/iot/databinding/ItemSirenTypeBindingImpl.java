package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter;
import com.tplink.iot.devices.iothub.adapter.a;
import com.tplink.kasa_android.R;
import vq.SirenTypeItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSirenTypeBindingImpl extends ItemSirenTypeBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36703k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36704o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36705g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36706i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36704o = sparseIntArray;
        sparseIntArray.put(R.id.fl_play, 3);
        sparseIntArray.put(R.id.iv_play, 4);
        sparseIntArray.put(R.id.lav_play_anim, 5);
    }

    public ItemSirenTypeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36703k, f36704o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36706i;
            this.f36706i = 0L;
        }
        SirenTypeItem sirenTypeItem = this.f36702f;
        long j12 = j11 & 3;
        String strD = null;
        boolean isSelected = false;
        if (j12 != 0) {
            if (sirenTypeItem != null) {
                strD = sirenTypeItem.getTypeName();
                isSelected = sirenTypeItem.getIsSelected();
            }
            strD = AlarmTypeAdapter.D(strD);
            isSelected = !isSelected;
        }
        if (j12 != 0) {
            a.a(this.f36698b, isSelected);
            TextViewBindingAdapter.setText(this.f36701e, strD);
        }
    }

    @Override // com.tplink.iot.databinding.ItemSirenTypeBinding
    public void f(@Nullable SirenTypeItem sirenTypeItem) {
        this.f36702f = sirenTypeItem;
        synchronized (this) {
            this.f36706i |= 1;
        }
        notifyPropertyChanged(113);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36706i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36706i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (113 != i11) {
            return false;
        }
        f((SirenTypeItem) obj);
        return true;
    }

    private ItemSirenTypeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[3], (ImageView) objArr[1], (ImageView) objArr[4], (LottieAnimationView) objArr[5], (TextView) objArr[2]);
        this.f36706i = -1L;
        this.f36698b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36705g = constraintLayout;
        constraintLayout.setTag(null);
        this.f36701e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

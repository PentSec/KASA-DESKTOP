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
import ar.a;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.Utils.extension.b;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemAlarmTypeBindingImpl extends ItemAlarmTypeBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36147k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36148o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36149g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36150i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36148o = sparseIntArray;
        sparseIntArray.put(R.id.tv_name, 3);
        sparseIntArray.put(R.id.iv_play, 4);
        sparseIntArray.put(R.id.lav_play_anim, 5);
    }

    public ItemAlarmTypeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36147k, f36148o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        synchronized (this) {
            j11 = this.f36150i;
            this.f36150i = 0L;
        }
        a aVar = this.f36146f;
        long j12 = j11 & 3;
        if (j12 != 0) {
            isSelected = aVar != null ? aVar.getIsSelected() : false;
            z11 = !isSelected;
        } else {
            z11 = false;
        }
        if (j12 != 0) {
            b.k(this.f36141a, isSelected);
            com.tplink.iot.devices.iothub.adapter.a.a(this.f36142b, z11);
        }
    }

    @Override // com.tplink.iot.databinding.ItemAlarmTypeBinding
    public void f(@Nullable a aVar) {
        this.f36146f = aVar;
        synchronized (this) {
            this.f36150i |= 1;
        }
        notifyPropertyChanged(113);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36150i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36150i = 2L;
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
        f((a) obj);
        return true;
    }

    private ItemAlarmTypeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (LottieAnimationView) objArr[5], (TextView) objArr[3]);
        this.f36150i = -1L;
        this.f36141a.setTag(null);
        this.f36142b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36149g = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

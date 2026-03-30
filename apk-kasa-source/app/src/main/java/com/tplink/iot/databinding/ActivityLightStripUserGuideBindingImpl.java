package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLightStripUserGuideBindingImpl extends ActivityLightStripUserGuideBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28081q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28082r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f28084p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28082r = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.tv_guide1, 3);
        sparseIntArray.put(R.id.tv_guide2, 4);
        sparseIntArray.put(R.id.tv_guide3, 5);
        sparseIntArray.put(R.id.tv_guide4, 6);
        sparseIntArray.put(R.id.tv_guide5, 7);
        sparseIntArray.put(R.id.iv_bg, 8);
    }

    public ActivityLightStripUserGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28081q, f28082r));
    }

    @Override // com.tplink.iot.databinding.ActivityLightStripUserGuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28080k = onClickListener;
        synchronized (this) {
            this.f28084p |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28084p;
            this.f28084p = 0L;
        }
        View.OnClickListener onClickListener = this.f28080k;
        if ((j11 & 3) != 0) {
            this.f28072a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28084p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28084p = 2L;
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

    private ActivityLightStripUserGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (ImageView) objArr[2], (ImageView) objArr[8], (PointTextView) objArr[3], (PointTextView) objArr[4], (PointTextView) objArr[5], (PointTextView) objArr[6], (PointTextView) objArr[7]);
        this.f28084p = -1L;
        this.f28072a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28083o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityGeofencingFuncIntroduceBindingImpl extends ActivityGeofencingFuncIntroduceBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26953r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26954s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f26956q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26954s = sparseIntArray;
        sparseIntArray.put(R.id.vp2, 4);
        sparseIntArray.put(R.id.top_tips, 5);
        sparseIntArray.put(R.id.tv_top_tips, 6);
        sparseIntArray.put(R.id.iv_tip_close, 7);
        sparseIntArray.put(R.id.dot_0, 8);
        sparseIntArray.put(R.id.dot_1, 9);
    }

    public ActivityGeofencingFuncIntroduceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f26953r, f26954s));
    }

    @Override // com.tplink.iot.databinding.ActivityGeofencingFuncIntroduceBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26952o = onClickListener;
        synchronized (this) {
            this.f26956q |= 1;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26956q;
            this.f26956q = 0L;
        }
        View.OnClickListener onClickListener = this.f26952o;
        if ((j11 & 3) != 0) {
            this.f26947e.setOnClickListener(onClickListener);
            this.f26948f.setOnClickListener(onClickListener);
            this.f26949g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26956q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26956q = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (23 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityGeofencingFuncIntroduceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (View) objArr[9], (ImageView) objArr[7], (LinearLayout) objArr[5], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[3], (TextView) objArr[6], (ViewPager2) objArr[4]);
        this.f26956q = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26955p = linearLayout;
        linearLayout.setTag(null);
        this.f26947e.setTag(null);
        this.f26948f.setTag(null);
        this.f26949g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

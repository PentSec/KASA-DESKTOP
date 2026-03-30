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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotMappingGuidanceBindingImpl extends FragmentRobotMappingGuidanceBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34401v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34402w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34404s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34402w = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_clean_guidance_title, 3);
        sparseIntArray.put(R.id.iv_robot_clean_guidance, 4);
        sparseIntArray.put(R.id.tv_robot_not_init_tips, 5);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_title, 6);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_1, 7);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_2, 8);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_3, 9);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_4, 10);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_5, 11);
    }

    public FragmentRobotMappingGuidanceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f34401v, f34402w));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMappingGuidanceBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34400q = onClickListener;
        synchronized (this) {
            this.f34404s |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34404s;
            this.f34404s = 0L;
        }
        View.OnClickListener onClickListener = this.f34400q;
        if ((j11 & 3) != 0) {
            this.f34389a.setOnClickListener(onClickListener);
            this.f34391c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34404s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34404s = 2L;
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

    private FragmentRobotMappingGuidanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[4], (ImageView) objArr[1], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10], (PointTextView) objArr[11], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[5]);
        this.f34404s = -1L;
        this.f34389a.setTag(null);
        this.f34391c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34403r = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

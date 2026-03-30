package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
public class FragmentRobotMopLevelGuidanceBindingImpl extends FragmentRobotMopLevelGuidanceBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34415r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34416s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34418q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34416s = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_mop_level_guidance_question, 3);
        sparseIntArray.put(R.id.tv_robot_mop_level_guidance_title, 4);
        sparseIntArray.put(R.id.tv_robot_mop_level_guidance_content, 5);
        sparseIntArray.put(R.id.tv_robot_mop_level_guidance_tips_1, 6);
        sparseIntArray.put(R.id.tv_robot_mop_level_guidance_tips_2, 7);
        sparseIntArray.put(R.id.tv_robot_mop_level_guidance_tips_3, 8);
        sparseIntArray.put(R.id.tv_robot_mop_level_guidance_tips_4, 9);
    }

    public FragmentRobotMopLevelGuidanceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34415r, f34416s));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMopLevelGuidanceBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34414o = onClickListener;
        synchronized (this) {
            this.f34418q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34418q;
            this.f34418q = 0L;
        }
        View.OnClickListener onClickListener = this.f34414o;
        if ((j11 & 3) != 0) {
            this.f34405a.setOnClickListener(onClickListener);
            this.f34408d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34418q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34418q = 2L;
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

    private FragmentRobotMopLevelGuidanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[3], (TextView) objArr[5], (TextView) objArr[2], (PointTextView) objArr[6], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (TextView) objArr[4]);
        this.f34418q = -1L;
        this.f34405a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34417p = constraintLayout;
        constraintLayout.setTag(null);
        this.f34408d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

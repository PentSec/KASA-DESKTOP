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
public class FragmentRobotFirstCleanGuidanceBindingImpl extends FragmentRobotFirstCleanGuidanceBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34254r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34255s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34257q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34255s = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_clean_guidance_title, 3);
        sparseIntArray.put(R.id.iv_robot_clean_guidance, 4);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_1, 5);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_2, 6);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_3, 7);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_4, 8);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_5, 9);
    }

    public FragmentRobotFirstCleanGuidanceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34254r, f34255s));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotFirstCleanGuidanceBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34253o = onClickListener;
        synchronized (this) {
            this.f34257q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34257q;
            this.f34257q = 0L;
        }
        View.OnClickListener onClickListener = this.f34253o;
        if ((j11 & 3) != 0) {
            this.f34244a.setOnClickListener(onClickListener);
            this.f34246c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34257q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34257q = 2L;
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

    private FragmentRobotFirstCleanGuidanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[4], (ImageView) objArr[1], (PointTextView) objArr[5], (PointTextView) objArr[6], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (TextView) objArr[3]);
        this.f34257q = -1L;
        this.f34244a.setTag(null);
        this.f34246c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34256p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

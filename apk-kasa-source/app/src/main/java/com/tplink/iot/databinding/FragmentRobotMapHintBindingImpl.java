package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotMapHintBindingImpl extends FragmentRobotMapHintBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34347w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34348x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34349s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f34350v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34348x = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_clean_guidance, 4);
        sparseIntArray.put(R.id.tv_robot_not_init_tips, 5);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_title, 6);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_1, 7);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_2, 8);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_3, 9);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_4, 10);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_5, 11);
    }

    public FragmentRobotMapHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f34347w, f34348x));
    }

    public void d(@Nullable f fVar) {
        this.f34346r = fVar;
        synchronized (this) {
            this.f34350v |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34345q = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34350v;
            this.f34350v = 0L;
        }
        f fVar = this.f34346r;
        if ((j11 & 6) != 0) {
            this.f34334a.setOnClickListener(fVar);
            this.f34335b.setOnClickListener(fVar);
            this.f34337d.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34350v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34350v = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (176 == i11) {
            e((RobotSetupViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentRobotMapHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (TextView) objArr[3], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10], (PointTextView) objArr[11], (TextView) objArr[6], (TextView) objArr[5]);
        this.f34350v = -1L;
        this.f34334a.setTag(null);
        this.f34335b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34349s = linearLayout;
        linearLayout.setTag(null);
        this.f34337d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

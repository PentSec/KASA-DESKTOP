package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotUpdateFwFailBindingImpl extends FragmentRobotUpdateFwFailBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34559q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34560r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ScrollView f34561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34562p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34560r = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip2, 6);
        sparseIntArray.put(R.id.image_device, 7);
    }

    public FragmentRobotUpdateFwFailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f34559q, f34560r));
    }

    public void d(@Nullable f fVar) {
        this.f34558k = fVar;
        synchronized (this) {
            this.f34562p |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34557i = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34562p;
            this.f34562p = 0L;
        }
        f fVar = this.f34558k;
        if ((j11 & 6) != 0) {
            this.f34550a.setOnClickListener(fVar);
            this.f34551b.setOnClickListener(fVar);
            this.f34554e.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34562p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34562p = 4L;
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

    private FragmentRobotUpdateFwFailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (Button) objArr[2], (ImageView) objArr[7], (LinearLayout) objArr[4], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[5]);
        this.f34562p = -1L;
        this.f34550a.setTag(null);
        this.f34551b.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f34561o = scrollView;
        scrollView.setTag(null);
        this.f34554e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

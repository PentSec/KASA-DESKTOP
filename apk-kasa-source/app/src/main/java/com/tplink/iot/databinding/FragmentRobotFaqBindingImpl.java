package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.widget.RobotFAQWebView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotFaqBindingImpl extends FragmentRobotFaqBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34224o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34225p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34226i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34227k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34225p = sparseIntArray;
        sparseIntArray.put(R.id.web_progressbar, 3);
        sparseIntArray.put(R.id.webview, 4);
        sparseIntArray.put(R.id.webview_load_failed_layout, 5);
        sparseIntArray.put(R.id.webview_flash_iv, 6);
    }

    public FragmentRobotFaqBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34224o, f34225p));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotFaqBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34223g = onClickListener;
        synchronized (this) {
            this.f34227k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34227k;
            this.f34227k = 0L;
        }
        View.OnClickListener onClickListener = this.f34223g;
        if ((j11 & 3) != 0) {
            this.f34217a.setOnClickListener(onClickListener);
            this.f34219c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34227k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34227k = 2L;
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

    private FragmentRobotFaqBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ProgressBar) objArr[3], (RelativeLayout) objArr[2], (RobotFAQWebView) objArr[4], (ImageView) objArr[6], (LinearLayout) objArr[5]);
        this.f34227k = -1L;
        this.f34217a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34226i = linearLayout;
        linearLayout.setTag(null);
        this.f34219c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

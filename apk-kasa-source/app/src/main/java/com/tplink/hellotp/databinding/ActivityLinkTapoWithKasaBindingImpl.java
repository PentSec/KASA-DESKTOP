package com.tplink.hellotp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libbaseui.base.widget.PointTextView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityLinkTapoWithKasaBindingImpl extends ActivityLinkTapoWithKasaBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f10835g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f10836i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f10837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10838f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10836i = sparseIntArray;
        sparseIntArray.put(i.point_textview_2, 2);
        sparseIntArray.put(i.btn_authorize, 3);
        sparseIntArray.put(i.tv_bottom_learn_more, 4);
    }

    public ActivityLinkTapoWithKasaBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f10835g, f10836i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f10838f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f10838f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10838f = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityLinkTapoWithKasaBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[3], (PointTextView) objArr[2], (TitleBarView) objArr[1], (TextView) objArr[4]);
        this.f10838f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f10837e = linearLayout;
        linearLayout.setTag(null);
        this.f10833c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

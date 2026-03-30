package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentNoExistingTrvBindingImpl extends FragmentNoExistingTrvBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33633e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33634f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final ScrollView f33635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f33636d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33634f = sparseIntArray;
        sparseIntArray.put(R.id.point_textview_2, 2);
    }

    public FragmentNoExistingTrvBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f33633e, f33634f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33636d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33636d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33636d = 1L;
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

    private FragmentNoExistingTrvBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PointTextView) objArr[2], (TitleBarView) objArr[1]);
        this.f33636d = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f33635c = scrollView;
        scrollView.setTag(null);
        this.f33632b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

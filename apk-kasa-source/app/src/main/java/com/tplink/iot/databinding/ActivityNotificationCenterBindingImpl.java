package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationCenterBindingImpl extends ActivityNotificationCenterBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28508s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final FrameLayout f28509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f28511q;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(11);
        f28507r = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_toolbar_message_edit"}, new int[]{4}, new int[]{R.layout.layout_toolbar_message_edit});
        includedLayouts.setIncludes(2, new String[]{"layout_category_msg_center_head"}, new int[]{5}, new int[]{R.layout.layout_category_msg_center_head});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28508s = sparseIntArray;
        sparseIntArray.put(R.id.ll_bottom_operation, 3);
        sparseIntArray.put(R.id.refresh_layout, 6);
        sparseIntArray.put(R.id.tv_empty_layout, 7);
        sparseIntArray.put(R.id.rcv_important_message_list, 8);
        sparseIntArray.put(R.id.rcv_normal_message_list, 9);
        sparseIntArray.put(R.id.tv_no_more_messages, 10);
    }

    public ActivityNotificationCenterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f28507r, f28508s));
    }

    private boolean d(LayoutCategoryMsgCenterHeadBinding layoutCategoryMsgCenterHeadBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28511q |= 2;
        }
        return true;
    }

    private boolean e(LayoutToolbarMessageEditBinding layoutToolbarMessageEditBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28511q |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28511q = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f28499b);
        ViewDataBinding.executeBindingsOn(this.f28498a);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f28511q != 0) {
                return true;
            }
            return this.f28499b.hasPendingBindings() || this.f28498a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28511q = 4L;
        }
        this.f28499b.invalidateAll();
        this.f28498a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LayoutToolbarMessageEditBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return d((LayoutCategoryMsgCenterHeadBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f28499b.setLifecycleOwner(lifecycleOwner);
        this.f28498a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityNotificationCenterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (LayoutCategoryMsgCenterHeadBinding) objArr[5], (LayoutToolbarMessageEditBinding) objArr[4], (View) objArr[3], (LinearLayout) objArr[2], (RecyclerView) objArr[8], (RecyclerView) objArr[9], (PullToRefreshContainer) objArr[6], (TextView) objArr[7], (TextView) objArr[10]);
        this.f28511q = -1L;
        setContainedBinding(this.f28498a);
        setContainedBinding(this.f28499b);
        this.f28501d.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f28509o = frameLayout;
        frameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f28510p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

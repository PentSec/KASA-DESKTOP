package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAutoUpdateHintBindingImpl extends ActivityAutoUpdateHintBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25671k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25672o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ScrollView f25673g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25674i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25672o = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 1);
        sparseIntArray.put(R.id.item_reboot_time, 2);
        sparseIntArray.put(R.id.auto_update_time, 3);
        sparseIntArray.put(R.id.tv_hub_tip, 4);
        sparseIntArray.put(R.id.camera_note, 5);
        sparseIntArray.put(R.id.btn_got_it, 6);
    }

    public ActivityAutoUpdateHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f25671k, f25672o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f25674i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25674i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25674i = 1L;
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

    private ActivityAutoUpdateHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (Button) objArr[6], (TextView) objArr[5], (RelativeLayout) objArr[2], (LinearLayout) objArr[1], (TextView) objArr[4]);
        this.f25674i = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f25673g = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

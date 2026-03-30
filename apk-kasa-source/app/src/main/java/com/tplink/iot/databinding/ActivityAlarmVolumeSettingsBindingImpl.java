package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.iothub.adapter.a;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlarmVolumeSettingsBindingImpl extends ActivityAlarmVolumeSettingsBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25542p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25543q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f25544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f25546g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final TextView f25547i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final TextView f25548k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f25549o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25543q = sparseIntArray;
        sparseIntArray.put(R.id.sensitivity_hints, 5);
        sparseIntArray.put(R.id.seekbar_volume, 6);
        sparseIntArray.put(R.id.rv_ringtone_types, 7);
    }

    public ActivityAlarmVolumeSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f25542p, f25543q));
    }

    public void d(@Nullable Integer num) {
        this.f25541d = num;
        synchronized (this) {
            this.f25549o |= 1;
        }
        notifyPropertyChanged(BR.volumeHintProgress);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25549o;
            this.f25549o = 0L;
        }
        Integer num = this.f25541d;
        if ((j11 & 3) != 0) {
            a.b(this.f25546g, num);
            a.b(this.f25547i, num);
            a.b(this.f25548k, num);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25549o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25549o = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (229 != i11) {
            return false;
        }
        d((Integer) obj);
        return true;
    }

    private ActivityAlarmVolumeSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[7], (SeekBar) objArr[6], (FrameLayout) objArr[5]);
        this.f25549o = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f25544e = nestedScrollView;
        nestedScrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25545f = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f25546g = textView;
        textView.setTag("0");
        TextView textView2 = (TextView) objArr[3];
        this.f25547i = textView2;
        textView2.setTag("30");
        TextView textView3 = (TextView) objArr[4];
        this.f25548k = textView3;
        textView3.setTag("60");
        setRootTag(view);
        invalidateAll();
    }
}

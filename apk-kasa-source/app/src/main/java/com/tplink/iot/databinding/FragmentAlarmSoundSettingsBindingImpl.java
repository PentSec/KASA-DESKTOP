package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.iothub.adapter.a;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAlarmSoundSettingsBindingImpl extends FragmentAlarmSoundSettingsBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31195o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31196p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f31197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TextView f31198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f31199g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final TextView f31200i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f31201k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31196p = sparseIntArray;
        sparseIntArray.put(R.id.sensitivity_hints, 4);
        sparseIntArray.put(R.id.seekbar_volume, 5);
        sparseIntArray.put(R.id.rv_ringtone_types, 6);
    }

    public FragmentAlarmSoundSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f31195o, f31196p));
    }

    @Override // com.tplink.iot.databinding.FragmentAlarmSoundSettingsBinding
    public void d(@Nullable Integer num) {
        this.f31194d = num;
        synchronized (this) {
            this.f31201k |= 1;
        }
        notifyPropertyChanged(BR.volumeHintProgress);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31201k;
            this.f31201k = 0L;
        }
        Integer num = this.f31194d;
        if ((j11 & 3) != 0) {
            a.b(this.f31198f, num);
            a.b(this.f31199g, num);
            a.b(this.f31200i, num);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31201k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31201k = 2L;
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

    private FragmentAlarmSoundSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[6], (SmoothSeekbar) objArr[5], (FrameLayout) objArr[4]);
        this.f31201k = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f31197e = nestedScrollView;
        nestedScrollView.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f31198f = textView;
        textView.setTag("1");
        TextView textView2 = (TextView) objArr[2];
        this.f31199g = textView2;
        textView2.setTag(ExifInterface.GPS_MEASUREMENT_2D);
        TextView textView3 = (TextView) objArr[3];
        this.f31200i = textView3;
        textView3.setTag(ExifInterface.GPS_MEASUREMENT_3D);
        setRootTag(view);
        invalidateAll();
    }
}

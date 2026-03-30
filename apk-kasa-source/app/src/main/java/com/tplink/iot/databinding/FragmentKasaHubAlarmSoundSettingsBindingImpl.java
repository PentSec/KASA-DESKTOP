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
public class FragmentKasaHubAlarmSoundSettingsBindingImpl extends FragmentKasaHubAlarmSoundSettingsBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32953o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32954p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f32955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TextView f32956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f32957g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final TextView f32958i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32959k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32954p = sparseIntArray;
        sparseIntArray.put(R.id.sensitivity_hints, 4);
        sparseIntArray.put(R.id.seekbar_volume, 5);
        sparseIntArray.put(R.id.rv_ringtone_types, 6);
    }

    public FragmentKasaHubAlarmSoundSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f32953o, f32954p));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaHubAlarmSoundSettingsBinding
    public void d(@Nullable Integer num) {
        this.f32952d = num;
        synchronized (this) {
            this.f32959k |= 1;
        }
        notifyPropertyChanged(BR.volumeHintProgress);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32959k;
            this.f32959k = 0L;
        }
        Integer num = this.f32952d;
        if ((j11 & 3) != 0) {
            a.c(this.f32956f, num);
            a.c(this.f32957g, num);
            a.c(this.f32958i, num);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32959k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32959k = 2L;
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

    private FragmentKasaHubAlarmSoundSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[6], (SmoothSeekbar) objArr[5], (FrameLayout) objArr[4]);
        this.f32959k = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f32955e = nestedScrollView;
        nestedScrollView.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f32956f = textView;
        textView.setTag("1");
        TextView textView2 = (TextView) objArr[2];
        this.f32957g = textView2;
        textView2.setTag(ExifInterface.GPS_MEASUREMENT_2D);
        TextView textView3 = (TextView) objArr[3];
        this.f32958i = textView3;
        textView3.setTag(ExifInterface.GPS_MEASUREMENT_3D);
        setRootTag(view);
        invalidateAll();
    }
}

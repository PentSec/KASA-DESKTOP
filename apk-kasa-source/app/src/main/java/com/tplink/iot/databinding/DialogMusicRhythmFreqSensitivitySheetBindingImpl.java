package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMusicRhythmFreqSensitivitySheetBindingImpl extends DialogMusicRhythmFreqSensitivitySheetBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30973q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30974r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30975o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30976p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30974r = sparseIntArray;
        sparseIntArray.put(R.id.tv_close, 1);
        sparseIntArray.put(R.id.tv_tempo, 2);
        sparseIntArray.put(R.id.tv_save, 3);
        sparseIntArray.put(R.id.tv_freq_low, 4);
        sparseIntArray.put(R.id.iv_freq_low_check, 5);
        sparseIntArray.put(R.id.tv_freq_medium, 6);
        sparseIntArray.put(R.id.iv_freq_medium_check, 7);
        sparseIntArray.put(R.id.tv_freq_high, 8);
        sparseIntArray.put(R.id.iv_freq_high_check, 9);
    }

    public DialogMusicRhythmFreqSensitivitySheetBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f30973q, f30974r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30976p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30976p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30976p = 1L;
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

    private DialogMusicRhythmFreqSensitivitySheetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[9], (ImageView) objArr[5], (ImageView) objArr[7], (TextView) objArr[1], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[2]);
        this.f30976p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30975o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

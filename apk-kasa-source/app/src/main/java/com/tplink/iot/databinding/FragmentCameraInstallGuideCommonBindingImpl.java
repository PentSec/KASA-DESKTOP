package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraInstallGuideCommonBindingImpl extends FragmentCameraInstallGuideCommonBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray W;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 9);
        sparseIntArray.put(R.id.tv_description, 10);
        sparseIntArray.put(R.id.tv_location_unavailable_url, 11);
        sparseIntArray.put(R.id.iv_picture, 12);
        sparseIntArray.put(R.id.fl_play_container, 13);
        sparseIntArray.put(R.id.load_cover, 14);
        sparseIntArray.put(R.id.video_surface_view, 15);
        sparseIntArray.put(R.id.install_guide_reverse_preview, 16);
        sparseIntArray.put(R.id.iv_signal_bg, 17);
        sparseIntArray.put(R.id.iv_signal_strength, 18);
        sparseIntArray.put(R.id.pag_view, 19);
        sparseIntArray.put(R.id.tv_wifi_state, 20);
        sparseIntArray.put(R.id.tv_wifi_state_content, 21);
        sparseIntArray.put(R.id.ll_content, 22);
        sparseIntArray.put(R.id.ll_bottom, 23);
    }

    public FragmentCameraInstallGuideCommonBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, Q, W));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.M = onClickListener;
        synchronized (this) {
            this.P |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.P;
            this.P = 0L;
        }
        View.OnClickListener onClickListener = this.M;
        if ((j11 & 3) != 0) {
            this.f31724a.setOnClickListener(onClickListener);
            this.f31725b.setOnClickListener(onClickListener);
            this.f31726c.setOnClickListener(onClickListener);
            this.f31727d.setOnClickListener(onClickListener);
            this.f31729f.setOnClickListener(onClickListener);
            this.f31730g.setOnClickListener(onClickListener);
            this.f31742z.setOnClickListener(onClickListener);
            this.A.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 2L;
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

    private FragmentCameraInstallGuideCommonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[4], (TPRefreshableButton2) objArr[6], (Button) objArr[5], (Button) objArr[7], (FrameLayout) objArr[13], (ImageView) objArr[1], (ImageView) objArr[2], (TextView) objArr[16], (ImageView) objArr[12], (ImageView) objArr[17], (ImageView) objArr[18], (LinearLayout) objArr[23], (LinearLayout) objArr[22], (ImageView) objArr[14], (PAGView) objArr[19], (LinearLayout) objArr[0], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[3], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[20], (TextView) objArr[21], (VideoSurfaceViewLayout) objArr[15]);
        this.P = -1L;
        this.f31724a.setTag(null);
        this.f31725b.setTag(null);
        this.f31726c.setTag(null);
        this.f31727d.setTag(null);
        this.f31729f.setTag(null);
        this.f31730g.setTag(null);
        this.f31739w.setTag(null);
        this.f31742z.setTag(null);
        this.A.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.FloodLightDetectionRangeView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityFloodlightAutoOnHelpBindingImpl extends ActivityFloodlightAutoOnHelpBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26837q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26838r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f26840p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26838r = sparseIntArray;
        sparseIntArray.put(R.id.tv_title_auto_on, 1);
        sparseIntArray.put(R.id.tv_title_auto_tip, 2);
        sparseIntArray.put(R.id.fl_detection_range_view, 3);
        sparseIntArray.put(R.id.img_move_detection_illustration, 4);
        sparseIntArray.put(R.id.tv_move_detection_illustration, 5);
        sparseIntArray.put(R.id.img_detection_illustration, 6);
        sparseIntArray.put(R.id.txt_detection_illustration, 7);
        sparseIntArray.put(R.id.detection_rect_help_close, 8);
        sparseIntArray.put(R.id.btn_start, 9);
    }

    public ActivityFloodlightAutoOnHelpBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f26837q, f26838r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26840p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26840p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26840p = 1L;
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

    private ActivityFloodlightAutoOnHelpBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatButton) objArr[9], (ImageView) objArr[8], (FloodLightDetectionRangeView) objArr[3], (ImageView) objArr[6], (ImageView) objArr[4], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[7]);
        this.f26840p = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26839o = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

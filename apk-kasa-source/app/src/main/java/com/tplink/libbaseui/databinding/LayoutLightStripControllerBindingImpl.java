package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripBrightnessController;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class LayoutLightStripControllerBindingImpl extends LayoutLightStripControllerBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65344g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65345i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f65346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f65347f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65345i = sparseIntArray;
        sparseIntArray.put(f.brightness_switcher, 1);
        sparseIntArray.put(f.tv_color_temp_value, 2);
        sparseIntArray.put(f.ls_brightness_controller, 3);
        sparseIntArray.put(f.light_strip_switch, 4);
    }

    public LayoutLightStripControllerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f65344g, f65345i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65347f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65347f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65347f = 1L;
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

    private LayoutLightStripControllerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (SimpleTextSwitcher) objArr[1], (TPCheckboxCompat) objArr[4], (LightStripBrightnessController) objArr[3], (TextView) objArr[2]);
        this.f65347f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f65346e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

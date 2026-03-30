package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel;
import com.tplink.kasa_android.R;
import com.yinglan.scrolllayout.ScrollLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraHubDetailBindingImpl extends ActivityCameraHubDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final ScrollView f26059z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(17);
        B = includedLayouts;
        includedLayouts.setIncludes(7, new String[]{"layout_camera_hub_detail_content"}, new int[]{9}, new int[]{R.layout.layout_camera_hub_detail_content});
        includedLayouts.setIncludes(8, new String[]{"layout_camera_hub_detail_bottom"}, new int[]{10}, new int[]{R.layout.layout_camera_hub_detail_bottom});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.iv_bg, 11);
        sparseIntArray.put(R.id.ll_toolbar, 12);
        sparseIntArray.put(R.id.iv_setting, 13);
        sparseIntArray.put(R.id.fl_top_tip, 14);
        sparseIntArray.put(R.id.img_more_local, 15);
        sparseIntArray.put(R.id.card_user_device, 16);
    }

    public ActivityCameraHubDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, B, H));
    }

    private boolean f(LayoutCameraHubDetailBottomBinding layoutCameraHubDetailBottomBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    private boolean h(LayoutCameraHubDetailContentBinding layoutCameraHubDetailContentBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    private boolean l(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    private boolean m(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraHubDetailBinding
    public void d(@Nullable CameraHubDetailViewModel cameraHubDetailViewModel) {
        this.f26057x = cameraHubDetailViewModel;
        synchronized (this) {
            this.A |= 64;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCameraHubDetailBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f26058y = onClickListener;
        synchronized (this) {
            this.A |= 128;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityCameraHubDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.A != 0) {
                return true;
            }
            return this.f26044d.hasPendingBindings() || this.f26043c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 256L;
        }
        this.f26044d.invalidateAll();
        this.f26043c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return f((LayoutCameraHubDetailBottomBinding) obj, i12);
        }
        if (i11 == 3) {
            return m((LiveData) obj, i12);
        }
        if (i11 == 4) {
            return h((LayoutCameraHubDetailContentBinding) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return j((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f26044d.setLifecycleOwner(lifecycleOwner);
        this.f26043c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((CameraHubDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityCameraHubDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (CardView) objArr[6], (CardView) objArr[16], (LayoutCameraHubDetailBottomBinding) objArr[10], (LayoutCameraHubDetailContentBinding) objArr[9], (FrameLayout) objArr[0], (FrameLayout) objArr[3], (FrameLayout) objArr[14], (ImageView) objArr[15], (ImageView) objArr[1], (ImageView) objArr[11], (ImageView) objArr[4], (ImageView) objArr[13], (LinearLayout) objArr[12], (ScrollLayout) objArr[8], (TextView) objArr[5], (TextView) objArr[2]);
        this.A = -1L;
        this.f26041a.setTag(null);
        setContainedBinding(this.f26043c);
        setContainedBinding(this.f26044d);
        this.f26045e.setTag(null);
        this.f26046f.setTag(null);
        this.f26049k.setTag(null);
        this.f26051p.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[7];
        this.f26059z = scrollView;
        scrollView.setTag(null);
        this.f26054s.setTag(null);
        this.f26055v.setTag(null);
        this.f26056w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

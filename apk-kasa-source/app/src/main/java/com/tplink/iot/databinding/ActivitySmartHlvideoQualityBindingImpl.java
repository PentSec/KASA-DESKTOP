package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.video.SmartHLVideoQualityViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySmartHlvideoQualityBindingImpl extends ActivitySmartHlvideoQualityBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29776x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29777y;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ScrollView f29778p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29779q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29780r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f29781s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InverseBindingListener f29782v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f29783w;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivitySmartHlvideoQualityBindingImpl.this.f29767b.isChecked();
            SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = ActivitySmartHlvideoQualityBindingImpl.this.f29774k;
            if (smartHLVideoQualityViewModel != null) {
                ObservableBoolean videoHdrSwitch = smartHLVideoQualityViewModel.getVideoHdrSwitch();
                if (videoHdrSwitch != null) {
                    videoHdrSwitch.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29777y = sparseIntArray;
        sparseIntArray.put(R.id.video_quality_introduction_tv, 7);
        sparseIntArray.put(R.id.video_quality_display_iv, 8);
        sparseIntArray.put(R.id.layout_lv_container, 9);
        sparseIntArray.put(R.id.f64071rv, 10);
    }

    public ActivitySmartHlvideoQualityBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f29776x, f29777y));
    }

    private boolean f(MutableLiveData<Drawable> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29783w |= 2;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29783w |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29783w |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29783w |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        View.OnClickListener onClickListener = this.f29775o;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.ActivitySmartHlvideoQualityBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29775o = onClickListener;
        synchronized (this) {
            this.f29783w |= 16;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivitySmartHlvideoQualityBinding
    public void e(@Nullable SmartHLVideoQualityViewModel smartHLVideoQualityViewModel) {
        this.f29774k = smartHLVideoQualityViewModel;
        synchronized (this) {
            this.f29783w |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySmartHlvideoQualityBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29783w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29783w = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return h((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (23 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((SmartHLVideoQualityViewModel) obj);
        }
        return true;
    }

    private ActivitySmartHlvideoQualityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[5], (CheckBox) objArr[4], (ConstraintLayout) objArr[9], (CameraLoadingView) objArr[6], (RecyclerView) objArr[10], (ImageView) objArr[2], (ImageView) objArr[8], (TextView) objArr[7]);
        this.f29782v = new a();
        this.f29783w = -1L;
        this.f29766a.setTag(null);
        this.f29767b.setTag(null);
        this.f29769d.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f29778p = scrollView;
        scrollView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f29779q = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        this.f29780r = linearLayout;
        linearLayout.setTag(null);
        this.f29771f.setTag(null);
        setRootTag(view);
        this.f29781s = new wr.a(this, 1);
        invalidateAll();
    }
}

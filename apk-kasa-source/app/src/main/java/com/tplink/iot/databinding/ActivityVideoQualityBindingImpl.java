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
import com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityVideoQualityBindingImpl extends ActivityVideoQualityBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30564w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30565x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ScrollView f30566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30567p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private InverseBindingListener f30570s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f30571v;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityVideoQualityBindingImpl.this.f30556b.isChecked();
            VideoQualityViewModel videoQualityViewModel = ActivityVideoQualityBindingImpl.this.f30562i;
            if (videoQualityViewModel != null) {
                ObservableBoolean videoHdrSwitch = videoQualityViewModel.getVideoHdrSwitch();
                if (videoHdrSwitch != null) {
                    videoHdrSwitch.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30565x = sparseIntArray;
        sparseIntArray.put(R.id.video_quality_introduction_tv, 7);
        sparseIntArray.put(R.id.video_quality_display_iv, 8);
        sparseIntArray.put(R.id.f64071rv, 9);
    }

    public ActivityVideoQualityBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f30564w, f30565x));
    }

    private boolean f(MutableLiveData<Drawable> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30571v |= 2;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30571v |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30571v |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30571v |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        View.OnClickListener onClickListener = this.f30563k;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityVideoQualityBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30563k = onClickListener;
        synchronized (this) {
            this.f30571v |= 16;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityVideoQualityBinding
    public void e(@Nullable VideoQualityViewModel videoQualityViewModel) {
        this.f30562i = videoQualityViewModel;
        synchronized (this) {
            this.f30571v |= 32;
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityVideoQualityBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30571v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30571v = 64L;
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
            e((VideoQualityViewModel) obj);
        }
        return true;
    }

    private ActivityVideoQualityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[5], (CheckBox) objArr[4], (CameraLoadingView) objArr[6], (RecyclerView) objArr[9], (ImageView) objArr[2], (ImageView) objArr[8], (TextView) objArr[7]);
        this.f30570s = new a();
        this.f30571v = -1L;
        this.f30555a.setTag(null);
        this.f30556b.setTag(null);
        this.f30557c.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f30566o = scrollView;
        scrollView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f30567p = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        this.f30568q = linearLayout;
        linearLayout.setTag(null);
        this.f30559e.setTag(null);
        setRootTag(view);
        this.f30569r = new wr.a(this, 1);
        invalidateAll();
    }
}

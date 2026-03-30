package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutHubDetailContentExtBindingImpl extends LayoutHubDetailContentExtBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37246w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37247x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final FrameLayout f37248s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f37249v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37247x = sparseIntArray;
        sparseIntArray.put(R.id.diffuse_view, 10);
        sparseIntArray.put(R.id.iv_alarm_type, 11);
    }

    public LayoutHubDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f37246w, f37247x));
    }

    private boolean d(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37249v |= 1;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37249v |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutHubDetailContentExtBindingImpl.executeBindings():void");
    }

    public void f(@Nullable HubDetailViewModel hubDetailViewModel) {
        this.f37244q = hubDetailViewModel;
        synchronized (this) {
            this.f37249v |= 4;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    public void h(@Nullable View.OnClickListener onClickListener) {
        this.f37245r = onClickListener;
        synchronized (this) {
            this.f37249v |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37249v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37249v = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            f((HubDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            h((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutHubDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (DiffuseViewV2) objArr[10], (FrameLayout) objArr[1], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[4], (ImageView) objArr[11], (LottieAnimationView) objArr[5], (LinearLayout) objArr[8], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[6]);
        this.f37249v = -1L;
        this.f37234b.setTag(null);
        this.f37235c.setTag(null);
        this.f37236d.setTag(null);
        this.f37237e.setTag(null);
        this.f37239g.setTag(null);
        this.f37240i.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f37248s = frameLayout;
        frameLayout.setTag(null);
        this.f37241k.setTag(null);
        this.f37242o.setTag(null);
        this.f37243p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

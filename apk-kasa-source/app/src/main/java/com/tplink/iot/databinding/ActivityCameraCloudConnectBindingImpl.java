package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraCloudConnectBindingImpl extends ActivityCameraCloudConnectBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26026k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26027o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ImageView f26029g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f26030i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26027o = sparseIntArray;
        sparseIntArray.put(R.id.img_back, 2);
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.tv_error_code, 4);
        sparseIntArray.put(R.id.btn_cloud_connect, 5);
    }

    public ActivityCameraCloudConnectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f26026k, f26027o));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26030i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraCloudConnectBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f26025e = mutableLiveData;
        synchronized (this) {
            this.f26030i |= 1;
        }
        notifyPropertyChanged(30);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Context context;
        int i11;
        synchronized (this) {
            j11 = this.f26030i;
            this.f26030i = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f26025e;
        long j12 = j11 & 3;
        Drawable drawable = null;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 8L : 4L;
            }
            if (zSafeUnbox) {
                context = this.f26029g.getContext();
                i11 = 2131232291;
            } else {
                context = this.f26029g.getContext();
                i11 = 2131232290;
            }
            drawable = AppCompatResources.getDrawable(context, i11);
        }
        if ((j11 & 3) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f26029g, drawable);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26030i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26030i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (30 != i11) {
            return false;
        }
        d((MutableLiveData) obj);
        return true;
    }

    private ActivityCameraCloudConnectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TPRefreshableButton2) objArr[5], (ImageView) objArr[2], (LinearLayout) objArr[3], (TextView) objArr[4]);
        this.f26030i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26028f = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f26029g = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

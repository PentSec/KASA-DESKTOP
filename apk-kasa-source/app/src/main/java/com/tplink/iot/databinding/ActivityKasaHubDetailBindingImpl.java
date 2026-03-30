package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.kasadevices.kasahub.widget.RippleDiffuseView;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaHubDetailBindingImpl extends ActivityKasaHubDetailBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27303i1 = null;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27304p1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private long f27305b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final TextView f27306p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27304p1 = sparseIntArray;
        sparseIntArray.put(R.id.iv_bg, 15);
        sparseIntArray.put(R.id.title_bar_view, 16);
        sparseIntArray.put(R.id.iv_setting, 17);
        sparseIntArray.put(R.id.fl_top_tip, 18);
        sparseIntArray.put(R.id.img_more_local, 19);
        sparseIntArray.put(R.id.card_user_device, 20);
        sparseIntArray.put(R.id.content_scroll_view, 21);
        sparseIntArray.put(R.id.fl_content_ext, 22);
        sparseIntArray.put(R.id.diffuse_view, 23);
        sparseIntArray.put(R.id.iv_alarm_bg, 24);
        sparseIntArray.put(R.id.pag_ringing, 25);
        sparseIntArray.put(R.id.footer_section_view, 26);
        sparseIntArray.put(R.id.iv_smart_or_preset, 27);
        sparseIntArray.put(R.id.iv_connect_device, 28);
        sparseIntArray.put(R.id.connect_device_num, 29);
    }

    public ActivityKasaHubDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 30, f27303i1, f27304p1));
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27305b1 |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27305b1 |= 32;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27305b1 |= 2;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27305b1 |= 16;
        }
        return true;
    }

    private boolean l(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27305b1 |= 4;
        }
        return true;
    }

    private boolean m(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27305b1 |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityKasaHubDetailBinding
    public void d(@Nullable HubDetailViewModel hubDetailViewModel) {
        this.Y = hubDetailViewModel;
        synchronized (this) {
            this.f27305b1 |= 64;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityKasaHubDetailBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.Z = onClickListener;
        synchronized (this) {
            this.f27305b1 |= 128;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityKasaHubDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27305b1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27305b1 = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 3) {
            return m((LiveData) obj, i12);
        }
        if (i11 == 4) {
            return j((LiveData) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((HubDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaHubDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (CardView) objArr[6], (CardView) objArr[20], (TextView) objArr[29], (NestedScrollView) objArr[21], (RippleDiffuseView) objArr[23], (FrameLayout) objArr[8], (FrameLayout) objArr[22], (FrameLayout) objArr[0], (FrameLayout) objArr[3], (FrameLayout) objArr[18], (ConstraintLayout) objArr[26], (ImageView) objArr[19], (LinearLayout) objArr[13], (ConstraintLayout) objArr[14], (View) objArr[24], (ImageView) objArr[11], (ImageView) objArr[1], (AppSVGImageView) objArr[15], (ImageView) objArr[28], (ImageView) objArr[4], (ImageView) objArr[17], (ImageView) objArr[27], (PAGView) objArr[25], (LinearLayout) objArr[16], (TextView) objArr[10], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[12], (TextView) objArr[9]);
        this.f27305b1 = -1L;
        this.f27284a.setTag(null);
        this.f27289f.setTag(null);
        this.f27291i.setTag(null);
        this.f27292k.setTag(null);
        this.f27296r.setTag(null);
        this.f27297s.setTag(null);
        this.f27299w.setTag(null);
        this.f27300x.setTag(null);
        this.A.setTag(null);
        TextView textView = (TextView) objArr[7];
        this.f27306p0 = textView;
        textView.setTag(null);
        this.M.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        this.X.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

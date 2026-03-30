package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNightVisionModeBindingImpl extends ActivityNightVisionModeBinding {

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28438u4 = null;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28439v4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28440n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    @NonNull
    private final TextView f28441o4;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    @NonNull
    private final TextView f28442p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @NonNull
    private final TextView f28443q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @NonNull
    private final TextView f28444r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @NonNull
    private final TextView f28445s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private long f28446t4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28439v4 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 24);
        sparseIntArray.put(R.id.card_no_detection_enable, 25);
        sparseIntArray.put(R.id.img_more_local, 26);
        sparseIntArray.put(R.id.power_save_mode_night_mode_tip, 27);
        sparseIntArray.put(R.id.img_more_power_save_mode, 28);
        sparseIntArray.put(R.id.iv_night_vision, 29);
        sparseIntArray.put(R.id.guide_line1, 30);
        sparseIntArray.put(R.id.guide_line2, 31);
        sparseIntArray.put(R.id.card1, 32);
        sparseIntArray.put(R.id.tv_infrared_desc, 33);
        sparseIntArray.put(R.id.card2, 34);
        sparseIntArray.put(R.id.tv_starlight_desc, 35);
        sparseIntArray.put(R.id.rv_night_vision, 36);
        sparseIntArray.put(R.id.ll_infrared, 37);
        sparseIntArray.put(R.id.ll_full_color, 38);
        sparseIntArray.put(R.id.ll_smart, 39);
        sparseIntArray.put(R.id.ll_doorbell, 40);
        sparseIntArray.put(R.id.ll_starlight_normal, 41);
        sparseIntArray.put(R.id.tv_starlight_normal, 42);
        sparseIntArray.put(R.id.ll_starlight, 43);
        sparseIntArray.put(R.id.tv_starlight, 44);
        sparseIntArray.put(R.id.ll_distance, 45);
        sparseIntArray.put(R.id.far_option, 46);
        sparseIntArray.put(R.id.near_option, 47);
        sparseIntArray.put(R.id.gp_normal_whitelamp_camera, 48);
        sparseIntArray.put(R.id.tv_night_vision_distance, 49);
        sparseIntArray.put(R.id.rl_seek_bar, 50);
        sparseIntArray.put(R.id.ll_level_text, 51);
        sparseIntArray.put(R.id.seekbar_distance, 52);
        sparseIntArray.put(R.id.tv_night_vision_distance_tips, 53);
        sparseIntArray.put(R.id.live_loading_view, 54);
    }

    public ActivityNightVisionModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 55, f28438u4, f28439v4));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 32;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 4;
        }
        return true;
    }

    private boolean j(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 16;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 512;
        }
        return true;
    }

    private boolean m(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean o(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean q(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 1;
        }
        return true;
    }

    private boolean s(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 256;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 128;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 16384;
        }
        return true;
    }

    private boolean v(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 64;
        }
        return true;
    }

    private boolean w(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 2;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 8192;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28446t4 |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityNightVisionModeBinding
    public void d(@Nullable NightVisionModeViewModel nightVisionModeViewModel) {
        this.f28416m4 = nightVisionModeViewModel;
        synchronized (this) {
            this.f28446t4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityNightVisionModeBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28446t4 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28446t4 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return q((ObservableInt) obj, i12);
            case 1:
                return w((ObservableInt) obj, i12);
            case 2:
                return i((ObservableBoolean) obj, i12);
            case 3:
                return y((ObservableBoolean) obj, i12);
            case 4:
                return j((ObservableInt) obj, i12);
            case 5:
                return f((ObservableBoolean) obj, i12);
            case 6:
                return v((MutableLiveData) obj, i12);
            case 7:
                return t((ObservableBoolean) obj, i12);
            case 8:
                return s((ObservableField) obj, i12);
            case 9:
                return l((ObservableBoolean) obj, i12);
            case 10:
                return e((ObservableBoolean) obj, i12);
            case 11:
                return p((ObservableBoolean) obj, i12);
            case 12:
                return m((ObservableInt) obj, i12);
            case 13:
                return x((ObservableBoolean) obj, i12);
            case 14:
                return u((ObservableBoolean) obj, i12);
            case 15:
                return o((ObservableInt) obj, i12);
            case 16:
                return h((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((NightVisionModeViewModel) obj);
        return true;
    }

    private ActivityNightVisionModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 17, (MaterialCardView) objArr[32], (MaterialCardView) objArr[34], (CardView) objArr[25], (ImageView) objArr[18], (LinearLayout) objArr[46], (Group) objArr[48], (Guideline) objArr[30], (Guideline) objArr[31], (ImageView) objArr[26], (ImageView) objArr[28], (TextView) objArr[23], (TextView) objArr[21], (TextView) objArr[22], (ImageView) objArr[11], (ImageView) objArr[7], (ImageView) objArr[4], (ImageView) objArr[29], (ImageView) objArr[9], (ImageView) objArr[16], (ImageView) objArr[14], (CameraLoadingView) objArr[54], (TextView) objArr[45], (LinearLayout) objArr[40], (LinearLayout) objArr[38], (LinearLayout) objArr[37], (LinearLayout) objArr[51], (LinearLayout) objArr[2], (LinearLayout) objArr[39], (LinearLayout) objArr[13], (RelativeLayout) objArr[43], (RelativeLayout) objArr[41], (ImageView) objArr[19], (LinearLayout) objArr[47], (TextView) objArr[20], (RelativeLayout) objArr[27], (RelativeLayout) objArr[50], (RecyclerView) objArr[36], (SmoothSeekbar) objArr[52], (View) objArr[24], (TextView) objArr[1], (TextView) objArr[8], (TextView) objArr[33], (TextView) objArr[5], (TextView) objArr[49], (TextView) objArr[53], (TextView) objArr[10], (TextView) objArr[44], (TextView) objArr[35], (TextView) objArr[42]);
        this.f28446t4 = -1L;
        this.f28408d.setTag(null);
        this.f28418p.setTag(null);
        this.f28423q.setTag(null);
        this.f28424r.setTag(null);
        this.f28425s.setTag(null);
        this.f28426v.setTag(null);
        this.f28430w.setTag(null);
        this.f28434y.setTag(null);
        this.f28437z.setTag(null);
        this.A.setTag(null);
        this.Q.setTag(null);
        this.X.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28440n4 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[12];
        this.f28441o4 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[15];
        this.f28442p4 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[17];
        this.f28443q4 = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[3];
        this.f28444r4 = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[6];
        this.f28445s4 = textView5;
        textView5.setTag(null);
        this.f28419p0.setTag(null);
        this.f28413i1.setTag(null);
        this.V1.setTag(null);
        this.f28406b2.setTag(null);
        this.f28421p2.setTag(null);
        this.f28436y2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

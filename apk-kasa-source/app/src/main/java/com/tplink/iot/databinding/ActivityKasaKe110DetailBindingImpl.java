package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import com.tplink.iot.kasadevices.kasatrv.widget.CountDownProgressBar;
import com.tplink.iot.widget.trv.TempCircleSlidePicker;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaKe110DetailBindingImpl extends ActivityKasaKe110DetailBinding {

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27404n5;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27405o5;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    @NonNull
    private final FrameLayout f27406g5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    @NonNull
    private final CardView f27407h5;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    @NonNull
    private final CardView f27408i5;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    @NonNull
    private final TextViewPlus f27409j5;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    @NonNull
    private final View f27410k5;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    @NonNull
    private final ImageView f27411l5;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private long f27412m5;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(99);
        f27404n5 = includedLayouts;
        includedLayouts.setIncludes(31, new String[]{"layout_failed_to_load_data"}, new int[]{38}, new int[]{R.layout.layout_failed_to_load_data});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27405o5 = sparseIntArray;
        sparseIntArray.put(R.id.bg_boosting, 39);
        sparseIntArray.put(R.id.devices_detail_page_root_cl, 40);
        sparseIntArray.put(R.id.ll_toolbar, 41);
        sparseIntArray.put(R.id.iv_setting, 42);
        sparseIntArray.put(R.id.iv_red_point, 43);
        sparseIntArray.put(R.id.ll_location, 44);
        sparseIntArray.put(R.id.img_more_local, 45);
        sparseIntArray.put(R.id.scrollView, 46);
        sparseIntArray.put(R.id.two_button_tips_card, 47);
        sparseIntArray.put(R.id.iv_two_button_tips_icon, 48);
        sparseIntArray.put(R.id.iv_two_button_tips_content, 49);
        sparseIntArray.put(R.id.one_button_tips_card, 50);
        sparseIntArray.put(R.id.iv_one_button_tips_icon, 51);
        sparseIntArray.put(R.id.iv_one_button_tips_content, 52);
        sparseIntArray.put(R.id.window_open_detect_tips, 53);
        sparseIntArray.put(R.id.iv_window_open_tips_close, 54);
        sparseIntArray.put(R.id.temp_humidity_alert_tips, 55);
        sparseIntArray.put(R.id.tv_temp_humidity_alert_tips_content, 56);
        sparseIntArray.put(R.id.iv_temp_humidity_alert_tips_close, 57);
        sparseIntArray.put(R.id.low_battery_tips, 58);
        sparseIntArray.put(R.id.tv_low_battery_tips_content, 59);
        sparseIntArray.put(R.id.iv_summer_mode_icon, 60);
        sparseIntArray.put(R.id.tv_summer_mode_tips1, 61);
        sparseIntArray.put(R.id.two_button_tips_card_summer, 62);
        sparseIntArray.put(R.id.two_button_tips_icon_summer, 63);
        sparseIntArray.put(R.id.two_button_tips_content_summer, 64);
        sparseIntArray.put(R.id.two_button_tips_button1_summer, 65);
        sparseIntArray.put(R.id.view_divider2, 66);
        sparseIntArray.put(R.id.two_button_tips_button2_summer, 67);
        sparseIntArray.put(R.id.one_button_tips_card_summer, 68);
        sparseIntArray.put(R.id.one_button_tips_icon_summer, 69);
        sparseIntArray.put(R.id.one_button_tips_content_summer, 70);
        sparseIntArray.put(R.id.one_button_tips_button1_summer, 71);
        sparseIntArray.put(R.id.iv_temp_icon, 72);
        sparseIntArray.put(R.id.tv_temp_title, 73);
        sparseIntArray.put(R.id.tv_temp_value, 74);
        sparseIntArray.put(R.id.tv_temp_unit, 75);
        sparseIntArray.put(R.id.v_divider, 76);
        sparseIntArray.put(R.id.iv_humidity_icon, 77);
        sparseIntArray.put(R.id.tv_humidity_title, 78);
        sparseIntArray.put(R.id.tv_humidity_value, 79);
        sparseIntArray.put(R.id.tv_humidity_unit, 80);
        sparseIntArray.put(R.id.iv_temp_and_humidity_icon, 81);
        sparseIntArray.put(R.id.tv_temp_and_humidity_level, 82);
        sparseIntArray.put(R.id.ll_temp_and_humidity_normal, 83);
        sparseIntArray.put(R.id.tv_temp_str, 84);
        sparseIntArray.put(R.id.tv_humidity_str, 85);
        sparseIntArray.put(R.id.tempPicker, 86);
        sparseIntArray.put(R.id.countdown_cycle, 87);
        sparseIntArray.put(R.id.tv_smart_control_tips_normal, 88);
        sparseIntArray.put(R.id.cl_smart_control_tips_hold_on, 89);
        sparseIntArray.put(R.id.tv_hold_on_time, 90);
        sparseIntArray.put(R.id.tv_hold_on_until, 91);
        sparseIntArray.put(R.id.hold_on_divider, 92);
        sparseIntArray.put(R.id.tv_heating_str, 93);
        sparseIntArray.put(R.id.iv_background, 94);
        sparseIntArray.put(R.id.pag_power_heating, 95);
        sparseIntArray.put(R.id.layout_tempe_and_humidity_report, 96);
        sparseIntArray.put(R.id.temp_chart, 97);
        sparseIntArray.put(R.id.humidity_chart, 98);
    }

    public ActivityKasaKe110DetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 99, f27404n5, f27405o5));
    }

    private boolean d(MediatorLiveData<String> mediatorLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 128;
        }
        return true;
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 1;
        }
        return true;
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 64;
        }
        return true;
    }

    private boolean h(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 8;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 512;
        }
        return true;
    }

    private boolean j(MediatorLiveData<Integer> mediatorLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 4;
        }
        return true;
    }

    private boolean l(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 32;
        }
        return true;
    }

    private boolean m(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 256;
        }
        return true;
    }

    private boolean o(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 16;
        }
        return true;
    }

    private boolean p(LayoutFailedToLoadDataBinding layoutFailedToLoadDataBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27412m5 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityKasaKe110DetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27412m5 != 0) {
                return true;
            }
            return this.f27376p2.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27412m5 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        this.f27376p2.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return e((LiveData) obj, i12);
            case 1:
                return p((LayoutFailedToLoadDataBinding) obj, i12);
            case 2:
                return j((MediatorLiveData) obj, i12);
            case 3:
                return h((LiveData) obj, i12);
            case 4:
                return o((LiveData) obj, i12);
            case 5:
                return l((LiveData) obj, i12);
            case 6:
                return f((LiveData) obj, i12);
            case 7:
                return d((MediatorLiveData) obj, i12);
            case 8:
                return m((LiveData) obj, i12);
            case 9:
                return i((LiveData) obj, i12);
            default:
                return false;
        }
    }

    public void q(@Nullable KasaTrvKe110ViewModel kasaTrvKe110ViewModel) {
        this.f27361e5 = kasaTrvKe110ViewModel;
        synchronized (this) {
            this.f27412m5 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    public void s(@Nullable View.OnClickListener onClickListener) {
        this.f27363f5 = onClickListener;
        synchronized (this) {
            this.f27412m5 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27376p2.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            s((View.OnClickListener) obj);
        } else {
            if (35 != i11) {
                return false;
            }
            q((KasaTrvKe110ViewModel) obj);
        }
        return true;
    }

    private ActivityKasaKe110DetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (ImageView) objArr[3], (View) objArr[39], (View) objArr[1], (ImageView) objArr[2], (FrameLayout) objArr[26], (TextViewPlus) objArr[14], (CardView) objArr[29], (CardView) objArr[20], (CardView) objArr[36], (CardView) objArr[9], (CardView) objArr[27], (CardView) objArr[21], (CardView) objArr[15], (ConstraintLayout) objArr[89], (CountDownProgressBar) objArr[87], (CardView) objArr[18], (LinearLayout) objArr[40], (FrameLayout) objArr[5], (ConstraintLayout) objArr[16], (View) objArr[92], (TempHumidityLineChartView) objArr[98], (ImageView) objArr[28], (ImageView) objArr[45], (ImageView) objArr[94], (ImageView) objArr[23], (ImageView) objArr[77], (ImageView) objArr[13], (TextViewPlus) objArr[12], (TextViewPlus) objArr[52], (ImageView) objArr[51], (ImageView) objArr[25], (ImageView) objArr[43], (ImageView) objArr[42], (ImageView) objArr[60], (ImageView) objArr[81], (ImageView) objArr[57], (ImageView) objArr[72], (TextViewPlus) objArr[10], (TextViewPlus) objArr[11], (TextViewPlus) objArr[49], (ImageView) objArr[48], (ImageView) objArr[54], (LayoutFailedToLoadDataBinding) objArr[38], (LinearLayout) objArr[96], (LinearLayout) objArr[44], (LinearLayout) objArr[19], (LinearLayout) objArr[83], (ConstraintLayout) objArr[17], (LinearLayout) objArr[41], (CardView) objArr[58], (TextViewPlus) objArr[71], (CardView) objArr[50], (ConstraintLayout) objArr[68], (TextViewPlus) objArr[70], (ImageView) objArr[69], (PAGView) objArr[95], (NestedScrollView) objArr[46], (TempHumidityLineChartView) objArr[97], (CardView) objArr[55], (TempCircleSlidePicker) objArr[86], (TextViewPlus) objArr[30], (TextViewPlus) objArr[93], (TextViewPlus) objArr[35], (TextViewPlus) objArr[90], (TextViewPlus) objArr[91], (TextViewPlus) objArr[85], (TextViewPlus) objArr[78], (TextViewPlus) objArr[80], (TextViewPlus) objArr[79], (TextViewPlus) objArr[6], (TextViewPlus) objArr[59], (TextViewPlus) objArr[4], (TextViewPlus) objArr[32], (TextViewPlus) objArr[24], (TextViewPlus) objArr[34], (TextViewPlus) objArr[88], (TextViewPlus) objArr[61], (TextViewPlus) objArr[82], (TextViewPlus) objArr[56], (TextViewPlus) objArr[84], (TextViewPlus) objArr[73], (TextViewPlus) objArr[75], (TextViewPlus) objArr[74], (TextViewPlus) objArr[65], (TextViewPlus) objArr[67], (CardView) objArr[47], (ConstraintLayout) objArr[62], (TextViewPlus) objArr[64], (ImageView) objArr[63], (View) objArr[76], (TextViewPlus) objArr[33], (View) objArr[66], (CardView) objArr[53]);
        this.f27412m5 = -1L;
        this.f27350a.setTag(null);
        this.f27356c.setTag(null);
        this.f27358d.setTag(null);
        this.f27360e.setTag(null);
        this.f27362f.setTag(null);
        this.f27364g.setTag(null);
        this.f27365i.setTag(null);
        this.f27368k.setTag(null);
        this.f27371o.setTag(null);
        this.f27373p.setTag(null);
        this.f27379q.setTag(null);
        this.f27381r.setTag(null);
        this.f27392w.setTag(null);
        this.f27398y.setTag(null);
        this.f27402z.setTag(null);
        this.H.setTag(null);
        this.M.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        this.Z.setTag(null);
        this.f27399y1.setTag(null);
        this.M1.setTag(null);
        setContainedBinding(this.f27376p2);
        this.f27400y2.setTag(null);
        this.f27377p3.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f27406g5 = frameLayout;
        frameLayout.setTag(null);
        CardView cardView = (CardView) objArr[22];
        this.f27407h5 = cardView;
        cardView.setTag(null);
        CardView cardView2 = (CardView) objArr[31];
        this.f27408i5 = cardView2;
        cardView2.setTag(null);
        TextViewPlus textViewPlus = (TextViewPlus) objArr[37];
        this.f27409j5 = textViewPlus;
        textViewPlus.setTag(null);
        View view2 = (View) objArr[7];
        this.f27410k5 = view2;
        view2.setTag(null);
        ImageView imageView = (ImageView) objArr[8];
        this.f27411l5 = imageView;
        imageView.setTag(null);
        this.f27397x4.setTag(null);
        this.f27403z4.setTag(null);
        this.G4.setTag(null);
        this.I4.setTag(null);
        this.J4.setTag(null);
        this.K4.setTag(null);
        this.L4.setTag(null);
        this.f27355b5.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

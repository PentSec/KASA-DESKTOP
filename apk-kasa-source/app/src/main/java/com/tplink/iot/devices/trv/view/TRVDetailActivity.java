package com.tplink.iot.devices.trv.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutTrvDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutTrvDetailContentExtBinding;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.iot.widget.trv.RadialGradientBackgroundView;
import com.tplink.iot.widget.trv.TemperatureSlider;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplinkra.iot.events.EventConstants;
import hq.LowBatteryStatus;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TRVDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 l2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005:\u0001mB\u0007¢\u0006\u0004\bj\u0010kJ\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0015\u0010\u000e\u001a\u00020\t*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0082\u0004J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0003J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J&\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\tH\u0002J\"\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\tH\u0002J\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\"\u001a\u00020\u0010H\u0002J\u0018\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0002J\b\u0010&\u001a\u00020\u0010H\u0002J\u0012\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0006H\u0002J\b\u0010,\u001a\u00020\u0010H\u0016J\u0012\u0010/\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010-H\u0016J\b\u00100\u001a\u00020\u0010H\u0016J\b\u00101\u001a\u00020\u0010H\u0016J\u0018\u00103\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0017J\u0018\u00104\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0016J\b\u00105\u001a\u00020\u0006H\u0016J\b\u00106\u001a\u00020\u0006H\u0016J\b\u00107\u001a\u00020\u0014H\u0016J\b\u00108\u001a\u00020\u0014H\u0016J\u0010\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016J\b\u0010=\u001a\u00020\u0006H\u0016J\u0010\u0010@\u001a\n\u0012\u0006\b\u0001\u0012\u00020?0>H\u0016R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010RR\u0014\u0010V\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bU\u0010RR\u0014\u0010X\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bW\u0010RR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006n"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutTrvDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutTrvDetailBottomExtBinding;", "Lcom/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel;", "Lcom/tplink/iot/widget/trv/TemperatureSlider$a;", "", NotificationCompat.CATEGORY_PROGRESS, "temp", "", "yi", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "enumState", "wi", "trvDevice", "Lpf0/j;", "Hi", "Oi", "Ni", "", DefaultStatesBean.KEY_STATE, "subTitle", "showArrow", "Fi", "off", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "offAnim", "zi", "frostProtection", "targetTemp", "qi", "ni", "pi", "oi", "bgColor", "iconRes", "Ei", "Bi", "Lhq/b;", "lowBatteryStatus", "vi", "count", "ui", "initView", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "loadData", "value", "B9", "f3", "nh", "lh", "ph", "qh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "Landroid/widget/TextView;", "p", "Lpf0/f;", "ti", "()Landroid/widget/TextView;", "mTvTRVState", "Lcom/tplink/iot/widget/trv/TemperatureSlider;", "q", "si", "()Lcom/tplink/iot/widget/trv/TemperatureSlider;", "mTempSlider", "Lcom/tplink/iot/widget/trv/RadialGradientBackgroundView;", "r", "ri", "()Lcom/tplink/iot/widget/trv/RadialGradientBackgroundView;", "mRadialGradientBackgroundView", "s", "I", "mHotBgColor", "mCoolBgColor", "w", "mBalanceBgColor", "x", "mCommonBgColor", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "y", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "mLoseControlDialogController", "z", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "mTRVDevice", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mTRVDeviceCopy", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "B", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "H", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "mFrostProtectionInfo", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVDetailActivity extends IoTDetailBaseActivity<LayoutTrvDetailContentExtBinding, LayoutTrvDetailBottomExtBinding, TRVDetailViewModel> implements TemperatureSlider.a {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private IoTSubDevice mTRVDeviceCopy;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private EnumTemperatureUnit mTempUnit;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private FrostProtectionBean mFrostProtectionInfo;
    public Map<Integer, View> I = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvTRVState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTempSlider;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRadialGradientBackgroundView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int mHotBgColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mCoolBgColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mBalanceBgColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final int mCommonBgColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LoseControlDialogController mLoseControlDialogController;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private IoTSubDevice mTRVDevice;

    /* JADX INFO: renamed from: com.tplink.iot.devices.trv.view.TRVDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TRVDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "INVALID_STATE_ICON_RES", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) TRVDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public TRVDetailActivity() {
        super(TRVDetailViewModel.class);
        this.mTvTRVState = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity$mTvTRVState$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TextView invoke() {
                return TRVDetailActivity.fi(this.this$0).f38360g;
            }
        });
        this.mTempSlider = kotlin.b.b(new yf0.a<TemperatureSlider>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity$mTempSlider$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TemperatureSlider invoke() {
                return TRVDetailActivity.fi(this.this$0).f38357d;
            }
        });
        this.mRadialGradientBackgroundView = kotlin.b.b(new yf0.a<RadialGradientBackgroundView>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity$mRadialGradientBackgroundView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RadialGradientBackgroundView invoke() {
                return new RadialGradientBackgroundView(this.this$0, null, 0, 6, null);
            }
        });
        this.mHotBgColor = Color.rgb(255, BR.scheduleDays, 51);
        this.mCoolBgColor = Color.rgb(66, BR.volumeHintProgress, 247);
        this.mBalanceBgColor = -2887426;
        this.mCommonBgColor = -854278;
        this.mLoseControlDialogController = new LoseControlDialogController();
        this.mTempUnit = EnumTemperatureUnit.CELSIUS;
    }

    static /* synthetic */ void Ai(TRVDetailActivity tRVDetailActivity, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z13 = true;
        }
        tRVDetailActivity.zi(z11, z12, z13);
    }

    private final void Bi() {
        tr.a.v(getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ci(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Di(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Ei(int i11, int i12) {
        ri().b(i11);
        if (i12 != -1) {
            ImageView imageView = xh().f38355b;
            kotlin.jvm.internal.j.g(imageView, "mContentExtBinding.ivStateIcon");
            imageView.setVisibility(0);
            xh().f38355b.setImageResource(i12);
            return;
        }
        ImageView imageView2 = xh().f38355b;
        kotlin.jvm.internal.j.g(imageView2, "mContentExtBinding.ivStateIcon");
        imageView2.setVisibility(4);
        xh().f38355b.setImageDrawable(null);
    }

    private final void Fi(String str, String str2, boolean z11) {
        ti().setText(str);
        TextView updateStateTextView$lambda$16 = xh().f38361i;
        kotlin.jvm.internal.j.g(updateStateTextView$lambda$16, "updateStateTextView$lambda$16");
        updateStateTextView$lambda$16.setVisibility(str2 == null || str2.length() == 0 ? 4 : 0);
        updateStateTextView$lambda$16.setText(str2);
        if (z11) {
            ti().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ResourcesCompat.getDrawable(getResources(), 2131235254, null), (Drawable) null);
        } else {
            ti().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    static /* synthetic */ void Gi(TRVDetailActivity tRVDetailActivity, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        tRVDetailActivity.Fi(str, str2, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void Hi(IoTSubDevice ioTSubDevice) {
        TextView textView = xh().f38359f;
        EnumTRVState enumTRVState = EnumTRVState.SHUTDOWN;
        textView.setText(wi(ioTSubDevice, enumTRVState) ? "--" : tr.a.c(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTempUnit()));
        ni(ioTSubDevice);
        si().s(ioTSubDevice.getMinControlTemp(), ioTSubDevice.getMaxControlTemp());
        ti().setOnClickListener(null);
        if (wi(ioTSubDevice, enumTRVState)) {
            ti().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TRVDetailActivity.Li(this.f41711a, view);
                }
            });
            String string = getString(R.string.trv_sleep_mode_on);
            kotlin.jvm.internal.j.g(string, "getString(R.string.trv_sleep_mode_on)");
            Gi(this, string, null, true, 2, null);
            Ai(this, true, false, false, 4, null);
        } else if (wi(ioTSubDevice, EnumTRVState.WINDOW_OPEN)) {
            String string2 = getString(R.string.trv_heating_paused);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_heating_paused)");
            Gi(this, string2, null, false, 6, null);
            Ai(this, true, true, false, 4, null);
        } else if (tr.a.r(ioTSubDevice)) {
            Ni();
        } else if (tr.a.s(ioTSubDevice)) {
            Oi(ioTSubDevice);
        } else {
            Gi(this, "", null, false, 6, null);
            Ai(this, true, false, false, 4, null);
        }
        if (wi(ioTSubDevice, EnumTRVState.DEVICE_ERROR)) {
            ToastTipBarView toastTipBarView = xh().f38358e;
            toastTipBarView.setMessage(R.string.trv_device_error_tip);
            toastTipBarView.setActionText("");
            toastTipBarView.setArrowRightVisible(true);
            toastTipBarView.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TRVDetailActivity.Mi(this.f41713a, view);
                }
            });
            toastTipBarView.d();
            return;
        }
        if (wi(ioTSubDevice, EnumTRVState.PROGRESS_CALIBRATION)) {
            ToastTipBarView toastTipBarView2 = xh().f38358e;
            toastTipBarView2.setMessage(R.string.trv_progress_calibration_on_tip);
            toastTipBarView2.setActionText("");
            toastTipBarView2.setArrowRightVisible(true);
            toastTipBarView2.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TRVDetailActivity.Ii(this.f41715a, view);
                }
            });
            toastTipBarView2.d();
            Ai(this, true, false, false, 4, null);
            return;
        }
        if (wi(ioTSubDevice, EnumTRVState.REMOVING_SCALE)) {
            ToastTipBarView toastTipBarView3 = xh().f38358e;
            toastTipBarView3.setMessage(R.string.trv_removing_scale);
            toastTipBarView3.setActionText("");
            toastTipBarView3.setArrowRightVisible(true);
            toastTipBarView3.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TRVDetailActivity.Ji(this.f41717a, view);
                }
            });
            toastTipBarView3.d();
            Ai(this, true, false, false, 4, null);
            return;
        }
        if (!wi(ioTSubDevice, EnumTRVState.WINDOW_OPEN)) {
            xh().f38358e.c();
            return;
        }
        ToastTipBarView toastTipBarView4 = xh().f38358e;
        toastTipBarView4.setMessage(R.string.trv_window_open_tip);
        toastTipBarView4.setActionText(R.string.share_device_share_device_got_it);
        toastTipBarView4.setArrowRightVisible(false);
        toastTipBarView4.setOnActionTextClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TRVDetailActivity.Ki(this.f41683a, view);
            }
        });
        toastTipBarView4.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ii(TRVDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gotoActivityByDeviceIdMD5(TRVSetProgressCalibrationActivity.class, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ji(TRVDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gotoActivityByDeviceIdMD5(TRVSetRemoveScaleActivity.class, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ki(TRVDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.xh().f38358e.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Li(TRVDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TRVSetShutdownModeActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mi(TRVDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TRVErrorTroubleShootingFragment tRVErrorTroubleShootingFragment = new TRVErrorTroubleShootingFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        tRVErrorTroubleShootingFragment.showSingle(supportFragmentManager);
    }

    private final void Ni() {
        String string = getString(R.string.common_off);
        kotlin.jvm.internal.j.g(string, "getString(R.string.common_off)");
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.g(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        Gi(this, upperCase, getString(R.string.trv_frost_protection), false, 4, null);
        Ai(this, true, true, false, 4, null);
    }

    private final void Oi(IoTSubDevice ioTSubDevice) {
        String string = getString(R.string.trv_setting_to_temp, tr.a.e(ioTSubDevice.getTargetTemp(), ioTSubDevice.getTempUnit()));
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_setting_to_temp, tempText)");
        Gi(this, string, null, false, 6, null);
        si().setProgressFromValue(ioTSubDevice.getTargetTemp(), true);
        Ai(this, false, true, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ LayoutTrvDetailContentExtBinding fi(TRVDetailActivity tRVDetailActivity) {
        return tRVDetailActivity.xh();
    }

    private final void ni(IoTSubDevice ioTSubDevice) {
        if (tr.a.r(ioTSubDevice)) {
            oi();
        } else if (tr.a.s(ioTSubDevice)) {
            pi(ioTSubDevice);
        } else {
            Ei(this.mCommonBgColor, -1);
        }
    }

    private final void oi() {
        Ei(this.mCommonBgColor, R.mipmap.icon_freeze_proofing);
    }

    private final void pi(IoTSubDevice ioTSubDevice) {
        int i11;
        int i12 = this.mCommonBgColor;
        float currentTemp = ioTSubDevice.getCurrentTemp();
        float targetTemp = ioTSubDevice.getTargetTemp();
        if (currentTemp < targetTemp) {
            i12 = this.mHotBgColor;
            i11 = R.mipmap.icon_heating;
        } else {
            if (currentTemp == targetTemp) {
                i12 = this.mCoolBgColor;
                i11 = R.mipmap.icon_temp_balance_blue;
            } else if (currentTemp > targetTemp) {
                i12 = this.mCoolBgColor;
                i11 = R.mipmap.icon_cooling;
            } else {
                i11 = -1;
            }
        }
        Ei(i12, i11);
    }

    private final void qi(boolean z11, int i11) {
        if (z11) {
            oi();
            return;
        }
        IoTSubDevice ioTSubDevice = this.mTRVDeviceCopy;
        if (ioTSubDevice != null) {
            ioTSubDevice.setTargetTemp(i11);
            pi(ioTSubDevice);
        }
    }

    private final RadialGradientBackgroundView ri() {
        return (RadialGradientBackgroundView) this.mRadialGradientBackgroundView.getValue();
    }

    private final TemperatureSlider si() {
        return (TemperatureSlider) this.mTempSlider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TextView ti() {
        return (TextView) this.mTvTRVState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ui(int i11) {
        if (i11 >= 3) {
            this.mLoseControlDialogController.h(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity$handleControlFailCount$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.gotoMainActivity();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vi(LowBatteryStatus lowBatteryStatus) {
        if (lowBatteryStatus == null) {
            return;
        }
        xh().f38356c.e(lowBatteryStatus);
    }

    private final boolean wi(IoTSubDevice ioTSubDevice, EnumTRVState enumTRVState) {
        List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
        if (trvStates != null) {
            return trvStates.contains(enumTRVState);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xi(TRVDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Bi();
    }

    private final boolean yi(int progress, int temp) {
        FrostProtectionBean frostProtectionBean = this.mFrostProtectionInfo;
        Integer numValueOf = frostProtectionBean != null ? Integer.valueOf(frostProtectionBean.getMinTemp()) : null;
        return progress == 0 || (numValueOf != null && temp <= numValueOf.intValue());
    }

    private final void zi(boolean z11, boolean z12, boolean z13) {
        if (z11) {
            si().q(z13);
        }
        si().setEnabled(z12);
    }

    @Override // com.tplink.iot.widget.trv.TemperatureSlider.a
    @SuppressLint({"SetTextI18n"})
    public void B9(int i11, int i12) {
        if (!yi(i11, i12)) {
            String string = getString(R.string.trv_setting_to_temp, tr.a.d(i12, this.mTempUnit));
            kotlin.jvm.internal.j.g(string, "getString(R.string.trv_setting_to_temp, tempText)");
            Gi(this, string, null, false, 6, null);
            qi(false, i12);
            return;
        }
        String string2 = getString(R.string.common_off);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.common_off)");
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.g(locale, "getDefault()");
        String upperCase = string2.toUpperCase(locale);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        Gi(this, upperCase, getString(R.string.trv_frost_protection), false, 4, null);
        qi(true, i12);
    }

    @Override // com.tplink.iot.widget.trv.TemperatureSlider.a
    public void f3(int i11, int i12) {
        if (!yi(i11, i12)) {
            yh().n1(i12, this.mTempUnit);
        } else {
            yh().m1(true);
            Ai(this, true, true, false, 4, null);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        super.initView();
        NextEventFeature.INSTANCE.a(this, wh().f38344f).l(yh().getNextEventFeatureHelper());
        ImageView imageView = uh().f25741r;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivBg");
        imageView.setVisibility(8);
        FrameLayout frameLayout = uh().f25735g;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.flContentExt");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -1;
        frameLayout.setLayoutParams(layoutParams);
        uh().f25736i.addView(ri(), 0, new ViewGroup.LayoutParams(-1, -1));
        si().setOnSliderChangeListener(this);
        xh().f38356c.setCallback(new LowBatteryView.a() { // from class: com.tplink.iot.devices.trv.view.g
            @Override // com.tplink.iot.widget.LowBatteryView.a
            public final void a() {
                TRVDetailActivity.xi(this.f41709a);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_trv_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void loadData() {
        yh().U0();
        if (yh().getIsSupportChildProtection()) {
            yh().Q0();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return wh().f38342d.getMeasuredHeight() + wh().f38343e.getMeasuredHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_trv_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return TRVSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = false;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_child_protection) {
            BaseALIoTDevice baseALIoTDeviceTh = getMBaseALIoTDevice();
            if (baseALIoTDeviceTh != null && !baseALIoTDeviceTh.isUserRoleTypeDevice()) {
                z11 = true;
            }
            if (z11) {
                gotoActivityByDeviceIdMD5(TRVSetChildProtectionActivity.class, getMDeviceIdMD5());
                return;
            }
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_schedule) || (numValueOf != null && numValueOf.intValue() == R.id.tv_schedule)) {
            ScheduleListActivity.nh(this, getMDeviceIdMD5(), false);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_timer) || (numValueOf != null && numValueOf.intValue() == R.id.tv_timer)) {
            gotoActivityByDeviceIdMD5(TimerActivity.class, getMDeviceIdMD5());
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_record) || (numValueOf != null && numValueOf.intValue() == R.id.tv_record)) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(TRVTemperatureRecordActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        String string = getString(R.string.thermostat_param);
        kotlin.jvm.internal.j.g(string, "getString(R.string.thermostat_param)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        String string = getString(R.string.iot_thermostats);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_thermostats)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.THERMOSTAT;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<IoTSubDevice> liveDataH1 = yh().h1();
        final yf0.l<IoTSubDevice, pf0.j> lVar = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                TRVDetailActivity.this.mTRVDevice = ioTSubDevice;
                TRVDetailActivity.this.mTRVDeviceCopy = tr.a.a(ioTSubDevice);
                if (ioTSubDevice != null) {
                    TRVDetailActivity tRVDetailActivity = TRVDetailActivity.this;
                    EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
                    kotlin.jvm.internal.j.g(enumTempUnit, "it.enumTempUnit");
                    tRVDetailActivity.mTempUnit = enumTempUnit;
                    tRVDetailActivity.Hi(ioTSubDevice);
                    TRVDetailActivity.fi(tRVDetailActivity).f38356c.setLowBatteryModeByDeviceModel(ioTSubDevice.getModel());
                }
                qb0.a.q("TRV", "TRV Brief Info: " + g80.l.n(ioTSubDevice));
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailActivity.Ci(lVar, obj);
            }
        });
        LiveData<ChildProtectionBean> liveDataR0 = yh().R0();
        final yf0.l<ChildProtectionBean, pf0.j> lVar2 = new yf0.l<ChildProtectionBean, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ChildProtectionBean childProtectionBean) {
                invoke2(childProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ChildProtectionBean childProtectionBean) {
                ImageView imageView = TRVDetailActivity.fi(TRVDetailActivity.this).f38354a;
                kotlin.jvm.internal.j.g(imageView, "mContentExtBinding.itemChildProtection");
                imageView.setVisibility(childProtectionBean != null ? childProtectionBean.getEnable() : false ? 0 : 8);
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailActivity.Di(lVar2, obj);
            }
        });
        LiveData<FrostProtectionBean> liveDataV0 = yh().V0();
        final yf0.l<FrostProtectionBean, pf0.j> lVar3 = new yf0.l<FrostProtectionBean, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FrostProtectionBean frostProtectionBean) {
                invoke2(frostProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FrostProtectionBean frostProtectionBean) {
                TRVDetailActivity.this.mFrostProtectionInfo = frostProtectionBean;
            }
        };
        liveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailActivity.Qh(lVar3, obj);
            }
        });
        LiveData<Integer> liveDataS0 = yh().S0();
        final yf0.l<Integer, pf0.j> lVar4 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    TRVDetailActivity.this.ui(num.intValue());
                }
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailActivity.subscribeToViewModel$lambda$5(lVar4, obj);
            }
        });
        LiveData<LowBatteryStatus> liveDataK = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), yh().getLowBatteryFeatureHelper()).k();
        final yf0.l<LowBatteryStatus, pf0.j> lVar5 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVDetailActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LowBatteryStatus lowBatteryStatus) {
                invoke2(lowBatteryStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LowBatteryStatus lowBatteryStatus) {
                TRVDetailActivity.this.vi(lowBatteryStatus);
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVDetailActivity.Rh(lVar5, obj);
            }
        });
    }
}

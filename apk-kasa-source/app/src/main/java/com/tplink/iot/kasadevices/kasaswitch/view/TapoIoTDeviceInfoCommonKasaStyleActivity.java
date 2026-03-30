package com.tplink.iot.kasadevices.kasaswitch.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityTapoBaseIotDeviceInfoKasaStyleBinding;
import com.tplink.iot.databinding.LayoutBubbleTipBinding;
import com.tplink.iot.debug.device.DeviceDebugActivity;
import com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel;
import com.tplink.iot.kasadevices.common.view.SetupInfoActivity;
import com.tplink.iot.view.ipcamera.setting.TimezoneActivity;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.iot.widget.viewgroup.BubbleTipLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.NetworkInfo;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: TapoIoTDeviceInfoCommonKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bZ\u0010[J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001c\u0010\u0015\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010\u0018\u001a\u00020\u0004*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010\u0019\u001a\u00020\u0004*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J\b\u0010!\u001a\u00020\u0004H\u0002J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0002J\u0012\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0012\u0010)\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020\u0004H\u0014R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00107\u001a\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\bG\u0010AR\u0016\u0010J\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010DR\u001b\u0010M\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00107\u001a\u0004\bL\u0010AR\u0016\u0010O\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u00107\u001a\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/TapoIoTDeviceInfoCommonKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "", "Dh", "Lpf0/j;", "initData", "initDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Qh", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "device", "Sh", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "Rh", "", "model", "type", "Hh", "Lcom/tplink/iot/widget/trv/ItemSettingLayout2;", "info", "Gh", "Fh", "Mh", "Jh", "Lh", "Ih", "canSet", "Oh", "Eh", "Kh", "rawVersion", "mh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onResume", "Lcom/tplink/iot/databinding/ActivityTapoBaseIotDeviceInfoKasaStyleBinding;", "a", "Lcom/tplink/iot/databinding/ActivityTapoBaseIotDeviceInfoKasaStyleBinding;", "mBinding", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "c", "Lpf0/f;", "wh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "mViewModel", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mALIoTDeviceBean", "Landroid/widget/TextView;", "e", "vh", "()Landroid/widget/TextView;", "mTvWifiRssiInfo", "f", "Z", "mIsShowRssi", "g", "uh", "mTvSubDeviceSignal", "i", "mIsShowSubDeviceRssi", "k", "th", "mTvSubDeviceJammingSignal", "o", "mIsShowSubDeviceJammingRssi", "Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "p", "rh", "()Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "mSignalStrengthHelpBubbleLayout", "", "q", "sh", "()I", "mStatusBarHeight", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoIoTDeviceInfoCommonKasaStyleActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityTapoBaseIotDeviceInfoKasaStyleBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mALIoTDeviceBean;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowRssi;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceRssi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceJammingRssi;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f42989r = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDeviceInfoCommonViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDeviceInfoCommonViewModel invoke() {
            TapoIoTDeviceInfoCommonKasaStyleActivity tapoIoTDeviceInfoCommonKasaStyleActivity = this.this$0;
            return (IoTDeviceInfoCommonViewModel) ((AndroidViewModel) new ViewModelProvider(tapoIoTDeviceInfoCommonKasaStyleActivity, new TPBaseDeviceViewModelFactory(tapoIoTDeviceInfoCommonKasaStyleActivity, tapoIoTDeviceInfoCommonKasaStyleActivity.mDeviceIdMD5)).get(IoTDeviceInfoCommonViewModel.class));
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvWifiRssiInfo = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity$mTvWifiRssiInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.this$0.mBinding;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
            }
            return activityTapoBaseIotDeviceInfoKasaStyleBinding.f30055v.getRightAnnotationTv();
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceSignal = kotlin.b.b(new yf0.a<TextViewPlus>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity$mTvSubDeviceSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextViewPlus invoke() {
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.this$0.mBinding;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
            }
            return activityTapoBaseIotDeviceInfoKasaStyleBinding.f30058y;
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceJammingSignal = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity$mTvSubDeviceJammingSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.this$0.mBinding;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
            }
            return activityTapoBaseIotDeviceInfoKasaStyleBinding.f30050o.getRightAnnotationTv();
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSignalStrengthHelpBubbleLayout = kotlin.b.b(new yf0.a<BubbleTipLayout>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity$mSignalStrengthHelpBubbleLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BubbleTipLayout invoke() {
            return new BubbleTipLayout(this.this$0);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mStatusBarHeight = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity$mStatusBarHeight$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Integer invoke() {
            return Integer.valueOf(com.tplink.iot.view.quicksetup.base.j.E(this.this$0));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SetupInfoActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SetupInfoActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5, true);
    }

    private final boolean Dh() {
        return com.tplink.libbaseui.base.core.m.l();
    }

    private final void Eh() {
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        CharSequence text = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30053r.getItemInfoTextView().getText();
        boolean z11 = !(text == null || text.length() == 0);
        if (wh().H() && z11) {
            gotoActivityByDeviceIdMD5(TimezoneActivity.class, this.mDeviceIdMD5);
        }
    }

    private final void Fh(ItemSettingLayout2 itemSettingLayout2, String str) {
        if (str == null || str.length() == 0) {
            itemSettingLayout2.setVisibility(8);
            itemSettingLayout2.setRightAnnotationTv("");
        } else {
            itemSettingLayout2.setVisibility(0);
            itemSettingLayout2.setRightAnnotationTv(str);
        }
    }

    private final void Gh(ItemSettingLayout2 itemSettingLayout2, String str) {
        if (str == null || str.length() == 0) {
            itemSettingLayout2.setVisibility(8);
            itemSettingLayout2.setItemLeftInfoTv("");
            itemSettingLayout2.setItemLeftInfoVisible(false);
        } else {
            itemSettingLayout2.setVisibility(0);
            itemSettingLayout2.setItemLeftInfoTv(str);
            itemSettingLayout2.setItemLeftInfoVisible(true);
        }
    }

    private final void Hh(String str, String str2) {
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        ItemSettingLayout2 setModelInfo$lambda$13 = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30049k;
        boolean z11 = true;
        if (str == null || str.length() == 0) {
            kotlin.jvm.internal.j.g(setModelInfo$lambda$13, "setModelInfo$lambda$13");
            setModelInfo$lambda$13.setVisibility(8);
            setModelInfo$lambda$13.setRightAnnotationTv("");
            return;
        }
        kotlin.jvm.internal.j.g(setModelInfo$lambda$13, "setModelInfo$lambda$13");
        setModelInfo$lambda$13.setVisibility(0);
        if (kotlin.text.t.C(str, "E100", false, 2, null)) {
            setModelInfo$lambda$13.setRightAnnotationTv(String.valueOf(str));
            return;
        }
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str2);
        if (!enumDeviceTypeFromType.isKasa() && !enumDeviceTypeFromType.isTapoRemodelKasaType()) {
            z11 = false;
        }
        String str3 = z11 ? "Kasa" : "Tapo";
        if (com.tplink.libbaseui.base.core.m.i()) {
            setModelInfo$lambda$13.setRightAnnotationTv(String.valueOf(str));
            return;
        }
        setModelInfo$lambda$13.setRightAnnotationTv(str3 + ' ' + str);
    }

    private final void Ih(ALCameraDevice aLCameraDevice) {
        String rssiValue;
        String rssi;
        Integer numK;
        NetworkInfo networkInfoB = wh().B(aLCameraDevice);
        com.tplink.iot.Utils.iot.q.A(this, vh(), Integer.valueOf((networkInfoB == null || (rssi = networkInfoB.getRssi()) == null || (numK = kotlin.text.s.k(rssi)) == null) ? 0 : numK.intValue()), (networkInfoB == null || (rssiValue = networkInfoB.getRssiValue()) == null) ? null : kotlin.text.s.k(rssiValue), this.mIsShowRssi);
    }

    private final void Jh(LocalIoTBaseDevice localIoTBaseDevice) {
        com.tplink.iot.Utils.iot.q.A(this, vh(), Integer.valueOf(localIoTBaseDevice.getSignalLevel()), localIoTBaseDevice.getRssi(), this.mIsShowRssi);
    }

    private final void Kh() {
        BubbleTipLayout bubbleTipLayoutRh = rh();
        bubbleTipLayoutRh.n(sh());
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding2 = null;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        ImageView imageView = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30056w;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding3 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoBaseIotDeviceInfoKasaStyleBinding2 = activityTapoBaseIotDeviceInfoKasaStyleBinding3;
        }
        ImageView imageView2 = activityTapoBaseIotDeviceInfoKasaStyleBinding2.f30056w;
        kotlin.jvm.internal.j.g(imageView2, "mBinding.ivSignalStrengthHelp");
        bubbleTipLayoutRh.o(imageView, imageView2);
    }

    private final void Lh(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        if (!(localIoTBaseDevice instanceof IoTSubDevice)) {
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding2 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoKasaStyleBinding = activityTapoBaseIotDeviceInfoKasaStyleBinding2;
            }
            ConstraintLayout itemSignalStrength = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30051p;
            kotlin.jvm.internal.j.g(itemSignalStrength, "itemSignalStrength");
            itemSignalStrength.setVisibility(8);
            ItemSettingLayout2 itemSignalInterference = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30050o;
            kotlin.jvm.internal.j.g(itemSignalInterference, "itemSignalInterference");
            itemSignalInterference.setVisibility(8);
            return;
        }
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding3 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding3 = null;
        }
        ConstraintLayout itemSignalStrength2 = activityTapoBaseIotDeviceInfoKasaStyleBinding3.f30051p;
        kotlin.jvm.internal.j.g(itemSignalStrength2, "itemSignalStrength");
        itemSignalStrength2.setVisibility(0);
        ItemSettingLayout2 itemSignalInterference2 = activityTapoBaseIotDeviceInfoKasaStyleBinding3.f30050o;
        kotlin.jvm.internal.j.g(itemSignalInterference2, "itemSignalInterference");
        itemSignalInterference2.setVisibility(0);
        IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
        com.tplink.iot.Utils.iot.q.w(this, uh(), Integer.valueOf(ioTSubDevice.getSignalLevel()), ioTSubDevice.getRssi(), this.mIsShowSubDeviceRssi);
        if (ioTSubDevice.getRssi() != null) {
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding4 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoKasaStyleBinding = activityTapoBaseIotDeviceInfoKasaStyleBinding4;
            }
            ImageView imageView = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30056w;
            kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
            imageView.setVisibility(ioTSubDevice.getSignalLevel() <= 1 ? 0 : 8);
        }
        com.tplink.iot.Utils.iot.q.x(th(), ioTSubDevice.getJammingSignalLevel(), ioTSubDevice.getJammingRssi(), this.mIsShowSubDeviceJammingRssi);
    }

    private final void Mh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            if (ioTSubDevice.getSlotNumber() <= 0 || ioTSubDevice.getSlotNumber() != 2) {
                return;
            }
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding2 = null;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
            }
            ImageView imageView = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30052q;
            kotlin.jvm.internal.j.g(imageView, "mBinding.itemSwitchButton");
            imageView.setVisibility(0);
            if (ioTSubDevice.getPosition() == 1) {
                ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding3 = this.mBinding;
                if (activityTapoBaseIotDeviceInfoKasaStyleBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityTapoBaseIotDeviceInfoKasaStyleBinding2 = activityTapoBaseIotDeviceInfoKasaStyleBinding3;
                }
                activityTapoBaseIotDeviceInfoKasaStyleBinding2.f30052q.setImageResource(R.mipmap.iot_switch_left_button);
                return;
            }
            ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding4 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoKasaStyleBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoKasaStyleBinding2 = activityTapoBaseIotDeviceInfoKasaStyleBinding4;
            }
            activityTapoBaseIotDeviceInfoKasaStyleBinding2.f30052q.setImageResource(R.mipmap.iot_switch_right_button);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Oh(boolean z11) {
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        ItemSettingLayout2 itemSettingLayout2 = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30053r;
        itemSettingLayout2.setRightArrowVisible(z11);
        if (z11) {
            itemSettingLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.c1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TapoIoTDeviceInfoCommonKasaStyleActivity.Ph(this.f43030a, view);
                }
            });
        } else {
            itemSettingLayout2.setOnClickListener(null);
        }
        itemSettingLayout2.setClickable(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qh(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALIoTDevice)) {
            if (baseALIoTDevice instanceof ALCameraDevice) {
                Rh((ALCameraDevice) baseALIoTDevice);
            }
        } else {
            LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice();
            if (localIoTDevice != null) {
                Sh(localIoTDevice);
            }
        }
    }

    private final void Rh(ALCameraDevice aLCameraDevice) {
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        String strC = wh().C(aLCameraDevice);
        ItemSettingLayout2 itemTimezone = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30053r;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Fh(itemTimezone, wh().D(aLCameraDevice));
        boolean z11 = true;
        Oh(!aLCameraDevice.isUserRoleTypeDevice());
        ItemSettingLayout2 itemWifiNetwork = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30054s;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Gh(itemWifiNetwork, strC);
        Hh(aLCameraDevice.getDeviceModel(), aLCameraDevice.getDeviceType());
        ItemSettingLayout2 itemIpAddress = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30046f;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Fh(itemIpAddress, wh().A(aLCameraDevice));
        ItemSettingLayout2 itemMacAddress = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30047g;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Fh(itemMacAddress, com.tplink.iot.Utils.iot.q.b(aLCameraDevice.getMacAddress()));
        ItemSettingLayout2 itemHardware = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30044d;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Fh(itemHardware, aLCameraDevice.getHardwareVersion());
        ItemSettingLayout2 itemFwVersion = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30043c;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Fh(itemFwVersion, aLCameraDevice.getSoftwareVersion());
        if (strC != null && strC.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return;
        }
        Ih(aLCameraDevice);
    }

    private final void Sh(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        String strMh = null;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        ItemSettingLayout2 itemTimezone = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30053r;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Fh(itemTimezone, com.tplink.libbaseui.base.utils.w.a(localIoTBaseDevice.getRegion()));
        Oh(false);
        ItemSettingLayout2 itemWifiNetwork = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30054s;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Fh(itemWifiNetwork, localIoTBaseDevice.getSsid());
        Hh(localIoTBaseDevice.getModel(), localIoTBaseDevice.getType());
        ItemSettingLayout2 itemIpAddress = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30046f;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Fh(itemIpAddress, localIoTBaseDevice.getIp());
        ItemSettingLayout2 itemMacAddress = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30047g;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Fh(itemMacAddress, com.tplink.iot.Utils.iot.q.b(localIoTBaseDevice.getMac()));
        ItemSettingLayout2 itemHardware = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30044d;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Fh(itemHardware, localIoTBaseDevice.getHwVer());
        ItemSettingLayout2 itemFwVersion = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30043c;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        if (localIoTBaseDevice.isSupportFirmware()) {
            String fwVer = localIoTBaseDevice.getFwVer();
            kotlin.jvm.internal.j.g(fwVer, "device.fwVer");
            strMh = mh(fwVer);
        }
        Fh(itemFwVersion, strMh);
        String ssid = localIoTBaseDevice.getSsid();
        boolean z11 = true;
        if (ssid == null || ssid.length() == 0) {
            activityTapoBaseIotDeviceInfoKasaStyleBinding.f30055v.setVisibility(8);
        } else {
            activityTapoBaseIotDeviceInfoKasaStyleBinding.f30055v.setVisibility(0);
            Jh(localIoTBaseDevice);
        }
        String ssid2 = localIoTBaseDevice.getSsid();
        if (ssid2 == null || ssid2.length() == 0) {
            String ip2 = localIoTBaseDevice.getIp();
            if (ip2 != null && ip2.length() != 0) {
                z11 = false;
            }
            if (z11) {
                activityTapoBaseIotDeviceInfoKasaStyleBinding.f30057x.setVisibility(8);
            }
        }
        ItemSettingLayout2 itemMatter = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30048i;
        kotlin.jvm.internal.j.g(itemMatter, "itemMatter");
        itemMatter.setVisibility(wh().getIsSupportMatterCode().get() ? 0 : 8);
        ItemSettingLayout2 itemHomekit = activityTapoBaseIotDeviceInfoKasaStyleBinding.f30045e;
        kotlin.jvm.internal.j.g(itemHomekit, "itemHomekit");
        itemHomekit.setVisibility(wh().getIsSupportHomeKitCode().get() ? 0 : 8);
        Mh(localIoTBaseDevice);
        Lh(localIoTBaseDevice);
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        qb0.a.p("IoTDeviceInfo mDeviceIdMD5: " + this.mDeviceIdMD5);
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_tapo_base_iot_device_info_kasa_style);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…t_device_info_kasa_style)");
        this.mBinding = (ActivityTapoBaseIotDeviceInfoKasaStyleBinding) contentView;
        StatusBarUtils.m(this, R.color.grey_97);
    }

    private final void initView() {
        setToolbarTitle(getString(R.string.device_info));
        Toolbar toolBar = getToolBar();
        if (toolBar != null) {
            toolBar.setBackgroundColor(0);
        }
        TextView textViewVh = vh();
        textViewVh.setVisibility(0);
        textViewVh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.xh(this.f43033a, view);
            }
        });
        TextView textViewUh = uh();
        textViewUh.setVisibility(0);
        textViewUh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.yh(this.f43036a, view);
            }
        });
        TextView textViewTh = th();
        textViewTh.setVisibility(0);
        textViewTh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.zh(this.f43041a, view);
            }
        });
        rh().h(new yf0.l<LayoutBubbleTipBinding, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity.initView.4
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LayoutBubbleTipBinding layoutBubbleTipBinding) {
                invoke2(layoutBubbleTipBinding);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LayoutBubbleTipBinding customizeLayout) {
                kotlin.jvm.internal.j.h(customizeLayout, "$this$customizeLayout");
                customizeLayout.f36870c.setText(R.string.subg_signal_strength_none_hint);
                TextView tvHint = customizeLayout.f36870c;
                kotlin.jvm.internal.j.g(tvHint, "tvHint");
                ViewGroup.LayoutParams layoutParams = tvHint.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
                tvHint.setLayoutParams(marginLayoutParams);
            }
        });
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding = this.mBinding;
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding2 = null;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding = null;
        }
        activityTapoBaseIotDeviceInfoKasaStyleBinding.f30056w.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.Ah(this.f43046a, view);
            }
        });
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding3 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoKasaStyleBinding3 = null;
        }
        activityTapoBaseIotDeviceInfoKasaStyleBinding3.f30048i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.Bh(this.f43050a, view);
            }
        });
        ActivityTapoBaseIotDeviceInfoKasaStyleBinding activityTapoBaseIotDeviceInfoKasaStyleBinding4 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoKasaStyleBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoBaseIotDeviceInfoKasaStyleBinding2 = activityTapoBaseIotDeviceInfoKasaStyleBinding4;
        }
        activityTapoBaseIotDeviceInfoKasaStyleBinding2.f30045e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.Ch(this.f43053a, view);
            }
        });
    }

    private final String mh(String rawVersion) {
        int iQ;
        if (TextUtils.isEmpty(rawVersion) || (iQ = StringsKt__StringsKt.Q(rawVersion, "Build", 0, false, 6, null) - 1) <= 0 || iQ >= rawVersion.length()) {
            return rawVersion;
        }
        String strSubstring = rawVersion.substring(0, iQ);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        int length = strSubstring.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean z12 = kotlin.jvm.internal.j.j(strSubstring.charAt(!z11 ? i11 : length), 32) <= 0;
            if (z11) {
                if (!z12) {
                    break;
                }
                length--;
            } else if (z12) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return strSubstring.subSequence(i11, length + 1).toString();
    }

    private final BubbleTipLayout rh() {
        return (BubbleTipLayout) this.mSignalStrengthHelpBubbleLayout.getValue();
    }

    private final int sh() {
        return ((Number) this.mStatusBarHeight.getValue()).intValue();
    }

    private final void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataT = wh().t();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.this.mALIoTDeviceBean = baseALIoTDevice;
                TapoIoTDeviceInfoCommonKasaStyleActivity.this.Qh(baseALIoTDevice);
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTDeviceInfoCommonKasaStyleActivity.Nh(lVar, obj);
            }
        });
    }

    private final TextView th() {
        Object value = this.mTvSubDeviceJammingSignal.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvSubDeviceJammingSignal>(...)");
        return (TextView) value;
    }

    private final TextView uh() {
        Object value = this.mTvSubDeviceSignal.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvSubDeviceSignal>(...)");
        return (TextView) value;
    }

    private final TextView vh() {
        Object value = this.mTvWifiRssiInfo.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvWifiRssiInfo>(...)");
        return (TextView) value;
    }

    private final IoTDeviceInfoCommonViewModel wh() {
        return (IoTDeviceInfoCommonViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowRssi = !this$0.mIsShowRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Jh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceRssi = !this$0.mIsShowSubDeviceRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Lh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(TapoIoTDeviceInfoCommonKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceJammingRssi = !this$0.mIsShowSubDeviceJammingRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Lh(localIoTBaseDevice);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        uo.i.u();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!Dh()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.menu_developer, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (!Dh() || item.getItemId() != R.id.item_develop) {
            return super.onOptionsItemSelected(item);
        }
        gotoActivityByDeviceIdMD5(DeviceDebugActivity.class, this.mDeviceIdMD5);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Qh(this.mALIoTDeviceBean);
    }
}

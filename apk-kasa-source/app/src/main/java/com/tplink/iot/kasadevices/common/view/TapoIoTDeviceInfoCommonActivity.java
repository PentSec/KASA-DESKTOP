package com.tplink.iot.kasadevices.common.view;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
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
import com.tplink.iot.databinding.ActivityTapoBaseIotDeviceInfoBinding;
import com.tplink.iot.databinding.LayoutBubbleTipBinding;
import com.tplink.iot.debug.device.DeviceDebugActivity;
import com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel;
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

/* JADX INFO: compiled from: TapoIoTDeviceInfoCommonActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bX\u0010YJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J\u0016\u0010\u0018\u001a\u00020\u0004*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010\u0019\u001a\u00020\u0004*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J\b\u0010!\u001a\u00020\u0004H\u0002J\u0012\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\u0004H\u0014R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010F\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u0010?R\u0016\u0010H\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u001b\u0010K\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00105\u001a\u0004\bJ\u0010?R\u0016\u0010M\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010BR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u00105\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u00105\u001a\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoIoTDeviceInfoCommonActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "", "Ch", "Lpf0/j;", "initData", "initDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Ph", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "device", "Rh", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "Qh", "", "model", "type", "Gh", "Lcom/tplink/iot/widget/trv/ItemSettingLayout2;", "info", "Fh", "Eh", "Lh", "Ih", "Kh", "Hh", "canSet", "Nh", "Dh", "Jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onResume", "Lcom/tplink/iot/databinding/ActivityTapoBaseIotDeviceInfoBinding;", "a", "Lcom/tplink/iot/databinding/ActivityTapoBaseIotDeviceInfoBinding;", "mBinding", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "c", "Lpf0/f;", "vh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "mViewModel", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mALIoTDeviceBean", "Landroid/widget/TextView;", "e", "uh", "()Landroid/widget/TextView;", "mTvWifiRssiInfo", "f", "Z", "mIsShowRssi", "g", "th", "mTvSubDeviceSignal", "i", "mIsShowSubDeviceRssi", "k", "sh", "mTvSubDeviceJammingSignal", "o", "mIsShowSubDeviceJammingRssi", "Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "p", "qh", "()Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "mSignalStrengthHelpBubbleLayout", "", "q", "rh", "()I", "mStatusBarHeight", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoIoTDeviceInfoCommonActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityTapoBaseIotDeviceInfoBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mALIoTDeviceBean;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowRssi;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceRssi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceJammingRssi;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f42397r = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDeviceInfoCommonViewModel>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDeviceInfoCommonViewModel invoke() {
            TapoIoTDeviceInfoCommonActivity tapoIoTDeviceInfoCommonActivity = this.this$0;
            return (IoTDeviceInfoCommonViewModel) ((AndroidViewModel) new ViewModelProvider(tapoIoTDeviceInfoCommonActivity, new TPBaseDeviceViewModelFactory(tapoIoTDeviceInfoCommonActivity, tapoIoTDeviceInfoCommonActivity.mDeviceIdMD5)).get(IoTDeviceInfoCommonViewModel.class));
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvWifiRssiInfo = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity$mTvWifiRssiInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoBinding = null;
            }
            return activityTapoBaseIotDeviceInfoBinding.f30036v.getRightAnnotationTv();
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceSignal = kotlin.b.b(new yf0.a<TextViewPlus>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity$mTvSubDeviceSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextViewPlus invoke() {
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoBinding = null;
            }
            return activityTapoBaseIotDeviceInfoBinding.f30038x;
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceJammingSignal = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity$mTvSubDeviceJammingSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoBinding = null;
            }
            return activityTapoBaseIotDeviceInfoBinding.f30031o.getRightAnnotationTv();
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSignalStrengthHelpBubbleLayout = kotlin.b.b(new yf0.a<BubbleTipLayout>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity$mSignalStrengthHelpBubbleLayout$2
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
    private final pf0.f mStatusBarHeight = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity$mStatusBarHeight$2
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
    public static final void Ah(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SetupInfoActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SetupInfoActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5, true);
    }

    private final boolean Ch() {
        return com.tplink.libbaseui.base.core.m.l();
    }

    private final void Dh() {
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        CharSequence text = activityTapoBaseIotDeviceInfoBinding.f30034r.getItemInfoTextView().getText();
        boolean z11 = !(text == null || text.length() == 0);
        if (vh().H() && z11) {
            gotoActivityByDeviceIdMD5(TimezoneActivity.class, this.mDeviceIdMD5);
        }
    }

    private final void Eh(ItemSettingLayout2 itemSettingLayout2, String str) {
        if (str == null || str.length() == 0) {
            itemSettingLayout2.setVisibility(8);
            itemSettingLayout2.setRightAnnotationTv("");
        } else {
            itemSettingLayout2.setVisibility(0);
            itemSettingLayout2.setRightAnnotationTv(str);
        }
    }

    private final void Fh(ItemSettingLayout2 itemSettingLayout2, String str) {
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

    private final void Gh(String str, String str2) {
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout2 setModelInfo$lambda$13 = activityTapoBaseIotDeviceInfoBinding.f30030k;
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

    private final void Hh(ALCameraDevice aLCameraDevice) {
        String rssiValue;
        String rssi;
        Integer numK;
        NetworkInfo networkInfoB = vh().B(aLCameraDevice);
        com.tplink.iot.Utils.iot.q.z(this, uh(), Integer.valueOf((networkInfoB == null || (rssi = networkInfoB.getRssi()) == null || (numK = kotlin.text.s.k(rssi)) == null) ? 0 : numK.intValue()), (networkInfoB == null || (rssiValue = networkInfoB.getRssiValue()) == null) ? null : kotlin.text.s.k(rssiValue), this.mIsShowRssi);
    }

    private final void Ih(LocalIoTBaseDevice localIoTBaseDevice) {
        com.tplink.iot.Utils.iot.q.z(this, uh(), Integer.valueOf(localIoTBaseDevice.getSignalLevel()), localIoTBaseDevice.getRssi(), this.mIsShowRssi);
    }

    private final void Jh() {
        BubbleTipLayout bubbleTipLayoutQh = qh();
        bubbleTipLayoutQh.n(rh());
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding2 = null;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        ImageView imageView = activityTapoBaseIotDeviceInfoBinding.f30037w;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoBaseIotDeviceInfoBinding2 = activityTapoBaseIotDeviceInfoBinding3;
        }
        ImageView imageView2 = activityTapoBaseIotDeviceInfoBinding2.f30037w;
        kotlin.jvm.internal.j.g(imageView2, "mBinding.ivSignalStrengthHelp");
        bubbleTipLayoutQh.o(imageView, imageView2);
    }

    private final void Kh(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = null;
        if (!(localIoTBaseDevice instanceof IoTSubDevice)) {
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding2 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoBinding = activityTapoBaseIotDeviceInfoBinding2;
            }
            ConstraintLayout itemSignalStrength = activityTapoBaseIotDeviceInfoBinding.f30032p;
            kotlin.jvm.internal.j.g(itemSignalStrength, "itemSignalStrength");
            itemSignalStrength.setVisibility(8);
            ItemSettingLayout2 itemSignalInterference = activityTapoBaseIotDeviceInfoBinding.f30031o;
            kotlin.jvm.internal.j.g(itemSignalInterference, "itemSignalInterference");
            itemSignalInterference.setVisibility(8);
            return;
        }
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding3 = null;
        }
        ConstraintLayout itemSignalStrength2 = activityTapoBaseIotDeviceInfoBinding3.f30032p;
        kotlin.jvm.internal.j.g(itemSignalStrength2, "itemSignalStrength");
        itemSignalStrength2.setVisibility(0);
        ItemSettingLayout2 itemSignalInterference2 = activityTapoBaseIotDeviceInfoBinding3.f30031o;
        kotlin.jvm.internal.j.g(itemSignalInterference2, "itemSignalInterference");
        itemSignalInterference2.setVisibility(0);
        IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
        if (ioTSubDevice.getRssi() != null) {
            com.tplink.iot.Utils.iot.q.w(this, th(), Integer.valueOf(ioTSubDevice.getSignalLevel()), ioTSubDevice.getRssi(), this.mIsShowSubDeviceRssi);
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding4 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoBinding = activityTapoBaseIotDeviceInfoBinding4;
            }
            ImageView imageView = activityTapoBaseIotDeviceInfoBinding.f30037w;
            kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
            imageView.setVisibility(ioTSubDevice.getSignalLevel() <= 1 ? 0 : 8);
        } else {
            th().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            th().setText("--");
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding5 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoBinding = activityTapoBaseIotDeviceInfoBinding5;
            }
            ImageView imageView2 = activityTapoBaseIotDeviceInfoBinding.f30037w;
            kotlin.jvm.internal.j.g(imageView2, "mBinding.ivSignalStrengthHelp");
            imageView2.setVisibility(8);
        }
        Integer jammingSignalLevel = ioTSubDevice.getJammingSignalLevel();
        if (jammingSignalLevel != null) {
            com.tplink.iot.Utils.iot.q.x(sh(), jammingSignalLevel, ioTSubDevice.getJammingRssi(), this.mIsShowSubDeviceJammingRssi);
        } else {
            sh().setText("--");
        }
    }

    private final void Lh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            if (ioTSubDevice.getSlotNumber() <= 0 || ioTSubDevice.getSlotNumber() != 2) {
                return;
            }
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding2 = null;
            if (activityTapoBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTapoBaseIotDeviceInfoBinding = null;
            }
            ImageView imageView = activityTapoBaseIotDeviceInfoBinding.f30033q;
            kotlin.jvm.internal.j.g(imageView, "mBinding.itemSwitchButton");
            imageView.setVisibility(0);
            if (ioTSubDevice.getPosition() == 1) {
                ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding3 = this.mBinding;
                if (activityTapoBaseIotDeviceInfoBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityTapoBaseIotDeviceInfoBinding2 = activityTapoBaseIotDeviceInfoBinding3;
                }
                activityTapoBaseIotDeviceInfoBinding2.f30033q.setImageResource(R.mipmap.iot_switch_left_button);
                return;
            }
            ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding4 = this.mBinding;
            if (activityTapoBaseIotDeviceInfoBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTapoBaseIotDeviceInfoBinding2 = activityTapoBaseIotDeviceInfoBinding4;
            }
            activityTapoBaseIotDeviceInfoBinding2.f30033q.setImageResource(R.mipmap.iot_switch_right_button);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Nh(boolean z11) {
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout2 itemSettingLayout2 = activityTapoBaseIotDeviceInfoBinding.f30034r;
        itemSettingLayout2.setRightArrowVisible(z11);
        if (z11) {
            itemSettingLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TapoIoTDeviceInfoCommonActivity.Oh(this.f42494a, view);
                }
            });
        } else {
            itemSettingLayout2.setOnClickListener(null);
        }
        itemSettingLayout2.setClickable(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ph(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALIoTDevice)) {
            if (baseALIoTDevice instanceof ALCameraDevice) {
                Qh((ALCameraDevice) baseALIoTDevice);
            }
        } else {
            LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice();
            if (localIoTDevice != null) {
                Rh(localIoTDevice);
            }
        }
    }

    private final void Qh(ALCameraDevice aLCameraDevice) {
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        String strC = vh().C(aLCameraDevice);
        ItemSettingLayout2 itemTimezone = activityTapoBaseIotDeviceInfoBinding.f30034r;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Eh(itemTimezone, vh().D(aLCameraDevice));
        boolean z11 = true;
        Nh(!aLCameraDevice.isUserRoleTypeDevice());
        ItemSettingLayout2 itemWifiNetwork = activityTapoBaseIotDeviceInfoBinding.f30035s;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Fh(itemWifiNetwork, strC);
        String deviceModel = aLCameraDevice.getDeviceModel();
        String deviceType = aLCameraDevice.getDeviceType();
        kotlin.jvm.internal.j.g(deviceType, "cameraDevice.deviceType");
        Gh(deviceModel, deviceType);
        ItemSettingLayout2 itemIpAddress = activityTapoBaseIotDeviceInfoBinding.f30027f;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Eh(itemIpAddress, vh().A(aLCameraDevice));
        ItemSettingLayout2 itemMacAddress = activityTapoBaseIotDeviceInfoBinding.f30028g;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Eh(itemMacAddress, com.tplink.iot.Utils.iot.q.b(aLCameraDevice.getMacAddress()));
        ItemSettingLayout2 itemHardware = activityTapoBaseIotDeviceInfoBinding.f30025d;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Eh(itemHardware, aLCameraDevice.getHardwareVersion());
        ItemSettingLayout2 itemFwVersion = activityTapoBaseIotDeviceInfoBinding.f30024c;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Eh(itemFwVersion, aLCameraDevice.getSoftwareVersion());
        if (strC != null && strC.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return;
        }
        Hh(aLCameraDevice);
    }

    private final void Rh(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout2 itemTimezone = activityTapoBaseIotDeviceInfoBinding.f30034r;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Eh(itemTimezone, com.tplink.libbaseui.base.utils.w.a(localIoTBaseDevice.getRegion()));
        Nh(false);
        ItemSettingLayout2 itemWifiNetwork = activityTapoBaseIotDeviceInfoBinding.f30035s;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Eh(itemWifiNetwork, localIoTBaseDevice.getSsid());
        String model = localIoTBaseDevice.getModel();
        String type = localIoTBaseDevice.getType();
        kotlin.jvm.internal.j.g(type, "device.type");
        Gh(model, type);
        ItemSettingLayout2 itemIpAddress = activityTapoBaseIotDeviceInfoBinding.f30027f;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Eh(itemIpAddress, localIoTBaseDevice.getIp());
        ItemSettingLayout2 itemMacAddress = activityTapoBaseIotDeviceInfoBinding.f30028g;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Eh(itemMacAddress, com.tplink.iot.Utils.iot.q.b(localIoTBaseDevice.getMac()));
        ItemSettingLayout2 itemHardware = activityTapoBaseIotDeviceInfoBinding.f30025d;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Eh(itemHardware, localIoTBaseDevice.getHwVer());
        ItemSettingLayout2 itemFwVersion = activityTapoBaseIotDeviceInfoBinding.f30024c;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Eh(itemFwVersion, localIoTBaseDevice.isSupportFirmware() ? localIoTBaseDevice.getFwVer() : null);
        String ssid = localIoTBaseDevice.getSsid();
        if (ssid == null || ssid.length() == 0) {
            activityTapoBaseIotDeviceInfoBinding.f30036v.setVisibility(8);
        } else {
            activityTapoBaseIotDeviceInfoBinding.f30036v.setVisibility(0);
            Ih(localIoTBaseDevice);
        }
        ItemSettingLayout2 itemMatter = activityTapoBaseIotDeviceInfoBinding.f30029i;
        kotlin.jvm.internal.j.g(itemMatter, "itemMatter");
        itemMatter.setVisibility(vh().getIsSupportMatterCode().get() ? 0 : 8);
        ItemSettingLayout2 itemHomekit = activityTapoBaseIotDeviceInfoBinding.f30026e;
        kotlin.jvm.internal.j.g(itemHomekit, "itemHomekit");
        itemHomekit.setVisibility(vh().getIsSupportHomeKitCode().get() ? 0 : 8);
        Lh(localIoTBaseDevice);
        Kh(localIoTBaseDevice);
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_tapo_base_iot_device_info);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…apo_base_iot_device_info)");
        this.mBinding = (ActivityTapoBaseIotDeviceInfoBinding) contentView;
        StatusBarUtils.m(this, R.color.grey_97);
    }

    private final void initView() {
        setToolbarTitle(getString(R.string.device_info));
        Toolbar toolBar = getToolBar();
        if (toolBar != null) {
            toolBar.setBackgroundColor(0);
        }
        TextView textViewUh = uh();
        textViewUh.setVisibility(0);
        textViewUh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonActivity.wh(this.f42495a, view);
            }
        });
        TextView textViewTh = th();
        textViewTh.setVisibility(0);
        textViewTh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonActivity.xh(this.f42496a, view);
            }
        });
        TextView textViewSh = sh();
        textViewSh.setVisibility(0);
        textViewSh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonActivity.yh(this.f42497a, view);
            }
        });
        qh().h(new yf0.l<LayoutBubbleTipBinding, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity.initView.4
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
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding = this.mBinding;
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding2 = null;
        if (activityTapoBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding = null;
        }
        activityTapoBaseIotDeviceInfoBinding.f30037w.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonActivity.zh(this.f42498a, view);
            }
        });
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTapoBaseIotDeviceInfoBinding3 = null;
        }
        activityTapoBaseIotDeviceInfoBinding3.f30029i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonActivity.Ah(this.f42499a, view);
            }
        });
        ActivityTapoBaseIotDeviceInfoBinding activityTapoBaseIotDeviceInfoBinding4 = this.mBinding;
        if (activityTapoBaseIotDeviceInfoBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTapoBaseIotDeviceInfoBinding2 = activityTapoBaseIotDeviceInfoBinding4;
        }
        activityTapoBaseIotDeviceInfoBinding2.f30026e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoIoTDeviceInfoCommonActivity.Bh(this.f42500a, view);
            }
        });
    }

    private final BubbleTipLayout qh() {
        return (BubbleTipLayout) this.mSignalStrengthHelpBubbleLayout.getValue();
    }

    private final int rh() {
        return ((Number) this.mStatusBarHeight.getValue()).intValue();
    }

    private final TextView sh() {
        Object value = this.mTvSubDeviceJammingSignal.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvSubDeviceJammingSignal>(...)");
        return (TextView) value;
    }

    private final void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataT = vh().t();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity.subscribeToViewModel.1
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
                TapoIoTDeviceInfoCommonActivity.this.mALIoTDeviceBean = baseALIoTDevice;
                TapoIoTDeviceInfoCommonActivity.this.Ph(baseALIoTDevice);
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTDeviceInfoCommonActivity.Mh(lVar, obj);
            }
        });
    }

    private final TextView th() {
        Object value = this.mTvSubDeviceSignal.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvSubDeviceSignal>(...)");
        return (TextView) value;
    }

    private final TextView uh() {
        Object value = this.mTvWifiRssiInfo.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvWifiRssiInfo>(...)");
        return (TextView) value;
    }

    private final IoTDeviceInfoCommonViewModel vh() {
        return (IoTDeviceInfoCommonViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowRssi = !this$0.mIsShowRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Ih(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceRssi = !this$0.mIsShowSubDeviceRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Kh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceJammingRssi = !this$0.mIsShowSubDeviceJammingRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Kh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(TapoIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Jh();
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
        if (!Ch()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.menu_developer, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (!Ch() || item.getItemId() != R.id.item_develop) {
            return super.onOptionsItemSelected(item);
        }
        gotoActivityByDeviceIdMD5(DeviceDebugActivity.class, this.mDeviceIdMD5);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ph(this.mALIoTDeviceBean);
    }
}

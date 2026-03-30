package com.tplink.iot.kasadevicescommon.iotcommon.view;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaBaseIotDeviceInfoBinding;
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
import com.tplink.libbaseui.base.utils.w;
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
import kotlin.text.s;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaIoTDeviceInfoCommonActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bX\u0010YJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J\u0016\u0010\u0018\u001a\u00020\u0004*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010\u0019\u001a\u00020\u0004*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J\b\u0010!\u001a\u00020\u0004H\u0002J\u0012\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\u0004H\u0014R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010F\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u0010?R\u0016\u0010H\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u001b\u0010K\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00105\u001a\u0004\bJ\u0010?R\u0016\u0010M\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010BR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u00105\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u00105\u001a\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Lcom/tplink/iot/kasadevicescommon/iotcommon/view/KasaIoTDeviceInfoCommonActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "", "yh", "Lpf0/j;", "initData", "initDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lh", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "device", "Nh", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "Mh", "", "model", "type", "Ch", "Lcom/tplink/iot/widget/trv/ItemSettingLayout2;", "info", "Bh", "Ah", "Hh", "Eh", "Gh", "Dh", "canSet", "Jh", "zh", "Fh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onResume", "Lcom/tplink/iot/databinding/ActivityKasaBaseIotDeviceInfoBinding;", "a", "Lcom/tplink/iot/databinding/ActivityKasaBaseIotDeviceInfoBinding;", "mBinding", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "c", "Lpf0/f;", "th", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "mViewModel", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mALIoTDeviceBean", "Landroid/widget/TextView;", "e", "sh", "()Landroid/widget/TextView;", "mTvWifiRssiInfo", "f", "Z", "mIsShowRssi", "g", "rh", "mTvSubDeviceSignal", "i", "mIsShowSubDeviceRssi", "k", "qh", "mTvSubDeviceJammingSignal", "o", "mIsShowSubDeviceJammingRssi", "Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "p", "oh", "()Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "mSignalStrengthHelpBubbleLayout", "", "q", "ph", "()I", "mStatusBarHeight", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaIoTDeviceInfoCommonActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaBaseIotDeviceInfoBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mALIoTDeviceBean;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowRssi;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceRssi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceJammingRssi;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f45401r = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDeviceInfoCommonViewModel>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDeviceInfoCommonViewModel invoke() {
            KasaIoTDeviceInfoCommonActivity kasaIoTDeviceInfoCommonActivity = this.this$0;
            return (IoTDeviceInfoCommonViewModel) ((AndroidViewModel) new ViewModelProvider(kasaIoTDeviceInfoCommonActivity, new TPBaseDeviceViewModelFactory(kasaIoTDeviceInfoCommonActivity, kasaIoTDeviceInfoCommonActivity.mDeviceIdMD5)).get(IoTDeviceInfoCommonViewModel.class));
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvWifiRssiInfo = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity$mTvWifiRssiInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityKasaBaseIotDeviceInfoBinding = null;
            }
            return activityKasaBaseIotDeviceInfoBinding.f27262q.getRightAnnotationTv();
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceSignal = kotlin.b.b(new yf0.a<TextViewPlus>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity$mTvSubDeviceSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextViewPlus invoke() {
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityKasaBaseIotDeviceInfoBinding = null;
            }
            return activityKasaBaseIotDeviceInfoBinding.f27264s;
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceJammingSignal = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity$mTvSubDeviceJammingSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityKasaBaseIotDeviceInfoBinding = null;
            }
            return activityKasaBaseIotDeviceInfoBinding.f27258i.getRightAnnotationTv();
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSignalStrengthHelpBubbleLayout = kotlin.b.b(new yf0.a<BubbleTipLayout>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity$mSignalStrengthHelpBubbleLayout$2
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
    private final pf0.f mStatusBarHeight = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity$mStatusBarHeight$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Integer invoke() {
            return Integer.valueOf(com.tplink.iot.view.quicksetup.base.j.E(this.this$0));
        }
    });

    private final void Ah(ItemSettingLayout2 itemSettingLayout2, String str) {
        if (str == null || str.length() == 0) {
            itemSettingLayout2.setVisibility(8);
            itemSettingLayout2.setRightAnnotationTv("");
        } else {
            itemSettingLayout2.setVisibility(0);
            itemSettingLayout2.setRightAnnotationTv(str);
        }
    }

    private final void Bh(ItemSettingLayout2 itemSettingLayout2, String str) {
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

    private final void Ch(String str, String str2) {
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout2 setModelInfo$lambda$11 = activityKasaBaseIotDeviceInfoBinding.f27257g;
        boolean z11 = true;
        if (str == null || str.length() == 0) {
            kotlin.jvm.internal.j.g(setModelInfo$lambda$11, "setModelInfo$lambda$11");
            setModelInfo$lambda$11.setVisibility(8);
            setModelInfo$lambda$11.setRightAnnotationTv("");
            return;
        }
        kotlin.jvm.internal.j.g(setModelInfo$lambda$11, "setModelInfo$lambda$11");
        setModelInfo$lambda$11.setVisibility(0);
        if (t.C(str, "E100", false, 2, null)) {
            setModelInfo$lambda$11.setRightAnnotationTv(String.valueOf(str));
            return;
        }
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str2);
        if (!enumDeviceTypeFromType.isKasa() && !enumDeviceTypeFromType.isTapoRemodelKasaType()) {
            z11 = false;
        }
        String str3 = z11 ? "Kasa" : "Tapo";
        if (com.tplink.libbaseui.base.core.m.i()) {
            setModelInfo$lambda$11.setRightAnnotationTv(String.valueOf(str));
            return;
        }
        setModelInfo$lambda$11.setRightAnnotationTv(str3 + ' ' + str);
    }

    private final void Dh(ALCameraDevice aLCameraDevice) {
        String rssiValue;
        String rssi;
        Integer numK;
        NetworkInfo networkInfoB = th().B(aLCameraDevice);
        com.tplink.iot.Utils.iot.q.z(this, sh(), Integer.valueOf((networkInfoB == null || (rssi = networkInfoB.getRssi()) == null || (numK = s.k(rssi)) == null) ? 0 : numK.intValue()), (networkInfoB == null || (rssiValue = networkInfoB.getRssiValue()) == null) ? null : s.k(rssiValue), this.mIsShowRssi);
    }

    private final void Eh(LocalIoTBaseDevice localIoTBaseDevice) {
        com.tplink.iot.Utils.iot.q.z(this, sh(), Integer.valueOf(localIoTBaseDevice.getSignalLevel()), localIoTBaseDevice.getRssi(), this.mIsShowRssi);
    }

    private final void Fh() {
        BubbleTipLayout bubbleTipLayoutOh = oh();
        bubbleTipLayoutOh.n(ph());
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding2 = null;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        ImageView imageView = activityKasaBaseIotDeviceInfoBinding.f27263r;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityKasaBaseIotDeviceInfoBinding2 = activityKasaBaseIotDeviceInfoBinding3;
        }
        ImageView imageView2 = activityKasaBaseIotDeviceInfoBinding2.f27263r;
        kotlin.jvm.internal.j.g(imageView2, "mBinding.ivSignalStrengthHelp");
        bubbleTipLayoutOh.o(imageView, imageView2);
    }

    private final void Gh(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = null;
        if (!(localIoTBaseDevice instanceof IoTSubDevice)) {
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding2 = this.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaBaseIotDeviceInfoBinding = activityKasaBaseIotDeviceInfoBinding2;
            }
            ConstraintLayout itemSignalStrength = activityKasaBaseIotDeviceInfoBinding.f27259k;
            kotlin.jvm.internal.j.g(itemSignalStrength, "itemSignalStrength");
            itemSignalStrength.setVisibility(8);
            ItemSettingLayout2 itemSignalInterference = activityKasaBaseIotDeviceInfoBinding.f27258i;
            kotlin.jvm.internal.j.g(itemSignalInterference, "itemSignalInterference");
            itemSignalInterference.setVisibility(8);
            return;
        }
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding3 = null;
        }
        ConstraintLayout itemSignalStrength2 = activityKasaBaseIotDeviceInfoBinding3.f27259k;
        kotlin.jvm.internal.j.g(itemSignalStrength2, "itemSignalStrength");
        itemSignalStrength2.setVisibility(0);
        ItemSettingLayout2 itemSignalInterference2 = activityKasaBaseIotDeviceInfoBinding3.f27258i;
        kotlin.jvm.internal.j.g(itemSignalInterference2, "itemSignalInterference");
        itemSignalInterference2.setVisibility(0);
        IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
        if (ioTSubDevice.getRssi() != null) {
            com.tplink.iot.Utils.iot.q.w(this, rh(), Integer.valueOf(ioTSubDevice.getSignalLevel()), ioTSubDevice.getRssi(), this.mIsShowSubDeviceRssi);
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding4 = this.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaBaseIotDeviceInfoBinding = activityKasaBaseIotDeviceInfoBinding4;
            }
            ImageView imageView = activityKasaBaseIotDeviceInfoBinding.f27263r;
            kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
            imageView.setVisibility(ioTSubDevice.getSignalLevel() <= 1 ? 0 : 8);
        } else {
            rh().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            rh().setText("--");
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding5 = this.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaBaseIotDeviceInfoBinding = activityKasaBaseIotDeviceInfoBinding5;
            }
            ImageView imageView2 = activityKasaBaseIotDeviceInfoBinding.f27263r;
            kotlin.jvm.internal.j.g(imageView2, "mBinding.ivSignalStrengthHelp");
            imageView2.setVisibility(8);
        }
        Integer jammingSignalLevel = ioTSubDevice.getJammingSignalLevel();
        if (jammingSignalLevel != null) {
            com.tplink.iot.Utils.iot.q.x(qh(), jammingSignalLevel, ioTSubDevice.getJammingRssi(), this.mIsShowSubDeviceJammingRssi);
        } else {
            qh().setText("--");
        }
    }

    private final void Hh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            if (ioTSubDevice.getSlotNumber() <= 0 || ioTSubDevice.getSlotNumber() != 2) {
                return;
            }
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding2 = null;
            if (activityKasaBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityKasaBaseIotDeviceInfoBinding = null;
            }
            ImageView imageView = activityKasaBaseIotDeviceInfoBinding.f27260o;
            kotlin.jvm.internal.j.g(imageView, "mBinding.itemSwitchButton");
            imageView.setVisibility(0);
            if (ioTSubDevice.getPosition() == 1) {
                ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding3 = this.mBinding;
                if (activityKasaBaseIotDeviceInfoBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityKasaBaseIotDeviceInfoBinding2 = activityKasaBaseIotDeviceInfoBinding3;
                }
                activityKasaBaseIotDeviceInfoBinding2.f27260o.setImageResource(R.mipmap.iot_switch_left_button);
                return;
            }
            ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding4 = this.mBinding;
            if (activityKasaBaseIotDeviceInfoBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaBaseIotDeviceInfoBinding2 = activityKasaBaseIotDeviceInfoBinding4;
            }
            activityKasaBaseIotDeviceInfoBinding2.f27260o.setImageResource(R.mipmap.iot_switch_right_button);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Jh(boolean z11) {
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout2 itemSettingLayout2 = activityKasaBaseIotDeviceInfoBinding.f27261p;
        itemSettingLayout2.setRightArrowVisible(z11);
        if (z11) {
            itemSettingLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaIoTDeviceInfoCommonActivity.Kh(this.f45463a, view);
                }
            });
        } else {
            itemSettingLayout2.setOnClickListener(null);
        }
        itemSettingLayout2.setClickable(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(KasaIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lh(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALIoTDevice)) {
            if (baseALIoTDevice instanceof ALCameraDevice) {
                Mh((ALCameraDevice) baseALIoTDevice);
            }
        } else {
            LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice();
            if (localIoTDevice != null) {
                Nh(localIoTDevice);
            }
        }
    }

    private final void Mh(ALCameraDevice aLCameraDevice) {
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        String strC = th().C(aLCameraDevice);
        ItemSettingLayout2 itemTimezone = activityKasaBaseIotDeviceInfoBinding.f27261p;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Ah(itemTimezone, th().D(aLCameraDevice));
        boolean z11 = true;
        Jh(!aLCameraDevice.isUserRoleTypeDevice());
        ItemSettingLayout2 itemWifiNetwork = activityKasaBaseIotDeviceInfoBinding.f27262q;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Bh(itemWifiNetwork, strC);
        String deviceModel = aLCameraDevice.getDeviceModel();
        String deviceType = aLCameraDevice.getDeviceType();
        kotlin.jvm.internal.j.g(deviceType, "cameraDevice.deviceType");
        Ch(deviceModel, deviceType);
        ItemSettingLayout2 itemIpAddress = activityKasaBaseIotDeviceInfoBinding.f27255e;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Ah(itemIpAddress, th().A(aLCameraDevice));
        ItemSettingLayout2 itemMacAddress = activityKasaBaseIotDeviceInfoBinding.f27256f;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Ah(itemMacAddress, com.tplink.iot.Utils.iot.q.b(aLCameraDevice.getMacAddress()));
        ItemSettingLayout2 itemHardware = activityKasaBaseIotDeviceInfoBinding.f27254d;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Ah(itemHardware, aLCameraDevice.getHardwareVersion());
        ItemSettingLayout2 itemFwVersion = activityKasaBaseIotDeviceInfoBinding.f27253c;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Ah(itemFwVersion, aLCameraDevice.getSoftwareVersion());
        if (strC != null && strC.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return;
        }
        Dh(aLCameraDevice);
    }

    private final void Nh(LocalIoTBaseDevice localIoTBaseDevice) {
        String fwVer;
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout2 itemTimezone = activityKasaBaseIotDeviceInfoBinding.f27261p;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Ah(itemTimezone, w.a(localIoTBaseDevice.getRegion()));
        Jh(false);
        ItemSettingLayout2 itemWifiNetwork = activityKasaBaseIotDeviceInfoBinding.f27262q;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Bh(itemWifiNetwork, localIoTBaseDevice.getSsid());
        String model = localIoTBaseDevice.getModel();
        String type = localIoTBaseDevice.getType();
        kotlin.jvm.internal.j.g(type, "device.type");
        Ch(model, type);
        ItemSettingLayout2 itemIpAddress = activityKasaBaseIotDeviceInfoBinding.f27255e;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Ah(itemIpAddress, localIoTBaseDevice.getIp());
        ItemSettingLayout2 itemMacAddress = activityKasaBaseIotDeviceInfoBinding.f27256f;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Ah(itemMacAddress, com.tplink.iot.Utils.iot.q.b(localIoTBaseDevice.getMac()));
        ItemSettingLayout2 itemHardware = activityKasaBaseIotDeviceInfoBinding.f27254d;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Ah(itemHardware, localIoTBaseDevice.getHwVer());
        try {
            String fwVer2 = localIoTBaseDevice.getFwVer();
            String fwVer3 = localIoTBaseDevice.getFwVer();
            kotlin.jvm.internal.j.g(fwVer3, "device.fwVer");
            fwVer = fwVer2.subSequence(0, StringsKt__StringsKt.Q(fwVer3, " Build", 0, true, 2, null)).toString();
        } catch (Exception unused) {
            fwVer = localIoTBaseDevice.getFwVer();
        }
        ItemSettingLayout2 itemFwVersion = activityKasaBaseIotDeviceInfoBinding.f27253c;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Ah(itemFwVersion, localIoTBaseDevice.isSupportFirmware() ? fwVer : null);
        String ssid = localIoTBaseDevice.getSsid();
        if (!(ssid == null || ssid.length() == 0)) {
            Eh(localIoTBaseDevice);
        }
        Hh(localIoTBaseDevice);
        Gh(localIoTBaseDevice);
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_kasa_base_iot_device_info);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…asa_base_iot_device_info)");
        this.mBinding = (ActivityKasaBaseIotDeviceInfoBinding) contentView;
    }

    private final void initView() {
        setToolbarTitle(getString(R.string.device_info));
        TextView textViewSh = sh();
        textViewSh.setVisibility(0);
        textViewSh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaIoTDeviceInfoCommonActivity.uh(this.f45458a, view);
            }
        });
        TextView textViewRh = rh();
        textViewRh.setVisibility(0);
        textViewRh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaIoTDeviceInfoCommonActivity.vh(this.f45459a, view);
            }
        });
        TextView textViewQh = qh();
        textViewQh.setVisibility(0);
        textViewQh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaIoTDeviceInfoCommonActivity.wh(this.f45460a, view);
            }
        });
        oh().h(new yf0.l<LayoutBubbleTipBinding, pf0.j>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity.initView.4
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
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        activityKasaBaseIotDeviceInfoBinding.f27263r.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaIoTDeviceInfoCommonActivity.xh(this.f45461a, view);
            }
        });
    }

    private final BubbleTipLayout oh() {
        return (BubbleTipLayout) this.mSignalStrengthHelpBubbleLayout.getValue();
    }

    private final int ph() {
        return ((Number) this.mStatusBarHeight.getValue()).intValue();
    }

    private final TextView qh() {
        Object value = this.mTvSubDeviceJammingSignal.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvSubDeviceJammingSignal>(...)");
        return (TextView) value;
    }

    private final TextView rh() {
        Object value = this.mTvSubDeviceSignal.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvSubDeviceSignal>(...)");
        return (TextView) value;
    }

    private final TextView sh() {
        Object value = this.mTvWifiRssiInfo.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mTvWifiRssiInfo>(...)");
        return (TextView) value;
    }

    private final void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataT = th().t();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity.subscribeToViewModel.1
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
                KasaIoTDeviceInfoCommonActivity.this.mALIoTDeviceBean = baseALIoTDevice;
                KasaIoTDeviceInfoCommonActivity.this.Lh(baseALIoTDevice);
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaIoTDeviceInfoCommonActivity.Ih(lVar, obj);
            }
        });
    }

    private final IoTDeviceInfoCommonViewModel th() {
        return (IoTDeviceInfoCommonViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowRssi = !this$0.mIsShowRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Eh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(KasaIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceRssi = !this$0.mIsShowSubDeviceRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Gh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceJammingRssi = !this$0.mIsShowSubDeviceJammingRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Gh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(KasaIoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Fh();
    }

    private final boolean yh() {
        return com.tplink.libbaseui.base.core.m.l();
    }

    private final void zh() {
        ActivityKasaBaseIotDeviceInfoBinding activityKasaBaseIotDeviceInfoBinding = this.mBinding;
        if (activityKasaBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaBaseIotDeviceInfoBinding = null;
        }
        CharSequence text = activityKasaBaseIotDeviceInfoBinding.f27261p.getItemInfoTextView().getText();
        boolean z11 = !(text == null || text.length() == 0);
        if (th().H() && z11) {
            gotoActivityByDeviceIdMD5(TimezoneActivity.class, this.mDeviceIdMD5);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!yh()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.menu_developer, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (!yh() || item.getItemId() != R.id.item_develop) {
            return super.onOptionsItemSelected(item);
        }
        gotoActivityByDeviceIdMD5(DeviceDebugActivity.class, this.mDeviceIdMD5);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Lh(this.mALIoTDeviceBean);
    }
}

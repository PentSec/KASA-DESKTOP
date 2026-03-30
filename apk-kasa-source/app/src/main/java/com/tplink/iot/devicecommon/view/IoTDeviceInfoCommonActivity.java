package com.tplink.iot.devicecommon.view;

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
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.databinding.ActivityBaseIotDeviceInfoBinding;
import com.tplink.iot.databinding.LayoutBubbleTipBinding;
import com.tplink.iot.debug.device.CameraDeviceDebugActivity;
import com.tplink.iot.debug.device.DeviceDebugActivity;
import com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel;
import com.tplink.iot.view.ipcamera.setting.TimezoneActivity;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.viewgroup.BubbleTipLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.NetworkInfo;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.s;
import kotlin.text.t;

/* JADX INFO: compiled from: IoTDeviceInfoCommonActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\\\u0010]J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u001a\u0010\f\u001a\u00020\u00042\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\nH\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0016\u0010\u001c\u001a\u00020\u0004*\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0002H\u0002J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010$\u001a\u00020\u0004H\u0002J\b\u0010%\u001a\u00020\u0004H\u0002J\u0012\u0010(\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\u0012\u0010+\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0016J\b\u0010/\u001a\u00020\u0004H\u0014R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00109\u001a\u0004\bI\u0010CR\u0016\u0010L\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010FR\u001b\u0010O\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u00109\u001a\u0004\bN\u0010CR\u0016\u0010Q\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010FR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u00109\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00109\u001a\u0004\bY\u0010Z¨\u0006^"}, d2 = {"Lcom/tplink/iot/devicecommon/view/IoTDeviceInfoCommonActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "", "Bh", "Lpf0/j;", "initData", "initDataBinding", "initView", "loadData", "subscribeToViewModel", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "wh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Ph", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "device", "Rh", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "Qh", "", "model", "type", "Eh", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "info", "Dh", "Jh", "Gh", "Ih", "Fh", "canSet", "Nh", "Mh", "Ch", "Hh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onResume", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceInfoBinding;", "a", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceInfoBinding;", "mBinding", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "c", "Lpf0/f;", "vh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTDeviceInfoCommonViewModel;", "mViewModel", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mALIoTDeviceBean", "Landroid/widget/TextView;", "e", "uh", "()Landroid/widget/TextView;", "mTvWifiRssiInfo", "f", "Z", "mIsShowRssi", "g", "th", "mTvSubDeviceSignal", "i", "mIsShowSubDeviceRssi", "k", "sh", "mTvSubDeviceJammingSignal", "o", "mIsShowSubDeviceJammingRssi", "Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "p", "qh", "()Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "mSignalStrengthHelpBubbleLayout", "", "q", "rh", "()I", "mStatusBarHeight", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IoTDeviceInfoCommonActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityBaseIotDeviceInfoBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mALIoTDeviceBean;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowRssi;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceRssi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowSubDeviceJammingRssi;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39161r = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDeviceInfoCommonViewModel>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDeviceInfoCommonViewModel invoke() {
            IoTDeviceInfoCommonActivity ioTDeviceInfoCommonActivity = this.this$0;
            return (IoTDeviceInfoCommonViewModel) ((AndroidViewModel) new ViewModelProvider(ioTDeviceInfoCommonActivity, new TPBaseDeviceViewModelFactory(ioTDeviceInfoCommonActivity, ioTDeviceInfoCommonActivity.mDeviceIdMD5)).get(IoTDeviceInfoCommonViewModel.class));
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvWifiRssiInfo = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$mTvWifiRssiInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityBaseIotDeviceInfoBinding = null;
            }
            return activityBaseIotDeviceInfoBinding.f25777r.getItemRightTextView();
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceSignal = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$mTvSubDeviceSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityBaseIotDeviceInfoBinding = null;
            }
            TextView textView = activityBaseIotDeviceInfoBinding.f25779v;
            kotlin.jvm.internal.j.g(textView, "mBinding.tvSignalStrength");
            return textView;
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTvSubDeviceJammingSignal = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$mTvSubDeviceJammingSignal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.this$0.mBinding;
            if (activityBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityBaseIotDeviceInfoBinding = null;
            }
            return activityBaseIotDeviceInfoBinding.f25773k.getItemRightTextView();
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSignalStrengthHelpBubbleLayout = kotlin.b.b(new yf0.a<BubbleTipLayout>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$mSignalStrengthHelpBubbleLayout$2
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
    private final pf0.f mStatusBarHeight = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$mStatusBarHeight$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Integer invoke() {
            return Integer.valueOf(com.tplink.iot.view.quicksetup.base.j.E(this.this$0));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: IoTDeviceInfoCommonActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, IoTDeviceInfoCommonActivity.class, "handleLoadInfoEventResult", "handleLoadInfoEventResult(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((IoTDeviceInfoCommonActivity) this.receiver).wh(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(IoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Hh();
    }

    private final boolean Bh() {
        return com.tplink.libbaseui.base.core.m.l();
    }

    private final void Ch() {
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        CharSequence text = activityBaseIotDeviceInfoBinding.f25776q.getItemInfoTextView().getText();
        boolean z11 = !(text == null || text.length() == 0);
        if (vh().H() && z11) {
            TimezoneActivity.ph(this, this.mDeviceIdMD5);
        }
    }

    private final void Dh(ItemSettingLayout itemSettingLayout, String str) {
        if (str == null || str.length() == 0) {
            itemSettingLayout.setVisibility(8);
            itemSettingLayout.setItemInfo("");
        } else {
            itemSettingLayout.setVisibility(0);
            itemSettingLayout.setItemInfo(str);
        }
    }

    private final void Eh(String str, String str2) {
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout setModelInfo$lambda$12 = activityBaseIotDeviceInfoBinding.f25772i;
        boolean z11 = true;
        if (str == null || str.length() == 0) {
            kotlin.jvm.internal.j.g(setModelInfo$lambda$12, "setModelInfo$lambda$12");
            setModelInfo$lambda$12.setVisibility(8);
            setModelInfo$lambda$12.setItemInfo("");
            return;
        }
        kotlin.jvm.internal.j.g(setModelInfo$lambda$12, "setModelInfo$lambda$12");
        setModelInfo$lambda$12.setVisibility(0);
        if (t.C(str, "E100", false, 2, null)) {
            setModelInfo$lambda$12.setItemInfo(String.valueOf(str));
            return;
        }
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str2);
        if (!enumDeviceTypeFromType.isKasa() && !enumDeviceTypeFromType.isTapoRemodelKasaType()) {
            z11 = false;
        }
        setModelInfo$lambda$12.setItemInfo((z11 ? "Kasa" : "Tapo") + ' ' + str);
    }

    private final void Fh(ALCameraDevice aLCameraDevice) {
        String rssiValue;
        String rssi;
        Integer numK;
        NetworkInfo networkInfoB = vh().B(aLCameraDevice);
        com.tplink.iot.Utils.iot.q.z(this, uh(), Integer.valueOf((networkInfoB == null || (rssi = networkInfoB.getRssi()) == null || (numK = s.k(rssi)) == null) ? 0 : numK.intValue()), (networkInfoB == null || (rssiValue = networkInfoB.getRssiValue()) == null) ? null : s.k(rssiValue), this.mIsShowRssi);
    }

    private final void Gh(LocalIoTBaseDevice localIoTBaseDevice) {
        com.tplink.iot.Utils.iot.q.z(this, uh(), Integer.valueOf(localIoTBaseDevice.getSignalLevel()), localIoTBaseDevice.getRssi(), this.mIsShowRssi);
    }

    private final void Hh() {
        BubbleTipLayout bubbleTipLayoutQh = qh();
        bubbleTipLayoutQh.n(rh());
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding2 = null;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        ImageView imageView = activityBaseIotDeviceInfoBinding.f25778s;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityBaseIotDeviceInfoBinding2 = activityBaseIotDeviceInfoBinding3;
        }
        ImageView imageView2 = activityBaseIotDeviceInfoBinding2.f25778s;
        kotlin.jvm.internal.j.g(imageView2, "mBinding.ivSignalStrengthHelp");
        bubbleTipLayoutQh.o(imageView, imageView2);
    }

    private final void Ih(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = null;
        if (!(localIoTBaseDevice instanceof IoTSubDevice)) {
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding2 = this.mBinding;
            if (activityBaseIotDeviceInfoBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityBaseIotDeviceInfoBinding = activityBaseIotDeviceInfoBinding2;
            }
            ConstraintLayout itemSignalStrength = activityBaseIotDeviceInfoBinding.f25774o;
            kotlin.jvm.internal.j.g(itemSignalStrength, "itemSignalStrength");
            itemSignalStrength.setVisibility(8);
            ItemSettingLayout itemSignalInterference = activityBaseIotDeviceInfoBinding.f25773k;
            kotlin.jvm.internal.j.g(itemSignalInterference, "itemSignalInterference");
            itemSignalInterference.setVisibility(8);
            return;
        }
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding3 = null;
        }
        ConstraintLayout itemSignalStrength2 = activityBaseIotDeviceInfoBinding3.f25774o;
        kotlin.jvm.internal.j.g(itemSignalStrength2, "itemSignalStrength");
        itemSignalStrength2.setVisibility(0);
        ItemSettingLayout itemSignalInterference2 = activityBaseIotDeviceInfoBinding3.f25773k;
        kotlin.jvm.internal.j.g(itemSignalInterference2, "itemSignalInterference");
        itemSignalInterference2.setVisibility(0);
        IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
        if (ioTSubDevice.getRssi() != null) {
            com.tplink.iot.Utils.iot.q.w(this, th(), Integer.valueOf(ioTSubDevice.getSignalLevel()), ioTSubDevice.getRssi(), this.mIsShowSubDeviceRssi);
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding4 = this.mBinding;
            if (activityBaseIotDeviceInfoBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityBaseIotDeviceInfoBinding = activityBaseIotDeviceInfoBinding4;
            }
            ImageView imageView = activityBaseIotDeviceInfoBinding.f25778s;
            kotlin.jvm.internal.j.g(imageView, "mBinding.ivSignalStrengthHelp");
            imageView.setVisibility(ioTSubDevice.getSignalLevel() <= 1 ? 0 : 8);
        } else {
            th().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            th().setText("--");
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding5 = this.mBinding;
            if (activityBaseIotDeviceInfoBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityBaseIotDeviceInfoBinding = activityBaseIotDeviceInfoBinding5;
            }
            ImageView imageView2 = activityBaseIotDeviceInfoBinding.f25778s;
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

    private final void Jh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            if (ioTSubDevice.getSlotNumber() <= 0 || ioTSubDevice.getSlotNumber() != 2) {
                return;
            }
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding2 = null;
            if (activityBaseIotDeviceInfoBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityBaseIotDeviceInfoBinding = null;
            }
            ImageView imageView = activityBaseIotDeviceInfoBinding.f25775p;
            kotlin.jvm.internal.j.g(imageView, "mBinding.itemSwitchButton");
            imageView.setVisibility(0);
            if (ioTSubDevice.getPosition() == 1) {
                ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding3 = this.mBinding;
                if (activityBaseIotDeviceInfoBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityBaseIotDeviceInfoBinding2 = activityBaseIotDeviceInfoBinding3;
                }
                activityBaseIotDeviceInfoBinding2.f25775p.setImageResource(R.mipmap.iot_switch_left_button);
                return;
            }
            ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding4 = this.mBinding;
            if (activityBaseIotDeviceInfoBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityBaseIotDeviceInfoBinding2 = activityBaseIotDeviceInfoBinding4;
            }
            activityBaseIotDeviceInfoBinding2.f25775p.setImageResource(R.mipmap.iot_switch_right_button);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Mh(ALCameraDevice aLCameraDevice) {
        NetworkInfo networkInfoB = vh().B(aLCameraDevice);
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = null;
        String strD = com.tplink.iot.devices.camerahub.utils.a.f39635a.d(networkInfoB != null ? networkInfoB.getLinkType() : null);
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding2 = this.mBinding;
        if (activityBaseIotDeviceInfoBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityBaseIotDeviceInfoBinding = activityBaseIotDeviceInfoBinding2;
        }
        ItemSettingLayout itemSettingLayout = activityBaseIotDeviceInfoBinding.f25767c;
        kotlin.jvm.internal.j.g(itemSettingLayout, "mBinding.itemConnectType");
        Dh(itemSettingLayout, strD);
    }

    private final void Nh(boolean z11) {
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout itemSettingLayout = activityBaseIotDeviceInfoBinding.f25776q;
        itemSettingLayout.setRightArrowVisible(z11);
        if (z11) {
            itemSettingLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.view.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IoTDeviceInfoCommonActivity.Oh(this.f39196a, view);
                }
            });
        } else {
            itemSettingLayout.setOnClickListener(null);
        }
        itemSettingLayout.setClickable(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(IoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ch();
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
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        String strC = vh().C(aLCameraDevice);
        ItemSettingLayout itemTimezone = activityBaseIotDeviceInfoBinding.f25776q;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Dh(itemTimezone, vh().D(aLCameraDevice));
        boolean z11 = true;
        Nh(!aLCameraDevice.isUserRoleTypeDevice());
        ItemSettingLayout itemWifiNetwork = activityBaseIotDeviceInfoBinding.f25777r;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Dh(itemWifiNetwork, strC);
        String strH = r.h(aLCameraDevice.getDeviceModel());
        String deviceType = aLCameraDevice.getDeviceType();
        kotlin.jvm.internal.j.g(deviceType, "cameraDevice.deviceType");
        Eh(strH, deviceType);
        ItemSettingLayout itemIpAddress = activityBaseIotDeviceInfoBinding.f25770f;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Dh(itemIpAddress, vh().A(aLCameraDevice));
        ItemSettingLayout itemMacAddress = activityBaseIotDeviceInfoBinding.f25771g;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Dh(itemMacAddress, com.tplink.iot.Utils.iot.q.b(aLCameraDevice.getMacAddress()));
        Mh(aLCameraDevice);
        ItemSettingLayout itemHardware = activityBaseIotDeviceInfoBinding.f25769e;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Dh(itemHardware, aLCameraDevice.getHardwareVersion());
        ItemSettingLayout itemFwVersion = activityBaseIotDeviceInfoBinding.f25768d;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Dh(itemFwVersion, aLCameraDevice.getSoftwareVersion());
        if (strC != null && strC.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return;
        }
        Fh(aLCameraDevice);
    }

    private final void Rh(LocalIoTBaseDevice localIoTBaseDevice) {
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        ItemSettingLayout itemTimezone = activityBaseIotDeviceInfoBinding.f25776q;
        kotlin.jvm.internal.j.g(itemTimezone, "itemTimezone");
        Dh(itemTimezone, localIoTBaseDevice.getRegion());
        Nh(false);
        ItemSettingLayout itemWifiNetwork = activityBaseIotDeviceInfoBinding.f25777r;
        kotlin.jvm.internal.j.g(itemWifiNetwork, "itemWifiNetwork");
        Dh(itemWifiNetwork, localIoTBaseDevice.getSsid());
        String model = localIoTBaseDevice.getModel();
        String type = localIoTBaseDevice.getType();
        kotlin.jvm.internal.j.g(type, "device.type");
        Eh(model, type);
        ItemSettingLayout itemIpAddress = activityBaseIotDeviceInfoBinding.f25770f;
        kotlin.jvm.internal.j.g(itemIpAddress, "itemIpAddress");
        Dh(itemIpAddress, localIoTBaseDevice.getIp());
        ItemSettingLayout itemMacAddress = activityBaseIotDeviceInfoBinding.f25771g;
        kotlin.jvm.internal.j.g(itemMacAddress, "itemMacAddress");
        Dh(itemMacAddress, com.tplink.iot.Utils.iot.q.b(localIoTBaseDevice.getMac()));
        ItemSettingLayout itemHardware = activityBaseIotDeviceInfoBinding.f25769e;
        kotlin.jvm.internal.j.g(itemHardware, "itemHardware");
        Dh(itemHardware, localIoTBaseDevice.getHwVer());
        ItemSettingLayout itemFwVersion = activityBaseIotDeviceInfoBinding.f25768d;
        kotlin.jvm.internal.j.g(itemFwVersion, "itemFwVersion");
        Dh(itemFwVersion, localIoTBaseDevice.isSupportFirmware() ? localIoTBaseDevice.getFwVer() : null);
        String ssid = localIoTBaseDevice.getSsid();
        if (!(ssid == null || ssid.length() == 0)) {
            Gh(localIoTBaseDevice);
        }
        Jh(localIoTBaseDevice);
        Ih(localIoTBaseDevice);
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_base_iot_device_info);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ity_base_iot_device_info)");
        this.mBinding = (ActivityBaseIotDeviceInfoBinding) contentView;
    }

    private final void initView() {
        setToolbarTitle(getString(R.string.device_info));
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding = this.mBinding;
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding2 = null;
        if (activityBaseIotDeviceInfoBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityBaseIotDeviceInfoBinding = null;
        }
        activityBaseIotDeviceInfoBinding.d(vh());
        TextView textViewUh = uh();
        textViewUh.setVisibility(0);
        textViewUh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IoTDeviceInfoCommonActivity.xh(this.f39192a, view);
            }
        });
        TextView textViewTh = th();
        textViewTh.setVisibility(0);
        textViewTh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IoTDeviceInfoCommonActivity.yh(this.f39193a, view);
            }
        });
        TextView textViewSh = sh();
        textViewSh.setVisibility(0);
        textViewSh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IoTDeviceInfoCommonActivity.zh(this.f39194a, view);
            }
        });
        qh().h(new yf0.l<LayoutBubbleTipBinding, pf0.j>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity.initView.4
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
        ActivityBaseIotDeviceInfoBinding activityBaseIotDeviceInfoBinding3 = this.mBinding;
        if (activityBaseIotDeviceInfoBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityBaseIotDeviceInfoBinding2 = activityBaseIotDeviceInfoBinding3;
        }
        activityBaseIotDeviceInfoBinding2.f25778s.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devicecommon.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IoTDeviceInfoCommonActivity.Ah(this.f39195a, view);
            }
        });
    }

    private final void loadData() {
        vh().u();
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
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity.subscribeToViewModel.1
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
                IoTDeviceInfoCommonActivity.this.mALIoTDeviceBean = baseALIoTDevice;
                IoTDeviceInfoCommonActivity.this.Ph(baseALIoTDevice);
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTDeviceInfoCommonActivity.Kh(lVar, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataE = vh().E();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataE.observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTDeviceInfoCommonActivity.Lh(anonymousClass2, obj);
            }
        });
    }

    private final TextView th() {
        return (TextView) this.mTvSubDeviceSignal.getValue();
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
    public final void wh(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        if (boolA.booleanValue()) {
            Ph(this.mALIoTDeviceBean);
        } else {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(IoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowRssi = !this$0.mIsShowRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Gh(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(IoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceRssi = !this$0.mIsShowSubDeviceRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Ih(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(IoTDeviceInfoCommonActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsShowSubDeviceJammingRssi = !this$0.mIsShowSubDeviceJammingRssi;
        BaseALIoTDevice baseALIoTDevice = this$0.mALIoTDeviceBean;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
        if (localIoTBaseDevice == null) {
            return;
        }
        this$0.Ih(localIoTBaseDevice);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        loadData();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!Bh() || vh().H()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.menu_developer, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (!Bh() || item.getItemId() != R.id.item_develop) {
            return super.onOptionsItemSelected(item);
        }
        if (vh().H()) {
            gotoActivityByDeviceIdMD5(CameraDeviceDebugActivity.class, this.mDeviceIdMD5);
            return true;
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

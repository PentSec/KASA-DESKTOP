package com.tplink.iot.view.home.message;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import bx.c;
import com.tplink.iot.Utils.TPMaterialDialog;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.databinding.ActivityNotificationDeviceAdvancedSettingsBinding;
import com.tplink.iot.devices.sensor.view.SensorSettingActivity;
import com.tplink.iot.devices.switches.view.SwitchSettingsActivity;
import com.tplink.iot.devices.ths.view.THSSettingsActivity;
import com.tplink.iot.devices.wifiswitch.view.WiFiSwitchSettingsActivity;
import com.tplink.iot.view.ipcamera.setting.CameraSettingsActivity;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationDeviceAdvancedSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001.B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationDeviceAdvancedSettingsActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationDeviceAdvancedSettingsBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "jh", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "hh", "", "getLayoutId", "initView", "setupDataBinding", "Landroid/view/View;", "view", "onClick", "onBackPressed", "Landroid/app/Activity;", "kh", "", "c", "Ljava/lang/String;", "getMDeviceMd5", "()Ljava/lang/String;", "setMDeviceMd5", "(Ljava/lang/String;)V", "mDeviceMd5", "d", "Ljava/lang/Boolean;", "getMOriginSubscribeStatus", "()Ljava/lang/Boolean;", "setMOriginSubscribeStatus", "(Ljava/lang/Boolean;)V", "mOriginSubscribeStatus", "Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "e", "Lpf0/f;", "gh", "()Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "mViewModel", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationDeviceAdvancedSettingsActivity extends BaseAutoSizeActivity<ActivityNotificationDeviceAdvancedSettingsBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Boolean mOriginSubscribeStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f50854f = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceMd5 = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MessagePushViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationDeviceAdvancedSettingsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MessagePushViewModel invoke() {
            return (MessagePushViewModel) new ViewModelProvider(this.this$0).get(MessagePushViewModel.class);
        }
    });

    /* JADX INFO: compiled from: NotificationDeviceAdvancedSettingsActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50855a;

        static {
            int[] iArr = new int[EnumIoTDeviceState.values().length];
            try {
                iArr[EnumIoTDeviceState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumIoTDeviceState.OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50855a = iArr;
        }
    }

    private final MessagePushViewModel gh() {
        return (MessagePushViewModel) this.mViewModel.getValue();
    }

    private final boolean hh(FragmentActivity activity, BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || activity == null) {
            return false;
        }
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isTapoCamera()) {
            CameraSettingsActivity.Di(activity, deviceIdMD5, true);
        } else if (baseALIoTDevice.isTapoSensor()) {
            if (rr.a.e(baseALIoTDevice)) {
                gotoActivityByDeviceIdMD5(THSSettingsActivity.class, deviceIdMD5);
            } else {
                gotoActivityByDeviceIdMD5(SensorSettingActivity.class, deviceIdMD5);
            }
        } else {
            if (!baseALIoTDevice.isTapoProtocolSwitch()) {
                return false;
            }
            if (com.tplink.iot.devices.wifiswitch.utils.a.f41855a.k(baseALIoTDevice)) {
                gotoActivityByDeviceIdMD5(WiFiSwitchSettingsActivity.class, deviceIdMD5);
            } else {
                gotoActivityByDeviceIdMD5(SwitchSettingsActivity.class, deviceIdMD5);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(SwitchCompat this_run, NotificationDeviceAdvancedSettingsActivity this$0, CompoundButton compoundButton, boolean z11) {
        String deviceId;
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            if (z11) {
                c.Companion companion = bx.c.INSTANCE;
                Context context = this_run.getContext();
                kotlin.jvm.internal.j.g(context, "context");
                if (!companion.a(context)) {
                    compoundButton.setChecked(false);
                    companion.b(this$0);
                    return;
                }
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this$0.mDeviceMd5);
            if (baseALIoTDeviceW0 == null || (deviceId = baseALIoTDeviceW0.getDeviceId()) == null) {
                return;
            }
            kotlin.jvm.internal.j.g(deviceId, "deviceId");
            this$0.gh().U(deviceId, EnumMsgSubscribeType.CAMERA_MOTION, z11);
            uo.r.e(this$0.mDeviceMd5, z11);
        }
    }

    private final void jh() {
        boolean zIsChecked = getMBinding().f28536f.isChecked();
        Boolean bool = this.mOriginSubscribeStatus;
        if (bool == null || kotlin.jvm.internal.j.c(bool, Boolean.valueOf(zIsChecked))) {
            return;
        }
        Intent intent = getIntent();
        intent.putExtra("device_id_md5", this.mDeviceMd5);
        intent.putExtra("KEY_INTENT_IS_SUBSCRIBE", zIsChecked);
        setResult(-1, intent);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_device_advanced_settings;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28535e);
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString("KEY_INTENT_DEVICE_NAME", "") : null;
        if (string == null) {
            string = "";
        }
        Bundle extras2 = getIntent().getExtras();
        boolean z11 = extras2 != null ? extras2.getBoolean("KEY_INTENT_IS_SUBSCRIBE", false) : false;
        this.mOriginSubscribeStatus = Boolean.valueOf(z11);
        Bundle extras3 = getIntent().getExtras();
        String string2 = extras3 != null ? extras3.getString("device_id_md5", "") : null;
        this.mDeviceMd5 = string2 != null ? string2 : "";
        getMBinding().f28538i.setText(string);
        final SwitchCompat switchCompat = getMBinding().f28536f;
        switchCompat.setChecked(z11);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.x
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
                NotificationDeviceAdvancedSettingsActivity.ih(switchCompat, this, compoundButton, z12);
            }
        });
    }

    public final void kh(Activity activity) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        TPMaterialDialog.Builder builder = new TPMaterialDialog.Builder(activity);
        builder.g(activity.getString(R.string.device_offline_unable_to_edit));
        builder.setCancelable(true);
        builder.c(true);
        builder.k(R.string.common_ok, R.color.common_iot_main_blue, null);
        TPMaterialDialog tPMaterialDialogCreate = builder.create();
        kotlin.jvm.internal.j.g(tPMaterialDialogCreate, "builder.create()");
        tPMaterialDialogCreate.show();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            jh();
            finish();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_more_settings) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceMd5);
            EnumIoTDeviceState deviceState = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceState() : null;
            int i11 = deviceState == null ? -1 : b.f50855a[deviceState.ordinal()];
            if (i11 == 1) {
                com.tplink.libbaseui.base.utils.f0.F(this, R.string.tip_device_loading);
            } else if (i11 != 2) {
                hh(this, baseALIoTDeviceW0);
            } else {
                kh(this);
            }
        }
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void setupDataBinding() {
        ActivityNotificationDeviceAdvancedSettingsBinding mBinding = getMBinding();
        mBinding.e(gh());
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
    }
}

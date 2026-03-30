package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityMsgPushBinding;
import com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libiotcloud.bean.SubscribeItemBean;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MsgPushActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 62\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b5\u00103J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\"\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016R\u0014\u0010!\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00104\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b1\u0010 \u0012\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/MsgPushActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "", "switchOn", "Lpf0/j;", "Ih", "", "deviceId", "Lcom/tplink/libiotcloud/bean/SubscribeItemBean;", "sh", "th", "Bh", "initData", "uh", "rh", "Gh", "Ch", "Hh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/view/View;", "v", "onClick", "a", "I", "REQUEST_SCHEDULE_PLAN_CODE", "Lcom/tplink/iot/databinding/ActivityMsgPushBinding;", "b", "Lcom/tplink/iot/databinding/ActivityMsgPushBinding;", "binding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/MsgPushViewModel;", "c", "Lcom/tplink/iot/viewmodel/ipcamera/setting/MsgPushViewModel;", "viewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "d", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "mCloudVideoViewModel", "e", "Ljava/lang/String;", "deviceIdMD5", "f", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MsgPushActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityMsgPushBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MsgPushViewModel viewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CloudVideoViewModel mCloudVideoViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f53511g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_SCHEDULE_PLAN_CODE = 111;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.MsgPushActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MsgPushActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/MsgPushActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) MsgPushActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MsgPushActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53512a;

        static {
            int[] iArr = new int[CommonSchedule.values().length];
            try {
                iArr[CommonSchedule.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CommonSchedule.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CommonSchedule.NIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CommonSchedule.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f53512a = iArr;
        }
    }

    /* JADX INFO: compiled from: MsgPushActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/ipcamera/setting/MsgPushActivity$c", "Lcom/tplink/iot/view/ipcamera/widget/dialog/RichNotificationSettingDialogFragment$b;", "Lpf0/j;", "a", "b", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RichNotificationSettingDialogFragment.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RichNotificationSettingDialogFragment f53514b;

        c(RichNotificationSettingDialogFragment richNotificationSettingDialogFragment) {
            this.f53514b = richNotificationSettingDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment.b
        public void a() {
            MsgPushViewModel msgPushViewModel = MsgPushActivity.this.viewModel;
            MsgPushViewModel msgPushViewModel2 = null;
            if (msgPushViewModel == null) {
                kotlin.jvm.internal.j.y("viewModel");
                msgPushViewModel = null;
            }
            msgPushViewModel.f60160f.set(true);
            MsgPushViewModel msgPushViewModel3 = MsgPushActivity.this.viewModel;
            if (msgPushViewModel3 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel2 = msgPushViewModel3;
            }
            msgPushViewModel2.R();
            this.f53514b.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment.b
        public void b() {
            MsgPushViewModel msgPushViewModel = MsgPushActivity.this.viewModel;
            MsgPushViewModel msgPushViewModel2 = null;
            if (msgPushViewModel == null) {
                kotlin.jvm.internal.j.y("viewModel");
                msgPushViewModel = null;
            }
            msgPushViewModel.f60160f.set(true);
            MsgPushViewModel msgPushViewModel3 = MsgPushActivity.this.viewModel;
            if (msgPushViewModel3 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel2 = msgPushViewModel3;
            }
            msgPushViewModel2.K0(true);
            this.f53514b.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.widget.dialog.RichNotificationSettingDialogFragment.b
        public void cancel() {
            this.f53514b.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(MsgPushActivity this$0, CommonSchedule commonSchedule) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (commonSchedule != null) {
            int i11 = b.f53512a[commonSchedule.ordinal()];
            ActivityMsgPushBinding activityMsgPushBinding = null;
            if (i11 == 1) {
                this$0.rh();
                ((ImageView) this$0._$_findCachedViewById(oo.a.iv_always_selected)).setVisibility(0);
                ActivityMsgPushBinding activityMsgPushBinding2 = this$0.binding;
                if (activityMsgPushBinding2 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityMsgPushBinding = activityMsgPushBinding2;
                }
                activityMsgPushBinding.f28375i.setVisibility(8);
                return;
            }
            if (i11 == 2) {
                this$0.rh();
                ((ImageView) this$0._$_findCachedViewById(oo.a.iv_day_selected)).setVisibility(0);
                ActivityMsgPushBinding activityMsgPushBinding3 = this$0.binding;
                if (activityMsgPushBinding3 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityMsgPushBinding = activityMsgPushBinding3;
                }
                activityMsgPushBinding.f28375i.setVisibility(8);
                return;
            }
            if (i11 == 3) {
                this$0.rh();
                ((ImageView) this$0._$_findCachedViewById(oo.a.iv_night_selected)).setVisibility(0);
                ActivityMsgPushBinding activityMsgPushBinding4 = this$0.binding;
                if (activityMsgPushBinding4 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityMsgPushBinding = activityMsgPushBinding4;
                }
                activityMsgPushBinding.f28375i.setVisibility(8);
                return;
            }
            if (i11 != 4) {
                return;
            }
            this$0.rh();
            ((ImageView) this$0._$_findCachedViewById(oo.a.iv_custom_selected)).setVisibility(0);
            ActivityMsgPushBinding activityMsgPushBinding5 = this$0.binding;
            if (activityMsgPushBinding5 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityMsgPushBinding = activityMsgPushBinding5;
            }
            activityMsgPushBinding.f28375i.setVisibility(0);
        }
    }

    private final void Bh() {
        setToolbarTitle(R.string.activity_notifications);
    }

    private final void Ch() {
        CloudVideoViewModel cloudVideoViewModel = this.mCloudVideoViewModel;
        if (cloudVideoViewModel == null) {
            kotlin.jvm.internal.j.y("mCloudVideoViewModel");
            cloudVideoViewModel = null;
        }
        cloudVideoViewModel.d1().observe(this, new Observer<List<? extends OrderInfo>>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushActivity$observeOrders$1
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(List<? extends OrderInfo> list) {
                CloudVideoViewModel cloudVideoViewModel2 = this.f53516a.mCloudVideoViewModel;
                String str = null;
                if (cloudVideoViewModel2 == null) {
                    kotlin.jvm.internal.j.y("mCloudVideoViewModel");
                    cloudVideoViewModel2 = null;
                }
                cloudVideoViewModel2.d1().removeObserver(this);
                if (list != null && (!list.isEmpty())) {
                    BillingDialogActivity.fh(this.f53516a, com.tplink.libbaseui.base.utils.v.D());
                    return;
                }
                String str2 = this.f53516a.deviceIdMD5;
                if (str2 == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                    str2 = null;
                }
                String strR = com.tplink.iot.Utils.iot.m.r(str2);
                MsgPushActivity msgPushActivity = this.f53516a;
                String str3 = msgPushActivity.deviceIdMD5;
                if (str3 == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                } else {
                    str = str3;
                }
                BillingDialogActivity.fh(msgPushActivity, com.tplink.libbaseui.base.utils.v.A(com.tplink.iot.Utils.iot.m.o(str), strR));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(MsgPushActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MsgPushViewModel msgPushViewModel = this$0.viewModel;
        if (msgPushViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel = null;
        }
        msgPushViewModel.f60153a.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Gh() {
        Intent intent = new Intent(this, (Class<?>) MsgPushCustomTimeActivity.class);
        String str = this.deviceIdMD5;
        MsgPushViewModel msgPushViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        intent.putExtra("device_id_md5", str);
        MsgPushViewModel msgPushViewModel2 = this.viewModel;
        if (msgPushViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel2 = null;
        }
        intent.putExtra("startTime", msgPushViewModel2.f60162i.get());
        MsgPushViewModel msgPushViewModel3 = this.viewModel;
        if (msgPushViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel3 = null;
        }
        intent.putExtra("endTime", msgPushViewModel3.f60165k.get());
        MsgPushViewModel msgPushViewModel4 = this.viewModel;
        if (msgPushViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            msgPushViewModel = msgPushViewModel4;
        }
        intent.putExtra("weekday", msgPushViewModel.f60168o.get());
        intent.putExtra("enableStartTimeEqualEndTime", true);
        startActivityForResult(intent, this.REQUEST_SCHEDULE_PLAN_CODE);
    }

    private final void Hh() {
        RichNotificationSettingDialogFragment richNotificationSettingDialogFragment = new RichNotificationSettingDialogFragment();
        richNotificationSettingDialogFragment.Jc(new c(richNotificationSettingDialogFragment));
        richNotificationSettingDialogFragment.setCancelable(false);
        richNotificationSettingDialogFragment.show(getSupportFragmentManager(), "RichNotificationSettingDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ih(boolean z11) {
        String str = this.deviceIdMD5;
        ActivityMsgPushBinding activityMsgPushBinding = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        String deviceId = cameraDevice != null ? cameraDevice.getDeviceId() : null;
        SubscribeItemBean subscribeItemBeanSh = deviceId != null ? sh(deviceId) : null;
        Boolean boolValueOf = subscribeItemBeanSh != null ? Boolean.valueOf(subscribeItemBeanSh.isSubscribeCameraMotion()) : null;
        boolean zB = w10.c.b();
        if (!z11 || (zB && !(zB && kotlin.jvm.internal.j.c(boolValueOf, Boolean.FALSE)))) {
            ActivityMsgPushBinding activityMsgPushBinding2 = this.binding;
            if (activityMsgPushBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityMsgPushBinding = activityMsgPushBinding2;
            }
            activityMsgPushBinding.f28369b.getRoot().setVisibility(8);
            return;
        }
        ActivityMsgPushBinding activityMsgPushBinding3 = this.binding;
        if (activityMsgPushBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityMsgPushBinding = activityMsgPushBinding3;
        }
        activityMsgPushBinding.f28369b.getRoot().setVisibility(0);
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        MsgPushViewModel msgPushViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (MsgPushViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(MsgPushViewModel.class);
        this.mCloudVideoViewModel = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        ActivityMsgPushBinding activityMsgPushBinding = this.binding;
        if (activityMsgPushBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMsgPushBinding = null;
        }
        MsgPushViewModel msgPushViewModel2 = this.viewModel;
        if (msgPushViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel2 = null;
        }
        activityMsgPushBinding.e(msgPushViewModel2);
        ActivityMsgPushBinding activityMsgPushBinding2 = this.binding;
        if (activityMsgPushBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityMsgPushBinding2 = null;
        }
        activityMsgPushBinding2.d(this);
        MsgPushViewModel msgPushViewModel3 = this.viewModel;
        if (msgPushViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            msgPushViewModel = msgPushViewModel3;
        }
        msgPushViewModel.Y(this.homeAwayStatus);
    }

    private final void rh() {
        ((ImageView) _$_findCachedViewById(oo.a.iv_always_selected)).setVisibility(4);
        ((ImageView) _$_findCachedViewById(oo.a.iv_day_selected)).setVisibility(4);
        ((ImageView) _$_findCachedViewById(oo.a.iv_night_selected)).setVisibility(4);
        ((ImageView) _$_findCachedViewById(oo.a.iv_custom_selected)).setVisibility(4);
    }

    private final SubscribeItemBean sh(String deviceId) {
        return ((TCMessagePushRepository) s7.b.a(u10.a.g(), TCMessagePushRepository.class)).y(deviceId);
    }

    private final void th() {
        Intent intent = new Intent(this, (Class<?>) MsgPushEventSettingActivity.class);
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", this.homeAwayStatus);
        startActivity(intent);
    }

    private final void uh() {
        MsgPushViewModel msgPushViewModel = this.viewModel;
        MsgPushViewModel msgPushViewModel2 = null;
        if (msgPushViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel = null;
        }
        msgPushViewModel.f60153a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.g8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushActivity.vh(this.f54347a, (Boolean) obj);
            }
        });
        MsgPushViewModel msgPushViewModel3 = this.viewModel;
        if (msgPushViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel3 = null;
        }
        msgPushViewModel3.f60154b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.h8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushActivity.wh(this.f54360a, (Boolean) obj);
            }
        });
        MsgPushViewModel msgPushViewModel4 = this.viewModel;
        if (msgPushViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel4 = null;
        }
        msgPushViewModel4.f60191x.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.i8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushActivity.xh(this.f54419a, (Boolean) obj);
            }
        }));
        MsgPushViewModel msgPushViewModel5 = this.viewModel;
        if (msgPushViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel5 = null;
        }
        msgPushViewModel5.f60195y.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.j8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushActivity.yh(this.f54433a, (Boolean) obj);
            }
        }));
        MsgPushViewModel msgPushViewModel6 = this.viewModel;
        if (msgPushViewModel6 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel6 = null;
        }
        msgPushViewModel6.f60199z.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.k8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushActivity.zh(this.f54446a, (Boolean) obj);
            }
        }));
        MsgPushViewModel msgPushViewModel7 = this.viewModel;
        if (msgPushViewModel7 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel7 = null;
        }
        msgPushViewModel7.A.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.l8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushActivity.Ah(this.f54459a, (CommonSchedule) obj);
            }
        });
        MsgPushViewModel msgPushViewModel8 = this.viewModel;
        if (msgPushViewModel8 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            msgPushViewModel2 = msgPushViewModel8;
        }
        msgPushViewModel2.f60159e.addOnPropertyChangedCallback(new MsgPushActivity$initObserver$7(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(MsgPushActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        ActivityMsgPushBinding activityMsgPushBinding = null;
        if (it.booleanValue()) {
            ActivityMsgPushBinding activityMsgPushBinding2 = this$0.binding;
            if (activityMsgPushBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityMsgPushBinding = activityMsgPushBinding2;
            }
            activityMsgPushBinding.f28384x.b();
            return;
        }
        ActivityMsgPushBinding activityMsgPushBinding3 = this$0.binding;
        if (activityMsgPushBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityMsgPushBinding = activityMsgPushBinding3;
        }
        activityMsgPushBinding.f28384x.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(MsgPushActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(MsgPushActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (org.apache.commons.lang.b.d(bool)) {
            this$0.Hh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(MsgPushActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (org.apache.commons.lang.b.d(bool)) {
            this$0.Ch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(MsgPushActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (org.apache.commons.lang.b.d(bool)) {
            String str = this$0.deviceIdMD5;
            String str2 = null;
            if (str == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
                str = null;
            }
            String strR = com.tplink.iot.Utils.iot.m.r(str);
            String str3 = this$0.deviceIdMD5;
            if (str3 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str2 = str3;
            }
            TrialDialogActivity.gh(this$0, com.tplink.libbaseui.base.utils.v.B(com.tplink.iot.Utils.iot.m.o(str2), strR));
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53511g;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        String str = null;
        MsgPushViewModel msgPushViewModel = null;
        if (i11 != this.REQUEST_SCHEDULE_PLAN_CODE || i12 != -1 || intent == null) {
            if (i11 == 1345) {
                String str2 = this.deviceIdMD5;
                if (str2 == null) {
                    kotlin.jvm.internal.j.y("deviceIdMD5");
                } else {
                    str = str2;
                }
                ze0.q<Integer> qVarZ = com.tplink.iot.Utils.iot.m.z(str, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.d8
                    @Override // h80.b
                    public final void a(Object obj) {
                        MsgPushActivity.Dh(this.f54175a, (Boolean) obj);
                    }
                });
                final MsgPushActivity$onActivityResult$disposable$2 msgPushActivity$onActivityResult$disposable$2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushActivity$onActivityResult$disposable$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Integer num) {
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                        invoke2(num);
                        return pf0.j.f86523a;
                    }
                };
                df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.e8
                    @Override // df0.g
                    public final void accept(Object obj) {
                        MsgPushActivity.Eh(msgPushActivity$onActivityResult$disposable$2, obj);
                    }
                };
                final MsgPushActivity$onActivityResult$disposable$3 msgPushActivity$onActivityResult$disposable$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushActivity$onActivityResult$disposable$3
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable th2) {
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                        invoke2(th2);
                        return pf0.j.f86523a;
                    }
                };
                qVarZ.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.f8
                    @Override // df0.g
                    public final void accept(Object obj) {
                        MsgPushActivity.Fh(msgPushActivity$onActivityResult$disposable$3, obj);
                    }
                });
                com.tplink.libbaseui.base.utils.r.a().b();
                return;
            }
            return;
        }
        int intExtra = intent.getIntExtra("startTime", 540);
        int intExtra2 = intent.getIntExtra("endTime", PointerIconCompat.TYPE_GRAB);
        int intExtra3 = intent.getIntExtra("weekday", BR.liveTagVisible);
        MsgPushViewModel msgPushViewModel2 = this.viewModel;
        if (msgPushViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel2 = null;
        }
        msgPushViewModel2.L0(intExtra, intExtra2, intExtra3);
        MsgPushViewModel msgPushViewModel3 = this.viewModel;
        if (msgPushViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            msgPushViewModel3 = null;
        }
        MsgPushViewModel msgPushViewModel4 = this.viewModel;
        if (msgPushViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            msgPushViewModel = msgPushViewModel4;
        }
        msgPushViewModel3.J0(true, msgPushViewModel.M(intExtra, intExtra2, intExtra3));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11 = oo.a.notification_switch;
        MsgPushViewModel msgPushViewModel = null;
        if (kotlin.jvm.internal.j.c(view, (CheckBox) _$_findCachedViewById(i11))) {
            Ih(((CheckBox) _$_findCachedViewById(i11)).isChecked());
            MsgPushViewModel msgPushViewModel2 = this.viewModel;
            if (msgPushViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel = msgPushViewModel2;
            }
            msgPushViewModel.D0(((CheckBox) _$_findCachedViewById(i11)).isChecked());
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (NoninteractiveCheckBox) _$_findCachedViewById(oo.a.rich_notification_switch))) {
            MsgPushViewModel msgPushViewModel3 = this.viewModel;
            if (msgPushViewModel3 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel = msgPushViewModel3;
            }
            msgPushViewModel.N();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (ConstraintLayout) _$_findCachedViewById(oo.a.cl_always))) {
            MsgPushViewModel msgPushViewModel4 = this.viewModel;
            if (msgPushViewModel4 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel = msgPushViewModel4;
            }
            msgPushViewModel.E0();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (ConstraintLayout) _$_findCachedViewById(oo.a.cl_day))) {
            MsgPushViewModel msgPushViewModel5 = this.viewModel;
            if (msgPushViewModel5 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel = msgPushViewModel5;
            }
            msgPushViewModel.H0();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (ConstraintLayout) _$_findCachedViewById(oo.a.cl_night))) {
            MsgPushViewModel msgPushViewModel6 = this.viewModel;
            if (msgPushViewModel6 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel = msgPushViewModel6;
            }
            msgPushViewModel.I0();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (ConstraintLayout) _$_findCachedViewById(oo.a.cl_custom))) {
            MsgPushViewModel msgPushViewModel7 = this.viewModel;
            if (msgPushViewModel7 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                msgPushViewModel = msgPushViewModel7;
            }
            msgPushViewModel.G0();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.item_custom_time_more))) {
            Gh();
        } else if (kotlin.jvm.internal.j.c(view, (ItemSettingLayout) _$_findCachedViewById(oo.a.item_notification_type))) {
            th();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_msg_push);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.layout.activity_msg_push)");
        this.binding = (ActivityMsgPushBinding) contentView;
        Bh();
        initData();
        uh();
    }
}

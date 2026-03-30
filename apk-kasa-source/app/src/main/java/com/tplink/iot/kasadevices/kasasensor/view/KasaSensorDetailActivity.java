package com.tplink.iot.kasadevices.kasasensor.view;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.iot.databinding.ActivityTapoRemodelKasaSensorBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaSensorDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0010\u0014B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTapoRemodelKasaSensorBinding;", "", "getLayoutId", "Lpf0/j;", "initData", "initView", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity$b;", "l", "eh", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "a", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "fragment", "", "b", "Ljava/lang/String;", "mNotificationMsgType", "c", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity$b;", "touchActivityListener", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSensorDetailActivity extends IoTMVVMBaseActivity<ActivityTapoRemodelKasaSensorBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private BaseFragment fragment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mNotificationMsgType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b touchActivityListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f42685d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaSensorDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMd5", "Lpf0/j;", "a", "deviceIdMD5", "notificationMsgType", "b", "EXTRA_NOTIFICATION_MSG_TYPE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMd5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            Intent intent = new Intent(context, (Class<?>) KasaSensorDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMd5);
            context.startActivity(intent);
        }

        public final void b(Context context, String deviceIdMD5, String notificationMsgType) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(notificationMsgType, "notificationMsgType");
            Intent intent = new Intent(context, (Class<?>) KasaSensorDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("NotificationMsgTypeExtra", notificationMsgType);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaSensorDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity$b;", "", "Landroid/view/MotionEvent;", "ev", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(MotionEvent motionEvent);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42685d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42685d;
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

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        b bVar;
        if (ev2 != null && ev2.getAction() == 0 && (bVar = this.touchActivityListener) != null) {
            bVar.a(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }

    public final void eh(b l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        this.touchActivityListener = l11;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_tapo_remodel_kasa_sensor;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mNotificationMsgType = intent != null ? intent.getStringExtra("NotificationMsgTypeExtra") : null;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        this.fragment = rr.a.e(TPIoTClientManager.W0(getMDeviceIdMD5())) ? TapoRemodelDeviceBaseFragment.INSTANCE.a(new KasaTHSDetailFragment(), getMDeviceIdMD5()) : this.mNotificationMsgType != null ? KasaSensorDetailFragment.INSTANCE.a(new KasaSensorDetailFragment(), getMDeviceIdMD5(), this.mNotificationMsgType) : (KasaSensorDetailFragment) TapoRemodelDeviceBaseFragment.INSTANCE.a(new KasaSensorDetailFragment(), getMDeviceIdMD5());
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int id2 = getMBinding().f30146a.getId();
        BaseFragment baseFragment = this.fragment;
        if (baseFragment == null) {
            kotlin.jvm.internal.j.y("fragment");
            baseFragment = null;
        }
        fragmentTransactionBeginTransaction.replace(id2, baseFragment).commit();
    }
}

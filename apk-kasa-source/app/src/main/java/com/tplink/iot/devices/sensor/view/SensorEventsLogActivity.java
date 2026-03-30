package com.tplink.iot.devices.sensor.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogItem;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.databinding.ActivitySensorEventsLogBinding;
import com.tplink.iot.devices.sensor.viewmodel.SensorEventsLogViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.calendar.EventsLogCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.db.android.model.Device;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorEventsLogActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u0002:\u0001+B\t¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0016\u0010\u0015\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016J\u0006\u0010#\u001a\u00020\u0003J\u0006\u0010$\u001a\u00020\u0003J\u0006\u0010%\u001a\u00020\u0003J\u0014\u0010&\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010)\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00108\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010<\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\"\u0010@\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00103\u001a\u0004\b>\u00105\"\u0004\b?\u00107R\"\u0010D\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00103\u001a\u0004\bB\u00105\"\u0004\bC\u00107R\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010S\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010[\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010^\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010]\u001a\u0004\bc\u0010_\"\u0004\bd\u0010aR\"\u0010h\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010]\u001a\u0004\bf\u0010_\"\u0004\bg\u0010aR\"\u0010l\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010]\u001a\u0004\bj\u0010_\"\u0004\bk\u0010aR$\u0010t\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R&\u0010\u0083\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0089\u0001\u001a\u00030\u0084\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorEventsLogActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$a;", "Lpf0/j;", "Lh", "", "needFilter", "Kh", "", "targetPosition", "Nh", "uh", "vh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "bi", "Uh", "", "Lcom/tplink/iot/adapter/iotsensor/a;", "logs", "wh", "Ih", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Mh", "Gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Fh", "initView", "subscribeToViewModel", "th", "", "smartId", "w1", "Lcom/tplink/iot/databinding/ActivitySensorEventsLogBinding;", "a", "Lcom/tplink/iot/databinding/ActivitySensorEventsLogBinding;", "zh", "()Lcom/tplink/iot/databinding/ActivitySensorEventsLogBinding;", "Oh", "(Lcom/tplink/iot/databinding/ActivitySensorEventsLogBinding;)V", "mBinding", "b", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "c", "getNickName", "setNickName", "nickName", "d", "getLocation", "setLocation", FirebaseAnalytics.Param.LOCATION, "e", "Ah", "setMDeviceRegion", "mDeviceRegion", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "f", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "Ch", "()Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "Qh", "(Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;)V", "mTriggerLogAdapter", "g", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getMBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setMBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "Landroidx/appcompat/widget/ActionMenuView;", "i", "Landroidx/appcompat/widget/ActionMenuView;", "yh", "()Landroidx/appcompat/widget/ActionMenuView;", "setFilterItemView", "(Landroidx/appcompat/widget/ActionMenuView;)V", "filterItemView", "k", "Z", Device.IS_LOCAL, "()Z", "setLocal", "(Z)V", "o", "Eh", "Rh", "p", "Jh", "Th", "isUserDrag", "q", "getFirstIn", "setFirstIn", "firstIn", "", "r", "Ljava/lang/Long;", "getScrollToTimeInMillis", "()Ljava/lang/Long;", "Sh", "(Ljava/lang/Long;)V", "scrollToTimeInMillis", "Landroidx/recyclerview/widget/LinearLayoutManager;", "s", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Bh", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "Ph", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "mLinearLayoutManager", "v", "I", "getLoadMoreTimes", "()I", "setLoadMoreTimes", "(I)V", "loadMoreTimes", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel;", "w", "Lpf0/f;", "Dh", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorEventsLogViewModel;", "mViewModel", "<init>", "()V", "y", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorEventsLogActivity extends BaseActivity implements SensorTriggerLogAdapter.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivitySensorEventsLogBinding mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public SensorTriggerLogAdapter mTriggerLogAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ActionMenuView filterItemView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isLocal;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean needFilter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isUserDrag;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Long scrollToTimeInMillis;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager mLinearLayoutManager;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int loadMoreTimes;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f40913x = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String nickName = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String location = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceRegion = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean firstIn = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SensorEventsLogViewModel>() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SensorEventsLogViewModel invoke() {
            SensorEventsLogActivity sensorEventsLogActivity = this.this$0;
            SensorEventsLogActivity sensorEventsLogActivity2 = this.this$0;
            return (SensorEventsLogViewModel) new ViewModelProvider(sensorEventsLogActivity, new IoTViewModelFactory(sensorEventsLogActivity2, sensorEventsLogActivity2.getMDeviceIdMD5())).get(SensorEventsLogViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorEventsLogActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J&\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorEventsLogActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "filterLogsEnabled", "Lpf0/j;", "a", "nickName", FirebaseAnalytics.Param.LOCATION, "b", "FILTER_LOGS_ENABLED", "Ljava/lang/String;", "", "FULL_SCREEN_LOG_SIZE", "I", CodePackage.LOCATION, "MAX_LOAD_MORE_TIMES", "NICKNAME", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) SensorEventsLogActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("filter_logs_enabled", z11);
            context.startActivity(intent);
        }

        public final void b(Context context, String deviceIdMD5, String nickName, String location) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(nickName, "nickName");
            kotlin.jvm.internal.j.h(location, "location");
            Intent intent = new Intent(context, (Class<?>) SensorEventsLogActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("nickname", nickName);
            intent.putExtra(FirebaseAnalytics.Param.LOCATION, location);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SensorEventsLogActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/sensor/view/SensorEventsLogActivity$b", "Lhz/a;", "", "year", "month", "day", "Lpf0/j;", "Ee", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements hz.a {
        b() {
        }

        @Override // hz.a
        public void Ee(int i11, int i12, int i13) {
            SensorEventsLogActivity.this.zh().f29685d.k(i11, i12, i13, true);
            SensorEventsLogActivity.this.Th(false);
            Calendar calendar = Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(SensorEventsLogActivity.this.getMDeviceRegion()));
            calendar.set(1, i11);
            calendar.set(2, i12);
            calendar.set(5, i13);
            int iD = SensorEventsLogActivity.this.Ch().D(calendar.getTimeInMillis());
            if (iD == SensorEventsLogActivity.this.Ch().getItemCount() - 1) {
                SensorEventsLogActivity.this.Dh().n0(calendar.getTimeInMillis());
            } else {
                SensorEventsLogActivity.this.Nh(iD);
            }
        }
    }

    private final void Gh() {
        if (this.isLocal) {
            ActionMenuView actionMenuView = this.filterItemView;
            if (actionMenuView != null) {
                actionMenuView.setVisibility(8);
            }
            zh().f29686e.setVisibility(8);
            return;
        }
        final boolean zA0 = w10.c.a0(this.mDeviceIdMD5);
        this.needFilter = zA0;
        final ActionMenuView actionMenuView2 = this.filterItemView;
        if (actionMenuView2 != null) {
            actionMenuView2.post(new Runnable() { // from class: com.tplink.iot.devices.sensor.view.z0
                @Override // java.lang.Runnable
                public final void run() {
                    SensorEventsLogActivity.Hh(actionMenuView2, zA0);
                }
            });
        }
        TextView textView = zh().f29686e;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvFilterTip");
        textView.setVisibility(zA0 ? 0 : 8);
        Dh().A0(zA0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(ActionMenuView it, boolean z11) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.setSelected(z11);
    }

    private final boolean Ih(List<SensorTriggerLogItem> logs) {
        if (logs.isEmpty()) {
            return true;
        }
        Calendar calendar = Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(this.mDeviceRegion));
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        Long timestamp = logs.get(0).getTimestamp();
        long timeInMillis = calendar.getTimeInMillis();
        if (timestamp == null || timestamp.longValue() != timeInMillis) {
            return false;
        }
        for (SensorTriggerLogItem sensorTriggerLogItem : logs) {
            if (!sensorTriggerLogItem.getIsDate() && !mq.b.g(sensorTriggerLogItem.getTriggerLog())) {
                return false;
            }
        }
        return true;
    }

    private final void Kh(boolean z11) {
        uo.x.v(this.mDeviceIdMD5, z11 ? SummaryConfig.STRATEGE_SMART : "all");
    }

    private final void Lh() {
        zh().f29683b.l();
        Dh().r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(RecyclerView recyclerView) {
        int iFindFirstVisibleItemPosition = Bh().findFirstVisibleItemPosition();
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.g(calendar, "getInstance()");
        if (iFindFirstVisibleItemPosition == -1 || recyclerView.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition) == null) {
            return;
        }
        Long lE = Ch().E(iFindFirstVisibleItemPosition);
        calendar.setTimeInMillis(lE != null ? lE.longValue() : 0L);
        if (calendar.getTimeInMillis() != 0) {
            zh().f29685d.l(calendar.getTimeInMillis(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh(int i11) {
        if (Ch().getItemCount() > 100) {
            com.tplink.iot.Utils.r0.a(zh().f29684c, i11);
        } else {
            com.tplink.iot.Utils.r0.b(zh().f29684c, i11);
        }
    }

    private final void Uh() {
        TPSmartRefreshLayout tPSmartRefreshLayout = zh().f29683b;
        SmartRefreshHeader smartRefreshHeader = new SmartRefreshHeader(this);
        smartRefreshHeader.setShowPullDownView(false);
        tPSmartRefreshLayout.R(smartRefreshHeader);
        tPSmartRefreshLayout.P(new SmartRefreshFooter(this));
        tPSmartRefreshLayout.H(true);
        tPSmartRefreshLayout.F(true);
        tPSmartRefreshLayout.G(true);
        tPSmartRefreshLayout.M(new a7.e() { // from class: com.tplink.iot.devices.sensor.view.a1
            @Override // a7.e
            public final void n(x6.f fVar) {
                SensorEventsLogActivity.Vh(this.f40971a, fVar);
            }
        });
        tPSmartRefreshLayout.O(new a7.g() { // from class: com.tplink.iot.devices.sensor.view.b1
            @Override // a7.g
            public final void c(x6.f fVar) {
                SensorEventsLogActivity.Wh(this.f40974a, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(SensorEventsLogActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        if (this$0.isLocal) {
            this$0.Dh().h0();
        } else {
            this$0.Dh().e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(SensorEventsLogActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        if (this$0.isLocal) {
            this$0.loadMoreTimes = 0;
            this$0.Dh().x0();
        } else if (this$0.zh().f29684c.getVisibility() != 4 && !this$0.firstIn) {
            this$0.Dh().k0();
        } else {
            this$0.firstIn = false;
            this$0.Dh().u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bi(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            SensorTriggerLogAdapter sensorTriggerLogAdapterCh = Ch();
            String deviceRegion = baseALIoTDevice.getDeviceRegion();
            kotlin.jvm.internal.j.g(deviceRegion, "deviceRegion");
            sensorTriggerLogAdapterCh.T(deviceRegion);
            SensorTriggerLogAdapter sensorTriggerLogAdapterCh2 = Ch();
            String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
            kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
            sensorTriggerLogAdapterCh2.R(deviceIdMD5);
        } else {
            baseALIoTDevice = null;
        }
        this.mBaseALIoTDevice = baseALIoTDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uh() {
        zh().f29683b.r();
        zh().f29683b.m();
        com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        zh().f29683b.r();
        zh().f29683b.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wh(List<SensorTriggerLogItem> list) {
        if (this.needFilter) {
            list = com.tplink.iot.Utils.iot.a0.a(list);
            kotlin.jvm.internal.j.g(list, "{\n            SensorUtil…ilterLogs(logs)\n        }");
        }
        Ch().y(list);
        boolean zIh = Ih(list);
        ActivitySensorEventsLogBinding activitySensorEventsLogBindingZh = zh();
        int i11 = 8;
        activitySensorEventsLogBindingZh.f29688g.setVisibility(zIh ? 0 : 8);
        EventsLogCalendarView eventsLogCalendarView = activitySensorEventsLogBindingZh.f29685d;
        if (!zIh && !this.isLocal) {
            i11 = 0;
        }
        eventsLogCalendarView.setVisibility(i11);
        activitySensorEventsLogBindingZh.f29684c.setVisibility(zIh ? 4 : 0);
        activitySensorEventsLogBindingZh.f29683b.F(!zIh);
        new Handler(getMainLooper()).post(new Runnable() { // from class: com.tplink.iot.devices.sensor.view.c1
            @Override // java.lang.Runnable
            public final void run() {
                SensorEventsLogActivity.xh(this.f40977a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(SensorEventsLogActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.scrollToTimeInMillis == null) {
            RecyclerView recyclerView = this$0.zh().f29684c;
            kotlin.jvm.internal.j.g(recyclerView, "mBinding.rvEventsLog");
            this$0.Mh(recyclerView);
        } else {
            SensorTriggerLogAdapter sensorTriggerLogAdapterCh = this$0.Ch();
            Long l11 = this$0.scrollToTimeInMillis;
            kotlin.jvm.internal.j.e(l11);
            this$0.Nh(sensorTriggerLogAdapterCh.D(l11.longValue()));
            this$0.scrollToTimeInMillis = null;
        }
    }

    /* JADX INFO: renamed from: Ah, reason: from getter */
    public final String getMDeviceRegion() {
        return this.mDeviceRegion;
    }

    public final LinearLayoutManager Bh() {
        LinearLayoutManager linearLayoutManager = this.mLinearLayoutManager;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        kotlin.jvm.internal.j.y("mLinearLayoutManager");
        return null;
    }

    public final SensorTriggerLogAdapter Ch() {
        SensorTriggerLogAdapter sensorTriggerLogAdapter = this.mTriggerLogAdapter;
        if (sensorTriggerLogAdapter != null) {
            return sensorTriggerLogAdapter;
        }
        kotlin.jvm.internal.j.y("mTriggerLogAdapter");
        return null;
    }

    public final SensorEventsLogViewModel Dh() {
        return (SensorEventsLogViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: renamed from: Eh, reason: from getter */
    public final boolean getNeedFilter() {
        return this.needFilter;
    }

    public final void Fh() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("nickname") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.nickName = stringExtra2;
        Intent intent3 = getIntent();
        String stringExtra3 = intent3 != null ? intent3.getStringExtra(FirebaseAnalytics.Param.LOCATION) : null;
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.location = stringExtra3;
        Intent intent4 = getIntent();
        this.needFilter = intent4 != null ? intent4.getBooleanExtra("filter_logs_enabled", false) : false;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceIdMD5);
        String deviceRegion = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceRegion() : null;
        this.mDeviceRegion = deviceRegion != null ? deviceRegion : "";
        this.isLocal = Dh().getIsNoCloud();
    }

    /* JADX INFO: renamed from: Jh, reason: from getter */
    public final boolean getIsUserDrag() {
        return this.isUserDrag;
    }

    public final void Oh(ActivitySensorEventsLogBinding activitySensorEventsLogBinding) {
        kotlin.jvm.internal.j.h(activitySensorEventsLogBinding, "<set-?>");
        this.mBinding = activitySensorEventsLogBinding;
    }

    public final void Ph(LinearLayoutManager linearLayoutManager) {
        kotlin.jvm.internal.j.h(linearLayoutManager, "<set-?>");
        this.mLinearLayoutManager = linearLayoutManager;
    }

    public final void Qh(SensorTriggerLogAdapter sensorTriggerLogAdapter) {
        kotlin.jvm.internal.j.h(sensorTriggerLogAdapter, "<set-?>");
        this.mTriggerLogAdapter = sensorTriggerLogAdapter;
    }

    public final void Rh(boolean z11) {
        this.needFilter = z11;
    }

    public final void Sh(Long l11) {
        this.scrollToTimeInMillis = l11;
    }

    public final void Th(boolean z11) {
        this.isUserDrag = z11;
    }

    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_sensor_events_log);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…tivity_sensor_events_log)");
        Oh((ActivitySensorEventsLogBinding) contentView);
        setToolbarTitle(kotlin.jvm.internal.j.c(this.nickName, "") ? getString(R.string.sensor_event_log) : this.nickName);
        Uh();
        SensorTriggerLogAdapter sensorTriggerLogAdapter = new SensorTriggerLogAdapter(this, kotlin.collections.r.i(), false, false);
        sensorTriggerLogAdapter.U(this);
        Qh(sensorTriggerLogAdapter);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.color_F5F7FA));
        ActivitySensorEventsLogBinding activitySensorEventsLogBindingZh = zh();
        activitySensorEventsLogBindingZh.f29682a.setVisibility(kotlin.jvm.internal.j.c(this.location, "") ? 8 : 0);
        activitySensorEventsLogBindingZh.f29687f.setText(this.location);
        TextView tvFilterTip = activitySensorEventsLogBindingZh.f29686e;
        kotlin.jvm.internal.j.g(tvFilterTip, "tvFilterTip");
        tvFilterTip.setVisibility(this.needFilter ? 0 : 8);
        activitySensorEventsLogBindingZh.getRoot().findViewById(R.id.toolbar).setBackgroundColor(ContextCompat.getColor(this, R.color.color_F5F7FA));
        RecyclerView recyclerView = activitySensorEventsLogBindingZh.f29684c;
        recyclerView.setAdapter(Ch());
        recyclerView.addItemDecoration(new SensorTriggerLogDecoration());
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.j.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        Ph((LinearLayoutManager) layoutManager);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity$initView$2$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i11) {
                kotlin.jvm.internal.j.h(recyclerView2, "recyclerView");
                if (i11 == 0) {
                    this.f40915a.Th(false);
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    this.f40915a.Th(true);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i11, int i12) {
                kotlin.jvm.internal.j.h(recyclerView2, "recyclerView");
                if (this.f40915a.getIsUserDrag()) {
                    this.f40915a.Mh(recyclerView2);
                }
            }
        });
        EventsLogCalendarView eventsLogCalendarView = activitySensorEventsLogBindingZh.f29685d;
        if (this.isLocal) {
            eventsLogCalendarView.setVisibility(8);
        }
        eventsLogCalendarView.setTimeZone(this.mDeviceRegion);
        eventsLogCalendarView.setOnDateSelectListener(new b());
        Gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fh();
        initView();
        subscribeToViewModel();
        Dh().P();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_filter, menu);
        Toolbar toolBar = (Toolbar) zh().getRoot().findViewById(R.id.toolbar);
        if (com.tplink.libbaseui.base.core.m.i()) {
            MenuItem menuItemFindItem = menu != null ? menu.findItem(R.id.common_filter) : null;
            if (menuItemFindItem != null) {
                menuItemFindItem.setIcon(R.drawable.selector_filter_black_green);
            }
        }
        kotlin.jvm.internal.j.g(toolBar, "toolBar");
        Iterator<View> it = ViewGroupKt.getChildren(toolBar).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            if (next instanceof ActionMenuView) {
                this.filterItemView = (ActionMenuView) next;
                Gh();
                break;
            }
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_filter) {
            this.needFilter = !this.needFilter;
            Dh().A0(this.needFilter);
            Lh();
            Kh(this.needFilter);
        }
        return super.onOptionsItemSelected(item);
    }

    public final void subscribeToViewModel() {
        if (!kotlin.jvm.internal.j.c(this.nickName, "") || !kotlin.jvm.internal.j.c(this.location, "")) {
            zh().f29683b.j();
        }
        LiveData<BaseALIoTDevice> liveDataO = Dh().O();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity.subscribeToViewModel.1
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
                SensorEventsLogActivity.this.bi(baseALIoTDevice);
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorEventsLogActivity.Xh(lVar, obj);
            }
        });
        LiveData<List<SensorTriggerLogItem>> liveDataB0 = Dh().b0();
        final yf0.l<List<? extends SensorTriggerLogItem>, pf0.j> lVar2 = new yf0.l<List<? extends SensorTriggerLogItem>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SensorTriggerLogItem> list) {
                invoke2((List<SensorTriggerLogItem>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SensorTriggerLogItem> list) {
                if (list != null) {
                    SensorEventsLogActivity sensorEventsLogActivity = SensorEventsLogActivity.this;
                    sensorEventsLogActivity.wh(list);
                    sensorEventsLogActivity.th(list);
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorEventsLogActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataR = Dh().R();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar3 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                if (aVar == null || aVar.a() == null) {
                    return;
                }
                SensorEventsLogActivity sensorEventsLogActivity = SensorEventsLogActivity.this;
                sensorEventsLogActivity.zh().f29683b.m();
                sensorEventsLogActivity.zh().f29683b.r();
            }
        };
        mutableLiveDataR.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorEventsLogActivity.Yh(lVar3, obj);
            }
        });
        MutableLiveData<Long> mutableLiveDataY = Dh().Y();
        final yf0.l<Long, pf0.j> lVar4 = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                if (l11 == null || l11.longValue() == 0) {
                    return;
                }
                int iD = SensorEventsLogActivity.this.Ch().D(l11.longValue());
                if (iD != SensorEventsLogActivity.this.Ch().getItemCount() - 1) {
                    SensorEventsLogActivity.this.Nh(iD);
                } else {
                    SensorEventsLogActivity.this.Sh(l11);
                }
            }
        };
        mutableLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorEventsLogActivity.Zh(lVar4, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataQ = Dh().Q();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar5 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorEventsLogActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                SensorEventsLogActivity sensorEventsLogActivity = SensorEventsLogActivity.this;
                if (boolA.booleanValue()) {
                    TextView textView = sensorEventsLogActivity.zh().f29686e;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvFilterTip");
                    textView.setVisibility(sensorEventsLogActivity.getNeedFilter() ? 0 : 8);
                    ActionMenuView filterItemView = sensorEventsLogActivity.getFilterItemView();
                    if (filterItemView != null) {
                        filterItemView.setSelected(sensorEventsLogActivity.getNeedFilter());
                    }
                    w10.c.D0(sensorEventsLogActivity.getMDeviceIdMD5(), sensorEventsLogActivity.getNeedFilter());
                    sensorEventsLogActivity.vh();
                    com.tplink.iot.Utils.r0.a(sensorEventsLogActivity.zh().f29684c, 0);
                    sensorEventsLogActivity.zh().f29685d.l(System.currentTimeMillis(), false);
                    return;
                }
                sensorEventsLogActivity.Rh(!sensorEventsLogActivity.getNeedFilter());
                ActionMenuView filterItemView2 = sensorEventsLogActivity.getFilterItemView();
                if (filterItemView2 != null) {
                    filterItemView2.setSelected(sensorEventsLogActivity.getNeedFilter());
                }
                TextView textView2 = sensorEventsLogActivity.zh().f29686e;
                kotlin.jvm.internal.j.g(textView2, "mBinding.tvFilterTip");
                textView2.setVisibility(sensorEventsLogActivity.getNeedFilter() ? 0 : 8);
                sensorEventsLogActivity.Dh().A0(sensorEventsLogActivity.getNeedFilter());
                TextView textView3 = sensorEventsLogActivity.zh().f29686e;
                kotlin.jvm.internal.j.g(textView3, "mBinding.tvFilterTip");
                textView3.setVisibility(sensorEventsLogActivity.getNeedFilter() ? 0 : 8);
                sensorEventsLogActivity.uh();
            }
        };
        mutableLiveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.y0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorEventsLogActivity.ai(lVar5, obj);
            }
        });
    }

    public final void th(List<SensorTriggerLogItem> logs) {
        kotlin.jvm.internal.j.h(logs, "logs");
        if (!Ih(logs) && this.isLocal && this.loadMoreTimes < 3 && logs.size() < 25) {
            this.loadMoreTimes++;
            Dh().h0();
        }
    }

    @Override // com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter.a
    public String w1(String smartId) {
        SmartInfo smartInfoN = Dh().N(smartId);
        if (smartInfoN != null) {
            return smartInfoN.getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: yh, reason: from getter */
    public final ActionMenuView getFilterItemView() {
        return this.filterItemView;
    }

    public final ActivitySensorEventsLogBinding zh() {
        ActivitySensorEventsLogBinding activitySensorEventsLogBinding = this.mBinding;
        if (activitySensorEventsLogBinding != null) {
            return activitySensorEventsLogBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }
}

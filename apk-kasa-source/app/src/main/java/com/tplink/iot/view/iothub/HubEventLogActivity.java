package com.tplink.iot.view.iothub;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.r0;
import com.tplink.iot.adapter.iothub.HubEventLogAdapter;
import com.tplink.iot.adapter.iothub.HubEventLogItemBean;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.databinding.ActivitySensorEventsLogBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iothub.HubEventLogViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.calendar.EventsLogCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import com.tplinkra.db.android.model.Device;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: HubEventLogActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u0000 g2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001(B\u0007¢\u0006\u0004\be\u0010fJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0014J\u0012\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016J\u0014\u0010&\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00107\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010Q\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010=\u001a\u0004\bO\u0010K\"\u0004\bP\u0010MR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010a\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010=\u001a\u0004\bc\u0010K\"\u0004\bd\u0010M¨\u0006h"}, d2 = {"Lcom/tplink/iot/view/iothub/HubEventLogActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySensorEventsLogBinding;", "Lmq/a;", "", "targetPosition", "Lpf0/j;", "Nh", "Lh", "", "needFilter", "Kh", "vh", "wh", "", "Lcom/tplink/iot/adapter/iothub/a;", "logs", "xh", "Ih", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Mh", "Eh", "initData", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "onResume", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "", "smartId", "w1", "Lcom/tplink/iot/adapter/iothub/HubEventLogAdapter;", "a", "Lcom/tplink/iot/adapter/iothub/HubEventLogAdapter;", "Ah", "()Lcom/tplink/iot/adapter/iothub/HubEventLogAdapter;", "Oh", "(Lcom/tplink/iot/adapter/iothub/HubEventLogAdapter;)V", "mEventLogAdapter", "Lcom/tplink/iot/viewmodel/iothub/HubEventLogViewModel;", "b", "Lpf0/f;", "Ch", "()Lcom/tplink/iot/viewmodel/iothub/HubEventLogViewModel;", "mViewModel", "c", "Ljava/lang/String;", "nickName", "d", FirebaseAnalytics.Param.LOCATION, "e", "mDeviceRegion", "f", "Z", "mIsLogLoaded", "g", "mNeedRefresh", "Landroidx/appcompat/widget/ActionMenuView;", "i", "Landroidx/appcompat/widget/ActionMenuView;", "zh", "()Landroidx/appcompat/widget/ActionMenuView;", "setFilterItemView", "(Landroidx/appcompat/widget/ActionMenuView;)V", "filterItemView", "k", "Dh", "()Z", "Qh", "(Z)V", "o", "Jh", "Sh", "isUserDrag", "Landroidx/recyclerview/widget/LinearLayoutManager;", "p", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Bh", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "Ph", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "mLinearLayoutManager", "", "q", "Ljava/lang/Long;", "getScrollToTimeInMillis", "()Ljava/lang/Long;", "Rh", "(Ljava/lang/Long;)V", "scrollToTimeInMillis", "r", Device.IS_LOCAL, "setLocal", "<init>", "()V", "v", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubEventLogActivity extends IoTMVVMBaseActivity<ActivitySensorEventsLogBinding> implements mq.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public HubEventLogAdapter mEventLogAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsLogLoaded;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ActionMenuView filterItemView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean needFilter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean isUserDrag;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager mLinearLayoutManager;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Long scrollToTimeInMillis;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f51077s = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<HubEventLogViewModel>() { // from class: com.tplink.iot.view.iothub.HubEventLogActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubEventLogViewModel invoke() {
            HubEventLogActivity hubEventLogActivity = this.this$0;
            HubEventLogActivity hubEventLogActivity2 = this.this$0;
            return (HubEventLogViewModel) new ViewModelProvider(hubEventLogActivity, new TPBaseDeviceViewModelFactory(hubEventLogActivity2, hubEventLogActivity2.getMDeviceIdMD5())).get(HubEventLogViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String nickName = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String location = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceRegion = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mNeedRefresh = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isLocal = true;

    /* JADX INFO: renamed from: com.tplink.iot.view.iothub.HubEventLogActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HubEventLogActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/iothub/HubEventLogActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "nickName", FirebaseAnalytics.Param.LOCATION, "Lpf0/j;", "a", CodePackage.LOCATION, "Ljava/lang/String;", "NICKNAME", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String nickName, String location) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(nickName, "nickName");
            kotlin.jvm.internal.j.h(location, "location");
            Intent intent = new Intent(context, (Class<?>) HubEventLogActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("nickname", nickName);
            intent.putExtra(FirebaseAnalytics.Param.LOCATION, location);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HubEventLogActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iothub/HubEventLogActivity$b", "Lhz/a;", "", "year", "month", "day", "Lpf0/j;", "Ee", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements hz.a {
        b() {
        }

        @Override // hz.a
        public void Ee(int i11, int i12, int i13) {
            HubEventLogActivity.ph(HubEventLogActivity.this).f29685d.k(i11, i12, i13, true);
            HubEventLogActivity.this.Sh(false);
            Calendar calendar = Calendar.getInstance(z.d(HubEventLogActivity.this.mDeviceRegion));
            calendar.set(1, i11);
            calendar.set(2, i12);
            calendar.set(5, i13);
            int iC = HubEventLogActivity.this.Ah().C(calendar.getTimeInMillis());
            if (iC == HubEventLogActivity.this.Ah().getItemCount() - 1) {
                HubEventLogActivity.this.Ch().V(calendar.getTimeInMillis());
            } else {
                HubEventLogActivity.this.Nh(iC);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HubEventLogViewModel Ch() {
        return (HubEventLogViewModel) this.mViewModel.getValue();
    }

    private final void Eh() {
        if (this.isLocal) {
            ActionMenuView actionMenuView = this.filterItemView;
            if (actionMenuView != null) {
                actionMenuView.setVisibility(8);
            }
            getMBinding().f29686e.setVisibility(8);
            return;
        }
        final boolean zA0 = w10.c.a0(getMDeviceIdMD5());
        this.needFilter = zA0;
        final ActionMenuView actionMenuView2 = this.filterItemView;
        if (actionMenuView2 != null) {
            actionMenuView2.post(new Runnable() { // from class: com.tplink.iot.view.iothub.t
                @Override // java.lang.Runnable
                public final void run() {
                    HubEventLogActivity.Fh(actionMenuView2, zA0);
                }
            });
        }
        TextView textView = getMBinding().f29686e;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvFilterTip");
        textView.setVisibility(zA0 ? 0 : 8);
        Ch().f0(zA0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(ActionMenuView it, boolean z11) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.setSelected(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(HubEventLogActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        if (this$0.mNeedRefresh) {
            this$0.mNeedRefresh = false;
            this$0.Ch().Z();
        } else if (this$0.getMBinding().f29684c.getVisibility() == 4) {
            this$0.Ch().Z();
        } else {
            this$0.Ch().S();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(HubEventLogActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.Ch().P();
    }

    private final boolean Ih(List<HubEventLogItemBean> logs) {
        if (logs.isEmpty()) {
            return true;
        }
        Calendar calendar = Calendar.getInstance(z.d(this.mDeviceRegion));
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
        for (HubEventLogItemBean hubEventLogItemBean : logs) {
            if (!hubEventLogItemBean.c() && !ThingEventLogRepositoryImpl.INSTANCE.b(hubEventLogItemBean.getEventLog())) {
                return false;
            }
        }
        return true;
    }

    private final void Kh(boolean z11) {
        uo.o.e(getMDeviceIdMD5(), z11 ? SummaryConfig.STRATEGE_SMART : "all");
    }

    private final void Lh() {
        getMBinding().f29683b.l();
        Ch().c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(RecyclerView recyclerView) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition;
        int iFindFirstVisibleItemPosition = Bh().findFirstVisibleItemPosition();
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.g(calendar, "getInstance()");
        if (iFindFirstVisibleItemPosition == -1 || (viewHolderFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition)) == null || viewHolderFindViewHolderForLayoutPosition.getItemViewType() != 1) {
            return;
        }
        Long lD = Ah().D(iFindFirstVisibleItemPosition);
        calendar.setTimeInMillis(lD != null ? lD.longValue() : 0L);
        if (calendar.getTimeInMillis() != 0) {
            getMBinding().f29685d.l(calendar.getTimeInMillis(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh(int i11) {
        if (Ah().getItemCount() > 100) {
            r0.a(getMBinding().f29684c, i11);
        } else {
            r0.b(getMBinding().f29684c, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(HubEventLogActivity this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (list == null) {
            return;
        }
        this$0.xh(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(HubEventLogActivity this$0, p20.a aVar) {
        Boolean bool;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null) {
            return;
        }
        if (bool.booleanValue()) {
            this$0.wh();
        } else {
            this$0.vh();
        }
    }

    public static final /* synthetic */ ActivitySensorEventsLogBinding ph(HubEventLogActivity hubEventLogActivity) {
        return hubEventLogActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        getMBinding().f29683b.r();
        getMBinding().f29683b.m();
        f0.A(this, R.string.common_operation_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wh() {
        getMBinding().f29683b.r();
        getMBinding().f29683b.m();
    }

    private final void xh(List<HubEventLogItemBean> list) {
        if (this.needFilter) {
            list = com.tplink.iot.Utils.iot.v.c(list);
            kotlin.jvm.internal.j.g(list, "{\n            HubUtils.filterLogs(logs)\n        }");
        }
        Ah().y(list);
        boolean zIh = Ih(list);
        ActivitySensorEventsLogBinding mBinding = getMBinding();
        mBinding.f29688g.setVisibility(zIh ? 0 : 8);
        mBinding.f29685d.setVisibility(zIh ? 8 : 0);
        mBinding.f29684c.setVisibility(zIh ? 4 : 0);
        mBinding.f29683b.F(!zIh);
        new Handler(getMainLooper()).post(new Runnable() { // from class: com.tplink.iot.view.iothub.w
            @Override // java.lang.Runnable
            public final void run() {
                HubEventLogActivity.yh(this.f51117a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(HubEventLogActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.scrollToTimeInMillis == null) {
            RecyclerView recyclerView = this$0.getMBinding().f29684c;
            kotlin.jvm.internal.j.g(recyclerView, "mBinding.rvEventsLog");
            this$0.Mh(recyclerView);
        } else {
            HubEventLogAdapter hubEventLogAdapterAh = this$0.Ah();
            Long l11 = this$0.scrollToTimeInMillis;
            kotlin.jvm.internal.j.e(l11);
            this$0.Nh(hubEventLogAdapterAh.C(l11.longValue()));
            this$0.scrollToTimeInMillis = null;
        }
    }

    public final HubEventLogAdapter Ah() {
        HubEventLogAdapter hubEventLogAdapter = this.mEventLogAdapter;
        if (hubEventLogAdapter != null) {
            return hubEventLogAdapter;
        }
        kotlin.jvm.internal.j.y("mEventLogAdapter");
        return null;
    }

    public final LinearLayoutManager Bh() {
        LinearLayoutManager linearLayoutManager = this.mLinearLayoutManager;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        kotlin.jvm.internal.j.y("mLinearLayoutManager");
        return null;
    }

    /* JADX INFO: renamed from: Dh, reason: from getter */
    public final boolean getNeedFilter() {
        return this.needFilter;
    }

    /* JADX INFO: renamed from: Jh, reason: from getter */
    public final boolean getIsUserDrag() {
        return this.isUserDrag;
    }

    public final void Oh(HubEventLogAdapter hubEventLogAdapter) {
        kotlin.jvm.internal.j.h(hubEventLogAdapter, "<set-?>");
        this.mEventLogAdapter = hubEventLogAdapter;
    }

    public final void Ph(LinearLayoutManager linearLayoutManager) {
        kotlin.jvm.internal.j.h(linearLayoutManager, "<set-?>");
        this.mLinearLayoutManager = linearLayoutManager;
    }

    public final void Qh(boolean z11) {
        this.needFilter = z11;
    }

    public final void Rh(Long l11) {
        this.scrollToTimeInMillis = l11;
    }

    public final void Sh(boolean z11) {
        this.isUserDrag = z11;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f51077s.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f51077s;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_sensor_events_log;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        String deviceRegion = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceRegion() : null;
        if (deviceRegion == null) {
            deviceRegion = "";
        }
        this.mDeviceRegion = deviceRegion;
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("nickname") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.nickName = stringExtra;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra(FirebaseAnalytics.Param.LOCATION) : null;
        this.location = stringExtra2 != null ? stringExtra2 : "";
        this.isLocal = Ch().getIsNoCloud();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(kotlin.jvm.internal.j.c(this.nickName, "") ? getString(R.string.sensor_event_log) : this.nickName);
        Oh(new HubEventLogAdapter(this, new ArrayList()));
        getMBinding().f29682a.setVisibility(kotlin.jvm.internal.j.c(this.location, "") ? 8 : 0);
        getMBinding().f29687f.setText(this.location);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.color_F5F7FA));
        getMBinding().getRoot().findViewById(R.id.toolbar).setBackgroundColor(ContextCompat.getColor(this, R.color.color_F5F7FA));
        RecyclerView recyclerView = getMBinding().f29684c;
        HubEventLogAdapter hubEventLogAdapterAh = Ah();
        hubEventLogAdapterAh.M(this);
        recyclerView.setAdapter(hubEventLogAdapterAh);
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        kotlin.jvm.internal.j.f(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.j.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        Ph((LinearLayoutManager) layoutManager);
        recyclerView.addItemDecoration(new SensorTriggerLogDecoration());
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tplink.iot.view.iothub.HubEventLogActivity$initView$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i11) {
                kotlin.jvm.internal.j.h(recyclerView2, "recyclerView");
                if (i11 == 0) {
                    this.f51079a.Sh(false);
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    this.f51079a.Sh(true);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i11, int i12) {
                kotlin.jvm.internal.j.h(recyclerView2, "recyclerView");
                if (this.f51079a.getIsUserDrag()) {
                    this.f51079a.Mh(recyclerView2);
                }
            }
        });
        TPSmartRefreshLayout tPSmartRefreshLayout = getMBinding().f29683b;
        SmartRefreshHeader smartRefreshHeader = new SmartRefreshHeader(this);
        smartRefreshHeader.setShowPullDownView(false);
        tPSmartRefreshLayout.R(smartRefreshHeader);
        tPSmartRefreshLayout.P(new SmartRefreshFooter(this));
        tPSmartRefreshLayout.H(true);
        tPSmartRefreshLayout.F(true);
        tPSmartRefreshLayout.G(true);
        tPSmartRefreshLayout.O(new a7.g() { // from class: com.tplink.iot.view.iothub.u
            @Override // a7.g
            public final void c(x6.f fVar) {
                HubEventLogActivity.Gh(this.f51115a, fVar);
            }
        });
        tPSmartRefreshLayout.M(new a7.e() { // from class: com.tplink.iot.view.iothub.v
            @Override // a7.e
            public final void n(x6.f fVar) {
                HubEventLogActivity.Hh(this.f51116a, fVar);
            }
        });
        EventsLogCalendarView eventsLogCalendarView = getMBinding().f29685d;
        eventsLogCalendarView.setTimeZone(this.mDeviceRegion);
        eventsLogCalendarView.setOnDateSelectListener(new b());
        Eh();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        Ch().H();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem;
        getMenuInflater().inflate(R.menu.common_filter, menu);
        int i11 = com.tplink.libbaseui.base.core.m.i() ? R.drawable.selector_filter_black_green : R.drawable.selector_filter_black_blue;
        if (menu != null && (menuItemFindItem = menu.findItem(R.id.common_filter)) != null) {
            menuItemFindItem.setIcon(i11);
        }
        Toolbar toolBar = (Toolbar) getMBinding().getRoot().findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(toolBar, "toolBar");
        Iterator<View> it = ViewGroupKt.getChildren(toolBar).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            if (next instanceof ActionMenuView) {
                this.filterItemView = (ActionMenuView) next;
                Eh();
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
            Ch().f0(this.needFilter);
            Lh();
            Kh(this.needFilter);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.mIsLogLoaded) {
            return;
        }
        this.mIsLogLoaded = true;
        getMBinding().f29683b.j();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataG = Ch().G();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.view.iothub.HubEventLogActivity.subscribeToViewModel.1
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
                if (baseALIoTDevice != null) {
                    HubEventLogAdapter hubEventLogAdapterAh = HubEventLogActivity.this.Ah();
                    String deviceRegion = baseALIoTDevice.getDeviceRegion();
                    kotlin.jvm.internal.j.g(deviceRegion, "it.deviceRegion");
                    hubEventLogAdapterAh.K(deviceRegion);
                }
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubEventLogActivity.Vh(lVar, obj);
            }
        });
        Ch().I().observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubEventLogActivity.Wh(this.f51109a, (List) obj);
            }
        });
        Ch().K().observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubEventLogActivity.Xh(this.f51110a, (p20.a) obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataJ = Ch().J();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.iothub.HubEventLogActivity.subscribeToViewModel.4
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
                HubEventLogActivity hubEventLogActivity = HubEventLogActivity.this;
                if (boolA.booleanValue()) {
                    TextView textView = HubEventLogActivity.ph(hubEventLogActivity).f29686e;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvFilterTip");
                    textView.setVisibility(hubEventLogActivity.getNeedFilter() ? 0 : 8);
                    ActionMenuView filterItemView = hubEventLogActivity.getFilterItemView();
                    if (filterItemView != null) {
                        filterItemView.setSelected(hubEventLogActivity.getNeedFilter());
                    }
                    w10.c.D0(hubEventLogActivity.getMDeviceIdMD5(), hubEventLogActivity.getNeedFilter());
                    hubEventLogActivity.wh();
                    r0.a(HubEventLogActivity.ph(hubEventLogActivity).f29684c, 0);
                    HubEventLogActivity.ph(hubEventLogActivity).f29685d.l(System.currentTimeMillis(), false);
                    return;
                }
                hubEventLogActivity.Qh(!hubEventLogActivity.getNeedFilter());
                ActionMenuView filterItemView2 = hubEventLogActivity.getFilterItemView();
                if (filterItemView2 != null) {
                    filterItemView2.setSelected(hubEventLogActivity.getNeedFilter());
                }
                TextView textView2 = HubEventLogActivity.ph(hubEventLogActivity).f29686e;
                kotlin.jvm.internal.j.g(textView2, "mBinding.tvFilterTip");
                textView2.setVisibility(hubEventLogActivity.getNeedFilter() ? 0 : 8);
                hubEventLogActivity.Ch().f0(hubEventLogActivity.getNeedFilter());
                TextView textView3 = HubEventLogActivity.ph(hubEventLogActivity).f29686e;
                kotlin.jvm.internal.j.g(textView3, "mBinding.tvFilterTip");
                textView3.setVisibility(hubEventLogActivity.getNeedFilter() ? 0 : 8);
                hubEventLogActivity.vh();
            }
        };
        mutableLiveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubEventLogActivity.Th(lVar2, obj);
            }
        });
        MutableLiveData<Long> mutableLiveDataM = Ch().M();
        final yf0.l<Long, pf0.j> lVar3 = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.view.iothub.HubEventLogActivity.subscribeToViewModel.5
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
                int iC = HubEventLogActivity.this.Ah().C(l11.longValue());
                if (iC != HubEventLogActivity.this.Ah().getItemCount() - 1) {
                    HubEventLogActivity.this.Nh(iC);
                } else {
                    HubEventLogActivity.this.Rh(l11);
                }
            }
        };
        mutableLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubEventLogActivity.Uh(lVar3, obj);
            }
        });
        Ch().O();
    }

    @Override // mq.a
    public String w1(String smartId) {
        SmartInfo smartInfoF = Ch().F(smartId);
        if (smartInfoF != null) {
            return smartInfoF.getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: zh, reason: from getter */
    public final ActionMenuView getFilterItemView() {
        return this.filterItemView;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}

package com.tplink.iot.dailysummary.view;

import android.app.Activity;
import android.content.Intent;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.adapter.SummaryHomeAdapter;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import com.tplink.iot.dailysummary.widget.SummaryDeleteDialogFragment;
import com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment;
import com.tplink.iot.dailysummary.widget.SummaryGuidanceBottomFragment;
import com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment;
import com.tplink.iot.dailysummary.widget.SummarySettingDialogFragment;
import com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment;
import com.tplink.iot.databinding.ActivityDailySummaryBinding;
import com.tplink.iot.view.feedback.FeedBackWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import eq.SummaryItem;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DailySummaryActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001@B\u0007¢\u0006\u0004\b=\u0010>J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0014J\b\u0010\u001a\u001a\u00020\u0004H\u0014J\b\u0010\u001b\u001a\u00020\u0004H\u0014J\u001a\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0007H\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\u0004H\u0016J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\nR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/tplink/iot/dailysummary/view/DailySummaryActivity;", "Lcom/tplink/iot/dailysummary/view/BaseSummaryActivity;", "Lcom/tplink/iot/dailysummary/viewmodel/DailySummaryViewModel;", "Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment$b;", "Lpf0/j;", "ji", "ni", "", "show", "pi", "", "position", "ki", "Lh", "ii", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;", "expiredStatus", "qi", "Mh", "viewModel", "hi", "initDataBinding", "initView", "hh", "ih", "onStart", "onStop", "onDestroy", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", CurrentSmartMode.AUTO_MODE, "a5", "notify", "s4", "ud", "l2", "oi", "Landroid/view/View;", "view", "li", "Lcom/tplink/iot/dailysummary/view/adapter/SummaryHomeAdapter;", "e", "Lcom/tplink/iot/dailysummary/view/adapter/SummaryHomeAdapter;", "mAdapter", "f", "Z", "mShowSummarySetting", "Lcom/tplink/iot/databinding/ActivityDailySummaryBinding;", "g", "Lcom/tplink/iot/databinding/ActivityDailySummaryBinding;", "mBinding", "Lcom/tplink/libbaseui/base/widget/refreshlayout/TPSmartRefreshLayout;", "i", "Lcom/tplink/libbaseui/base/widget/refreshlayout/TPSmartRefreshLayout;", "mRefreshLayout", "Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment;", "k", "Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment;", "mSettingsBottomFragment", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DailySummaryActivity extends BaseSummaryActivity<DailySummaryViewModel> implements SummarySettingsBottomFragment.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SummaryHomeAdapter mAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mShowSummarySetting;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ActivityDailySummaryBinding mBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TPSmartRefreshLayout mRefreshLayout;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SummarySettingsBottomFragment mSettingsBottomFragment;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f24959o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.dailysummary.view.DailySummaryActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DailySummaryActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/dailysummary/view/DailySummaryActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "alCameraDevice", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, ALCameraDevice aLCameraDevice) {
            CameraBasicInfo cameraBasicInfoM93clone;
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) DailySummaryActivity.class);
            if (aLCameraDevice != null) {
                ALCameraDevice aLCameraDevice2 = new ALCameraDevice();
                CameraBasicInfo cameraBasicInfo = aLCameraDevice.getCameraBasicInfo();
                if (cameraBasicInfo != null && (cameraBasicInfoM93clone = cameraBasicInfo.m93clone()) != null) {
                    cameraBasicInfoM93clone.setCameraComponent(null);
                    cameraBasicInfoM93clone.setCameraHubSirenStatus(null);
                    aLCameraDevice2.setCameraBasicInfo(cameraBasicInfoM93clone);
                }
                aLCameraDevice2.setCloudIoTDevice(aLCameraDevice.getCloudCameraDevice());
                if (intent.putExtra("cloud_video_device", aLCameraDevice2) != null) {
                    activity.startActivity(intent);
                    SummaryManager.f24937a.i();
                    return;
                }
            }
            com.tplink.libbaseui.base.utils.f0.A(activity, R.string.operation_failed_try_again);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DailySummaryActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/dailysummary/view/DailySummaryActivity$b", "Lcom/tplink/iot/dailysummary/widget/SummarySettingDialogFragment$b;", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SummarySettingDialogFragment.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SummarySettingDialogFragment f24960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DailySummaryActivity f24961b;

        b(SummarySettingDialogFragment summarySettingDialogFragment, DailySummaryActivity dailySummaryActivity) {
            this.f24960a = summarySettingDialogFragment;
            this.f24961b = dailySummaryActivity;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummarySettingDialogFragment.b
        public void a() {
            this.f24960a.dismiss();
            com.tplink.libbaseui.base.utils.f0.w(this.f24961b);
            this.f24961b.gh().m2();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummarySettingDialogFragment.b
        public void b() {
            this.f24960a.dismiss();
        }
    }

    /* JADX INFO: compiled from: DailySummaryActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/dailysummary/view/DailySummaryActivity$c", "Lcom/tplink/iot/dailysummary/widget/SummaryDeleteDialogFragment$b;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SummaryDeleteDialogFragment.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SummaryDeleteDialogFragment f24962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DailySummaryActivity f24963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24964c;

        c(SummaryDeleteDialogFragment summaryDeleteDialogFragment, DailySummaryActivity dailySummaryActivity, int i11) {
            this.f24962a = summaryDeleteDialogFragment;
            this.f24963b = dailySummaryActivity;
            this.f24964c = i11;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryDeleteDialogFragment.b
        public void a() {
            this.f24962a.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryDeleteDialogFragment.b
        public void b() {
            this.f24962a.dismiss();
            this.f24963b.gh().T1(this.f24964c);
        }
    }

    /* JADX INFO: compiled from: DailySummaryActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/dailysummary/view/DailySummaryActivity$d", "Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment$b;", "Lpf0/j;", "a", "b", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SummaryRetryCreateDialogFragment.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SummaryRetryCreateDialogFragment f24967c;

        d(int i11, SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment) {
            this.f24966b = i11;
            this.f24967c = summaryRetryCreateDialogFragment;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void a() {
            DailySummaryActivity.this.gh().o0(this.f24966b, 1);
            this.f24967c.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void b() {
            Intent intent = new Intent();
            DailySummaryActivity dailySummaryActivity = DailySummaryActivity.this;
            SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment = this.f24967c;
            intent.setClass(dailySummaryActivity, FeedBackWebActivity.class);
            intent.putExtra("feed_back_faq_params", kt.d.d(summaryRetryCreateDialogFragment.requireContext()));
            this.f24967c.startActivity(intent);
            this.f24967c.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void cancel() {
            this.f24967c.dismiss();
        }
    }

    /* JADX INFO: compiled from: DailySummaryActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/dailysummary/view/DailySummaryActivity$e", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$b;", "Lpf0/j;", AbstractAuthentication.cancel, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements SummaryExpiredDialogFragment.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SummaryExpiredDialogFragment f24968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DailySummaryActivity f24969b;

        e(SummaryExpiredDialogFragment summaryExpiredDialogFragment, DailySummaryActivity dailySummaryActivity) {
            this.f24968a = summaryExpiredDialogFragment;
            this.f24969b = dailySummaryActivity;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment.b
        public void a() {
            this.f24968a.dismiss();
            this.f24969b.gh().j1();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment.b
        public void cancel() {
            this.f24968a.dismiss();
        }
    }

    public DailySummaryActivity() {
        super(DailySummaryViewModel.class);
    }

    private final void Lh() {
        TPSmartRefreshLayout tPSmartRefreshLayout = this.mRefreshLayout;
        if (tPSmartRefreshLayout == null) {
            kotlin.jvm.internal.j.y("mRefreshLayout");
            tPSmartRefreshLayout = null;
        }
        tPSmartRefreshLayout.j();
    }

    private final void Mh() {
        SummaryHistoryActivity.INSTANCE.a(this, fh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SummaryItem value = this$0.gh().d2().getValue();
        if (value != null) {
            SummaryPlayActivity.INSTANCE.a(this$0, value.getDate(), this$0.fh());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().o0(0, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().o0(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SummaryItem value = this$0.gh().d2().getValue();
        boolean z11 = false;
        if (value != null && value.getStatus() == -3) {
            z11 = true;
        }
        if (z11) {
            this$0.gh().p0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Rh(DailySummaryActivity this$0, View it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SummaryItem value = this$0.gh().d2().getValue();
        Integer numValueOf = value != null ? Integer.valueOf(value.getStatus()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return false;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return false;
        }
        kotlin.jvm.internal.j.g(it, "it");
        this$0.li(it, 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ni();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oi(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().o2(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(DailySummaryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Mh();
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
    public static final void bi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(DailySummaryActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.ii();
    }

    private final void ii() {
        gh().i2();
    }

    private final void ji() {
        ALCameraDevice cameraDevice = gh().getCameraDevice();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int iA = displayMetrics.widthPixels - z70.t.a(this, 24.0f);
        int i11 = DeviceModel.fromValue(cameraDevice.getModel()) == DeviceModel.CAMERA_DOORBELL_D230 ? (displayMetrics.widthPixels / 4) * 3 : (displayMetrics.widthPixels / 16) * 9;
        ActivityDailySummaryBinding activityDailySummaryBinding = this.mBinding;
        ActivityDailySummaryBinding activityDailySummaryBinding2 = null;
        if (activityDailySummaryBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityDailySummaryBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityDailySummaryBinding.f26288w.getLayoutParams();
        ActivityDailySummaryBinding activityDailySummaryBinding3 = this.mBinding;
        if (activityDailySummaryBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityDailySummaryBinding2 = activityDailySummaryBinding3;
        }
        ViewGroup.LayoutParams layoutParams2 = activityDailySummaryBinding2.f26283p.getLayoutParams();
        layoutParams.width = iA;
        layoutParams.height = i11;
        layoutParams2.width = iA;
        layoutParams2.height = i11;
    }

    private final void ki(int i11) {
        SummaryDeleteDialogFragment summaryDeleteDialogFragment = new SummaryDeleteDialogFragment(1);
        summaryDeleteDialogFragment.Jc(new c(summaryDeleteDialogFragment, this, i11));
        summaryDeleteDialogFragment.show(getSupportFragmentManager(), "SummaryDeleteDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mi(DailySummaryActivity this$0, int i11, View view, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ki(i11);
    }

    private final void ni() {
        SummaryGuidanceBottomFragment summaryGuidanceBottomFragmentA = SummaryGuidanceBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        summaryGuidanceBottomFragmentA.Zc(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pi(boolean z11) {
        if (!z11) {
            SummarySettingsBottomFragment summarySettingsBottomFragment = this.mSettingsBottomFragment;
            if (summarySettingsBottomFragment != null) {
                summarySettingsBottomFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        SummarySettingsBottomFragment summarySettingsBottomFragmentA = SummarySettingsBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        summarySettingsBottomFragmentA.qd(supportFragmentManager, gh().M0().getValue(), this);
        this.mSettingsBottomFragment = summarySettingsBottomFragmentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qi(SummaryExpiredDialogFragment.ExpiredStatus expiredStatus) {
        SummaryExpiredDialogFragment summaryExpiredDialogFragment = new SummaryExpiredDialogFragment(expiredStatus);
        summaryExpiredDialogFragment.Jc(new e(summaryExpiredDialogFragment, this));
        summaryExpiredDialogFragment.show(getSupportFragmentManager(), "SummaryDeleteDialogFragment");
    }

    @Override // com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment.b
    public void a5(boolean z11) {
        gh().P1(z11);
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void hh() {
        ActivityDailySummaryBinding activityDailySummaryBinding = this.mBinding;
        if (activityDailySummaryBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityDailySummaryBinding = null;
        }
        activityDailySummaryBinding.f26274b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Th(this.f25095a, view);
            }
        });
        activityDailySummaryBinding.f26276d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Uh(this.f25099a, view);
            }
        });
        activityDailySummaryBinding.f26280i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Vh(this.f25103a, view);
            }
        });
        activityDailySummaryBinding.f26278f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Wh(this.f25107a, view);
            }
        });
        activityDailySummaryBinding.f26277e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Nh(this.f25111a, view);
            }
        });
        activityDailySummaryBinding.f26275c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Oh(this.f25116a, view);
            }
        });
        activityDailySummaryBinding.f26273a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Ph(this.f25120a, view);
            }
        });
        activityDailySummaryBinding.f26281k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Qh(this.f25124a, view);
            }
        });
        activityDailySummaryBinding.f26281k.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.dailysummary.view.j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return DailySummaryActivity.Rh(this.f25128a, view);
            }
        });
        activityDailySummaryBinding.f26279g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailySummaryActivity.Sh(this.f25133a, view);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    /* JADX INFO: renamed from: hi, reason: merged with bridge method [inline-methods] */
    public void jh(DailySummaryViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void ih() {
        DailySummaryViewModel dailySummaryViewModelGh = gh();
        MutableLiveData<Boolean> mutableLiveDataT0 = dailySummaryViewModelGh.T0();
        final DailySummaryActivity$initSubscribe$1$1 dailySummaryActivity$initSubscribe$1$1 = new DailySummaryActivity$initSubscribe$1$1(this);
        mutableLiveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.Xh(dailySummaryActivity$initSubscribe$1$1, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataA2 = dailySummaryViewModelGh.a2();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                DailySummaryActivity dailySummaryActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                dailySummaryActivity.mShowSummarySetting = it.booleanValue();
                this.this$0.pi(it.booleanValue());
            }
        };
        mutableLiveDataA2.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.Yh(lVar, obj);
            }
        });
        MutableLiveData<eq.c> mutableLiveDataM0 = dailySummaryViewModelGh.M0();
        final yf0.l<eq.c, pf0.j> lVar2 = new yf0.l<eq.c, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(eq.c cVar) {
                invoke2(cVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(eq.c cVar) {
                SummarySettingsBottomFragment summarySettingsBottomFragment;
                if (cVar == null || (summarySettingsBottomFragment = this.this$0.mSettingsBottomFragment) == null) {
                    return;
                }
                summarySettingsBottomFragment.rd(cVar);
            }
        };
        mutableLiveDataM0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.Zh(lVar2, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataV0 = dailySummaryViewModelGh.v0();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    DailySummaryActivity dailySummaryActivity = this.this$0;
                    String string = dailySummaryActivity.getString(R.string.daily_summary_create_successfully_hint);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.daily…create_successfully_hint)");
                    com.tplink.iot.dailysummary.util.a.c(dailySummaryActivity, string, true);
                }
            }
        };
        mutableLiveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.ai(lVar3, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataV02 = dailySummaryViewModelGh.V0();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.w(this.this$0);
                } else if (com.tplink.libbaseui.base.utils.f0.o()) {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        mutableLiveDataV02.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.bi(lVar4, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataU0 = dailySummaryViewModelGh.U0();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    DailySummaryActivity dailySummaryActivity = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.C(dailySummaryActivity, dailySummaryActivity.getString(R.string.home_network_unstable));
                }
            }
        };
        mutableLiveDataU0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.ci(lVar5, obj);
            }
        });
        MutableLiveData<SummaryExpiredDialogFragment.ExpiredStatus> mutableLiveDataY0 = dailySummaryViewModelGh.y0();
        final yf0.l<SummaryExpiredDialogFragment.ExpiredStatus, pf0.j> lVar6 = new yf0.l<SummaryExpiredDialogFragment.ExpiredStatus, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryExpiredDialogFragment.ExpiredStatus expiredStatus) {
                invoke2(expiredStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryExpiredDialogFragment.ExpiredStatus it) {
                DailySummaryActivity dailySummaryActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                dailySummaryActivity.qi(it);
            }
        };
        mutableLiveDataY0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.di(lVar6, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataN0 = dailySummaryViewModelGh.N0();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    DailySummaryActivity dailySummaryActivity = this.this$0;
                    String string = dailySummaryActivity.getString(R.string.daily_summary_open_auto_create_successfully_hint);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.daily…create_successfully_hint)");
                    com.tplink.iot.dailysummary.util.a.c(dailySummaryActivity, string, true);
                }
            }
        };
        mutableLiveDataN0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.ei(lVar7, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataC2 = dailySummaryViewModelGh.c2();
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.DailySummaryActivity$initSubscribe$1$9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                SummarySettingsBottomFragment summarySettingsBottomFragment = this.this$0.mSettingsBottomFragment;
                if (summarySettingsBottomFragment != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    summarySettingsBottomFragment.gd(it.booleanValue());
                }
            }
        };
        mutableLiveDataC2.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailySummaryActivity.fi(lVar8, obj);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_daily_summary);
        ActivityDailySummaryBinding activityDailySummaryBinding = (ActivityDailySummaryBinding) contentView;
        activityDailySummaryBinding.d(gh());
        activityDailySummaryBinding.setLifecycleOwner(this);
        TPSmartRefreshLayout refreshLayoutSummaryHome = activityDailySummaryBinding.f26290y;
        kotlin.jvm.internal.j.g(refreshLayoutSummaryHome, "refreshLayoutSummaryHome");
        this.mRefreshLayout = refreshLayoutSummaryHome;
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityD…youtSummaryHome\n        }");
        this.mBinding = activityDailySummaryBinding;
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initView() {
        this.mAdapter = new SummaryHomeAdapter(this, gh());
        ActivityDailySummaryBinding activityDailySummaryBinding = this.mBinding;
        TPSmartRefreshLayout tPSmartRefreshLayout = null;
        if (activityDailySummaryBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityDailySummaryBinding = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(this, activityDailySummaryBinding.f26291z);
        RecyclerView recyclerView = activityDailySummaryBinding.f26289x;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        SummaryHomeAdapter summaryHomeAdapter = this.mAdapter;
        if (summaryHomeAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            summaryHomeAdapter = null;
        }
        recyclerView.setAdapter(summaryHomeAdapter);
        TPSmartRefreshLayout tPSmartRefreshLayout2 = this.mRefreshLayout;
        if (tPSmartRefreshLayout2 == null) {
            kotlin.jvm.internal.j.y("mRefreshLayout");
        } else {
            tPSmartRefreshLayout = tPSmartRefreshLayout2;
        }
        tPSmartRefreshLayout.R(new SmartRefreshHeader(this));
        tPSmartRefreshLayout.H(true);
        tPSmartRefreshLayout.O(new a7.g() { // from class: com.tplink.iot.dailysummary.view.u
            @Override // a7.g
            public final void c(x6.f fVar) {
                DailySummaryActivity.gi(this.f25180a, fVar);
            }
        });
        ji();
        Lh();
    }

    @Override // com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment.b
    public void l2() {
        SummarySettingDialogFragment summarySettingDialogFragment = new SummarySettingDialogFragment();
        summarySettingDialogFragment.Jc(new b(summarySettingDialogFragment, this));
        summarySettingDialogFragment.show(getSupportFragmentManager(), "SummarySettingDialogFragment");
    }

    public final void li(View view, final int i11) {
        kotlin.jvm.internal.j.h(view, "view");
        String string = getString(R.string.common_delete);
        kotlin.jvm.internal.j.g(string, "getString(R.string.common_delete)");
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.g(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        com.tplink.iot.Utils.c1 c1Var = new com.tplink.iot.Utils.c1(this, kotlin.collections.q.d(upperCase));
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(ContextCompat.getColor(this, R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: com.tplink.iot.dailysummary.view.m
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                DailySummaryActivity.mi(this.f25142a, i11, view2, i12);
            }
        });
        c1Var.j(view);
    }

    public final void oi(int i11) {
        SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment = new SummaryRetryCreateDialogFragment();
        summaryRetryCreateDialogFragment.Jc(new d(i11, summaryRetryCreateDialogFragment));
        summaryRetryCreateDialogFragment.setCancelable(false);
        summaryRetryCreateDialogFragment.show(getSupportFragmentManager(), "SummaryRetryCreateDialogFragment");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        gh().p1();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            if (this.mShowSummarySetting) {
                gh().o2(false);
            } else {
                finish();
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (w10.c.X()) {
            ni();
        }
        w10.c.k0();
        if (SummaryManager.f24937a.b() && gh().w0().getValue() != null) {
            Lh();
        }
        gh().v1();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        gh().A1();
    }

    @Override // com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment.b
    public void s4(boolean z11) {
        gh().Q1(z11);
    }

    @Override // com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment.b
    public void ud() {
        gh().o2(false);
    }
}

package com.tplink.iot.dailysummary.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.adapter.SummaryHistoryAdapter;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.iot.dailysummary.widget.SummaryDeleteDialogFragment;
import com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment;
import com.tplink.iot.databinding.ActivitySummaryHistoryBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SummaryHistoryActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0017J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\b\u0010\u0019\u001a\u00020\u0003H\u0014J\b\u0010\u001a\u001a\u00020\u0003H\u0014J\u001a\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u000e\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0005R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/iot/dailysummary/view/SummaryHistoryActivity;", "Lcom/tplink/iot/dailysummary/view/BaseSummaryActivity;", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryHistoryViewModel;", "Lpf0/j;", "zh", "", "loadMore", "Nh", "Qh", "", "deleteNum", "Oh", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;", "expiredStatus", "Ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "viewModel", "Mh", "initDataBinding", "initView", "hh", "ih", "onStart", "onStop", "onDestroy", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "edit", "Ah", "Lcom/tplink/iot/databinding/ActivitySummaryHistoryBinding;", "e", "Lcom/tplink/iot/databinding/ActivitySummaryHistoryBinding;", "mBinding", "Lcom/tplink/libbaseui/base/widget/refreshlayout/TPSmartRefreshLayout;", "f", "Lcom/tplink/libbaseui/base/widget/refreshlayout/TPSmartRefreshLayout;", "mRefreshLayout", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryHistoryActivity extends BaseSummaryActivity<SummaryHistoryViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActivitySummaryHistoryBinding mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TPSmartRefreshLayout mRefreshLayout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f24994g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SummaryHistoryActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/dailysummary/view/SummaryHistoryActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "alCameraDevice", "Lpf0/j;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, ALCameraDevice alCameraDevice) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(alCameraDevice, "alCameraDevice");
            Intent intent = new Intent(activity, (Class<?>) SummaryHistoryActivity.class);
            intent.putExtra("cloud_video_device", alCameraDevice);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SummaryHistoryActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/dailysummary/view/SummaryHistoryActivity$c", "Lcom/tplink/iot/dailysummary/widget/SummaryDeleteDialogFragment$b;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SummaryDeleteDialogFragment.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SummaryDeleteDialogFragment f24996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SummaryHistoryActivity f24997b;

        c(SummaryDeleteDialogFragment summaryDeleteDialogFragment, SummaryHistoryActivity summaryHistoryActivity) {
            this.f24996a = summaryDeleteDialogFragment;
            this.f24997b = summaryHistoryActivity;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryDeleteDialogFragment.b
        public void a() {
            this.f24996a.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryDeleteDialogFragment.b
        public void b() {
            this.f24996a.dismiss();
            this.f24997b.gh().J1();
        }
    }

    /* JADX INFO: compiled from: SummaryHistoryActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/dailysummary/view/SummaryHistoryActivity$d", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$b;", "Lpf0/j;", AbstractAuthentication.cancel, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SummaryExpiredDialogFragment.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SummaryExpiredDialogFragment f24998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SummaryHistoryActivity f24999b;

        d(SummaryExpiredDialogFragment summaryExpiredDialogFragment, SummaryHistoryActivity summaryHistoryActivity) {
            this.f24998a = summaryExpiredDialogFragment;
            this.f24999b = summaryHistoryActivity;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment.b
        public void a() {
            this.f24998a.dismiss();
            this.f24999b.gh().j1();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment.b
        public void cancel() {
            this.f24998a.dismiss();
        }
    }

    public SummaryHistoryActivity() {
        super(SummaryHistoryViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(SummaryHistoryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(SummaryHistoryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ah(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(SummaryHistoryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ah(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(SummaryHistoryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer value = this$0.gh().Q1().getValue();
        if (value != null) {
            this$0.Oh(value.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(SummaryHistoryActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh(boolean z11) {
        if (z11) {
            return;
        }
        gh().S1();
    }

    private final void Oh(int i11) {
        SummaryDeleteDialogFragment summaryDeleteDialogFragment = new SummaryDeleteDialogFragment(i11);
        summaryDeleteDialogFragment.Jc(new c(summaryDeleteDialogFragment, this));
        summaryDeleteDialogFragment.show(getSupportFragmentManager(), "SummaryDeleteDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ph(SummaryExpiredDialogFragment.ExpiredStatus expiredStatus) {
        SummaryExpiredDialogFragment summaryExpiredDialogFragment = new SummaryExpiredDialogFragment(expiredStatus);
        summaryExpiredDialogFragment.Jc(new d(summaryExpiredDialogFragment, this));
        summaryExpiredDialogFragment.show(getSupportFragmentManager(), "SummaryDeleteDialogFragment");
    }

    private final void Qh() {
        gh().H1();
    }

    private final void zh() {
        TPSmartRefreshLayout tPSmartRefreshLayout = this.mRefreshLayout;
        if (tPSmartRefreshLayout == null) {
            kotlin.jvm.internal.j.y("mRefreshLayout");
            tPSmartRefreshLayout = null;
        }
        tPSmartRefreshLayout.j();
    }

    public final void Ah(boolean z11) {
        gh().G1(z11);
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    /* JADX INFO: renamed from: Mh, reason: merged with bridge method [inline-methods] */
    public void jh(SummaryHistoryViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void hh() {
        ActivitySummaryHistoryBinding activitySummaryHistoryBinding = this.mBinding;
        if (activitySummaryHistoryBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activitySummaryHistoryBinding = null;
        }
        activitySummaryHistoryBinding.f29920e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryActivity.Bh(this.f25194a, view);
            }
        });
        activitySummaryHistoryBinding.f29917b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryActivity.Ch(this.f25198a, view);
            }
        });
        activitySummaryHistoryBinding.f29918c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryActivity.Dh(this.f25202a, view);
            }
        });
        activitySummaryHistoryBinding.f29916a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryActivity.Eh(this.f25205a, view);
            }
        });
        activitySummaryHistoryBinding.f29919d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryActivity.Fh(this.f25162a, view);
            }
        });
        activitySummaryHistoryBinding.f29923i.N(new b());
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void ih() {
        SummaryHistoryViewModel summaryHistoryViewModelGh = gh();
        MutableLiveData<Boolean> mutableLiveDataT0 = summaryHistoryViewModelGh.T0();
        final SummaryHistoryActivity$initSubscribe$1$1 summaryHistoryActivity$initSubscribe$1$1 = new SummaryHistoryActivity$initSubscribe$1$1(this);
        mutableLiveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity.Gh(summaryHistoryActivity$initSubscribe$1$1, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataV0 = summaryHistoryViewModelGh.v0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$initSubscribe$1$2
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
                    SummaryHistoryActivity summaryHistoryActivity = this.this$0;
                    String string = summaryHistoryActivity.getString(R.string.daily_summary_create_successfully_hint);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.daily…create_successfully_hint)");
                    com.tplink.iot.dailysummary.util.a.c(summaryHistoryActivity, string, true);
                }
            }
        };
        mutableLiveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity.Hh(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataM1 = summaryHistoryViewModelGh.M1();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$initSubscribe$1$3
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
                TPSmartRefreshLayout tPSmartRefreshLayout = this.this$0.mRefreshLayout;
                if (tPSmartRefreshLayout == null) {
                    kotlin.jvm.internal.j.y("mRefreshLayout");
                    tPSmartRefreshLayout = null;
                }
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue() && tPSmartRefreshLayout.A()) {
                    tPSmartRefreshLayout.r();
                }
                if (it.booleanValue() && tPSmartRefreshLayout.z()) {
                    tPSmartRefreshLayout.m();
                }
                tPSmartRefreshLayout.H(!it.booleanValue());
            }
        };
        mutableLiveDataM1.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity.Ih(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataN1 = summaryHistoryViewModelGh.N1();
        final SummaryHistoryActivity$initSubscribe$1$4 summaryHistoryActivity$initSubscribe$1$4 = new SummaryHistoryActivity$initSubscribe$1$4(this, summaryHistoryViewModelGh);
        liveDataN1.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity.Jh(summaryHistoryActivity$initSubscribe$1$4, obj);
            }
        });
        MutableLiveData<SummaryExpiredDialogFragment.ExpiredStatus> mutableLiveDataY0 = summaryHistoryViewModelGh.y0();
        final yf0.l<SummaryExpiredDialogFragment.ExpiredStatus, pf0.j> lVar3 = new yf0.l<SummaryExpiredDialogFragment.ExpiredStatus, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$initSubscribe$1$5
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
                SummaryHistoryActivity summaryHistoryActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                summaryHistoryActivity.Ph(it);
            }
        };
        mutableLiveDataY0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity.Kh(lVar3, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataN0 = summaryHistoryViewModelGh.N0();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$initSubscribe$1$6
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
                    SummaryHistoryActivity summaryHistoryActivity = this.this$0;
                    String string = summaryHistoryActivity.getString(R.string.daily_summary_open_auto_create_successfully_hint);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.daily…create_successfully_hint)");
                    com.tplink.iot.dailysummary.util.a.c(summaryHistoryActivity, string, true);
                }
            }
        };
        mutableLiveDataN0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity.Lh(lVar4, obj);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_summary_history);
        ActivitySummaryHistoryBinding activitySummaryHistoryBinding = (ActivitySummaryHistoryBinding) contentView;
        activitySummaryHistoryBinding.d(gh());
        activitySummaryHistoryBinding.setLifecycleOwner(this);
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityS…HistoryActivity\n        }");
        this.mBinding = activitySummaryHistoryBinding;
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    @SuppressLint({"StringFormatInvalid"})
    public void initView() {
        ActivitySummaryHistoryBinding activitySummaryHistoryBinding = this.mBinding;
        TPSmartRefreshLayout tPSmartRefreshLayout = null;
        if (activitySummaryHistoryBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activitySummaryHistoryBinding = null;
        }
        RecyclerView recyclerView = activitySummaryHistoryBinding.f29922g;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new SummaryHistoryAdapter(this, gh()));
        recyclerView.setNestedScrollingEnabled(false);
        TPSmartRefreshLayout refreshLayoutSummaryHistory = activitySummaryHistoryBinding.f29923i;
        kotlin.jvm.internal.j.g(refreshLayoutSummaryHistory, "refreshLayoutSummaryHistory");
        this.mRefreshLayout = refreshLayoutSummaryHistory;
        activitySummaryHistoryBinding.f29928r.setText(getString(R.string.daily_summary_create_tips_info_in_history, 30));
        TPSmartRefreshLayout tPSmartRefreshLayout2 = this.mRefreshLayout;
        if (tPSmartRefreshLayout2 == null) {
            kotlin.jvm.internal.j.y("mRefreshLayout");
        } else {
            tPSmartRefreshLayout = tPSmartRefreshLayout2;
        }
        tPSmartRefreshLayout.R(new SmartRefreshHeader(this));
        tPSmartRefreshLayout.P(new SmartRefreshFooter(this));
        tPSmartRefreshLayout.H(true);
        tPSmartRefreshLayout.F(false);
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        gh().p1();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            if (kotlin.jvm.internal.j.c(gh().M1().getValue(), Boolean.TRUE)) {
                gh().G1(false);
            } else {
                finish();
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (SummaryManager.f24937a.e()) {
            zh();
        }
        gh().v1();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        gh().A1();
    }

    /* JADX INFO: compiled from: SummaryHistoryActivity.kt */
    @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J:\u0010\u0015\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u0016\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u0017\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0016J:\u0010\u001d\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u001e\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u001f\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001a\u0010 \u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\rH\u0016¨\u0006!"}, d2 = {"com/tplink/iot/dailysummary/view/SummaryHistoryActivity$b", "La7/f;", "Lx6/f;", "refreshLayout", "Lpf0/j;", "c", "n", "Lcom/scwang/smart/refresh/layout/constant/RefreshState;", "oldState", "newState", "q", "Lx6/d;", "header", "", "isDragging", "", "percent", "", "offset", "headerHeight", "maxDragHeight", "j", "m", "p", FirebaseAnalytics.Param.SUCCESS, "o", "Lx6/c;", "footer", "footerHeight", "i", "b", "l", "h", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements a7.f {
        b() {
        }

        @Override // a7.g
        public void c(x6.f refreshLayout) {
            kotlin.jvm.internal.j.h(refreshLayout, "refreshLayout");
        }

        @Override // a7.f
        public void m(x6.d dVar, int i11, int i12) {
            SummaryHistoryActivity.this.Nh(false);
        }

        @Override // a7.e
        public void n(x6.f refreshLayout) {
            kotlin.jvm.internal.j.h(refreshLayout, "refreshLayout");
        }

        @Override // a7.h
        public void q(x6.f refreshLayout, RefreshState oldState, RefreshState newState) {
            kotlin.jvm.internal.j.h(refreshLayout, "refreshLayout");
            kotlin.jvm.internal.j.h(oldState, "oldState");
            kotlin.jvm.internal.j.h(newState, "newState");
            SummaryHistoryActivity.this.gh().V1(newState.isDragging || newState.isReleaseToOpening || newState.isOpening || newState.isHeader || newState.isFooter || newState.isFinishing);
        }

        @Override // a7.f
        public void h(x6.c cVar, boolean z11) {
        }

        @Override // a7.f
        public void o(x6.d dVar, boolean z11) {
        }

        @Override // a7.f
        public void b(x6.c cVar, int i11, int i12) {
        }

        @Override // a7.f
        public void l(x6.c cVar, int i11, int i12) {
        }

        @Override // a7.f
        public void p(x6.d dVar, int i11, int i12) {
        }

        @Override // a7.f
        public void i(x6.c cVar, boolean z11, float f11, int i11, int i12, int i13) {
        }

        @Override // a7.f
        public void j(x6.d dVar, boolean z11, float f11, int i11, int i12, int i13) {
        }
    }
}

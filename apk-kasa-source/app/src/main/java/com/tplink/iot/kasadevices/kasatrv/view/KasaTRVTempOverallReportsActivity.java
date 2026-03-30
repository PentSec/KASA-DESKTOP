package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.thing.result.OverallReportsResult;
import com.tplink.iot.cloud.bean.thing.result.RequestParams;
import com.tplink.iot.databinding.ActivityKasaTrvTempOverallReportsBinding;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVTempRecordViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVTempOverallReportsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVTempOverallReportsActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvTempOverallReportsBinding;", "Lpf0/j;", "yh", "xh", "wh", "Lcom/tplink/iot/cloud/bean/thing/result/RequestParams;", "params", "qh", "", "getLayoutId", "initView", "loadData", "onResume", "setupDataBinding", "subscribeToViewModel", "", "", "b", "[Ljava/lang/String;", "monthOfYears", "", "c", "J", "mLastRefreshTime", "d", "I", "mCurrentSelectIndex", "Lcom/tplink/iot/cloud/bean/thing/result/OverallReportsResult;", "e", "Lcom/tplink/iot/cloud/bean/thing/result/OverallReportsResult;", "mOverallReports", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVTempRecordViewModel;", "f", "Lpf0/f;", "ph", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVTempRecordViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVTempOverallReportsActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvTempOverallReportsBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mCurrentSelectIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private OverallReportsResult mOverallReports;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43490g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String[] monthOfYears = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long mLastRefreshTime = System.currentTimeMillis();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVTempRecordViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempOverallReportsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVTempRecordViewModel invoke() {
            KasaTRVTempOverallReportsActivity kasaTRVTempOverallReportsActivity = this.this$0;
            return (TRVTempRecordViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVTempOverallReportsActivity, new IoTViewModelFactory(kasaTRVTempOverallReportsActivity, kasaTRVTempOverallReportsActivity.getMDeviceIdMD5())).get(TRVTempRecordViewModel.class));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(NestedScrollView scrollView) {
        kotlin.jvm.internal.j.h(scrollView, "$scrollView");
        scrollView.fullScroll(BR.longClickListener);
    }

    private final TRVTempRecordViewModel ph() {
        return (TRVTempRecordViewModel) this.mViewModel.getValue();
    }

    private final void qh(RequestParams requestParams) {
        ze0.a aVarU = ph().v(requestParams).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempOverallReportsActivity$getOverallReports$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o8
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVTempOverallReportsActivity.rh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p8
            @Override // df0.a
            public final void run() {
                KasaTRVTempOverallReportsActivity.sh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempOverallReportsActivity$getOverallReports$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q8
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVTempOverallReportsActivity.th(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaTRVTempOverallReportsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(KasaTRVTempOverallReportsActivity this$0, ActivityKasaTrvTempOverallReportsBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        com.tplink.iot.kasadevices.kasatrv.widget.c cVar = new com.tplink.iot.kasadevices.kasatrv.widget.c(this$0);
        cVar.a(this$0.getString(R.string.trv_report_month_desc));
        cVar.showAsDropDown(this_run.f27914f.f38322c, 0, 0);
        f00.g.s(this$0.getMDeviceIdMD5());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void wh() {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempOverallReportsActivity.wh():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void xh() {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempOverallReportsActivity.xh():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void yh() {
        xh();
        wh();
        final NestedScrollView nestedScrollView = ((ActivityKasaTrvTempOverallReportsBinding) getMBinding()).f27909a;
        kotlin.jvm.internal.j.g(nestedScrollView, "mBinding.calendarScrollView");
        nestedScrollView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                KasaTRVTempOverallReportsActivity.zh(nestedScrollView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(final NestedScrollView scrollView) {
        kotlin.jvm.internal.j.h(scrollView, "$scrollView");
        scrollView.post(new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v8
            @Override // java.lang.Runnable
            public final void run() {
                KasaTRVTempOverallReportsActivity.Ah(scrollView);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43490g.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43490g;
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
        return R.layout.activity_kasa_trv_temp_overall_reports;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        final ActivityKasaTrvTempOverallReportsBinding activityKasaTrvTempOverallReportsBinding = (ActivityKasaTrvTempOverallReportsBinding) getMBinding();
        activityKasaTrvTempOverallReportsBinding.f27914f.f38320a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempOverallReportsActivity.uh(this.f44020a, view);
            }
        });
        activityKasaTrvTempOverallReportsBinding.f27914f.f38321b.setText(getString(R.string.trv_report));
        ImageView imageView = activityKasaTrvTempOverallReportsBinding.f27914f.f38322c;
        imageView.setImageDrawable(ContextCompat.getDrawable(this, 2131235345));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempOverallReportsActivity.vh(this.f44081a, activityKasaTrvTempOverallReportsBinding, view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.mLastRefreshTime = System.currentTimeMillis();
        qh(new RequestParams(Integer.valueOf(this.mCurrentSelectIndex), Long.valueOf(this.mLastRefreshTime)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ((ActivityKasaTrvTempOverallReportsBinding) getMBinding()).setVariable(BR.f785vm, ph());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<OverallReportsResult> liveDataW = ph().w();
        final yf0.l<OverallReportsResult, pf0.j> lVar = new yf0.l<OverallReportsResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempOverallReportsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OverallReportsResult overallReportsResult) {
                invoke2(overallReportsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OverallReportsResult overallReportsResult) {
                KasaTRVTempOverallReportsActivity.this.mOverallReports = overallReportsResult;
                KasaTRVTempOverallReportsActivity.this.yh();
            }
        };
        liveDataW.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTempOverallReportsActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
    }
}

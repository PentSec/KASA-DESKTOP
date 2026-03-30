package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.databinding.ActivityKasaTrvSmartControlSelectScheduleModeBinding;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSelectScheduleDayActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectScheduleDayActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSmartControlSelectScheduleModeBinding;", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "info", "Lpf0/j;", "rh", "", RtspHeaders.Values.MODE, "Ah", "", "getLayoutId", "initView", "loadData", "setupDataBinding", "subscribeToViewModel", "b", "Ljava/lang/String;", "tempMode", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "c", "Lpf0/f;", "qh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSelectScheduleDayActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvSmartControlSelectScheduleModeBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f43392d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String tempMode = SmartControlScheduleInfo.MODE_EVERYDAY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectScheduleDayActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaTRVSelectScheduleDayActivity kasaTRVSelectScheduleDayActivity = this.this$0;
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSelectScheduleDayActivity, new IoTViewModelFactory(kasaTRVSelectScheduleDayActivity, kasaTRVSelectScheduleDayActivity.getMDeviceIdMD5())).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Ah(String str) {
        if (kotlin.jvm.internal.j.c(str, SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            ActivityKasaTrvSmartControlSelectScheduleModeBinding activityKasaTrvSmartControlSelectScheduleModeBinding = (ActivityKasaTrvSmartControlSelectScheduleModeBinding) getMBinding();
            ImageView imageView = activityKasaTrvSmartControlSelectScheduleModeBinding.f27865a.f37311a;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            ImageView imageView2 = activityKasaTrvSmartControlSelectScheduleModeBinding.f27869e.f37311a;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = activityKasaTrvSmartControlSelectScheduleModeBinding.f27866b.f37311a;
            if (imageView3 != null) {
                imageView3.setVisibility(4);
            }
            activityKasaTrvSmartControlSelectScheduleModeBinding.f27867c.setText(getString(R.string.trv_select_schedule_mode_tips2));
            return;
        }
        if (kotlin.jvm.internal.j.c(str, SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
            ActivityKasaTrvSmartControlSelectScheduleModeBinding activityKasaTrvSmartControlSelectScheduleModeBinding2 = (ActivityKasaTrvSmartControlSelectScheduleModeBinding) getMBinding();
            ImageView imageView4 = activityKasaTrvSmartControlSelectScheduleModeBinding2.f27865a.f37311a;
            if (imageView4 != null) {
                imageView4.setVisibility(4);
            }
            ImageView imageView5 = activityKasaTrvSmartControlSelectScheduleModeBinding2.f27869e.f37311a;
            if (imageView5 != null) {
                imageView5.setVisibility(4);
            }
            ImageView imageView6 = activityKasaTrvSmartControlSelectScheduleModeBinding2.f27866b.f37311a;
            if (imageView6 != null) {
                imageView6.setVisibility(0);
            }
            activityKasaTrvSmartControlSelectScheduleModeBinding2.f27867c.setText(getString(R.string.trv_select_schedule_mode_tips3));
            return;
        }
        ActivityKasaTrvSmartControlSelectScheduleModeBinding activityKasaTrvSmartControlSelectScheduleModeBinding3 = (ActivityKasaTrvSmartControlSelectScheduleModeBinding) getMBinding();
        ImageView imageView7 = activityKasaTrvSmartControlSelectScheduleModeBinding3.f27865a.f37311a;
        if (imageView7 != null) {
            imageView7.setVisibility(0);
        }
        ImageView imageView8 = activityKasaTrvSmartControlSelectScheduleModeBinding3.f27869e.f37311a;
        if (imageView8 != null) {
            imageView8.setVisibility(4);
        }
        ImageView imageView9 = activityKasaTrvSmartControlSelectScheduleModeBinding3.f27866b.f37311a;
        if (imageView9 != null) {
            imageView9.setVisibility(4);
        }
        activityKasaTrvSmartControlSelectScheduleModeBinding3.f27867c.setText(getString(R.string.trv_select_schedule_mode_tips1));
    }

    private final TRVSmartControlScheduleViewModel qh() {
        return (TRVSmartControlScheduleViewModel) this.mViewModel.getValue();
    }

    private final void rh(final SmartControlScheduleInfo smartControlScheduleInfo) {
        ze0.a aVarU = qh().I(smartControlScheduleInfo).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectScheduleDayActivity$setSmartControlScheduleMode$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m5
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectScheduleDayActivity.sh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n5
            @Override // df0.a
            public final void run() {
                KasaTRVSelectScheduleDayActivity.th(this.f43964a, smartControlScheduleInfo);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectScheduleDayActivity$setSmartControlScheduleMode$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o5
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectScheduleDayActivity.uh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(KasaTRVSelectScheduleDayActivity this$0, SmartControlScheduleInfo info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "$info");
        com.tplink.iot.Utils.extension.l.j();
        f00.g.b(this$0.getMDeviceIdMD5(), info.getMode());
        Intent intent = new Intent();
        intent.putExtra("PARAM_RULE_CHANGE", true);
        this$0.setResult(-1, intent);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(KasaTRVSelectScheduleDayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.rh(new SmartControlScheduleInfo(Boolean.TRUE, this$0.tempMode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaTRVSelectScheduleDayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tempMode = SmartControlScheduleInfo.MODE_EVERYDAY;
        this$0.Ah(SmartControlScheduleInfo.MODE_EVERYDAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(KasaTRVSelectScheduleDayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tempMode = SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN;
        this$0.Ah(SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(KasaTRVSelectScheduleDayActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tempMode = SmartControlScheduleInfo.MODE_SINGLE_DAY;
        this$0.Ah(SmartControlScheduleInfo.MODE_SINGLE_DAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43392d.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43392d;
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
        return R.layout.activity_kasa_trv_smart_control_select_schedule_mode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_schedule_day);
        ActivityKasaTrvSmartControlSelectScheduleModeBinding activityKasaTrvSmartControlSelectScheduleModeBinding = (ActivityKasaTrvSmartControlSelectScheduleModeBinding) getMBinding();
        TextViewPlus textViewPlus = activityKasaTrvSmartControlSelectScheduleModeBinding.f27865a.f37312b;
        if (textViewPlus != null) {
            textViewPlus.setText(getString(R.string.trv_everyday_v2));
        }
        TextViewPlus textViewPlus2 = activityKasaTrvSmartControlSelectScheduleModeBinding.f27869e.f37312b;
        if (textViewPlus2 != null) {
            textViewPlus2.setText(getString(R.string.trv_weekday_sat_sun_v2));
        }
        TextViewPlus textViewPlus3 = activityKasaTrvSmartControlSelectScheduleModeBinding.f27866b.f37312b;
        if (textViewPlus3 == null) {
            return;
        }
        textViewPlus3.setText(getString(R.string.trv_single_day_v2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvSmartControlSelectScheduleModeBinding activityKasaTrvSmartControlSelectScheduleModeBinding = (ActivityKasaTrvSmartControlSelectScheduleModeBinding) getMBinding();
        activityKasaTrvSmartControlSelectScheduleModeBinding.setVariable(BR.f785vm, qh());
        TextViewPlus textViewPlus = activityKasaTrvSmartControlSelectScheduleModeBinding.f27868d.f38328b;
        if (textViewPlus != null) {
            textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVSelectScheduleDayActivity.vh(this.f43909a, view);
                }
            });
        }
        activityKasaTrvSmartControlSelectScheduleModeBinding.f27865a.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSelectScheduleDayActivity.wh(this.f43922a, view);
            }
        });
        activityKasaTrvSmartControlSelectScheduleModeBinding.f27869e.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSelectScheduleDayActivity.xh(this.f43932a, view);
            }
        });
        activityKasaTrvSmartControlSelectScheduleModeBinding.f27866b.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSelectScheduleDayActivity.yh(this.f43943a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<SmartControlScheduleInfo> liveDataC = qh().C();
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectScheduleDayActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                String mode;
                KasaTRVSelectScheduleDayActivity kasaTRVSelectScheduleDayActivity = KasaTRVSelectScheduleDayActivity.this;
                if (smartControlScheduleInfo == null || (mode = smartControlScheduleInfo.getMode()) == null) {
                    mode = SmartControlScheduleInfo.MODE_EVERYDAY;
                }
                kasaTRVSelectScheduleDayActivity.tempMode = mode;
                KasaTRVSelectScheduleDayActivity kasaTRVSelectScheduleDayActivity2 = KasaTRVSelectScheduleDayActivity.this;
                kasaTRVSelectScheduleDayActivity2.Ah(kasaTRVSelectScheduleDayActivity2.tempMode);
            }
        };
        liveDataC.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectScheduleDayActivity.zh(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
    }
}

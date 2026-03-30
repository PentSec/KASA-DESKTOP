package com.tplink.iot.debug.device;

import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityDebugDevieLocalRequestBinding;
import com.tplink.iot.debug.utils.RxJavaDebugUtils;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugDeviceLocalRequestActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/debug/device/DebugDeviceLocalRequestActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityDebugDevieLocalRequestBinding;", "Lpf0/j;", "setOverheatStatus", "getTSSInfo", "setTSSInfo", "getTSSOnboardingQueryInfo", "", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/iot/debug/device/DebugDeviceLocalRequestViewModel;", "mViewModel$delegate", "Lpf0/f;", "getMViewModel", "()Lcom/tplink/iot/debug/device/DebugDeviceLocalRequestViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DebugDeviceLocalRequestActivity extends IoTMVVMBaseActivity<ActivityDebugDevieLocalRequestBinding> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<DebugDeviceLocalRequestViewModel>() { // from class: com.tplink.iot.debug.device.DebugDeviceLocalRequestActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DebugDeviceLocalRequestViewModel invoke() {
            DebugDeviceLocalRequestActivity debugDeviceLocalRequestActivity = this.this$0;
            return (DebugDeviceLocalRequestViewModel) ((AndroidViewModel) new ViewModelProvider(debugDeviceLocalRequestActivity, new IoTViewModelFactory(debugDeviceLocalRequestActivity, debugDeviceLocalRequestActivity.getMDeviceIdMD5())).get(DebugDeviceLocalRequestViewModel.class));
        }
    });

    private final DebugDeviceLocalRequestViewModel getMViewModel() {
        return (DebugDeviceLocalRequestViewModel) this.mViewModel.getValue();
    }

    private final void getTSSInfo() {
        ze0.q<R> qVarK = getMViewModel().getTSSInfo().k(RxJavaDebugUtils.f38995a.n(this));
        final yf0.l<TSSInfo, pf0.j> lVar = new yf0.l<TSSInfo, pf0.j>() { // from class: com.tplink.iot.debug.device.DebugDeviceLocalRequestActivity.getTSSInfo.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TSSInfo tSSInfo) {
                invoke2(tSSInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TSSInfo tSSInfo) {
                DebugTextContentFragment debugTextContentFragmentNewInstance = DebugTextContentFragment.INSTANCE.newInstance("TSS Info", g80.l.k(tSSInfo));
                FragmentManager supportFragmentManager = DebugDeviceLocalRequestActivity.this.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                debugTextContentFragmentNewInstance.showSingle(supportFragmentManager);
            }
        };
        qVarK.G(new df0.g() { // from class: com.tplink.iot.debug.device.b
            @Override // df0.g
            public final void accept(Object obj) {
                DebugDeviceLocalRequestActivity.getTSSInfo$lambda$6(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTSSInfo$lambda$6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void getTSSOnboardingQueryInfo() {
        ze0.q<R> qVarK = getMViewModel().getTSSOnboardingQueryInfo().k(RxJavaDebugUtils.f38995a.n(this));
        final yf0.l<TSSQueryResult, pf0.j> lVar = new yf0.l<TSSQueryResult, pf0.j>() { // from class: com.tplink.iot.debug.device.DebugDeviceLocalRequestActivity.getTSSOnboardingQueryInfo.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TSSQueryResult tSSQueryResult) {
                invoke2(tSSQueryResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TSSQueryResult tSSQueryResult) {
                DebugTextContentFragment debugTextContentFragmentNewInstance = DebugTextContentFragment.INSTANCE.newInstance("本地获取的TSS待入网设备列表", g80.l.k(tSSQueryResult));
                FragmentManager supportFragmentManager = DebugDeviceLocalRequestActivity.this.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                debugTextContentFragmentNewInstance.showSingle(supportFragmentManager);
            }
        };
        qVarK.G(new df0.g() { // from class: com.tplink.iot.debug.device.g
            @Override // df0.g
            public final void accept(Object obj) {
                DebugDeviceLocalRequestActivity.getTSSOnboardingQueryInfo$lambda$7(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTSSOnboardingQueryInfo$lambda$7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(DebugDeviceLocalRequestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setOverheatStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(DebugDeviceLocalRequestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getTSSInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(DebugDeviceLocalRequestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setTSSInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(DebugDeviceLocalRequestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getTSSOnboardingQueryInfo();
    }

    private final void setOverheatStatus() {
        getMViewModel().setTempDetectTest();
    }

    private final void setTSSInfo() {
        Editable text = getMBinding().f26302f.getText();
        String string = text != null ? text.toString() : null;
        Editable text2 = getMBinding().f26301e.getText();
        String string2 = text2 != null ? text2.toString() : null;
        boolean z11 = true;
        if (!(string == null || string.length() == 0)) {
            if (string2 != null && string2.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                getMViewModel().setTSSInfo(new TSSInfo(kotlin.text.t.y(string, "\r", "", false, 4, null), kotlin.text.t.y(string2, "\r", "", false, 4, null))).f(RxJavaDebugUtils.f38995a.i(this)).C();
                return;
            }
        }
        Toast.makeText(this, "公钥或者私钥为空", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this._$_findViewCache;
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
        return R.layout.activity_debug_devie_local_request;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle("设备本地请求");
        getMBinding().f26299c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.device.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugDeviceLocalRequestActivity.initView$lambda$1(this.f38868a, view);
            }
        });
        getMBinding().f26297a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.device.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugDeviceLocalRequestActivity.initView$lambda$2(this.f38870a, view);
            }
        });
        getMBinding().f26298b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.device.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugDeviceLocalRequestActivity.initView$lambda$3(this.f38872a, view);
            }
        });
        getMBinding().f26300d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.device.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugDeviceLocalRequestActivity.initView$lambda$4(this.f38874a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(getMViewModel());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> requestEvent = getMViewModel().getRequestEvent();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.debug.device.DebugDeviceLocalRequestActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                RxJavaTransformersKt.t(DebugDeviceLocalRequestActivity.this, aVar, null, null, 6, null);
            }
        };
        requestEvent.observe(this, new Observer() { // from class: com.tplink.iot.debug.device.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DebugDeviceLocalRequestActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
    }
}

package com.tplink.iot.kasame.geofencing;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.databinding.ActivityGeofencingDisableSmartListBinding;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingDisableSmartActionListActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingDisableSmartActionListActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivityGeofencingDisableSmartListBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGeofencingDisableSmartListBinding;", "mBinding", "Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter;", "b", "Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter;", "adapter", "Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "c", "Lpf0/f;", "hh", "()Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "mGeofencingSettingViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "d", "ih", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingDisableSmartActionListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGeofencingDisableSmartListBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private GeofencingEnabledSmartActionAdapter adapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f45986e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGeofencingSettingViewModel = kotlin.b.b(new yf0.a<GeofencingSettingViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingDisableSmartActionListActivity$mGeofencingSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GeofencingSettingViewModel invoke() {
            return (GeofencingSettingViewModel) new ViewModelProvider(this.this$0).get(GeofencingSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartActionViewModel = kotlin.b.b(new yf0.a<SmartActionViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingDisableSmartActionListActivity$mSmartActionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartActionViewModel invoke() {
            return (SmartActionViewModel) new ViewModelProvider(this.this$0).get(SmartActionViewModel.class);
        }
    });

    private final GeofencingSettingViewModel hh() {
        return (GeofencingSettingViewModel) this.mGeofencingSettingViewModel.getValue();
    }

    private final SmartActionViewModel ih() {
        return (SmartActionViewModel) this.mSmartActionViewModel.getValue();
    }

    private final void initView() {
        ActivityGeofencingDisableSmartListBinding activityGeofencingDisableSmartListBinding = this.mBinding;
        ActivityGeofencingDisableSmartListBinding activityGeofencingDisableSmartListBinding2 = null;
        if (activityGeofencingDisableSmartListBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingDisableSmartListBinding = null;
        }
        activityGeofencingDisableSmartListBinding.f26926a.setOnClickListener(this);
        this.adapter = new GeofencingEnabledSmartActionAdapter(this, ih(), false, 4, null);
        ActivityGeofencingDisableSmartListBinding activityGeofencingDisableSmartListBinding3 = this.mBinding;
        if (activityGeofencingDisableSmartListBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingDisableSmartListBinding3 = null;
        }
        RecyclerView recyclerView = activityGeofencingDisableSmartListBinding3.f26927b;
        GeofencingEnabledSmartActionAdapter geofencingEnabledSmartActionAdapter = this.adapter;
        if (geofencingEnabledSmartActionAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            geofencingEnabledSmartActionAdapter = null;
        }
        recyclerView.setAdapter(geofencingEnabledSmartActionAdapter);
        ActivityGeofencingDisableSmartListBinding activityGeofencingDisableSmartListBinding4 = this.mBinding;
        if (activityGeofencingDisableSmartListBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityGeofencingDisableSmartListBinding2 = activityGeofencingDisableSmartListBinding4;
        }
        activityGeofencingDisableSmartListBinding2.f26927b.setLayoutManager(new LinearLayoutManager(this));
    }

    private final void jh() {
        MutableLiveData<List<SmartInfo>> mutableLiveDataA0 = ih().a0();
        final yf0.l<List<SmartInfo>, pf0.j> lVar = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingDisableSmartActionListActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartInfo> list) {
                ArrayList arrayList = new ArrayList();
                for (SmartInfo smartInfo : list) {
                    if (smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().getTerminals() != null) {
                        Iterator<SmartTerminalTrigger> it = smartInfo.getTriggerSetting().getTerminals().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                SmartTerminalTrigger next = it.next();
                                if (next.getPlaceCondition().getTerminalIds() != null && next.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b)) {
                                    kotlin.jvm.internal.j.g(smartInfo, "smartInfo");
                                    arrayList.add(smartInfo);
                                    break;
                                }
                            }
                        }
                    }
                }
                GeofencingEnabledSmartActionAdapter geofencingEnabledSmartActionAdapter = this.this$0.adapter;
                if (geofencingEnabledSmartActionAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    geofencingEnabledSmartActionAdapter = null;
                }
                geofencingEnabledSmartActionAdapter.q(arrayList);
            }
        };
        mutableLiveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingDisableSmartActionListActivity.kh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataG = hh().G();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingDisableSmartActionListActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool == null) {
                    f0.w(this.this$0);
                    return;
                }
                f0.j();
                if (bool.booleanValue()) {
                    this.this$0.finish();
                } else {
                    f0.A(this.this$0, R.string.account_login_common_failed_tip);
                }
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingDisableSmartActionListActivity.lh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.disable_button) {
            hh().z();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_geofencing_disable_smart_list);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ncing_disable_smart_list)");
        this.mBinding = (ActivityGeofencingDisableSmartListBinding) contentView;
        initView();
        jh();
    }
}

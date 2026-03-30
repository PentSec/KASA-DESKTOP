package com.tplink.iot.kasame.geofencing;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ActivityGeofencingSmartActionListBinding;
import com.tplink.iot.kasame.geofencing.GeofencingSmartActionAdapter;
import com.tplink.iot.mfa.accountsetting.view.TerminalListItemDecoration;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingSmartActionListActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionListActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$a;", "Lpf0/j;", "initView", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "a6", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/iot/databinding/ActivityGeofencingSmartActionListBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGeofencingSmartActionListBinding;", "mBinding", "Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter;", "b", "Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter;", "adapter", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "c", "Lpf0/f;", "ih", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "d", "hh", "()Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "mGeofencingSettingViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingSmartActionListActivity extends BaseActivity implements GeofencingSmartActionAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGeofencingSmartActionListBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private GeofencingSmartActionAdapter adapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46031e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartActionViewModel = kotlin.b.b(new yf0.a<SmartActionViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSmartActionListActivity$mSmartActionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartActionViewModel invoke() {
            return (SmartActionViewModel) new ViewModelProvider(this.this$0).get(SmartActionViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGeofencingSettingViewModel = kotlin.b.b(new yf0.a<GeofencingSettingViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSmartActionListActivity$mGeofencingSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GeofencingSettingViewModel invoke() {
            return (GeofencingSettingViewModel) new ViewModelProvider(this.this$0).get(GeofencingSettingViewModel.class);
        }
    });

    private final GeofencingSettingViewModel hh() {
        return (GeofencingSettingViewModel) this.mGeofencingSettingViewModel.getValue();
    }

    private final SmartActionViewModel ih() {
        return (SmartActionViewModel) this.mSmartActionViewModel.getValue();
    }

    private final void initView() {
        setToolbarTitle(R.string.geofencing_add_smart_action_title);
        ActivityGeofencingSmartActionListBinding activityGeofencingSmartActionListBinding = null;
        ((Toolbar) _$_findCachedViewById(oo.a.toolbar)).setNavigationIcon((Drawable) null);
        this.adapter = new GeofencingSmartActionAdapter(this, ih(), this);
        ActivityGeofencingSmartActionListBinding activityGeofencingSmartActionListBinding2 = this.mBinding;
        if (activityGeofencingSmartActionListBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingSmartActionListBinding2 = null;
        }
        RecyclerView recyclerView = activityGeofencingSmartActionListBinding2.f26964a;
        GeofencingSmartActionAdapter geofencingSmartActionAdapter = this.adapter;
        if (geofencingSmartActionAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            geofencingSmartActionAdapter = null;
        }
        recyclerView.setAdapter(geofencingSmartActionAdapter);
        ActivityGeofencingSmartActionListBinding activityGeofencingSmartActionListBinding3 = this.mBinding;
        if (activityGeofencingSmartActionListBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingSmartActionListBinding3 = null;
        }
        activityGeofencingSmartActionListBinding3.f26964a.setLayoutManager(new LinearLayoutManager(this));
        ActivityGeofencingSmartActionListBinding activityGeofencingSmartActionListBinding4 = this.mBinding;
        if (activityGeofencingSmartActionListBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityGeofencingSmartActionListBinding = activityGeofencingSmartActionListBinding4;
        }
        activityGeofencingSmartActionListBinding.f26964a.addItemDecoration(new TerminalListItemDecoration(this));
    }

    private final void jh() {
        MutableLiveData<List<SmartInfo>> mutableLiveDataA0 = ih().a0();
        final yf0.l<List<SmartInfo>, pf0.j> lVar = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSmartActionListActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartInfo> it) {
                GeofencingSmartActionAdapter geofencingSmartActionAdapter = this.this$0.adapter;
                if (geofencingSmartActionAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    geofencingSmartActionAdapter = null;
                }
                kotlin.jvm.internal.j.g(it, "it");
                geofencingSmartActionAdapter.t(it);
            }
        };
        mutableLiveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSmartActionListActivity.kh(lVar, obj);
            }
        });
        LiveData<zy.n<SmartInfo>> liveDataF = hh().F();
        final yf0.l<zy.n<SmartInfo>, pf0.j> lVar2 = new yf0.l<zy.n<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSmartActionListActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<SmartInfo> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<SmartInfo> nVar) {
                GeofencingSmartActionAdapter geofencingSmartActionAdapter = this.this$0.adapter;
                if (geofencingSmartActionAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    geofencingSmartActionAdapter = null;
                }
                SmartInfo smartInfoA = nVar.a();
                kotlin.jvm.internal.j.g(smartInfoA, "it.data");
                geofencingSmartActionAdapter.o(smartInfoA, nVar.b() == 0);
            }
        };
        liveDataF.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSmartActionListActivity.lh(lVar2, obj);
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

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f46031e;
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

    @Override // com.tplink.iot.kasame.geofencing.GeofencingSmartActionAdapter.a
    public void a6(SmartInfo smartInfo, CompoundButton buttonView, boolean z11) {
        kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
        kotlin.jvm.internal.j.h(buttonView, "buttonView");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_geofencing_smart_action_list);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…encing_smart_action_list)");
        this.mBinding = (ActivityGeofencingSmartActionListBinding) contentView;
        initView();
        jh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_done, menu);
        MenuItem item = menu != null ? menu.getItem(0) : null;
        if (item != null) {
            item.setIcon((Drawable) null);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_done) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}

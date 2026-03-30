package com.tplink.iot.kasame.geofencing;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ActivityGeofencingEnableSmartListBinding;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingEnableSmartActionListActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingEnableSmartActionListActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "hh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", StreamFinish.StreamFinishReason.FINISH, "Lcom/tplink/iot/databinding/ActivityGeofencingEnableSmartListBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGeofencingEnableSmartListBinding;", "mBinding", "Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter;", "b", "Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter;", "adapter", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "c", "Lpf0/f;", "gh", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "d", "Z", "showFromBottom", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingEnableSmartActionListActivity extends BaseActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGeofencingEnableSmartListBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private GeofencingEnabledSmartActionAdapter adapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean showFromBottom;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f45992e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartActionViewModel = kotlin.b.b(new yf0.a<SmartActionViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingEnableSmartActionListActivity$mSmartActionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartActionViewModel invoke() {
            return (SmartActionViewModel) new ViewModelProvider(this.this$0).get(SmartActionViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasame.geofencing.GeofencingEnableSmartActionListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GeofencingEnableSmartActionListActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingEnableSmartActionListActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "a", "", "EXTRA_FROM_EDIT_SMART", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity) {
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) GeofencingEnableSmartActionListActivity.class);
            intent.putExtra("EXTRA_FROM_EDIT_SMART", true);
            activity.startActivity(intent);
            activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.anim_fake_out);
        }

        private Companion() {
        }
    }

    private final SmartActionViewModel gh() {
        return (SmartActionViewModel) this.mSmartActionViewModel.getValue();
    }

    private final void hh() {
        MutableLiveData<List<SmartInfo>> mutableLiveDataA0 = gh().a0();
        final yf0.l<List<SmartInfo>, pf0.j> lVar = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingEnableSmartActionListActivity$subscribeViewModel$1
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
                        kotlin.jvm.internal.j.g(smartInfo, "smartInfo");
                        arrayList.add(smartInfo);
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
        mutableLiveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingEnableSmartActionListActivity.ih(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initView() {
        this.adapter = new GeofencingEnabledSmartActionAdapter(this, gh(), true);
        ActivityGeofencingEnableSmartListBinding activityGeofencingEnableSmartListBinding = this.mBinding;
        ActivityGeofencingEnableSmartListBinding activityGeofencingEnableSmartListBinding2 = null;
        if (activityGeofencingEnableSmartListBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingEnableSmartListBinding = null;
        }
        RecyclerView recyclerView = activityGeofencingEnableSmartListBinding.f26935a;
        GeofencingEnabledSmartActionAdapter geofencingEnabledSmartActionAdapter = this.adapter;
        if (geofencingEnabledSmartActionAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            geofencingEnabledSmartActionAdapter = null;
        }
        recyclerView.setAdapter(geofencingEnabledSmartActionAdapter);
        ActivityGeofencingEnableSmartListBinding activityGeofencingEnableSmartListBinding3 = this.mBinding;
        if (activityGeofencingEnableSmartListBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityGeofencingEnableSmartListBinding2 = activityGeofencingEnableSmartListBinding3;
        }
        activityGeofencingEnableSmartListBinding2.f26935a.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.showFromBottom) {
            overridePendingTransition(0, R.anim.translate_between_interface_bottom_out);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.showFromBottom = getIntent().getBooleanExtra("EXTRA_FROM_EDIT_SMART", false);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_geofencing_enable_smart_list);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…encing_enable_smart_list)");
        this.mBinding = (ActivityGeofencingEnableSmartListBinding) contentView;
        initView();
        hh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_done, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_done) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}

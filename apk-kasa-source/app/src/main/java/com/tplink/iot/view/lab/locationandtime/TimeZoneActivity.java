package com.tplink.iot.view.lab.locationandtime;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.adapter.timezone.TimeZoneAdapter;
import com.tplink.iot.view.lab.locationandtime.TimeZoneActivity;
import com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.TimeZone;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TimeZoneActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/iot/view/lab/locationandtime/TimeZoneActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "subscribeToViewModel", "", "jsonFile", "Lcom/google/gson/j;", "mh", "timeZoneId", "", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "Lvm/k;", "lh", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "jh", "()Landroidx/recyclerview/widget/RecyclerView;", "oh", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recyclerView", "Lcom/tplink/iot/adapter/timezone/TimeZoneAdapter;", "b", "Lcom/tplink/iot/adapter/timezone/TimeZoneAdapter;", "hh", "()Lcom/tplink/iot/adapter/timezone/TimeZoneAdapter;", "nh", "(Lcom/tplink/iot/adapter/timezone/TimeZoneAdapter;)V", "mAdapter", "c", "Ljava/util/List;", "getTimeZoneList", "()Ljava/util/List;", "timeZoneList", "Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "d", "Lpf0/f;", "ih", "()Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimeZoneActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public TimeZoneAdapter mAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f55346e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<vm.k> timeZoneList = lh();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LocationAndTimeViewModel>() { // from class: com.tplink.iot.view.lab.locationandtime.TimeZoneActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LocationAndTimeViewModel invoke() {
            return (LocationAndTimeViewModel) new ViewModelProvider(this.this$0).get(LocationAndTimeViewModel.class);
        }
    });

    /* JADX INFO: compiled from: TimeZoneActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/lab/locationandtime/TimeZoneActivity$a", "Ltp/a;", "", "timeZoneId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements tp.a {
        a() {
        }

        @Override // tp.a
        public void a(String timeZoneId) {
            kotlin.jvm.internal.j.h(timeZoneId, "timeZoneId");
            f0.w(TimeZoneActivity.this);
            TimeZoneActivity.this.ih().I(timeZoneId);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.lab.locationandtime.TimeZoneActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeZoneActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<String, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(TimeZoneActivity this$0, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.jh().scrollToPosition(i11);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
            invoke2(str);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String it) {
            TimeZoneActivity timeZoneActivity = TimeZoneActivity.this;
            kotlin.jvm.internal.j.g(it, "it");
            final int iKh = timeZoneActivity.kh(it);
            TimeZoneActivity.this.hh().r(iKh);
            RecyclerView recyclerViewJh = TimeZoneActivity.this.jh();
            final TimeZoneActivity timeZoneActivity2 = TimeZoneActivity.this;
            recyclerViewJh.post(new Runnable() { // from class: com.tplink.iot.view.lab.locationandtime.l
                @Override // java.lang.Runnable
                public final void run() {
                    TimeZoneActivity.AnonymousClass1.b(timeZoneActivity2, iKh);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int kh(String timeZoneId) {
        int size = this.timeZoneList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (TextUtils.equals(this.timeZoneList.get(i11).b(), timeZoneId)) {
                return i11;
            }
        }
        return 0;
    }

    private final com.google.gson.j mh(String jsonFile) {
        try {
            return Utils.s0(ch0.d.j(TimeZone.class.getClassLoader().getResourceAsStream(jsonFile)));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void subscribeToViewModel() {
        MutableLiveData<String> mutableLiveDataC = ih().C();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.locationandtime.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeZoneActivity.subscribeToViewModel$lambda$1(anonymousClass1, obj);
            }
        });
        MutableLiveData<r10.b<Boolean>> mutableLiveDataD = ih().D();
        final yf0.l<r10.b<Boolean>, pf0.j> lVar = new yf0.l<r10.b<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.lab.locationandtime.TimeZoneActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(r10.b<Boolean> bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(r10.b<Boolean> bVar) {
                Boolean boolA;
                if (bVar == null || (boolA = bVar.a()) == null) {
                    return;
                }
                TimeZoneActivity timeZoneActivity = TimeZoneActivity.this;
                if (!boolA.booleanValue()) {
                    f0.A(timeZoneActivity, R.string.common_operation_failed);
                } else {
                    f0.j();
                    timeZoneActivity.finish();
                }
            }
        };
        mutableLiveDataD.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.locationandtime.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TimeZoneActivity.ph(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final TimeZoneAdapter hh() {
        TimeZoneAdapter timeZoneAdapter = this.mAdapter;
        if (timeZoneAdapter != null) {
            return timeZoneAdapter;
        }
        kotlin.jvm.internal.j.y("mAdapter");
        return null;
    }

    public final LocationAndTimeViewModel ih() {
        return (LocationAndTimeViewModel) this.mViewModel.getValue();
    }

    public final RecyclerView jh() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.j.y("recyclerView");
        return null;
    }

    public final List<vm.k> lh() {
        ArrayList arrayList = new ArrayList();
        com.google.gson.j jVarMh = mh("timezone_id.json");
        kotlin.jvm.internal.j.e(jVarMh);
        for (Map.Entry<String, com.google.gson.h> entry : jVarMh.entrySet()) {
            kotlin.jvm.internal.j.g(entry, "j_timezones!!.entrySet()");
            String key = entry.getKey();
            com.google.gson.j jVarF = entry.getValue().f();
            arrayList.add(new vm.k(key, Utils.W(jVarF, AppMeasurementSdk.ConditionalUserProperty.NAME), Utils.W(jVarF, "offset"), Utils.R(jVarF, "dst"), Utils.W(jVarF, FirebaseAnalytics.Param.INDEX)));
        }
        return arrayList;
    }

    public final void nh(TimeZoneAdapter timeZoneAdapter) {
        kotlin.jvm.internal.j.h(timeZoneAdapter, "<set-?>");
        this.mAdapter = timeZoneAdapter;
    }

    public final void oh(RecyclerView recyclerView) {
        kotlin.jvm.internal.j.h(recyclerView, "<set-?>");
        this.recyclerView = recyclerView;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_time_zone);
        setToolbarTitle(R.string.timezone);
        View viewFindViewById = findViewById(R.id.recycler_view);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.recycler_view)");
        oh((RecyclerView) viewFindViewById);
        Collections.sort(this.timeZoneList, new vm.j());
        nh(new TimeZoneAdapter(this.timeZoneList));
        hh().q(new a());
        RecyclerView recyclerViewJh = jh();
        recyclerViewJh.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerViewJh.setAdapter(hh());
        ih().F();
        subscribeToViewModel();
    }
}

package com.tplink.iot.view.thirdpartlink;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityThirdPartLinkAppSelectBinding;
import com.tplink.iot.view.authflip.GoogleAssistantActivity;
import com.tplink.iot.view.wss.AlexaAppLinkActivity;
import com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import com.tplinkra.db.android.model.Device;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: ThirdPartLinkAppSelectActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000e\u001a\u00020\u0002H\u0014J\b\u0010\u000f\u001a\u00020\u0002H\u0014J\"\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppSelectActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "ph", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkNetworkType;", Device.NETWORK_TYPE, "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "appType", "lh", "mh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "a", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "thirdPartLinkViewModel", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "b", "Landroidx/lifecycle/MutableLiveData;", "appLinkStates", "c", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkNetworkType;", "Lcom/tplink/iot/databinding/ActivityThirdPartLinkAppSelectBinding;", "d", "Lcom/tplink/iot/databinding/ActivityThirdPartLinkAppSelectBinding;", "dataBinding", "", "e", "Z", "hasActivityResult", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartLinkAppSelectActivity extends BaseActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkViewModel thirdPartLinkViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkNetworkType networkType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ActivityThirdPartLinkAppSelectBinding dataBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean hasActivityResult;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f57807f = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> appLinkStates = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThirdPartLinkAppSelectActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppSelectActivity$a;", "", "Landroid/content/Context;", "activity", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkNetworkType;", Device.NETWORK_TYPE, "Lpf0/j;", "a", "", "LINK_ACCOUNT_APP_REQUEST_CODE", "I", "", "LINK_ACCOUNT_APP_TYPE", "Ljava/lang/String;", "LINK_ACCOUNT_LINK_INFO", "LINK_ACCOUNT_NETWORK_TYPE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, ThirdPartLinkNetworkType networkType) {
            j.h(activity, "activity");
            j.h(networkType, "networkType");
            Intent intent = new Intent(activity, (Class<?>) ThirdPartLinkAppSelectActivity.class);
            intent.putExtra("network_type", networkType);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ThirdPartLinkAppSelectActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57808a;

        static {
            int[] iArr = new int[ThirdPartLinkNetworkType.values().length];
            try {
                iArr[ThirdPartLinkNetworkType.AMAZON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThirdPartLinkNetworkType.GOOGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57808a = iArr;
        }
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_third_part_link_app_select);
        j.g(contentView, "setContentView(this, R.l…ird_part_link_app_select)");
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding = (ActivityThirdPartLinkAppSelectBinding) contentView;
        this.dataBinding = activityThirdPartLinkAppSelectBinding;
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding2 = null;
        if (activityThirdPartLinkAppSelectBinding == null) {
            j.y("dataBinding");
            activityThirdPartLinkAppSelectBinding = null;
        }
        activityThirdPartLinkAppSelectBinding.setLifecycleOwner(this);
        activityThirdPartLinkAppSelectBinding.d(this.appLinkStates);
        mh();
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding3 = this.dataBinding;
        if (activityThirdPartLinkAppSelectBinding3 == null) {
            j.y("dataBinding");
            activityThirdPartLinkAppSelectBinding3 = null;
        }
        activityThirdPartLinkAppSelectBinding3.f30186e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.thirdpartlink.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdPartLinkAppSelectActivity.nh(this.f57811a, view);
            }
        });
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding4 = this.dataBinding;
        if (activityThirdPartLinkAppSelectBinding4 == null) {
            j.y("dataBinding");
        } else {
            activityThirdPartLinkAppSelectBinding2 = activityThirdPartLinkAppSelectBinding4;
        }
        activityThirdPartLinkAppSelectBinding2.f30185d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.thirdpartlink.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdPartLinkAppSelectActivity.oh(this.f57812a, view);
            }
        });
    }

    private final void lh(ThirdPartLinkNetworkType thirdPartLinkNetworkType, ThirdPartLinkAppType thirdPartLinkAppType) {
        Intent intent;
        int i11 = b.f57808a[thirdPartLinkNetworkType.ordinal()];
        if (i11 == 1) {
            intent = new Intent(this, (Class<?>) AlexaAppLinkActivity.class);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            intent = new Intent(this, (Class<?>) GoogleAssistantActivity.class);
        }
        intent.putExtra("app_type", thirdPartLinkAppType);
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        Map<ThirdPartLinkAppType, LinkingInfoResult> value = thirdPartLinkViewModel.W().getValue();
        intent.putExtra("link_info", value != null ? value.get(thirdPartLinkAppType) : null);
        startActivityForResult(intent, 101);
    }

    private final void mh() {
        int i11;
        int i12;
        int i13;
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = this.networkType;
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding = null;
        if (thirdPartLinkNetworkType == null) {
            j.y(Device.NETWORK_TYPE);
            thirdPartLinkNetworkType = null;
        }
        int i14 = b.f57808a[thirdPartLinkNetworkType.ordinal()];
        if (i14 == 1) {
            i11 = R.string.amazon_alexa;
            i12 = R.string.alexa_app_to_app_link_tapo_skill;
            i13 = R.string.alexa_app_to_app_link_kasa_skill;
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = R.string.google_assistant;
            i12 = R.string.google_link_tapo_action;
            i13 = R.string.google_link_kasa_action;
        }
        setToolbarTitle(i11);
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding2 = this.dataBinding;
        if (activityThirdPartLinkAppSelectBinding2 == null) {
            j.y("dataBinding");
            activityThirdPartLinkAppSelectBinding2 = null;
        }
        activityThirdPartLinkAppSelectBinding2.f30190k.setText(i12);
        ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding3 = this.dataBinding;
        if (activityThirdPartLinkAppSelectBinding3 == null) {
            j.y("dataBinding");
        } else {
            activityThirdPartLinkAppSelectBinding = activityThirdPartLinkAppSelectBinding3;
        }
        activityThirdPartLinkAppSelectBinding.f30188g.setText(i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(ThirdPartLinkAppSelectActivity this$0, View view) {
        j.h(this$0, "this$0");
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = this$0.networkType;
        if (thirdPartLinkNetworkType == null) {
            j.y(Device.NETWORK_TYPE);
            thirdPartLinkNetworkType = null;
        }
        this$0.lh(thirdPartLinkNetworkType, ThirdPartLinkAppType.TAPO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(ThirdPartLinkAppSelectActivity this$0, View view) {
        j.h(this$0, "this$0");
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = this$0.networkType;
        if (thirdPartLinkNetworkType == null) {
            j.y(Device.NETWORK_TYPE);
            thirdPartLinkNetworkType = null;
        }
        this$0.lh(thirdPartLinkNetworkType, ThirdPartLinkAppType.KASA);
    }

    private final void ph() {
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
        ThirdPartLinkViewModel thirdPartLinkViewModel2 = null;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = thirdPartLinkViewModel.W();
        final l<Map<ThirdPartLinkAppType, LinkingInfoResult>, pf0.j> lVar = new l<Map<ThirdPartLinkAppType, LinkingInfoResult>, pf0.j>() { // from class: com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppSelectActivity$subscribeData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Map<ThirdPartLinkAppType, LinkingInfoResult> map) {
                invoke2(map);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<ThirdPartLinkAppType, LinkingInfoResult> map) {
                this.this$0.hasActivityResult = false;
                if (map == null || map.size() < ThirdPartLinkAppType.values().length) {
                    return;
                }
                ActivityThirdPartLinkAppSelectBinding activityThirdPartLinkAppSelectBinding = this.this$0.dataBinding;
                if (activityThirdPartLinkAppSelectBinding == null) {
                    j.y("dataBinding");
                    activityThirdPartLinkAppSelectBinding = null;
                }
                activityThirdPartLinkAppSelectBinding.f30184c.setVisibility(0);
                f0.j();
                this.this$0.appLinkStates.setValue(map);
            }
        };
        mutableLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.thirdpartlink.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ThirdPartLinkAppSelectActivity.qh(lVar, obj);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel3 = this.thirdPartLinkViewModel;
        if (thirdPartLinkViewModel3 == null) {
            j.y("thirdPartLinkViewModel");
        } else {
            thirdPartLinkViewModel2 = thirdPartLinkViewModel3;
        }
        SingleLiveEvent<Boolean> singleLiveEventE0 = thirdPartLinkViewModel2.e0();
        final l<Boolean, pf0.j> lVar2 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppSelectActivity$subscribeData$2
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
                if (org.apache.commons.lang.b.d(bool)) {
                    f0.w(this.this$0);
                } else {
                    f0.j();
                }
            }
        };
        singleLiveEventE0.observe(this, new Observer() { // from class: com.tplink.iot.view.thirdpartlink.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ThirdPartLinkAppSelectActivity.rh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 == -1 && i11 == 101) {
            this.hasActivityResult = true;
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
            ThirdPartLinkNetworkType thirdPartLinkNetworkType = null;
            if (thirdPartLinkViewModel == null) {
                j.y("thirdPartLinkViewModel");
                thirdPartLinkViewModel = null;
            }
            ThirdPartLinkNetworkType thirdPartLinkNetworkType2 = this.networkType;
            if (thirdPartLinkNetworkType2 == null) {
                j.y(Device.NETWORK_TYPE);
            } else {
                thirdPartLinkNetworkType = thirdPartLinkNetworkType2;
            }
            thirdPartLinkViewModel.V(thirdPartLinkNetworkType);
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.thirdPartLinkViewModel = (ThirdPartLinkViewModel) new ViewModelProvider(this).get(ThirdPartLinkViewModel.class);
        Serializable serializableExtra = getIntent().getSerializableExtra("network_type");
        if (serializableExtra == null) {
            serializableExtra = ThirdPartLinkNetworkType.AMAZON;
        }
        j.f(serializableExtra, "null cannot be cast to non-null type com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType");
        this.networkType = (ThirdPartLinkNetworkType) serializableExtra;
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = null;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        if (!thirdPartLinkViewModel.I()) {
            ThirdPartLinkNetworkType thirdPartLinkNetworkType2 = this.networkType;
            if (thirdPartLinkNetworkType2 == null) {
                j.y(Device.NETWORK_TYPE);
            } else {
                thirdPartLinkNetworkType = thirdPartLinkNetworkType2;
            }
            lh(thirdPartLinkNetworkType, ThirdPartLinkAppType.TAPO);
            finish();
            return;
        }
        initView();
        ph();
        ThirdPartLinkViewModel thirdPartLinkViewModel2 = this.thirdPartLinkViewModel;
        if (thirdPartLinkViewModel2 == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel2 = null;
        }
        ThirdPartLinkNetworkType thirdPartLinkNetworkType3 = this.networkType;
        if (thirdPartLinkNetworkType3 == null) {
            j.y(Device.NETWORK_TYPE);
        } else {
            thirdPartLinkNetworkType = thirdPartLinkNetworkType3;
        }
        thirdPartLinkViewModel2.V(thirdPartLinkNetworkType);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (this.hasActivityResult) {
            return;
        }
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = null;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        ThirdPartLinkNetworkType thirdPartLinkNetworkType2 = this.networkType;
        if (thirdPartLinkNetworkType2 == null) {
            j.y(Device.NETWORK_TYPE);
        } else {
            thirdPartLinkNetworkType = thirdPartLinkNetworkType2;
        }
        thirdPartLinkViewModel.V(thirdPartLinkNetworkType);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (f0.o()) {
            f0.j();
        }
    }
}

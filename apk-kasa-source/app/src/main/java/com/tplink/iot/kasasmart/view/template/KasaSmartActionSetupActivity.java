package com.tplink.iot.kasasmart.view.template;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.iot.base.LocationPrepareActivity;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.kasasmart.model.KasaSmartActionTemplateBean;
import com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment;
import com.tplink.iot.kasasmart.viewmodel.template.KasaSmartActionSetupViewModel;
import com.tplink.iot.view.smart.actionsetup.ConditionTriggerTimerFragment;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.SmartTemplateViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: KasaSmartActionSetupActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0002J\b\u0010\u0012\u001a\u00020\u0002H\u0002J\u0012\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0014J\"\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/tplink/iot/kasasmart/view/template/KasaSmartActionSetupActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "jh", "qh", "th", "kh", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment;", "lh", "vh", "hh", "ih", "rh", "wh", "Landroidx/fragment/app/Fragment;", "fragment", "xh", "ph", "sh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "needSupportActionBar", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/kasasmart/viewmodel/template/KasaSmartActionSetupViewModel;", "a", "Lpf0/f;", "oh", "()Lcom/tplink/iot/kasasmart/viewmodel/template/KasaSmartActionSetupViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "b", "mh", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartTemplateViewModel;", "c", "nh", "()Lcom/tplink/iot/viewmodel/smart/SmartTemplateViewModel;", "mTemplateViewModel", "Lcom/tplink/iot/kasasmart/view/actionsetup/KasaConditionDeviceChooseFragment;", "d", "Lcom/tplink/iot/kasasmart/view/actionsetup/KasaConditionDeviceChooseFragment;", "mTriggerDeviceChooseFragment", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTriggerTimerFragment;", "e", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTriggerTimerFragment;", "mTriggerTimeFragment", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSmartActionSetupActivity extends BaseActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mActionSetupViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTemplateViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private KasaConditionDeviceChooseFragment mTriggerDeviceChooseFragment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ConditionTriggerTimerFragment mTriggerTimeFragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f46145f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaSmartActionSetupActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasasmart/view/template/KasaSmartActionSetupActivity$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "type", "Landroid/content/Intent;", "a", "", "EXTRA_SMART_ACTION_TYPE", "Ljava/lang/String;", "", "REQUEST_CODE_CREATE_SMART", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, SmartActionType type) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(type, "type");
            Intent intent = new Intent(context, (Class<?>) KasaSmartActionSetupActivity.class);
            intent.putExtra("Extra.SmartActionType", type);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaSmartActionSetupActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46146a;

        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[SmartActionType.MOTION_SENSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartActionType.CONTROL_WITH_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartActionType.SCHEDULE_SCENE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SmartActionType.AUTO_OFF_TIMER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f46146a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaSmartActionSetupActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/kasasmart/view/template/KasaSmartActionSetupActivity$c", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements DeviceTriggerContainerFragment.a {
        c() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment.a
        public void a() {
            KasaSmartActionSetupActivity.this.ph();
        }
    }

    /* JADX INFO: compiled from: KasaSmartActionSetupActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/kasasmart/view/template/KasaSmartActionSetupActivity$d", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTriggerTimerFragment$b;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements ConditionTriggerTimerFragment.b {
        d() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionTriggerTimerFragment.b
        public void a() {
            KasaSmartActionSetupActivity.this.ph();
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionTriggerTimerFragment.b
        public void b() {
            KasaSmartActionSetupActivity.this.hh();
        }
    }

    public KasaSmartActionSetupActivity() {
        final yf0.a aVar = null;
        this.mViewModel = new ViewModelLazy(m.b(KasaSmartActionSetupViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                kotlin.jvm.internal.j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.g(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                yf0.a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
        this.mActionSetupViewModel = new ViewModelLazy(m.b(ActionSetupViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                kotlin.jvm.internal.j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.g(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                yf0.a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
        this.mTemplateViewModel = new ViewModelLazy(m.b(SmartTemplateViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                kotlin.jvm.internal.j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.g(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                yf0.a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hh() {
        if (m00.a.a(this)) {
            ih();
        } else {
            startActivity(new Intent(this, (Class<?>) LocationPrepareActivity.class));
        }
    }

    private final void ih() {
        ConditionTriggerTimerFragment conditionTriggerTimerFragment = this.mTriggerTimeFragment;
        if (conditionTriggerTimerFragment != null) {
            conditionTriggerTimerFragment.cd();
        }
    }

    private final void jh() {
        Intent intent = getIntent();
        if (intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("Extra.SmartActionType");
            SmartActionType smartActionType = serializableExtra instanceof SmartActionType ? (SmartActionType) serializableExtra : null;
            if (smartActionType == null) {
                smartActionType = SmartActionType.UNKNOWN;
            }
            oh().r(smartActionType);
        }
    }

    private final void kh() {
        BaseALIoTDevice baseALIoTDevice = mh().getBaseALIoTDevice();
        if (baseALIoTDevice == null) {
            xh(lh());
            return;
        }
        KasaSmartActionSetupViewModel kasaSmartActionSetupViewModelOh = oh();
        SmartInfo smartInfoZ = mh().Z();
        kotlin.jvm.internal.j.g(smartInfoZ, "mActionSetupViewModel.cachedSmartInfo");
        mh().N1(kasaSmartActionSetupViewModelOh.o(baseALIoTDevice, smartInfoZ));
        ph();
    }

    private final DeviceTriggerContainerFragment lh() {
        DeviceTriggerContainerFragment deviceTriggerContainerFragment = new DeviceTriggerContainerFragment();
        deviceTriggerContainerFragment.de(new c());
        return deviceTriggerContainerFragment;
    }

    private final ActionSetupViewModel mh() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    private final SmartTemplateViewModel nh() {
        return (SmartTemplateViewModel) this.mTemplateViewModel.getValue();
    }

    private final KasaSmartActionSetupViewModel oh() {
        return (KasaSmartActionSetupViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ph() {
        SmartInfo smartInfo = mh().Z();
        SmartActionDetailActivity.Companion companion = SmartActionDetailActivity.INSTANCE;
        kotlin.jvm.internal.j.g(smartInfo, "smartInfo");
        startActivityForResult(companion.f(this, 2, smartInfo, false), BR.mapName);
        sh();
    }

    private final void qh() {
        this.mTriggerDeviceChooseFragment = (KasaConditionDeviceChooseFragment) findOrCreateFragment(KasaConditionDeviceChooseFragment.class, m.b(KasaConditionDeviceChooseFragment.class).b());
        this.mTriggerTimeFragment = (ConditionTriggerTimerFragment) findOrCreateFragment(ConditionTriggerTimerFragment.class, m.b(ConditionTriggerTimerFragment.class).b());
        th();
        vh();
    }

    private final void rh() {
        ActionSetupViewModel actionSetupViewModelMh = mh();
        actionSetupViewModelMh.y1(false);
        actionSetupViewModelMh.j1(2);
        actionSetupViewModelMh.k1(-1);
        mh().g0();
        nh().r();
    }

    private final void sh() {
        Object next;
        List<KasaSmartActionTemplateBean> listY = nh().y();
        kotlin.jvm.internal.j.g(listY, "mTemplateViewModel.kasaSmartActionTemplateBeans");
        Iterator<T> it = listY.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((KasaSmartActionTemplateBean) next).getSmartActionType() == oh().getSmartActionType()) {
                    break;
                }
            }
        }
        KasaSmartActionTemplateBean kasaSmartActionTemplateBean = (KasaSmartActionTemplateBean) next;
        if (kasaSmartActionTemplateBean != null) {
            zo.a.m(kasaSmartActionTemplateBean.getRecommendName());
        }
    }

    private final void th() {
        KasaConditionDeviceChooseFragment kasaConditionDeviceChooseFragment = this.mTriggerDeviceChooseFragment;
        if (kasaConditionDeviceChooseFragment != null) {
            kasaConditionDeviceChooseFragment.sd(new KasaConditionDeviceChooseFragment.a() { // from class: com.tplink.iot.kasasmart.view.template.a
                @Override // com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment.a
                public final void a() {
                    KasaSmartActionSetupActivity.uh(this.f46171a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaSmartActionSetupActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.oh().getSmartActionType() == SmartActionType.AUTO_OFF_TIMER) {
            this$0.kh();
        } else {
            this$0.xh(this$0.lh());
        }
    }

    private final void vh() {
        ConditionTriggerTimerFragment conditionTriggerTimerFragment = this.mTriggerTimeFragment;
        if (conditionTriggerTimerFragment != null) {
            conditionTriggerTimerFragment.qd(new d());
        }
    }

    private final void wh() {
        KasaConditionDeviceChooseFragment kasaConditionDeviceChooseFragment;
        int i11 = b.f46146a[oh().getSmartActionType().ordinal()];
        if (i11 == 1) {
            KasaConditionDeviceChooseFragment kasaConditionDeviceChooseFragment2 = this.mTriggerDeviceChooseFragment;
            if (kasaConditionDeviceChooseFragment2 != null) {
                xh(kasaConditionDeviceChooseFragment2);
                return;
            }
            return;
        }
        if (i11 == 2) {
            KasaConditionDeviceChooseFragment kasaConditionDeviceChooseFragment3 = this.mTriggerDeviceChooseFragment;
            if (kasaConditionDeviceChooseFragment3 != null) {
                xh(kasaConditionDeviceChooseFragment3);
                return;
            }
            return;
        }
        if (i11 != 3) {
            if (i11 == 4 && (kasaConditionDeviceChooseFragment = this.mTriggerDeviceChooseFragment) != null) {
                xh(kasaConditionDeviceChooseFragment);
                return;
            }
            return;
        }
        mh().n1(true);
        ConditionTriggerTimerFragment conditionTriggerTimerFragment = this.mTriggerTimeFragment;
        if (conditionTriggerTimerFragment != null) {
            xh(conditionTriggerTimerFragment);
        }
    }

    private final void xh(Fragment fragment) {
        switchToFragment(R.id.container, fragment, m.b(fragment.getClass()).b());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity
    protected boolean needSupportActionBar() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 135) {
            if (i12 != -1) {
                finish();
            } else {
                setResult(-1, intent);
                finish();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_smart_action_detail);
        jh();
        qh();
        rh();
        wh();
    }
}

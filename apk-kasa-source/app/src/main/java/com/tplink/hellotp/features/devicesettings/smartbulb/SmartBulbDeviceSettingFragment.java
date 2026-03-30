package com.tplink.hellotp.features.devicesettings.smartbulb;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.base.NoMvpAbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDefaultStatesComponentView;
import com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.SmartBulbSelectDefaultStateFragment;
import com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.SmartBulbFadeOnOffFragment;
import com.tplink.hellotp.features.devicesettings.smartbulb.repower.SmartBulbRePowerFragment;
import com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import gh.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SmartBulbDeviceSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0001%\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0014J\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0016\u0010\"\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010$\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00065"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDeviceSettingFragment;", "Lcom/tplink/hellotp/features/devicesettings/base/NoMvpAbstractDeviceSettingFragment;", "Landroid/view/View;", "view", "Lpf0/j;", "Ke", "Fe", "xe", "Ye", "", "model", "", "pe", "", "Ed", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "X", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView;", "smartBulbDefaultStatesComponentView", "Lgh/a;", "B", "Lgh/a;", "nameIconControlRowViewDelegate", "Landroid/widget/LinearLayout;", "H", "Landroid/widget/LinearLayout;", "placementGuideViewHolder", "I", "placementGuideViewDelegate", "L", "fadeOnOffViewHolder", "M", "fadeOnOffViewDelegate", "com/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDeviceSettingFragment$b", "P", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDeviceSettingFragment$b;", "defaultStatesComponentListener", "Lcom/tplink/hellotp/features/device/setdevicename/setting/DeviceSetNameFragment$e;", "Q", "Lcom/tplink/hellotp/features/device/setdevicename/setting/DeviceSetNameFragment$e;", "deviceSetNameFragmentListener", "Lcom/tplink/hellotp/features/onboarding/settingsetup/a;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/hellotp/features/onboarding/settingsetup/a;", "settingSetupListener", "<init>", "()V", "Y", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartBulbDeviceSettingFragment extends NoMvpAbstractDeviceSettingFragment {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> Z = r.l(DeviceRegistry.Light.KL430, DeviceRegistry.Light.KL400L5, DeviceRegistry.Light.KL400L10, DeviceRegistry.Light.KL420L5);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final List<String> f17035p0 = r.l(DeviceRegistry.Light.KL430, DeviceRegistry.Light.KL400L5, DeviceRegistry.Light.KL400L10, DeviceRegistry.Light.KL420L5);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private SmartBulbDefaultStatesComponentView smartBulbDefaultStatesComponentView;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private a nameIconControlRowViewDelegate;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private LinearLayout placementGuideViewHolder;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private a placementGuideViewDelegate;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private LinearLayout fadeOnOffViewHolder;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private a fadeOnOffViewDelegate;
    public Map<Integer, View> X = new LinkedHashMap();

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final b defaultStatesComponentListener = new b();

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final DeviceSetNameFragment.e deviceSetNameFragmentListener = new DeviceSetNameFragment.e() { // from class: qg.g
        @Override // com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment.e
        public final void a(DeviceContext deviceContext) {
            SmartBulbDeviceSettingFragment.ne(this.f87140a, deviceContext);
        }
    };

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final com.tplink.hellotp.features.onboarding.settingsetup.a settingSetupListener = new com.tplink.hellotp.features.onboarding.settingsetup.a() { // from class: qg.h
        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public final void a(DeviceContext deviceContext) {
            SmartBulbDeviceSettingFragment.Ve(this.f87141a, deviceContext);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDeviceSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartBulbDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDeviceSettingFragment$a;", "", "Landroid/os/Bundle;", "bundle", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDeviceSettingFragment;", "a", "", "", "MODEL_FILTER_LIST_FOR_FEATURE_TUTORIAL", "Ljava/util/List;", "MODEL_FILTER_LIST_FOR_PLACEMENT_TIPS", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SmartBulbDeviceSettingFragment a(Bundle bundle) {
            j.h(bundle, "bundle");
            SmartBulbDeviceSettingFragment smartBulbDeviceSettingFragment = new SmartBulbDeviceSettingFragment();
            smartBulbDeviceSettingFragment.setArguments(bundle);
            return smartBulbDeviceSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartBulbDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDeviceSettingFragment$b", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView$b;", "Lpf0/j;", "a", "b", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SmartBulbDefaultStatesComponentView.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDefaultStatesComponentView.b
        public void a() {
            ve.a aVar = ((AbstractDeviceSettingFragment) SmartBulbDeviceSettingFragment.this).f15819r;
            SmartBulbSelectDefaultStateFragment.Companion companion = SmartBulbSelectDefaultStateFragment.INSTANCE;
            String deviceId = ((AbstractDeviceSettingFragment) SmartBulbDeviceSettingFragment.this).f15814i.getDeviceId();
            j.g(deviceId, "deviceContext.deviceId");
            aVar.jf(companion.d(deviceId, false), companion.c());
        }

        @Override // com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDefaultStatesComponentView.b
        public void b() {
            ve.a aVar = ((AbstractDeviceSettingFragment) SmartBulbDeviceSettingFragment.this).f15819r;
            SmartBulbSelectDefaultStateFragment.Companion companion = SmartBulbSelectDefaultStateFragment.INSTANCE;
            String deviceId = ((AbstractDeviceSettingFragment) SmartBulbDeviceSettingFragment.this).f15814i.getDeviceId();
            j.g(deviceId, "deviceContext.deviceId");
            aVar.jf(companion.d(deviceId, true), companion.c());
        }

        @Override // com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDefaultStatesComponentView.b
        public void c() {
            ((AbstractDeviceSettingFragment) SmartBulbDeviceSettingFragment.this).f15819r.jf(SmartBulbRePowerFragment.Od(((AbstractDeviceSettingFragment) SmartBulbDeviceSettingFragment.this).f15814i), SmartBulbRePowerFragment.f17092o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(SmartBulbDeviceSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.f15819r.jf(DeviceSetNameFragment.ce(this$0.f15814i, this$0.deviceSetNameFragmentListener), DeviceSetNameFragment.f15775z);
    }

    private final void Fe() {
        this.nameIconControlRowViewDelegate = new a(_$_findCachedViewById(i.view_device_name_and_icon));
    }

    private final void Ke(View view) {
        boolean zK = ae.f.k(this.f15814i);
        View viewFindViewById = view.findViewById(i.view_holder_fade_on_off);
        j.g(viewFindViewById, "view.findViewById(R.id.view_holder_fade_on_off)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.fadeOnOffViewHolder = linearLayout;
        if (zK) {
            a aVar = new a(_$_findCachedViewById(i.view_row_fade_on_off));
            this.fadeOnOffViewDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.fade_on_off)).p(new View.OnClickListener() { // from class: qg.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SmartBulbDeviceSettingFragment.Le(this.f87145a, view2);
                }
            }).n());
        } else {
            if (linearLayout == null) {
                j.y("fadeOnOffViewHolder");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(SmartBulbDeviceSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.f15819r.jf(SmartBulbFadeOnOffFragment.ne(this$0.f15814i), SmartBulbFadeOnOffFragment.f17069y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(SmartBulbDeviceSettingFragment this$0, DeviceContext deviceContext) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void Ye() {
        SmartBulbDefaultStatesComponentView smartBulbDefaultStatesComponentView = this.smartBulbDefaultStatesComponentView;
        if (smartBulbDefaultStatesComponentView == null) {
            j.y("smartBulbDefaultStatesComponentView");
            smartBulbDefaultStatesComponentView = null;
        }
        DeviceContext deviceContext = this.f15814i;
        j.g(deviceContext, "deviceContext");
        smartBulbDefaultStatesComponentView.M(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(SmartBulbDeviceSettingFragment this$0, DeviceContext deviceContext) {
        j.h(this$0, "this$0");
        CustomizeIconFragment customizeIconFragmentVe = CustomizeIconFragment.Ve(deviceContext);
        customizeIconFragmentVe.qf(this$0.settingSetupListener);
        this$0.f15819r.jf(customizeIconFragmentVe, CustomizeIconFragment.I);
    }

    private final boolean pe(String model) {
        if (model == null) {
            return false;
        }
        return Z.contains(model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(SmartBulbDeviceSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.f15819r.jf(DeviceInfoSettingFragment.yd(this$0.f15814i), DeviceInfoSettingFragment.A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(SmartBulbDeviceSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        PhysicalInstallationActivity.uh(this$0.getActivity(), this$0.f15814i.getDeviceId(), false);
    }

    private final void xe() {
        String deviceAlias = this.f15814i.getDeviceAlias();
        StateListDrawable stateListDrawableA = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(this.f15814i);
        a aVar = this.nameIconControlRowViewDelegate;
        a aVar2 = null;
        if (aVar == null) {
            j.y("nameIconControlRowViewDelegate");
            aVar = null;
        }
        aVar.a(new b.C0502b().o(deviceAlias).p(new View.OnClickListener() { // from class: qg.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartBulbDeviceSettingFragment.De(this.f87144a, view);
            }
        }).n());
        a aVar3 = this.nameIconControlRowViewDelegate;
        if (aVar3 == null) {
            j.y("nameIconControlRowViewDelegate");
            aVar3 = null;
        }
        aVar3.m(true);
        a aVar4 = this.nameIconControlRowViewDelegate;
        if (aVar4 == null) {
            j.y("nameIconControlRowViewDelegate");
        } else {
            aVar2 = aVar4;
        }
        aVar2.o(stateListDrawableA);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return u7.j.fragment_smart_bulb_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        xe();
        Ye();
    }

    public void _$_clearFindViewByIdCache() {
        this.X.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.X;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Fe();
        xe();
        new a(_$_findCachedViewById(i.view_device_info)).a(new b.C0502b().o(getString(p.device_settings_device_info)).p(new View.OnClickListener() { // from class: qg.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SmartBulbDeviceSettingFragment.re(this.f87142a, view2);
            }
        }).n());
        boolean zPe = pe(this.f15814i.getModel());
        View viewFindViewById = view.findViewById(i.view_holder_placement_guide);
        j.g(viewFindViewById, "view.findViewById(R.id.v…w_holder_placement_guide)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.placementGuideViewHolder = linearLayout;
        SmartBulbDefaultStatesComponentView smartBulbDefaultStatesComponentView = null;
        if (zPe) {
            a aVar = new a(_$_findCachedViewById(i.view_plaecment_guide));
            this.placementGuideViewDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.kl430_setting_placement_guide)).p(new View.OnClickListener() { // from class: qg.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SmartBulbDeviceSettingFragment.ve(this.f87143a, view2);
                }
            }).n());
        } else {
            if (linearLayout == null) {
                j.y("placementGuideViewHolder");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        }
        SmartBulbDefaultStatesComponentView default_states_component = (SmartBulbDefaultStatesComponentView) _$_findCachedViewById(i.default_states_component);
        j.g(default_states_component, "default_states_component");
        this.smartBulbDefaultStatesComponentView = default_states_component;
        if (default_states_component == null) {
            j.y("smartBulbDefaultStatesComponentView");
        } else {
            smartBulbDefaultStatesComponentView = default_states_component;
        }
        smartBulbDefaultStatesComponentView.setListener(this.defaultStatesComponentListener);
        Ye();
        Ke(view);
    }
}

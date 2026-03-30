package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.DetectionListFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import t8.a;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: DetectionListFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010&R\u0018\u00100\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/DetectionListFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpf0/j;", "Cd", "Landroid/view/View;", "view", "Ed", "ce", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "Dd", "(Ljava/lang/Boolean;)Ljava/lang/String;", "Landroid/content/Context;", "context", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "onViewCreated", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "cameraSensitivitySettings", "Wd", "f", "Landroid/view/View;", "motionDetectionView", "g", "personDetectionView", "i", "soundDetectionView", "k", "babyCryDetectionView", "Lgh/a;", "o", "Lgh/a;", "motionDetectionViewDelegate", "p", "personDetectionViewDelegate", "q", "soundDetectionViewDelegate", "r", "babyCryDetectionViewDelegate", "s", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "kcCameraSensitivitySettings", "Lcom/tplinkra/iot/devices/DeviceContext;", "v", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lag/b;", "w", "Lag/b;", "detectionInterface", "<init>", "()V", "y", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DetectionListFragment extends TPFragment {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View motionDetectionView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View personDetectionView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View soundDetectionView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private View babyCryDetectionView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private gh.a motionDetectionViewDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private gh.a personDetectionViewDelegate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private gh.a soundDetectionViewDelegate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private gh.a babyCryDetectionViewDelegate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private a kcCameraSensitivitySettings;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private ag.b detectionInterface;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f16629x = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.DetectionListFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DetectionListFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/DetectionListFragment$a;", "", "", "deviceId", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "kcCameraSensitivitySettings", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/DetectionListFragment;", "a", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "EXTRA_KEY_SENSITIVITY_SETTINGS", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final DetectionListFragment a(String deviceId, a kcCameraSensitivitySettings) {
            j.h(deviceId, "deviceId");
            j.h(kcCameraSensitivitySettings, "kcCameraSensitivitySettings");
            DetectionListFragment detectionListFragment = new DetectionListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceId);
            bundle.putString("EXTRA_KEY_SENSITIVITY_SETTINGS", Utils.A0(kcCameraSensitivitySettings));
            detectionListFragment.setArguments(bundle);
            return detectionListFragment;
        }

        private Companion() {
        }
    }

    private final void Cd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("EXTRA_KEY_DEVICE_ID");
            if (string != null) {
                this.deviceContext = i.u().c().z(string);
            }
            this.kcCameraSensitivitySettings = (a) Utils.C(arguments.getString("EXTRA_KEY_SENSITIVITY_SETTINGS"), a.class);
        }
    }

    private final String Dd(Boolean enabled) {
        String string;
        String str;
        if (enabled == null) {
            return "";
        }
        if (enabled.booleanValue()) {
            string = getResources().getString(p.common_on);
            str = "resources.getString(R.string.common_on)";
        } else {
            string = getResources().getString(p.common_off);
            str = "resources.getString(R.string.common_off)";
        }
        j.g(string, str);
        return string;
    }

    private final void Ed(View view) {
        View viewFindViewById = view.findViewById(u7.i.view_motion_detection);
        this.motionDetectionView = viewFindViewById;
        if (viewFindViewById != null) {
            gh.a aVar = new gh.a(viewFindViewById);
            this.motionDetectionViewDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.mode_motion_detection)).p(new View.OnClickListener() { // from class: ag.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DetectionListFragment.Gd(this.f420a, view2);
                }
            }).n());
            gh.a aVar2 = this.motionDetectionViewDelegate;
            if (aVar2 != null) {
                aVar2.n(h.detection_list_motion_detection);
            }
        }
        View viewFindViewById2 = view.findViewById(u7.i.view_person_detection);
        this.personDetectionView = viewFindViewById2;
        if (viewFindViewById2 != null) {
            gh.a aVar3 = new gh.a(viewFindViewById2);
            this.personDetectionViewDelegate = aVar3;
            aVar3.a(new b.C0502b().o(getString(p.person_detection_ftt_person_detection_title)).p(new View.OnClickListener() { // from class: ag.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DetectionListFragment.Ld(this.f421a, view2);
                }
            }).n());
            gh.a aVar4 = this.personDetectionViewDelegate;
            if (aVar4 != null) {
                aVar4.n(h.detection_list_person_detection);
            }
        }
        View viewFindViewById3 = view.findViewById(u7.i.view_sound_detection);
        this.soundDetectionView = viewFindViewById3;
        if (viewFindViewById3 != null) {
            gh.a aVar5 = new gh.a(viewFindViewById3);
            this.soundDetectionViewDelegate = aVar5;
            aVar5.a(new b.C0502b().o(getString(p.kc_camera_listen_for_sound)).p(new View.OnClickListener() { // from class: ag.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DetectionListFragment.Od(this.f422a, view2);
                }
            }).n());
            gh.a aVar6 = this.soundDetectionViewDelegate;
            if (aVar6 != null) {
                aVar6.n(h.detection_list_sound_detection);
            }
        }
        View viewFindViewById4 = view.findViewById(u7.i.view_baby_cry_detection);
        this.babyCryDetectionView = viewFindViewById4;
        if (viewFindViewById4 != null) {
            gh.a aVar7 = new gh.a(viewFindViewById4);
            this.babyCryDetectionViewDelegate = aVar7;
            aVar7.a(new b.C0502b().o(getString(p.baby_cry_detection_setting_title)).p(new View.OnClickListener() { // from class: ag.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DetectionListFragment.Sd(this.f423a, view2);
                }
            }).n());
            gh.a aVar8 = this.babyCryDetectionViewDelegate;
            if (aVar8 != null) {
                aVar8.n(h.detection_list_baby_cry);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(DetectionListFragment this$0, View view) {
        j.h(this$0, "this$0");
        ag.b bVar = this$0.detectionInterface;
        if (bVar != null) {
            bVar.C4(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(DetectionListFragment this$0, View view) {
        j.h(this$0, "this$0");
        ag.b bVar = this$0.detectionInterface;
        if (bVar != null) {
            bVar.C4(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(DetectionListFragment this$0, View view) {
        j.h(this$0, "this$0");
        ag.b bVar = this$0.detectionInterface;
        if (bVar != null) {
            bVar.C4(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(DetectionListFragment this$0, View view) {
        j.h(this$0, "this$0");
        ag.b bVar = this$0.detectionInterface;
        if (bVar != null) {
            bVar.C4(3);
        }
    }

    private final void ce() {
        View view;
        View view2;
        a.Companion companion = t8.a.INSTANCE;
        if (companion.c(this.deviceContext) && (view2 = this.personDetectionView) != null) {
            view2.setVisibility(0);
        }
        if (companion.a(this.deviceContext) && (view = this.babyCryDetectionView) != null) {
            view.setVisibility(0);
        }
        a aVar = this.kcCameraSensitivitySettings;
        if (aVar != null) {
            gh.a aVar2 = this.motionDetectionViewDelegate;
            if (aVar2 != null) {
                aVar2.x(Dd(aVar.f()));
            }
            gh.a aVar3 = this.personDetectionViewDelegate;
            if (aVar3 != null) {
                aVar3.x(Dd(aVar.j()));
            }
            gh.a aVar4 = this.soundDetectionViewDelegate;
            if (aVar4 != null) {
                aVar4.x(Dd(aVar.l()));
            }
            gh.a aVar5 = this.babyCryDetectionViewDelegate;
            if (aVar5 != null) {
                aVar5.x(Dd(aVar.a()));
            }
        }
    }

    public final void Wd(a cameraSensitivitySettings) {
        j.h(cameraSensitivitySettings, "cameraSensitivitySettings");
        this.kcCameraSensitivitySettings = cameraSensitivitySettings;
        ce();
    }

    public void _$_clearFindViewByIdCache() {
        this.f16629x.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof ag.b) {
            this.detectionInterface = (ag.b) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        Cd();
        return inflater.inflate(u7.j.detection_list_fragment, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ed(view);
        ce();
    }
}

package com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.os.ConfigurationCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.data.kasacare.model.KasaCareFreeStorageInfo;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasaweb.KasaCarePlanViewerActivity;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.w;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CameraKasaCareDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 B2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0002CDB\u0007¢\u0006\u0004\b@\u0010AJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0016J&\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010%\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010&\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\bH\u0016R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006E"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/a;", "Lpf0/j;", "fe", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "kasaCarePlan", "", "le", "Wd", "", "ve", "ce", "de", "De", "Fe", "", "timeStamp", "je", "Lcom/tplink/hellotp/features/kasacare/model/KasaCareSubscriptionPlan;", "kasaCareSubscriptionPlan", "Sd", "ne", "me", "xe", "Od", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "v6", "r3", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo;", "freeOfferingInfo", "l1", "errorMsg", "R8", "show", "g", "Lgh/a;", "i", "Lgh/a;", "planNameViewDelegate", "k", "freeOfferingViewDelegate", "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;", "p", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;", "getFreeOfferingClickListener", "()Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;", "Ke", "(Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;)V", "freeOfferingClickListener", "<init>", "()V", "r", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraKasaCareDetailFragment extends AbstractMvpFragment<com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b, a> implements com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f16374s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f16375v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f16376w;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private gh.a planNameViewDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private gh.a freeOfferingViewDelegate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private b freeOfferingClickListener;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f16381q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraKasaCareDetailFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u001f\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;", "freeOfferingClickListener", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment;", "d", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "a", "TAG_LOADING_DIALOG", "c", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CameraKasaCareDetailFragment.f16375v;
        }

        public final String b() {
            return CameraKasaCareDetailFragment.f16374s;
        }

        public final String c() {
            return CameraKasaCareDetailFragment.f16376w;
        }

        public final CameraKasaCareDetailFragment d(DeviceContext deviceContext, b freeOfferingClickListener) {
            j.h(deviceContext, "deviceContext");
            CameraKasaCareDetailFragment cameraKasaCareDetailFragment = new CameraKasaCareDetailFragment();
            cameraKasaCareDetailFragment.Ke(freeOfferingClickListener);
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            cameraKasaCareDetailFragment.setArguments(bundle);
            return cameraKasaCareDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraKasaCareDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;", "", "Lpf0/j;", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void d();
    }

    static {
        String simpleName = CameraKasaCareDetailFragment.class.getSimpleName();
        f16374s = simpleName;
        f16375v = simpleName + "_EXTRA_DEVICE_ID";
        f16376w = simpleName + "._TAG_LOADING_DIALOG";
    }

    private final String De(KasaCarePlan kasaCarePlan) {
        Long planRenewsOn = kasaCarePlan != null ? kasaCarePlan.getPlanRenewsOn() : null;
        if (planRenewsOn != null) {
            return je(planRenewsOn.longValue());
        }
        return null;
    }

    private final String Fe(KasaCarePlan kasaCarePlan) {
        Long freeTrialEndTime = kasaCarePlan != null ? kasaCarePlan.getFreeTrialEndTime() : null;
        if (freeTrialEndTime != null) {
            return je(freeTrialEndTime.longValue());
        }
        return null;
    }

    private final void Sd(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        String string;
        gh.a aVar = null;
        String strXe = me(kasaCareSubscriptionPlan) ? null : xe(kasaCareSubscriptionPlan);
        gh.a aVar2 = this.planNameViewDelegate;
        if (aVar2 == null) {
            j.y("planNameViewDelegate");
        } else {
            aVar = aVar2;
        }
        if (strXe == null) {
            string = getString(p.kasa_care_no_subscription);
            j.g(string, "getString(R.string.kasa_care_no_subscription)");
        } else {
            string = strXe;
        }
        aVar.h(string);
        if (strXe == null) {
            ne();
        }
    }

    private final void Wd(KasaCarePlan kasaCarePlan) {
        gh.a aVar = this.planNameViewDelegate;
        if (aVar == null) {
            j.y("planNameViewDelegate");
            aVar = null;
        }
        String strVe = ve(kasaCarePlan);
        if (strVe == null) {
            strVe = getString(p.kasa_care_no_subscription);
            j.g(strVe, "getString(R.string.kasa_care_no_subscription)");
        }
        aVar.h(strVe);
    }

    private final void ce(KasaCarePlan kasaCarePlan) {
        String strDe = De(kasaCarePlan);
        if (strDe != null) {
            int i11 = i.view_plan_renews_date;
            ((TextViewPlus) _$_findCachedViewById(i11)).setVisibility(0);
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.kasa_care_plan_renews_on, strDe));
        }
    }

    private final void de(KasaCarePlan kasaCarePlan) {
        String strFe = Fe(kasaCarePlan);
        if (strFe != null) {
            int i11 = i.view_plan_renews_date;
            ((TextViewPlus) _$_findCachedViewById(i11)).setVisibility(0);
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.kasa_care_free_trial_ends_on, strFe));
        }
    }

    private final void fe() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(f16375v) : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        DeviceContext deviceContextZ = this.f21517a.c().z(string);
        j.g(deviceContextZ, "app.appManager.getDeviceContext(deviceId)");
        this.deviceContext = deviceContextZ;
    }

    private final String je(long timeStamp) {
        String str = new SimpleDateFormat("MM/dd/yyyy", ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0)).format(Long.valueOf(timeStamp));
        j.g(str, "format.format(timeStamp)");
        return str;
    }

    private final boolean le(KasaCarePlan kasaCarePlan) {
        if (kasaCarePlan == null) {
            return false;
        }
        List<String> includedDevices = kasaCarePlan.getIncludedDevices();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        return includedDevices.contains(deviceContext.getDeviceId());
    }

    private final boolean me(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        if (kasaCareSubscriptionPlan != null) {
            return j.c(kasaCareSubscriptionPlan.getKasaCareKey(), "spot") || j.c(kasaCareSubscriptionPlan.getKasaCareKey(), "free");
        }
        return false;
    }

    private final void ne() {
        a presenter = getPresenter();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        presenter.v(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(CameraKasaCareDetailFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            KasaCarePlanViewerActivity.INSTANCE.b(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(CameraKasaCareDetailFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.freeOfferingClickListener;
        if (bVar != null) {
            bVar.d();
        }
    }

    private final String ve(KasaCarePlan kasaCarePlan) {
        if (kasaCarePlan == null) {
            return null;
        }
        String id2 = kasaCarePlan.getId();
        return j.c(id2, "kasacare.v3.plans.plus.v1") ? getString(p.loc_kasacare_plan_description, getString(p.loc_kasacare_plan_plus)) : j.c(id2, "kasacare.v3.plans.premium.v1") ? getString(p.loc_kasacare_plan_description, getString(p.loc_kasacare_plan_premium)) : getString(p.loc_kasacare_plan_description, kasaCarePlan.getDefaultTitle());
    }

    private final String xe(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        if (kasaCareSubscriptionPlan == null) {
            return null;
        }
        int iA = w.a(getActivity(), kasaCareSubscriptionPlan.getLocKey());
        return iA != 0 ? getString(p.loc_kasacare_plan_description, getString(iA)) : getString(p.loc_kasacare_plan_description, kasaCareSubscriptionPlan.getDefaultTitle());
    }

    public final void Ke(b bVar) {
        this.freeOfferingClickListener = bVar;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public a i1() {
        com.tplink.hellotp.data.kasacare.d kasaCareRepository = (com.tplink.hellotp.data.kasacare.d) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.d.class);
        h legacyKasaCareRepository = (h) this.f21517a.h().get(h.class);
        com.tplink.hellotp.features.kasacare.c persistence = (com.tplink.hellotp.features.kasacare.c) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.c.class);
        com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository = (com.tplink.hellotp.data.kasacare.b) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.b.class);
        j.g(kasaCareRepository, "kasaCareRepository");
        j.g(legacyKasaCareRepository, "legacyKasaCareRepository");
        j.g(persistence, "persistence");
        j.g(kasaCareFreeStorageInfoRepository, "kasaCareFreeStorageInfoRepository");
        return new CameraKasaCareDetailPresenter(kasaCareRepository, legacyKasaCareRepository, persistence, kasaCareFreeStorageInfoRepository);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b
    public void R8(String errorMsg) {
        j.h(errorMsg, "errorMsg");
        View view = getView();
        if (view != null) {
            Snackbar.make(view, p.text_something_went_wrong, -1).show();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f16381q.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16381q;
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

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b
    public void g(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), f16376w, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), f16376w);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b
    public void l1(KasaCareFreeStorageInfo kasaCareFreeStorageInfo) {
        if (kasaCareFreeStorageInfo != null && j.c(kasaCareFreeStorageInfo.isSupported(), Boolean.TRUE)) {
            Integer freeOfferingLengthInDays = kasaCareFreeStorageInfo.getFreeOfferingLengthInDays();
            pf0.j jVar = null;
            String string = getString(p.kasa_care_two_year_free_offering, String.valueOf(freeOfferingLengthInDays != null ? Integer.valueOf(freeOfferingLengthInDays.intValue() / 365) : null));
            j.g(string, "getString(R.string.kasa_…eringDuration.toString())");
            ((LinearLayout) _$_findCachedViewById(i.view_free_offering_container)).setVisibility(0);
            gh.a aVar = this.freeOfferingViewDelegate;
            if (aVar == null) {
                j.y("freeOfferingViewDelegate");
                aVar = null;
            }
            aVar.h(string);
            Long freeOfferingEndsOn = kasaCareFreeStorageInfo.getFreeOfferingEndsOn();
            if (freeOfferingEndsOn != null) {
                String string2 = getString(p.kasa_care_free_offering_expires_on, je(freeOfferingEndsOn.longValue()));
                j.g(string2, "getString(R.string.kasa_…_on, formatTimestamp(it))");
                ((TextViewPlus) _$_findCachedViewById(i.view_free_offering_expires_date)).setText(string2);
                jVar = pf0.j.f86523a;
            }
            if (jVar == null) {
                String string3 = getString(p.kasa_care_free_offering_expires_on, getString(p.text_tbd));
                j.g(string3, "getString(R.string.kasa_…tring(R.string.text_tbd))");
                ((TextViewPlus) _$_findCachedViewById(i.view_free_offering_expires_date)).setText(string3);
            }
            ((TextViewPlus) _$_findCachedViewById(i.view_free_offering_expires_date)).setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_camera_kasa_care_detail, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        fe();
        gh.a aVar = new gh.a(_$_findCachedViewById(i.view_kasa_care_plan_name));
        this.planNameViewDelegate = aVar;
        aVar.a(new b.C0502b().p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CameraKasaCareDetailFragment.pe(this.f16389a, view2);
            }
        }).n());
        gh.a aVar2 = new gh.a(_$_findCachedViewById(i.view_free_offering_duration));
        this.freeOfferingViewDelegate = aVar2;
        aVar2.a(new b.C0502b().p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CameraKasaCareDetailFragment.re(this.f16390a, view2);
            }
        }).n());
        a presenter = getPresenter();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        presenter.D5(deviceContext);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b
    public void r3(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        Sd(kasaCareSubscriptionPlan);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b
    public void v6(KasaCarePlan kasaCarePlan) {
        if (!le(kasaCarePlan)) {
            gh.a aVar = this.planNameViewDelegate;
            if (aVar == null) {
                j.y("planNameViewDelegate");
                aVar = null;
            }
            aVar.h(getString(p.kasa_care_no_subscription));
            ne();
            return;
        }
        Wd(kasaCarePlan);
        boolean z11 = false;
        if (kasaCarePlan != null && kasaCarePlan.isFreeTrial()) {
            z11 = true;
        }
        if (z11) {
            de(kasaCarePlan);
        } else {
            ce(kasaCarePlan);
        }
    }
}

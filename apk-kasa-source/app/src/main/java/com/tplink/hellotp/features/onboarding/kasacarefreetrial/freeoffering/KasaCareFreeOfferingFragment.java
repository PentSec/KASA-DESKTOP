package com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.os.ConfigurationCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.data.kasacare.model.KasaCareFreeStorageInfo;
import com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailFragment;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.features.kasacare.planview.featurelistview.KasaCareFeatureListView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: KasaCareFreeOfferingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 52\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u000267B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0012\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0016R\u0016\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00068"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/b;", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/a;", "Lpf0/j;", "de", "Od", "le", "", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFeature;", "je", "", "timeStamp", "", "fe", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "ce", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFreeStorageInfo;", "freeOfferingInfo", "l1", "", "show", "e", "i", "Z", "isOnBoardingFlow", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;", "k", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;", "getListener", "()Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;", "me", "(Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "deviceContext", "<init>", "()V", "q", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeOfferingFragment extends AbstractMvpFragment<com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.b, a> implements com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19082s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19083v;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f19087p = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isOnBoardingFlow = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.KasaCareFreeOfferingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeOfferingFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R\u001f\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "isOnBoardingFlow", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment;", "d", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "KEY_EXTRA_DEVICE_ID", "a", "KEY_EXTRA_IS_ONBOARDING_FLOW", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ KasaCareFreeOfferingFragment e(Companion companion, DeviceContext deviceContext, b bVar, boolean z11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = true;
            }
            return companion.d(deviceContext, bVar, z11);
        }

        public final String a() {
            return KasaCareFreeOfferingFragment.f19082s;
        }

        public final String b() {
            return KasaCareFreeOfferingFragment.f19083v;
        }

        public final String c() {
            return KasaCareFreeOfferingFragment.f19081r;
        }

        public final KasaCareFreeOfferingFragment d(DeviceContext deviceContext, b listener, boolean isOnBoardingFlow) {
            j.h(deviceContext, "deviceContext");
            KasaCareFreeOfferingFragment kasaCareFreeOfferingFragment = new KasaCareFreeOfferingFragment();
            kasaCareFreeOfferingFragment.me(listener);
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            bundle.putBoolean(b(), isOnBoardingFlow);
            kasaCareFreeOfferingFragment.setArguments(bundle);
            return kasaCareFreeOfferingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaCareFreeOfferingFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/freeoffering/KasaCareFreeOfferingFragment$b;", "", "Lpf0/j;", "w4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void w4();
    }

    static {
        String simpleName = KasaCareFreeOfferingFragment.class.getSimpleName();
        f19081r = simpleName;
        f19082s = simpleName + "KEY_EXTRA_DEVICE_ID";
        f19083v = simpleName + "_KEY_EXTRA_IS_ONBOARDING_FLOW";
    }

    private final void Od() {
        le();
        int i11 = i.button_primary;
        TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(i11);
        if (textViewPlus != null) {
            textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaCareFreeOfferingFragment.Sd(this.f19091a, view);
                }
            });
        }
        if (this.isOnBoardingFlow) {
            return;
        }
        ((TextViewPlus) _$_findCachedViewById(i11)).setVisibility(8);
        int i12 = i.image_nav_back;
        ((ImageView) _$_findCachedViewById(i12)).setVisibility(0);
        ((ImageView) _$_findCachedViewById(i12)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaCareFreeOfferingFragment.Wd(this.f19092a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(KasaCareFreeOfferingFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.w4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(KasaCareFreeOfferingFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void de() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(f19082s) : null;
        if (string != null) {
            this.deviceContext = this.f21517a.c().z(string);
        }
        Bundle arguments2 = getArguments();
        this.isOnBoardingFlow = arguments2 != null ? arguments2.getBoolean(f19083v, true) : true;
    }

    private final String fe(long timeStamp) {
        String str = new SimpleDateFormat("MM/dd/yyyy", ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0)).format(Long.valueOf(timeStamp));
        j.g(str, "format.format(timeStamp)");
        return str;
    }

    private final List<KasaCareFeature> je() {
        List<KasaCareFeature> list;
        Object next;
        Map<String, List<KasaCareFeature>> featureSets;
        ArrayList arrayList = new ArrayList();
        h hVar = (h) this.f21517a.h().get(h.class);
        DeviceKasaCareInfo deviceKasaCareInfoF = hVar.f(this.deviceContext);
        boolean z11 = false;
        if (deviceKasaCareInfoF != null && deviceKasaCareInfoF.isEligibleForFreeBasicPlan()) {
            z11 = true;
        }
        String str = z11 ? "free" : "spot";
        List<KasaCareSubscriptionPlan> listC = hVar.c();
        j.g(listC, "kasaCareRepository.allAvailablePlans");
        Iterator<T> it = listC.iterator();
        while (true) {
            list = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((KasaCareSubscriptionPlan) next).getKasaCareKey(), str)) {
                break;
            }
        }
        KasaCareSubscriptionPlan kasaCareSubscriptionPlan = (KasaCareSubscriptionPlan) next;
        if (kasaCareSubscriptionPlan != null && (featureSets = kasaCareSubscriptionPlan.getFeatureSets()) != null) {
            list = featureSets.get("default");
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    private final void le() {
        KasaCareFeatureListView kasaCareFeatureListView = (KasaCareFeatureListView) _$_findCachedViewById(i.kasa_care_feature_list_view);
        List<KasaCareFeature> listJe = je();
        if (listJe != null) {
            kasaCareFeatureListView.G(listJe, Boolean.TRUE);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f19087p.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f19087p;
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

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ce, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository = (com.tplink.hellotp.data.kasacare.b) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.b.class);
        j.g(kasaCareFreeStorageInfoRepository, "kasaCareFreeStorageInfoRepository");
        return new KasaCareFreeOfferingPresenter(kasaCareFreeStorageInfoRepository);
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.b
    public void e(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), CameraKasaCareDetailFragment.INSTANCE.c(), true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), CameraKasaCareDetailFragment.INSTANCE.c());
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.b
    public void l1(KasaCareFreeStorageInfo kasaCareFreeStorageInfo) {
        if (kasaCareFreeStorageInfo == null || !j.c(kasaCareFreeStorageInfo.isSupported(), Boolean.TRUE)) {
            return;
        }
        Integer freeOfferingLengthInDays = kasaCareFreeStorageInfo.getFreeOfferingLengthInDays();
        pf0.j jVar = null;
        ((TextViewPlus) _$_findCachedViewById(i.text_title)).setText(getString(p.kasa_care_two_year_free_offering, String.valueOf(freeOfferingLengthInDays != null ? Integer.valueOf(freeOfferingLengthInDays.intValue() / 365) : null)));
        Long freeOfferingEndsOn = kasaCareFreeStorageInfo.getFreeOfferingEndsOn();
        if (freeOfferingEndsOn != null) {
            ((TextViewPlus) _$_findCachedViewById(i.text_desc)).setText(getString(p.free_offering_description, fe(freeOfferingEndsOn.longValue())));
            jVar = pf0.j.f86523a;
        }
        if (jVar == null) {
            ((TextViewPlus) _$_findCachedViewById(i.text_desc)).setVisibility(8);
        }
    }

    public final void me(b bVar) {
        this.listener = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_kasa_care_free_offering, container, false);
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
        de();
        Od();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().v(deviceContext);
        }
    }
}

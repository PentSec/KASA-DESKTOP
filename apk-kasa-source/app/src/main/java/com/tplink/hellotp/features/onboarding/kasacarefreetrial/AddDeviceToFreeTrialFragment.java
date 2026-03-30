package com.tplink.hellotp.features.onboarding.kasacarefreetrial;

import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.Utils;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: AddDeviceToFreeTrialFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002&'B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpn/d;", "Lpf0/j;", "Ad", "", "Cd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "", "onBackPressed", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;", "f", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;", "getListenerAddDeviceTo", "()Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;", "Gd", "(Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;)V", "listenerAddDeviceTo", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "g", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "getKasaCarePlan", "()Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "setKasaCarePlan", "(Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;)V", "kasaCarePlan", "<init>", "()V", "k", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddDeviceToFreeTrialFragment extends TPFragment implements pn.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19064o = AddDeviceToFreeTrialFragment.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a listenerAddDeviceTo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private KasaCarePlan kasaCarePlan;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f19067i = new LinkedHashMap();

    /* JADX INFO: compiled from: AddDeviceToFreeTrialFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;", "", "Lpf0/j;", "j3", "O", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void O();

        void j3();
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.AddDeviceToFreeTrialFragment$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddDeviceToFreeTrialFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001f\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$b;", "", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment$a;", "listenerAddDeviceTo", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "kasaCarePlan", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/AddDeviceToFreeTrialFragment;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "BACKGROUND_SVG", "KEY_EXTRA_KASA_CARE_PLAN", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AddDeviceToFreeTrialFragment.f19064o;
        }

        public final AddDeviceToFreeTrialFragment b(a listenerAddDeviceTo, KasaCarePlan kasaCarePlan) {
            j.h(kasaCarePlan, "kasaCarePlan");
            AddDeviceToFreeTrialFragment addDeviceToFreeTrialFragment = new AddDeviceToFreeTrialFragment();
            addDeviceToFreeTrialFragment.Gd(listenerAddDeviceTo);
            Bundle bundle = new Bundle();
            bundle.putString("KEY_EXTRA_KASA_CARE_PLAN", Utils.A0(kasaCarePlan));
            addDeviceToFreeTrialFragment.setArguments(bundle);
            return addDeviceToFreeTrialFragment;
        }

        private Companion() {
        }
    }

    private final void Ad() {
        Bundle arguments = getArguments();
        this.kasaCarePlan = (KasaCarePlan) Utils.C(arguments != null ? arguments.getString("KEY_EXTRA_KASA_CARE_PLAN") : null, KasaCarePlan.class);
    }

    private final String Cd() {
        KasaCarePlan kasaCarePlan = this.kasaCarePlan;
        if (kasaCarePlan == null) {
            return "";
        }
        Long freeTrialEndTime = kasaCarePlan.getFreeTrialEndTime();
        String str = freeTrialEndTime != null ? DateFormat.getDateFormat(getActivity()).format(new Date(freeTrialEndTime.longValue())) : null;
        String string = getResources().getString(p.add_device_to_free_trial_text, str != null ? str : "");
        j.g(string, "resources.getString(R.st…to_free_trial_text, date)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(AddDeviceToFreeTrialFragment this$0, View view) {
        j.h(this$0, "this$0");
        a aVar = this$0.listenerAddDeviceTo;
        if (aVar != null) {
            aVar.j3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(AddDeviceToFreeTrialFragment this$0, View view) {
        j.h(this$0, "this$0");
        a aVar = this$0.listenerAddDeviceTo;
        if (aVar != null) {
            aVar.O();
        }
    }

    public final void Gd(a aVar) {
        this.listenerAddDeviceTo = aVar;
    }

    public void _$_clearFindViewByIdCache() {
        this.f19067i.clear();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.fragment_common_page_with_svg_template, container, false);
        viewInflate.setClickable(true);
        viewInflate.setFocusable(true);
        Ad();
        return viewInflate;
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
        new xk.a(view).d(new b.C0802b().f0(getString(p.add_device_to_free_trial_title)).c0(Cd()).W("svg/kasacarefreetrial/kasa_care_free_trial.svg").V(getString(p.button_add)).L(getString(p.text_no_thanks)).T(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacarefreetrial.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceToFreeTrialFragment.Dd(this.f19078a, view2);
            }
        }).J(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacarefreetrial.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceToFreeTrialFragment.Ed(this.f19079a, view2);
            }
        }).E());
    }
}

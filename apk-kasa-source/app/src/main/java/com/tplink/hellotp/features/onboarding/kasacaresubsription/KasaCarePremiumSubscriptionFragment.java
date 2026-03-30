package com.tplink.hellotp.features.onboarding.kasacaresubsription;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.kasacare.v3.model.KCBillingCycle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: compiled from: KasaCarePremiumSubscriptionFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 G2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0001HB#\b\u0016\u0012\b\u0010$\u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010*\u001a\u00020%\u0012\u0006\u00100\u001a\u00020+¢\u0006\u0004\bE\u0010FJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016R\u0019\u0010$\u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010D\u001a\u0002098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u0010;\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?¨\u0006I"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/KasaCarePremiumSubscriptionFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/f;", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/e;", "Lpn/d;", "Lpf0/j;", "ce", "", "le", "", "show", "f1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Ld", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "kasaCarePlan", "M5", "Jf", "", "errorMsg", "C", "onBackPressed", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/data/kasacare/d;", "k", "Lcom/tplink/hellotp/data/kasacare/d;", "getKasaCareRepository", "()Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", "o", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", "getListener", "()Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "p", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "Od", "()Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "me", "(Lcom/tplink/hellotp/features/device/DeviceImageResolver;)V", "deviceImageResolver", "Landroid/widget/TextView;", "q", "Landroid/widget/TextView;", "Sd", "()Landroid/widget/TextView;", "ne", "(Landroid/widget/TextView;)V", "planPrice", "r", "Wd", "pe", "subscribedDeviceNum", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/data/kasacare/d;Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;)V", "v", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCarePremiumSubscriptionFragment extends AbstractMvpFragment<f, e> implements f, pn.d {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19137w = KasaCarePremiumSubscriptionFragment.class.getSimpleName();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.d kasaCareRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final a listener;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public DeviceImageResolver deviceImageResolver;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public TextView planPrice;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public TextView subscribedDeviceNum;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f19144s;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacaresubsription.KasaCarePremiumSubscriptionFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCarePremiumSubscriptionFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/KasaCarePremiumSubscriptionFragment$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return KasaCarePremiumSubscriptionFragment.f19137w;
        }

        private Companion() {
        }
    }

    public KasaCarePremiumSubscriptionFragment(DeviceContext deviceContext, com.tplink.hellotp.data.kasacare.d kasaCareRepository, a listener) {
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(listener, "listener");
        this.f19144s = new LinkedHashMap();
        this.deviceContext = deviceContext;
        this.kasaCareRepository = kasaCareRepository;
        this.listener = listener;
    }

    private final void ce() {
        getPresenter().v5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(KasaCarePremiumSubscriptionFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.f1(true);
        this$0.getPresenter().C7(this$0.deviceContext);
    }

    private final void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(KasaCarePremiumSubscriptionFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.listener.b4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(KasaCarePremiumSubscriptionFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.listener.b4();
    }

    private final int le() {
        nn.a aVarZ = Od().z(this.deviceContext);
        j.g(aVarZ, "deviceImageResolver.getS…traitResId(deviceContext)");
        int iB = aVarZ.b(R.attr.state_activated);
        return iB != 0 ? iB : u7.h.icon_device_kc_120_on;
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacaresubsription.f
    public void C(String errorMsg) {
        View view;
        j.h(errorMsg, "errorMsg");
        f1(false);
        if (!this.f21519c || (view = getView()) == null) {
            return;
        }
        Snackbar.make(view, errorMsg, -1).show();
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacaresubsription.f
    public void Jf() {
        f1(false);
        AddKasaCareSubscriptionSuccessfullyFragment addKasaCareSubscriptionSuccessfullyFragmentA = AddKasaCareSubscriptionSuccessfullyFragment.INSTANCE.a(this.deviceContext, this.listener);
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (addKasaCareSubscriptionSuccessfullyFragmentA.isAdded()) {
                    activity.getSupportFragmentManager().beginTransaction().show(addKasaCareSubscriptionSuccessfullyFragmentA).commit();
                } else {
                    activity.getSupportFragmentManager().beginTransaction().replace(u7.i.content, addKasaCareSubscriptionSuccessfullyFragmentA, getTag()).commit();
                }
            }
        } catch (IllegalStateException e11) {
            r.b(KasaCarePremiumSubsciptionActivity.INSTANCE.b(), r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public e i1() {
        Context context = getContext();
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new KasaCarePremiumSubscriptionPresenter(context, aVarS, this.kasaCareRepository);
    }

    @Override // com.tplink.hellotp.features.onboarding.kasacaresubsription.f
    public void M5(KasaCarePlan kasaCarePlan) {
        String str;
        if (kasaCarePlan == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        Wd().setText(getString(p.current_subscribed_device_num, Integer.valueOf(kasaCarePlan.getIncludedDevices().size())));
        String strA = d.a(kasaCarePlan.getCurrency().toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strA);
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(kasaCarePlan.getUnitAmount())}, 1));
        j.g(str2, "format(format, *args)");
        sb2.append(str2);
        String string = sb2.toString();
        if (kasaCarePlan.getBillingCycle() == KCBillingCycle.monthly) {
            str = string + '/' + getString(p.kasa_care_price_per_month);
        } else {
            str = string + '/' + getString(p.kasa_care_price_per_year);
        }
        Sd().setText(str);
    }

    public final DeviceImageResolver Od() {
        DeviceImageResolver deviceImageResolver = this.deviceImageResolver;
        if (deviceImageResolver != null) {
            return deviceImageResolver;
        }
        j.y("deviceImageResolver");
        return null;
    }

    public final TextView Sd() {
        TextView textView = this.planPrice;
        if (textView != null) {
            return textView;
        }
        j.y("planPrice");
        return null;
    }

    public final TextView Wd() {
        TextView textView = this.subscribedDeviceNum;
        if (textView != null) {
            return textView;
        }
        j.y("subscribedDeviceNum");
        return null;
    }

    public void _$_clearFindViewByIdCache() {
        this.f19144s.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f19144s;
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

    public final void me(DeviceImageResolver deviceImageResolver) {
        j.h(deviceImageResolver, "<set-?>");
        this.deviceImageResolver = deviceImageResolver;
    }

    public final void ne(TextView textView) {
        j.h(textView, "<set-?>");
        this.planPrice = textView;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_layout_kasa_care_premium_subscription, container, false);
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
        me(new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()));
        ((ImageView) _$_findCachedViewById(u7.i.camera_icon)).setImageResource(le());
        TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.camera_name);
        DeviceContext deviceContext = this.deviceContext;
        textViewPlus.setText(deviceContext != null ? deviceContext.getDeviceAlias() : null);
        TextViewPlus plan_price = (TextViewPlus) _$_findCachedViewById(u7.i.plan_price);
        j.g(plan_price, "plan_price");
        ne(plan_price);
        TextViewPlus subscribed_device_num = (TextViewPlus) _$_findCachedViewById(u7.i.subscribed_device_num);
        j.g(subscribed_device_num, "subscribed_device_num");
        pe(subscribed_device_num);
        ((TextViewPlus) _$_findCachedViewById(u7.i.plan_device_nums)).setText(getString(p.text_devices_upper, 10));
        ((TextViewPlus) _$_findCachedViewById(u7.i.button_primary)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacaresubsription.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaCarePremiumSubscriptionFragment.de(this.f19152a, view2);
            }
        });
        ((ImageView) view.findViewById(u7.i.image_nav_icon)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacaresubsription.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaCarePremiumSubscriptionFragment.fe(this.f19153a, view2);
            }
        });
        ((TextViewPlus) _$_findCachedViewById(u7.i.button_link_text)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacaresubsription.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaCarePremiumSubscriptionFragment.je(this.f19154a, view2);
            }
        });
        ce();
    }

    public final void pe(TextView textView) {
        j.h(textView, "<set-?>");
        this.subscribedDeviceNum = textView;
    }
}

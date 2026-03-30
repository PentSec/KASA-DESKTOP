package com.tplink.hellotp.features.onboarding.kasacaresubsription;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AddKasaCareSubscriptionSuccessfullyFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/AddKasaCareSubscriptionSuccessfullyFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpn/d;", "Lpf0/j;", "Ad", "", "Ed", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "", "onBackPressed", "Lcom/tplinkra/iot/devices/DeviceContext;", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", "g", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddKasaCareSubscriptionSuccessfullyFragment extends TPFragment implements pn.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19125o = AddKasaCareSubscriptionSuccessfullyFragment.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f19128i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacaresubsription.AddKasaCareSubscriptionSuccessfullyFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddKasaCareSubscriptionSuccessfullyFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/AddKasaCareSubscriptionSuccessfullyFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/onboarding/kasacaresubsription/AddKasaCareSubscriptionSuccessfullyFragment;", "a", "", "EXTRA_DEVICE_CONTEXT", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AddKasaCareSubscriptionSuccessfullyFragment a(DeviceContext deviceContext, a listener) {
            j.h(listener, "listener");
            AddKasaCareSubscriptionSuccessfullyFragment addKasaCareSubscriptionSuccessfullyFragment = new AddKasaCareSubscriptionSuccessfullyFragment();
            addKasaCareSubscriptionSuccessfullyFragment.listener = listener;
            Bundle bundle = new Bundle();
            if (deviceContext != null) {
                bundle.putSerializable("EXTRA_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
            }
            addKasaCareSubscriptionSuccessfullyFragment.setArguments(bundle);
            return addKasaCareSubscriptionSuccessfullyFragment;
        }

        private Companion() {
        }
    }

    private final void Ad() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("EXTRA_DEVICE_CONTEXT")) {
            return;
        }
        Serializable serializable = arguments.getSerializable("EXTRA_DEVICE_CONTEXT");
        j.f(serializable, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
        this.deviceContext = (DeviceContextImpl) serializable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(AddKasaCareSubscriptionSuccessfullyFragment this$0, View view) {
        j.h(this$0, "this$0");
        a aVar = this$0.listener;
        if (aVar != null) {
            aVar.b4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(AddKasaCareSubscriptionSuccessfullyFragment this$0, View view) {
        j.h(this$0, "this$0");
        a aVar = this$0.listener;
        if (aVar != null) {
            aVar.b4();
        }
    }

    private final int Ed() {
        if (this.deviceContext == null) {
            return u7.h.icon_device_kc_120_on;
        }
        nn.a aVarZ = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).z(this.deviceContext);
        j.g(aVarZ, "deviceImageResolver.getS…traitResId(deviceContext)");
        int iB = aVarZ.b(R.attr.state_activated);
        return iB != 0 ? iB : u7.h.icon_device_kc_120_on;
    }

    public void _$_clearFindViewByIdCache() {
        this.f19128i.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f19128i;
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

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_layout_add_subscription_succeed, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String deviceAlias;
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ad();
        ((ImageView) _$_findCachedViewById(u7.i.camera_icon)).setImageResource(Ed());
        TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.camera_name);
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null || (deviceAlias = deviceContext.getDeviceAlias()) == null) {
            deviceAlias = "Camera One";
        }
        textViewPlus.setText(deviceAlias);
        ((ImageView) view.findViewById(u7.i.image_nav_icon)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacaresubsription.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddKasaCareSubscriptionSuccessfullyFragment.Cd(this.f19149a, view2);
            }
        });
        ((TextViewPlus) _$_findCachedViewById(u7.i.button_primary)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.onboarding.kasacaresubsription.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddKasaCareSubscriptionSuccessfullyFragment.Dd(this.f19150a, view2);
            }
        });
    }
}

package com.tplink.hellotp.features.thirdpartyintegration;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.presetupvalidation.NoInternetFragment;
import com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationWebInstructionsFragment;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pm.a;
import u7.i;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: ThirdPartyIntegrationWebInstructionsFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationWebInstructionsFragment;", "Landroidx/fragment/app/DialogFragment;", "Lpf0/j;", "Yc", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "a", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "", "b", "Ljava/lang/Boolean;", "isIntegrated", "Landroid/webkit/WebView;", "c", "Landroid/webkit/WebView;", "webView", "<init>", "()V", "e", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartyIntegrationWebInstructionsFragment extends DialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f21172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f21173g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f21174i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Boolean isIntegrated;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private WebView webView;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f21178d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationWebInstructionsFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThirdPartyIntegrationWebInstructionsFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001f\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationWebInstructionsFragment$a;", "", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "", "isIntegrated", "Lcom/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationWebInstructionsFragment;", "d", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "EXTRA_ADD_DEVICE_VIEW_TYPE", "a", "EXTRA_IS_INTEGRATED", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return ThirdPartyIntegrationWebInstructionsFragment.f21173g;
        }

        public final String b() {
            return ThirdPartyIntegrationWebInstructionsFragment.f21174i;
        }

        public final String c() {
            return ThirdPartyIntegrationWebInstructionsFragment.f21172f;
        }

        public final ThirdPartyIntegrationWebInstructionsFragment d(AddDeviceViewType addDeviceViewType, boolean isIntegrated) {
            j.h(addDeviceViewType, "addDeviceViewType");
            Bundle bundle = new Bundle();
            bundle.putString(a(), addDeviceViewType.getValue());
            bundle.putBoolean(b(), isIntegrated);
            ThirdPartyIntegrationWebInstructionsFragment thirdPartyIntegrationWebInstructionsFragment = new ThirdPartyIntegrationWebInstructionsFragment();
            thirdPartyIntegrationWebInstructionsFragment.setArguments(bundle);
            return thirdPartyIntegrationWebInstructionsFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ThirdPartyIntegrationWebInstructionsFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationWebInstructionsFragment$b", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", StreamControlType.REQUEST, "Landroid/webkit/WebResourceError;", "error", "Lpf0/j;", "onReceivedError", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            j.h(view, "view");
            j.h(request, "request");
            j.h(error, "error");
            super.onReceivedError(view, request, error);
            if (ThirdPartyIntegrationWebInstructionsFragment.this.isVisible()) {
                ThirdPartyIntegrationWebInstructionsFragment.this.Yc();
            }
        }
    }

    /* JADX INFO: compiled from: ThirdPartyIntegrationWebInstructionsFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationWebInstructionsFragment$c", "Lcom/tplink/hellotp/features/onboarding/presetupvalidation/NoInternetFragment$c;", "Lpf0/j;", "a", "onBackPressed", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements NoInternetFragment.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NoInternetFragment f21181b;

        c(NoInternetFragment noInternetFragment) {
            this.f21181b = noInternetFragment;
        }

        @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.NoInternetFragment.c
        public void a() {
            WebView webView = ThirdPartyIntegrationWebInstructionsFragment.this.webView;
            if (webView == null) {
                j.y("webView");
                webView = null;
            }
            webView.reload();
            this.f21181b.dismiss();
        }

        @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.NoInternetFragment.c
        public void onBackPressed() {
            ThirdPartyIntegrationWebInstructionsFragment.this.dismiss();
        }
    }

    static {
        String simpleName = ThirdPartyIntegrationWebInstructionsFragment.class.getSimpleName();
        f21172f = simpleName;
        f21173g = simpleName + ".EXTRA_ADD_DEVICE_VIEW_TYPE";
        f21174i = simpleName + ".EXTRA_IS_INTEGRATED";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wc(ThirdPartyIntegrationWebInstructionsFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Yc() {
        NoInternetFragment noInternetFragmentWc = NoInternetFragment.Wc(new Bundle());
        noInternetFragmentWc.Yc(new c(noInternetFragmentWc));
        noInternetFragmentWc.show(getChildFragmentManager(), NoInternetFragment.f19306g);
    }

    public final void Vc() {
        Bundle arguments = getArguments();
        this.addDeviceViewType = AddDeviceViewType.fromValue(arguments != null ? arguments.getString(f21173g) : null);
        Bundle arguments2 = getArguments();
        this.isIntegrated = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean(f21174i)) : null;
    }

    public void _$_clearFindViewByIdCache() {
        this.f21178d.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_third_party_instructions_web_view, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Vc();
        View viewFindViewById = view.findViewById(i.text_title);
        j.f(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        int i11 = p.third_party_integrations_title;
        a.Companion companion = a.INSTANCE;
        ((TextView) viewFindViewById).setText(getString(i11, getString(companion.c(this.addDeviceViewType))));
        view.findViewById(i.image_nav_icon).setOnClickListener(new View.OnClickListener() { // from class: pm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ThirdPartyIntegrationWebInstructionsFragment.Wc(this.f86728a, view2);
            }
        });
        String strE = companion.e(this.addDeviceViewType, this.isIntegrated, e9.c.d(getContext()).b());
        if (TextUtils.isEmpty(strE)) {
            dismiss();
        }
        View viewFindViewById2 = view.findViewById(i.web_content);
        j.g(viewFindViewById2, "view.findViewById(R.id.web_content)");
        WebView webView = (WebView) viewFindViewById2;
        this.webView = webView;
        WebView webView2 = null;
        if (webView == null) {
            j.y("webView");
            webView = null;
        }
        webView.getSettings().setCacheMode(2);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            j.y("webView");
            webView3 = null;
        }
        webView3.loadUrl(strE);
        WebView webView4 = this.webView;
        if (webView4 == null) {
            j.y("webView");
            webView4 = null;
        }
        webView4.setWebViewClient(new b());
        WebView webView5 = this.webView;
        if (webView5 == null) {
            j.y("webView");
            webView5 = null;
        }
        webView5.getSettings().setJavaScriptEnabled(true);
        WebView webView6 = this.webView;
        if (webView6 == null) {
            j.y("webView");
            webView6 = null;
        }
        webView6.getSettings().setAllowFileAccess(false);
        WebView webView7 = this.webView;
        if (webView7 == null) {
            j.y("webView");
            webView7 = null;
        }
        webView7.getSettings().setAllowContentAccess(false);
        WebView webView8 = this.webView;
        if (webView8 == null) {
            j.y("webView");
        } else {
            webView2 = webView8;
        }
        webView2.getSettings().setSavePassword(false);
    }
}

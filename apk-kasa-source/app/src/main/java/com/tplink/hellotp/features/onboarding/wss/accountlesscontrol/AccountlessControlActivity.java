package com.tplink.hellotp.features.onboarding.wss.accountlesscontrol;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlAccountLinkedFragment;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlActivity;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingConsentFragment;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingErrorFragment;
import com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationAuthFragment;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.helpers.KeyValue;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.LinkRequest;
import com.tplinkra.iot.authentication.impl.LinkResponse;
import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.network.common.URLBuilder;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import on.a;
import pn.d;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: AccountlessControlActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J0\u0010\u0016\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0002J0\u0010\u0018\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0016J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020#H\u0016J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020$H\u0016J\u0012\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\b\u0010(\u001a\u00020\u0007H\u0016J\u001a\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0011H\u0016R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R&\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u001107j\b\u0012\u0004\u0012\u00020\u0011`88\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingConsentFragment$a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$a;", "Lcom/tplink/hellotp/features/thirdpartyintegration/ThirdPartyIntegrationAuthFragment$e;", "Lpf0/j;", "uh", "th", "Landroidx/fragment/app/Fragment;", "zh", "Lpn/d;", "vh", "Landroid/net/Uri;", "url", "xh", "", "error", DefaultStatesBean.KEY_STATE, "code", "scope", "yh", "Lcom/tplinkra/iot/authentication/impl/LinkRequest;", "wh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/content/Intent;", "intent", "onNewIntent", "onBackPressed", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b;", NotificationCompat.CATEGORY_EVENT, "onEvent", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingConsentFragment$b;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", "Lcom/tplinkra/iot/networks/ExternalNetwork;", "externalNetwork", "M9", "Jc", "fragment", "tag", "L2", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "g", "Ljava/lang/String;", "addDeviceViewTypeString", "i", "authorizationUrl", "k", "appToAppLinkUrl", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "integrationIds", "<init>", "()V", "q", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AccountlessControlActivity extends TPActivity implements a, AccountlessControlLinkingConsentFragment.a, AccountlessControlAccountLinkedFragment.a, AccountlessControlLinkingErrorFragment.a, ThirdPartyIntegrationAuthFragment.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20119r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20120s;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String addDeviceViewTypeString;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String authorizationUrl;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String appToAppLinkUrl;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f20126p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> integrationIds = new ArrayList<>();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AccountlessControlActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\nR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlActivity$a;", "", "Landroid/app/Activity;", "activity", "", "authUrl", "appToAppLinkUrl", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "integrationIds", "Lpf0/j;", "b", "TAG_DIALOG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_KEY_ADD_DEVICE_VIEW_TYPE", "EXTRA_KEY_APP_TO_APP_LINK_URL", "EXTRA_KEY_AUTH_URL", "EXTRA_KEY_INTEGRATION_ID_LIST", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(Companion companion, Activity activity, String str, String str2, AddDeviceViewType addDeviceViewType, ArrayList arrayList, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                str2 = "";
            }
            String str3 = str2;
            if ((i11 & 16) != 0) {
                arrayList = new ArrayList();
            }
            companion.b(activity, str, str3, addDeviceViewType, arrayList);
        }

        public final String a() {
            return AccountlessControlActivity.f20120s;
        }

        public final void b(Activity activity, String str, String str2, AddDeviceViewType addDeviceViewType, ArrayList<String> arrayList) {
            j.h(activity, "activity");
            j.h(addDeviceViewType, "addDeviceViewType");
            Intent intent = new Intent(activity, (Class<?>) AccountlessControlActivity.class);
            intent.putExtra("EXTRA_KEY_ADD_DEVICE_VIEW_TYPE", addDeviceViewType.getValue());
            intent.putExtra("EXTRA_KEY_AUTH_URL", str);
            intent.putExtra("EXTRA_KEY_APP_TO_APP_LINK_URL", str2);
            intent.putExtra("EXTRA_KEY_INTEGRATION_ID_LIST", arrayList);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AccountlessControlActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlActivity$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AccountlessControlActivity f20127d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, AccountlessControlActivity accountlessControlActivity) {
            super(bVar);
            this.f20127d = accountlessControlActivity;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            String str;
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, LinkResponse.class)) {
                this.f20127d.Jc();
                return;
            }
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.LinkResponse");
            Integration integration = ((LinkResponse) data).getIntegration();
            String id2 = integration != null ? integration.getId() : null;
            if (TextUtils.isEmpty(id2)) {
                this.f20127d.Jc();
                return;
            }
            if (((TPActivity) this.f20127d).f10593e && (str = this.f20127d.addDeviceViewTypeString) != null) {
                AccountlessControlActivity accountlessControlActivity = this.f20127d;
                accountlessControlActivity.integrationIds.clear();
                ArrayList arrayList = accountlessControlActivity.integrationIds;
                j.e(id2);
                arrayList.add(id2);
                AccountlessControlAccountLinkedFragment accountlessControlAccountLinkedFragmentB = AccountlessControlAccountLinkedFragment.INSTANCE.b(str, accountlessControlActivity.integrationIds);
                accountlessControlActivity.L2(accountlessControlAccountLinkedFragmentB, accountlessControlAccountLinkedFragmentB.getTag());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            this.f20127d.Jc();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            this.f20127d.Jc();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            u.a(this.f20127d.getSupportFragmentManager(), AccountlessControlActivity.INSTANCE.a());
        }
    }

    static {
        String simpleName = AccountlessControlActivity.class.getSimpleName();
        j.g(simpleName, "AccountlessControlActivity::class.java.simpleName");
        f20119r = simpleName;
        f20120s = simpleName + "._DIALOG";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(Fragment fragment, AccountlessControlActivity this$0, String str) {
        j.h(fragment, "$fragment");
        j.h(this$0, "this$0");
        try {
            if (fragment.isAdded()) {
                this$0.getSupportFragmentManager().beginTransaction().show(fragment).commit();
            } else {
                this$0.getSupportFragmentManager().beginTransaction().replace(i.content, fragment, str).addToBackStack(null).commitAllowingStateLoss();
            }
        } catch (IllegalStateException e11) {
            r.b(AddNewDeviceActivity.INSTANCE.a(), r.d(e11));
        }
    }

    private final void th() {
        Fragment fragmentZh = zh();
        if (fragmentZh != null) {
            getSupportFragmentManager().beginTransaction().add(i.content, fragmentZh, fragmentZh.getTag()).commitAllowingStateLoss();
        }
    }

    private final void uh() {
        ArrayList<String> stringArrayListExtra;
        Intent intent = getIntent();
        this.addDeviceViewTypeString = intent != null ? intent.getStringExtra("EXTRA_KEY_ADD_DEVICE_VIEW_TYPE") : null;
        Intent intent2 = getIntent();
        this.authorizationUrl = intent2 != null ? intent2.getStringExtra("EXTRA_KEY_AUTH_URL") : null;
        Intent intent3 = getIntent();
        this.appToAppLinkUrl = intent3 != null ? intent3.getStringExtra("EXTRA_KEY_APP_TO_APP_LINK_URL") : null;
        this.integrationIds.clear();
        Intent intent4 = getIntent();
        if (intent4 == null || (stringArrayListExtra = intent4.getStringArrayListExtra("EXTRA_KEY_INTEGRATION_ID_LIST")) == null) {
            return;
        }
        this.integrationIds.addAll(stringArrayListExtra);
    }

    private final d vh() {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            LifecycleOwner lifecycleOwnerFindFragmentById = supportFragmentManager.findFragmentById(i.content);
            if (lifecycleOwnerFindFragmentById instanceof d) {
                return (d) lifecycleOwnerFindFragmentById;
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f20119r, r.d(e11));
            return null;
        }
    }

    private final LinkRequest wh(String error, String state, String code, String scope) throws UnsupportedEncodingException {
        LinkRequest linkRequest = new LinkRequest();
        linkRequest.setNetwork(ExternalNetwork.amazon);
        linkRequest.setState(state);
        boolean zIsEmpty = TextUtils.isEmpty(error);
        linkRequest.setPostProcessingRequired(Boolean.TRUE);
        linkRequest.setSuccess(Boolean.valueOf(zIsEmpty));
        if (zIsEmpty) {
            linkRequest.setAuthorizationCode(code);
            String strDecode = URLDecoder.decode(scope, "utf-8");
            j.g(strDecode, "decode(scope, \"utf-8\")");
            linkRequest.setAuthorizedPermissions(new Regex(SSLClient.WHITE_SPACE).split(strDecode, 0));
        } else {
            linkRequest.setErrorCode(error);
        }
        return linkRequest;
    }

    private final void xh(Uri uri) throws UnsupportedEncodingException {
        if (uri == null || this.appToAppLinkUrl == null) {
            Jc();
            return;
        }
        u.b(this, getSupportFragmentManager(), getString(p.toast_waiting), f20120s);
        String queryParameter = uri.getQueryParameter("error");
        String queryParameter2 = uri.getQueryParameter("code");
        String queryParameter3 = uri.getQueryParameter(DefaultStatesBean.KEY_STATE);
        String str = "";
        for (KeyValue keyValue : new URLBuilder(this.appToAppLinkUrl).getQueryParams()) {
            if (j.c("scope", keyValue.getKey())) {
                Object value = keyValue.getValue();
                j.f(value, "null cannot be cast to non-null type kotlin.String");
                str = (String) value;
            }
        }
        yh(queryParameter, queryParameter3, queryParameter2, str);
    }

    private final void yh(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
        LinkRequest linkRequestWh = wh(str, str2, str3, str4);
        UserContext userContextO = td0.c.o(zd0.a.t(this.f10589a));
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(linkRequestWh).userContext(userContextO).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        ClientFactory.getAuthenticationClient().invoke(iOTRequestBuild, new b(new b.C0358b().j(userContextO).f(), this));
    }

    private final Fragment zh() {
        if (TextUtils.isEmpty(this.authorizationUrl)) {
            String str = this.addDeviceViewTypeString;
            if (str != null) {
                return AccountlessControlAccountLinkedFragment.INSTANCE.b(str, this.integrationIds);
            }
            return null;
        }
        String str2 = this.addDeviceViewTypeString;
        if (str2 != null) {
            return AccountlessControlLinkingConsentFragment.INSTANCE.a(str2);
        }
        return null;
    }

    @Override // com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationAuthFragment.e
    public void Jc() {
        String str;
        if (this.f10593e && (str = this.addDeviceViewTypeString) != null) {
            AccountlessControlLinkingErrorFragment.Companion companion = AccountlessControlLinkingErrorFragment.INSTANCE;
            L2(companion.b(str), companion.a());
        }
    }

    @Override // on.a
    public void L2(final Fragment fragment, final String str) {
        j.h(fragment, "fragment");
        Runnable runnable = new Runnable() { // from class: ol.f
            @Override // java.lang.Runnable
            public final void run() {
                AccountlessControlActivity.Ah(fragment, this, str);
            }
        };
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationAuthFragment.e
    public void M9(ExternalNetwork externalNetwork) {
        if (this.f10593e && this.addDeviceViewTypeString != null) {
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        d dVarVh = vh();
        if (dVarVh == null || dVarVh.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        this.handler = new Handler();
        uh();
        th();
    }

    @Override // com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingErrorFragment.a
    public void onEvent(AccountlessControlLinkingErrorFragment.b event) {
        j.h(event, "event");
        if (j.c(event, AccountlessControlLinkingErrorFragment.b.c.f20143a)) {
            finish();
        } else {
            if (j.c(event, AccountlessControlLinkingErrorFragment.b.C0333b.f20142a) || !j.c(event, AccountlessControlLinkingErrorFragment.b.a.f20141a)) {
                return;
            }
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) throws UnsupportedEncodingException {
        super.onNewIntent(intent);
        if (j.c(intent != null ? intent.getAction() : null, "android.intent.action.VIEW")) {
            xh(intent.getData());
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingConsentFragment.a
    public void onEvent(AccountlessControlLinkingConsentFragment.b event) {
        j.h(event, "event");
        if (j.c(event, AccountlessControlLinkingConsentFragment.b.c.f20135a)) {
            if (com.tplink.hellotp.util.a.a(this) && !TextUtils.isEmpty(this.appToAppLinkUrl)) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.appToAppLinkUrl)));
                return;
            }
            ThirdPartyIntegrationAuthFragment authFragment = ThirdPartyIntegrationAuthFragment.Od(this.authorizationUrl);
            j.g(authFragment, "authFragment");
            L2(authFragment, ThirdPartyIntegrationAuthFragment.f21160k);
            return;
        }
        if (j.c(event, AccountlessControlLinkingConsentFragment.b.C0332b.f20134a)) {
            finish();
        } else if (j.c(event, AccountlessControlLinkingConsentFragment.b.a.f20133a)) {
            finish();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlAccountLinkedFragment.a
    public void onEvent(AccountlessControlAccountLinkedFragment.b event) {
        j.h(event, "event");
        if (j.c(event, AccountlessControlAccountLinkedFragment.b.c.f20115a) ? true : j.c(event, AccountlessControlAccountLinkedFragment.b.C0331b.f20114a)) {
            w00.a.i(this);
        } else {
            if (j.c(event, AccountlessControlAccountLinkedFragment.b.d.f20116a) || !j.c(event, AccountlessControlAccountLinkedFragment.b.a.f20113a)) {
                return;
            }
            finish();
        }
    }
}

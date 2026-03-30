package com.tplink.hellotp.service;

import android.content.Context;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.domain.smartactions.deployment.MarkSmartActionsFeatureEnabledInteractor;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutConfig;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.service.h;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.HelloIotCloudResponse;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.model.UserConsent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import x7.i;

/* JADX INFO: compiled from: PostHelloIOTTaskRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/service/h;", "", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21912b = h.class.getSimpleName();

    /* JADX INFO: renamed from: com.tplink.hellotp.service.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PostHelloIOTTaskRegistry.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007R\u001f\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/service/h$a;", "", "Landroid/content/Context;", "context", "Lpf0/j;", "n", "Lcom/tplinkra/iot/authentication/impl/HelloIotCloudResponse;", "helloIotCloudResponse", "m", "", "Lcom/tplink/hellotp/service/appstartuptaskexecutor/b;", "g", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "CONFIG_JSON_KEY_KASA_APP_PROMOTIONS", "CONFIG_JSON_KEY_KASA_APP_PROMOTIONS_V1", "CONFIG_JSON_KEY_ONBOARDING_DISCOVERY_TIMEOUT", "CONFIG_JSON_KEY_VIDEO_SUMMARY", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(Context context) {
            j.h(context, "$context");
            h.INSTANCE.n(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(Context context, HelloIotCloudResponse helloIotCloudResponse) {
            j.h(context, "$context");
            h.INSTANCE.m(context, helloIotCloudResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(HelloIotCloudResponse helloIotCloudResponse, Context context) {
            com.google.gson.j config;
            j.h(context, "$context");
            r.a(h.INSTANCE.f(), "Starting OnboardingDiscoveryTimeout Task");
            if (helloIotCloudResponse == null || (config = helloIotCloudResponse.getConfig()) == null) {
                return;
            }
            j.g(config, "config");
            if (config.v("onboardingDiscoveryTimeout")) {
                try {
                    Object objB = Utils.B(helloIotCloudResponse.getConfig().u("onboardingDiscoveryTimeout"), OnboardingDiscoveryTimeoutConfig.class);
                    j.g(objB, "fromJSON<OnboardingDisco…imeoutConfig::class.java)");
                    OnboardingDiscoveryTimeoutPersistence.INSTANCE.a(context).f((OnboardingDiscoveryTimeoutConfig) objB);
                } catch (JsonSyntaxException e11) {
                    r.b(h.INSTANCE.f(), r.d(e11));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(HelloIotCloudResponse helloIotCloudResponse, Context context) {
            j.h(context, "$context");
            r.a(h.INSTANCE.f(), "Starting Video Summary Task");
            if (helloIotCloudResponse == null || helloIotCloudResponse.getConfig() == null || !helloIotCloudResponse.getConfig().v("videoSummary")) {
                return;
            }
            try {
                Object objB = Utils.B(helloIotCloudResponse.getConfig().u("videoSummary"), ic.a.class);
                j.g(objB, "fromJSON<VideoSummaryCon…ummaryConfig::class.java)");
                ic.a aVar = (ic.a) objB;
                if (aVar.a() != null) {
                    ic.b.b(context).c(aVar.a());
                }
            } catch (JsonSyntaxException e11) {
                r.b(h.INSTANCE.f(), r.d(e11));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(HelloIotCloudResponse helloIotCloudResponse, Context context) {
            ul.a aVar;
            j.h(context, "$context");
            r.a(h.INSTANCE.f(), "Starting Promotions Task");
            if (helloIotCloudResponse == null || helloIotCloudResponse.getConfig() == null || !helloIotCloudResponse.getConfig().v("promotions")) {
                return;
            }
            try {
                com.google.gson.j jVarU = helloIotCloudResponse.getConfig().u("promotions").u("v1").u(e9.c.d(context).b());
                if (jVarU == null || (aVar = (ul.a) Utils.B(jVarU, ul.a.class)) == null) {
                    return;
                }
                ((ul.c) i.u().h().get(ul.c.class)).P0(aVar);
                ul.d.c(aVar);
            } catch (JsonSyntaxException e11) {
                r.b(h.INSTANCE.f(), r.d(e11));
            }
        }

        private final void m(Context context, HelloIotCloudResponse helloIotCloudResponse) {
            r.a(f(), "Starting Smart Actions task");
            if (!zd0.a.s(context).c0() || helloIotCloudResponse == null) {
                return;
            }
            i iVarU = i.u();
            com.tplink.hellotp.data.appsetting.a appSettingRepository = (com.tplink.hellotp.data.appsetting.a) iVarU.h().get(com.tplink.hellotp.data.appsetting.a.class);
            j.g(appSettingRepository, "appSettingRepository");
            AppManager appManagerC = iVarU.c();
            j.g(appManagerC, "tpApplication.appManager");
            MarkSmartActionsFeatureEnabledInteractor markSmartActionsFeatureEnabledInteractor = new MarkSmartActionsFeatureEnabledInteractor(appSettingRepository, appManagerC);
            markSmartActionsFeatureEnabledInteractor.c(io.b.e(null, 1, null));
            markSmartActionsFeatureEnabledInteractor.Q0(helloIotCloudResponse.getConfig());
        }

        private final void n(Context context) {
            rh.b bVarF = rh.b.f(context);
            UserConsent userConsentE = bVarF.e();
            if (userConsentE == null) {
                return;
            }
            r.a(f(), "logging unlogged user consent to cloud");
            LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
            logUserConsentRequest.setUserConsent(userConsentE);
            IOTResponse iOTResponseInvoke = ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().userContext(td0.c.o(zd0.a.s(context))).request(logUserConsentRequest).build());
            if (td0.c.c(iOTResponseInvoke, LogUserConsentResponse.class)) {
                Object data = iOTResponseInvoke.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.legalese.impl.LogUserConsentResponse");
                bVarF.g(((LogUserConsentResponse) data).getUserConsent());
                bVarF.b();
                return;
            }
            r.b(f(), "log user consent failed " + iOTResponseInvoke.getMsg());
        }

        public final String f() {
            return h.f21912b;
        }

        public final List<com.tplink.hellotp.service.appstartuptaskexecutor.b> g(final Context context, final HelloIotCloudResponse helloIotCloudResponse) {
            j.h(context, "context");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.tplink.hellotp.service.appstartuptaskexecutor.b() { // from class: com.tplink.hellotp.service.c
                @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
                public final void a() {
                    h.Companion.h(context);
                }
            });
            arrayList.add(new com.tplink.hellotp.service.appstartuptaskexecutor.b() { // from class: com.tplink.hellotp.service.d
                @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
                public final void a() {
                    h.Companion.i(context, helloIotCloudResponse);
                }
            });
            arrayList.add(new com.tplink.hellotp.service.appstartuptaskexecutor.b() { // from class: com.tplink.hellotp.service.e
                @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
                public final void a() {
                    h.Companion.j(helloIotCloudResponse, context);
                }
            });
            arrayList.add(new com.tplink.hellotp.service.appstartuptaskexecutor.b() { // from class: com.tplink.hellotp.service.f
                @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
                public final void a() {
                    h.Companion.k(helloIotCloudResponse, context);
                }
            });
            arrayList.add(new com.tplink.hellotp.service.appstartuptaskexecutor.b() { // from class: com.tplink.hellotp.service.g
                @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
                public final void a() {
                    h.Companion.l(helloIotCloudResponse, context);
                }
            });
            return arrayList;
        }

        private Companion() {
        }
    }
}

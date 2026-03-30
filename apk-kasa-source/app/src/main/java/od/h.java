package od;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.common.PresetupValidationStep;
import com.tplink.hellotp.features.onboarding.presetupvalidation.NoInternetFragment;
import com.tplink.hellotp.features.onboarding.presetupvalidation.SwitchToWifiFragment;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.IsLinkedRequest;
import com.tplinkra.iot.authentication.impl.IsLinkedResponse;
import com.tplinkra.iot.authentication.model.AndroidAppToAppLinking;
import com.tplinkra.iot.authentication.model.AppToAppLinking;
import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import nd.a;
import od.b;

/* JADX INFO: compiled from: AddDevicePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u00016B)\u0012\b\u0010&\u001a\u0004\u0018\u00010#\u0012\u0006\u0010*\u001a\u00020'\u0012\u0006\u0010.\u001a\u00020+\u0012\u0006\u00102\u001a\u00020/¢\u0006\u0004\b3\u00104J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\"\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J \u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J*\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\u001f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010 \u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010!\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010&\u001a\u0004\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00067"}, d2 = {"Lod/h;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lod/b;", "Lod/a;", "Lcom/tplink/hellotp/features/onboarding/presetupvalidation/SwitchToWifiFragment$c;", "Lcom/tplink/hellotp/features/onboarding/presetupvalidation/NoInternetFragment$d;", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "", "M8", "Lcom/tplink/hellotp/features/device/deviceavailability/common/PresetupValidationStep;", "currentStep", "Landroid/content/Context;", "context", "Lpf0/j;", "O8", "S8", "J8", "K8", "R8", "P8", "T8", "Q8", "H8", "N8", "L8", "", DefaultStatesBean.KEY_STATE, "authorizationUrl", "appToAppLinkUrl", "I8", "d6", "X6", "E4", "Z4", "Landroidx/fragment/app/FragmentManager;", "b", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lrh/b;", "d", "Lrh/b;", "userConsentPersistence", "Le9/c;", "e", "Le9/c;", "accountSettingPersistence", "<init>", "(Landroidx/fragment/app/FragmentManager;Lzd0/a;Lrh/b;Le9/c;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h extends com.tplink.hellotp.ui.mvp.a<od.b> implements a, SwitchToWifiFragment.c, NoInternetFragment.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f84055g;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final rh.b userConsentPersistence;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e9.c accountSettingPersistence;

    /* JADX INFO: renamed from: od.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddDevicePresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lod/h$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return h.f84055g;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AddDevicePresenter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f84061b;

        static {
            int[] iArr = new int[PresetupValidationStep.values().length];
            try {
                iArr[PresetupValidationStep.ACCOUNT_VALIDATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PresetupValidationStep.WIFI_CONNECTIVITY_VALIDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PresetupValidationStep.INTERNET_CONNECTIVITY_VALIDATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PresetupValidationStep.LEGAL_UPDATES_VALIDATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f84060a = iArr;
            int[] iArr2 = new int[AddDeviceViewType.values().length];
            try {
                iArr2[AddDeviceViewType.SAMSUNG_SMARTTHINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AddDeviceViewType.AMAZON_ALEXA.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AddDeviceViewType.DEVICE_IFTTT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f84061b = iArr2;
        }
    }

    /* JADX INFO: compiled from: AddDevicePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"od/h$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f84062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AddDeviceViewType f84063e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, h hVar, AddDeviceViewType addDeviceViewType) {
            super(bVar);
            this.f84062d = hVar;
            this.f84063e = addDeviceViewType;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.e(h.INSTANCE.a(), "cloud is reachable");
            od.b bVarB8 = this.f84062d.B8();
            if (bVarB8 != null) {
                bVarB8.f1(false);
            }
            this.f84062d.R8(this.f84063e);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.e(h.INSTANCE.a(), "cloud is not reachable");
            od.b bVarB8 = this.f84062d.B8();
            if (bVarB8 != null) {
                bVarB8.f1(false);
            }
            this.f84062d.N8(this.f84063e);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.e(h.INSTANCE.a(), "cloud is not reachable");
            od.b bVarB8 = this.f84062d.B8();
            if (bVarB8 != null) {
                bVarB8.f1(false);
            }
            this.f84062d.N8(this.f84063e);
        }
    }

    /* JADX INFO: compiled from: AddDevicePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"od/h$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f84064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f84065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f84066f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AddDeviceViewType f84067g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, h hVar, String str, String str2, AddDeviceViewType addDeviceViewType) {
            super(bVar);
            this.f84064d = hVar;
            this.f84065e = str;
            this.f84066f = str2;
            this.f84067g = addDeviceViewType;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            od.b bVarB8;
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(h.INSTANCE.a(), "createAuthorization: onComplete");
            if (!td0.c.c(iotResponse, CreateAuthorizationResponse.class) || (bVarB8 = this.f84064d.B8()) == null) {
                return;
            }
            b.a.a(bVarB8, this.f84065e, this.f84066f, Boolean.FALSE, this.f84067g, null, 16, null);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.c(h.INSTANCE.a(), "createAuthorization: onException", iotResponse.getException());
            od.b bVarB8 = this.f84064d.B8();
            if (bVarB8 != null) {
                bVarB8.B2("createAuth API: onException. " + iotResponse.getException());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(h.INSTANCE.a(), "createAuthorization: onFailed" + iotResponse.getMsg());
            od.b bVarB8 = this.f84064d.B8();
            if (bVarB8 != null) {
                bVarB8.B2("createAuth API: onFailed. " + iotResponse.getMsg());
            }
        }
    }

    /* JADX INFO: compiled from: AddDevicePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"od/h$e", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AddDeviceViewType f84068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h f84069e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.tplink.hellotp.util.b bVar, AddDeviceViewType addDeviceViewType, h hVar) {
            super(bVar);
            this.f84068d = addDeviceViewType;
            this.f84069e = hVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            AndroidAppToAppLinking android2;
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(h.INSTANCE.a(), "isAccountLinked: onComplete");
            if (td0.c.c(iotResponse, IsLinkedResponse.class)) {
                Object data = iotResponse.getData();
                kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.IsLinkedResponse");
                IsLinkedResponse isLinkedResponse = (IsLinkedResponse) data;
                Boolean isLinked = isLinkedResponse.getLinked();
                String authorizationUrl = isLinkedResponse.getAuthorizationUrl();
                AppToAppLinking appToAppLinking = isLinkedResponse.getAppToAppLinking();
                String appToAppLinkingUrl = (appToAppLinking == null || (android2 = appToAppLinking.getAndroid()) == null) ? null : android2.getAppToAppLinkingUrl();
                String integrationState = isLinkedResponse.getIntegrationState();
                if (AddDeviceViewType.GOOGLE_ASSISTANT == this.f84068d) {
                    od.b bVarB8 = this.f84069e.B8();
                    if (bVarB8 != null) {
                        kotlin.jvm.internal.j.g(isLinked, "isLinked");
                        bVarB8.V7(isLinked.booleanValue());
                        return;
                    }
                    return;
                }
                kotlin.jvm.internal.j.g(isLinked, "isLinked");
                if (isLinked.booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integration> it = isLinkedResponse.getIntegrations().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getId());
                    }
                    od.b bVarB82 = this.f84069e.B8();
                    if (bVarB82 != null) {
                        b.a.a(bVarB82, null, null, null, this.f84068d, arrayList, 7, null);
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(integrationState) && (!TextUtils.isEmpty(authorizationUrl) || !TextUtils.isEmpty(appToAppLinkingUrl))) {
                    h hVar = this.f84069e;
                    kotlin.jvm.internal.j.g(integrationState, "integrationState");
                    kotlin.jvm.internal.j.g(authorizationUrl, "authorizationUrl");
                    hVar.I8(integrationState, authorizationUrl, appToAppLinkingUrl, this.f84068d);
                    return;
                }
            }
            od.b bVarB83 = this.f84069e.B8();
            if (bVarB83 != null) {
                bVarB83.B2("isLinked API: onComplete. Empty auth URL");
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.c(h.INSTANCE.a(), "isAccountLinked: onException", iotResponse.getException());
            od.b bVarB8 = this.f84069e.B8();
            if (bVarB8 != null) {
                bVarB8.B2("isLinked API: onException. " + iotResponse.getException());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(h.INSTANCE.a(), "isAccountLinked: onFailed" + iotResponse.getMsg());
            od.b bVarB8 = this.f84069e.B8();
            if (bVarB8 != null) {
                bVarB8.B2("isLinked API: onFailed. " + iotResponse.getMsg());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            od.b bVarB8 = this.f84069e.B8();
            if (bVarB8 != null) {
                bVarB8.Se(false);
            }
        }
    }

    static {
        String simpleName = h.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "AddDevicePresenter::class.java.simpleName");
        f84055g = simpleName;
    }

    public h(FragmentManager fragmentManager, zd0.a appConfig, rh.b userConsentPersistence, e9.c accountSettingPersistence) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(userConsentPersistence, "userConsentPersistence");
        kotlin.jvm.internal.j.h(accountSettingPersistence, "accountSettingPersistence");
        this.fragmentManager = fragmentManager;
        this.appConfig = appConfig;
        this.userConsentPersistence = userConsentPersistence;
        this.accountSettingPersistence = accountSettingPersistence;
    }

    private final void H8(AddDeviceViewType addDeviceViewType) {
        od.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.f1(true);
        }
        com.tplink.hellotp.util.g.a(new c(new b.C0358b().i(Boolean.FALSE).f(), this, addDeviceViewType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I8(String str, String str2, String str3, AddDeviceViewType addDeviceViewType) {
        CreateAuthorizationRequest createAuthorizationRequest = new CreateAuthorizationRequest();
        Authorization authorization = new Authorization();
        authorization.setEmail(this.appConfig.E());
        authorization.setPassword(this.appConfig.P());
        authorization.setState(str);
        authorization.setScope("device_control");
        authorization.setNetwork(ExternalNetwork.amazon);
        createAuthorizationRequest.setAuthorization(authorization);
        UserContext userContextO = td0.c.o(this.appConfig);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(createAuthorizationRequest).userContext(userContextO).build(), new d(new b.C0358b().j(userContextO).f(), this, str2, str3, addDeviceViewType));
    }

    private final PresetupValidationStep J8() {
        return nd.a.INSTANCE.b().get(0);
    }

    private final PresetupValidationStep K8(PresetupValidationStep currentStep) {
        int i11;
        a.Companion companion = nd.a.INSTANCE;
        int iIndexOf = companion.b().indexOf(currentStep);
        if (iIndexOf >= 0 && (i11 = iIndexOf + 1) < companion.b().size()) {
            return companion.b().get(i11);
        }
        return null;
    }

    private final void L8(AddDeviceViewType addDeviceViewType) {
        od.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.Se(true);
        }
        IsLinkedRequest isLinkedRequest = new IsLinkedRequest();
        isLinkedRequest.setNetwork(nd.a.INSTANCE.i(addDeviceViewType));
        isLinkedRequest.setAppType(AppType.KASA);
        isLinkedRequest.setRequestSource("app");
        if (AddDeviceViewType.GOOGLE_ASSISTANT == addDeviceViewType) {
            isLinkedRequest.setClientId(!m.j() ? "bc5ff2f0-f696-461b-9bdc-2ef0ce893250" : "be9b53b0-c777-4a2b-b16e-3c3b9a3d3bce");
            isLinkedRequest.setCreateAuthorization(Boolean.FALSE);
        } else {
            isLinkedRequest.setCreateAuthorization(Boolean.TRUE);
        }
        UserContext userContextO = td0.c.o(this.appConfig);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(isLinkedRequest).userContext(userContextO).build(), new e(new b.C0358b().j(userContextO).f(), addDeviceViewType, this));
    }

    private final boolean M8(AddDeviceViewType addDeviceViewType) {
        return nd.a.INSTANCE.f(addDeviceViewType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N8(AddDeviceViewType addDeviceViewType) {
        if (B8() != null) {
            com.tplink.hellotp.features.onboarding.presetupvalidation.d.c(this.fragmentManager, addDeviceViewType, this);
        }
    }

    private final void O8(PresetupValidationStep presetupValidationStep, AddDeviceViewType addDeviceViewType, Context context) {
        if (context == null) {
            return;
        }
        int i11 = b.f84060a[presetupValidationStep.ordinal()];
        if (i11 == 1) {
            if (P8(addDeviceViewType, context)) {
                S8(presetupValidationStep, addDeviceViewType, context);
            }
        } else if (i11 == 2) {
            if (T8(addDeviceViewType, context)) {
                S8(presetupValidationStep, addDeviceViewType, context);
            }
        } else if (i11 != 3) {
            if (i11 != 4) {
                return;
            }
            R8(addDeviceViewType);
        } else if (Q8(addDeviceViewType, context)) {
            S8(presetupValidationStep, addDeviceViewType, context);
        }
    }

    private final boolean P8(AddDeviceViewType addDeviceViewType, Context context) {
        return true;
    }

    private final boolean Q8(AddDeviceViewType addDeviceViewType, Context context) {
        a.Companion companion = nd.a.INSTANCE;
        if (!companion.d(addDeviceViewType)) {
            return true;
        }
        if (companion.c(addDeviceViewType)) {
            L8(addDeviceViewType);
            return false;
        }
        if (com.tplink.hellotp.features.onboarding.presetupvalidation.d.f(context)) {
            H8(addDeviceViewType);
            return false;
        }
        com.tplink.hellotp.features.onboarding.presetupvalidation.d.c(this.fragmentManager, addDeviceViewType, this);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R8(AddDeviceViewType addDeviceViewType) {
        od.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.h5(addDeviceViewType);
        }
    }

    private final void S8(PresetupValidationStep presetupValidationStep, AddDeviceViewType addDeviceViewType, Context context) {
        PresetupValidationStep presetupValidationStepK8 = K8(presetupValidationStep);
        if (presetupValidationStepK8 != null) {
            O8(presetupValidationStepK8, addDeviceViewType, context);
        }
    }

    private final boolean T8(AddDeviceViewType addDeviceViewType, Context context) {
        if (nd.a.INSTANCE.h(addDeviceViewType)) {
            return com.tplink.hellotp.features.onboarding.presetupvalidation.d.h(context, this.fragmentManager, addDeviceViewType, this);
        }
        return true;
    }

    @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.SwitchToWifiFragment.c
    public void E4(Context context, AddDeviceViewType addDeviceViewType) {
        kotlin.jvm.internal.j.h(addDeviceViewType, "addDeviceViewType");
        O8(PresetupValidationStep.WIFI_CONNECTIVITY_VALIDATION, addDeviceViewType, context);
    }

    @Override // od.a
    public void X6(Context context, AddDeviceViewType addDeviceViewType) {
        kotlin.jvm.internal.j.h(addDeviceViewType, "addDeviceViewType");
        J8();
        PresetupValidationStep presetupValidationStepJ8 = J8();
        kotlin.jvm.internal.j.e(presetupValidationStepJ8);
        kotlin.jvm.internal.j.e(context);
        O8(presetupValidationStepJ8, addDeviceViewType, context);
    }

    @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.NoInternetFragment.d
    public void Z4(AddDeviceViewType addDeviceViewType) {
        kotlin.jvm.internal.j.h(addDeviceViewType, "addDeviceViewType");
        if (!nd.a.INSTANCE.c(addDeviceViewType)) {
            R8(addDeviceViewType);
            return;
        }
        od.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.f1(true);
        }
        L8(addDeviceViewType);
    }

    @Override // od.a
    public void d6(Context context, AddDeviceViewType addDeviceViewType) {
        kotlin.jvm.internal.j.h(addDeviceViewType, "addDeviceViewType");
        if (!M8(addDeviceViewType)) {
            X6(context, addDeviceViewType);
            return;
        }
        od.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.jb(addDeviceViewType);
        }
    }
}

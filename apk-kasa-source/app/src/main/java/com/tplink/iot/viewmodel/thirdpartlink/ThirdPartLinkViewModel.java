package com.tplink.iot.viewmodel.thirdpartlink;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libkasaapi.repository.KasaCloudRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpgoogleassistant.repository.OAuthCloudRepository;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.libwss.GoogleAssistantRepository;
import com.tplink.libtpnetwork.libwss.TapoAlexaCloudRepository;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import com.tplink.libtpnetwork.libwss.bean.params.SkillActiveParams;
import com.tplink.libtpnetwork.libwss.bean.result.AppToAppLinkStatusResult;
import com.tplink.libtpnetwork.libwss.bean.result.GoogleAssistantLinkInfoResult;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplinkra.common.helpers.KeyValue;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.IsLinkedRequest;
import com.tplinkra.iot.authentication.impl.IsLinkedResponse;
import com.tplinkra.iot.authentication.impl.LinkRequest;
import com.tplinkra.iot.authentication.impl.LinkResponse;
import com.tplinkra.iot.authentication.impl.UnlinkRequest;
import com.tplinkra.iot.authentication.impl.UnlinkResponse;
import com.tplinkra.iot.authentication.model.AndroidAppToAppLinking;
import com.tplinkra.iot.authentication.model.AppToAppLinking;
import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iot.authentication.model.IOSAppToAppLinking;
import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.network.common.URLBuilder;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0006J\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0006H\u0007J\u0006\u0010\u0015\u001a\u00020\u0006J\u0010\u0010\u0016\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u001a\u001a\u00020\u0006J\u0006\u0010\u001b\u001a\u00020\u0006J\u0018\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u001a\u0010!\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R)\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e07068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020F0=8\u0006¢\u0006\f\n\u0004\bG\u0010?\u001a\u0004\bH\u0010A¨\u0006O"}, d2 = {"Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "I", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkNetworkType;", Device.NETWORK_TYPE, "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "appType", "c0", ExifInterface.LATITUDE_SOUTH, "R", "Lcom/tplink/libtpnetwork/libwss/bean/params/SkillActiveParams;", "skillActiveParams", "K", "Landroid/net/Uri;", "url", "g0", "i0", "Z", "Y", "s0", "u0", "t0", "j0", "o0", "k0", "", DefaultStatesBean.KEY_STATE, "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "linkingInfoResult", "J", "h0", "M", "L", "Lcom/tplinkra/iot/authentication/impl/LinkRequest;", "d0", "Lcom/tplink/libtpnetwork/libwss/TapoAlexaCloudRepository;", "a", "Lcom/tplink/libtpnetwork/libwss/TapoAlexaCloudRepository;", "tapoAlexaCloudRepository", "Lcom/tplink/libtpgoogleassistant/repository/OAuthCloudRepository;", "b", "Lcom/tplink/libtpgoogleassistant/repository/OAuthCloudRepository;", "authCloudRepository", "Lcom/tplink/libtpnetwork/libwss/GoogleAssistantRepository;", "c", "Lcom/tplink/libtpnetwork/libwss/GoogleAssistantRepository;", "gaRepository", "Lcom/tplink/libkasaapi/repository/KasaCloudRepository;", "d", "Lcom/tplink/libkasaapi/repository/KasaCloudRepository;", "kasaCloudRepository", "Landroidx/lifecycle/MutableLiveData;", "", "e", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.LONGITUDE_WEST, "()Landroidx/lifecycle/MutableLiveData;", "allLinkStateLiveData", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "f", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "e0", "()Lcom/tplink/libcloud/utils/SingleLiveEvent;", "loadingLiveData", "g", "X", "doLinkedLiveData", "", "i", "f0", "unlinkResultLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartLinkViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TapoAlexaCloudRepository tapoAlexaCloudRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final OAuthCloudRepository authCloudRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GoogleAssistantRepository gaRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final KasaCloudRepository kasaCloudRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> allLinkStateLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> loadingLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> doLinkedLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> unlinkResultLiveData;

    /* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f62343b;

        static {
            int[] iArr = new int[ThirdPartLinkAppType.values().length];
            try {
                iArr[ThirdPartLinkAppType.TAPO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThirdPartLinkAppType.KASA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62342a = iArr;
            int[] iArr2 = new int[ThirdPartLinkNetworkType.values().length];
            try {
                iArr2[ThirdPartLinkNetworkType.AMAZON.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ThirdPartLinkNetworkType.GOOGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f62343b = iArr2;
        }
    }

    /* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ThirdPartLinkViewModel f62344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ LinkingInfoResult f62345e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, ThirdPartLinkViewModel thirdPartLinkViewModel, LinkingInfoResult linkingInfoResult) {
            super(bVar);
            this.f62344d = thirdPartLinkViewModel;
            this.f62345e = linkingInfoResult;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (td0.c.c(iotResponse, CreateAuthorizationResponse.class)) {
                this.f62344d.h0(ThirdPartLinkAppType.KASA, this.f62345e);
            } else {
                this.f62344d.h0(ThirdPartLinkAppType.KASA, null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            this.f62344d.h0(ThirdPartLinkAppType.KASA, null);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(pl.o.INSTANCE.a(), "createAuthorization: onFailed" + iotResponse.getMsg());
            this.f62344d.h0(ThirdPartLinkAppType.KASA, null);
        }
    }

    /* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ThirdPartLinkViewModel f62346d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, ThirdPartLinkViewModel thirdPartLinkViewModel) {
            super(bVar);
            this.f62346d = thirdPartLinkViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, LinkResponse.class)) {
                this.f62346d.X().postValue(Boolean.FALSE);
                return;
            }
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.LinkResponse");
            Integration integration = ((LinkResponse) data).getIntegration();
            if (TextUtils.isEmpty(integration != null ? integration.getId() : null)) {
                this.f62346d.X().postValue(Boolean.FALSE);
            } else {
                this.f62346d.X().postValue(Boolean.TRUE);
                this.f62346d.i0(ThirdPartLinkAppType.KASA);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            this.f62346d.X().postValue(Boolean.FALSE);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            this.f62346d.X().postValue(Boolean.FALSE);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            this.f62346d.e0().postValue(Boolean.FALSE);
            super.h(iOTResponse);
        }
    }

    /* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel$e", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ThirdPartLinkViewModel f62347d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.tplink.hellotp.util.b bVar, ThirdPartLinkViewModel thirdPartLinkViewModel) {
            super(bVar);
            this.f62347d = thirdPartLinkViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            AndroidAppToAppLinking android2;
            IOSAppToAppLinking ios;
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (!td0.c.c(iotResponse, IsLinkedResponse.class)) {
                this.f62347d.h0(ThirdPartLinkAppType.KASA, null);
                return;
            }
            Object data = iotResponse.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.IsLinkedResponse");
            IsLinkedResponse isLinkedResponse = (IsLinkedResponse) data;
            Boolean linked = isLinkedResponse.getLinked();
            kotlin.jvm.internal.j.g(linked, "response.linked");
            boolean zBooleanValue = linked.booleanValue();
            String authorizationUrl = isLinkedResponse.getAuthorizationUrl();
            AppToAppLinking appToAppLinking = isLinkedResponse.getAppToAppLinking();
            String appToAppLinkingUrl = (appToAppLinking == null || (ios = appToAppLinking.getIos()) == null) ? null : ios.getAppToAppLinkingUrl();
            AppToAppLinking appToAppLinking2 = isLinkedResponse.getAppToAppLinking();
            LinkingInfoResult linkingInfoResult = new LinkingInfoResult(zBooleanValue, authorizationUrl, appToAppLinkingUrl, (appToAppLinking2 == null || (android2 = appToAppLinking2.getAndroid()) == null) ? null : android2.getAppToAppLinkingUrl());
            if (linkingInfoResult.getLinkStatus()) {
                this.f62347d.h0(ThirdPartLinkAppType.KASA, linkingInfoResult);
                return;
            }
            String integrationState = isLinkedResponse.getIntegrationState();
            if (integrationState == null || integrationState.length() == 0) {
                this.f62347d.h0(ThirdPartLinkAppType.KASA, null);
                return;
            }
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.f62347d;
            String integrationState2 = isLinkedResponse.getIntegrationState();
            kotlin.jvm.internal.j.g(integrationState2, "response.integrationState");
            thirdPartLinkViewModel.J(integrationState2, linkingInfoResult);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            this.f62347d.h0(ThirdPartLinkAppType.KASA, null);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            this.f62347d.h0(ThirdPartLinkAppType.KASA, null);
        }
    }

    /* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel$f", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ThirdPartLinkViewModel f62348d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(com.tplink.hellotp.util.b bVar, ThirdPartLinkViewModel thirdPartLinkViewModel) {
            super(bVar);
            this.f62348d = thirdPartLinkViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (!td0.c.c(iotResponse, IsLinkedResponse.class)) {
                this.f62348d.h0(ThirdPartLinkAppType.KASA, null);
                return;
            }
            Object data = iotResponse.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.IsLinkedResponse");
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.f62348d;
            ThirdPartLinkAppType thirdPartLinkAppType = ThirdPartLinkAppType.KASA;
            Boolean linked = ((IsLinkedResponse) data).getLinked();
            kotlin.jvm.internal.j.g(linked, "response.linked");
            thirdPartLinkViewModel.h0(thirdPartLinkAppType, new LinkingInfoResult(linked.booleanValue(), null, null, null, 14, null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            this.f62348d.h0(ThirdPartLinkAppType.KASA, null);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            this.f62348d.h0(ThirdPartLinkAppType.KASA, null);
        }
    }

    /* JADX INFO: compiled from: ThirdPartLinkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel$g", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ThirdPartLinkViewModel f62349d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(com.tplink.hellotp.util.b bVar, ThirdPartLinkViewModel thirdPartLinkViewModel) {
            super(bVar);
            this.f62349d = thirdPartLinkViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (td0.c.c(iotResponse, UnlinkResponse.class)) {
                MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = this.f62349d.W();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(ThirdPartLinkAppType.TAPO, new LinkingInfoResult(false, null, null, null, 14, null));
                mutableLiveDataW.postValue(linkedHashMap);
                this.f62349d.f0().postValue(1);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            this.f62349d.f0().postValue(-1);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            this.f62349d.f0().postValue(-1);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPartLinkViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.allLinkStateLiveData = new MutableLiveData<>();
        this.loadingLiveData = new SingleLiveEvent<>();
        this.doLinkedLiveData = new SingleLiveEvent<>();
        this.unlinkResultLiveData = new SingleLiveEvent<>();
        zp.a aVarG = u10.a.g();
        p7.a aVarA = s7.b.c(aVarG).a(TapoAlexaCloudRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "of(tcAccountContext).get…ory::class.java\n        )");
        this.tapoAlexaCloudRepository = (TapoAlexaCloudRepository) aVarA;
        p7.a aVarA2 = s7.b.c(aVarG).a(OAuthCloudRepository.class);
        kotlin.jvm.internal.j.g(aVarA2, "of(tcAccountContext).get…ory::class.java\n        )");
        this.authCloudRepository = (OAuthCloudRepository) aVarA2;
        p7.a aVarA3 = s7.b.c(aVarG).a(GoogleAssistantRepository.class);
        kotlin.jvm.internal.j.g(aVarA3, "of(tcAccountContext).get…ory::class.java\n        )");
        this.gaRepository = (GoogleAssistantRepository) aVarA3;
        p7.a aVarA4 = s7.b.c(aVarG).a(KasaCloudRepository.class);
        kotlin.jvm.internal.j.g(aVarA4, "of(tcAccountContext).get…ory::class.java\n        )");
        this.kasaCloudRepository = (KasaCloudRepository) aVarA4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(String str, LinkingInfoResult linkingInfoResult) {
        zd0.a aVarR = zd0.a.r();
        CreateAuthorizationRequest createAuthorizationRequest = new CreateAuthorizationRequest();
        Authorization authorization = new Authorization();
        authorization.setEmail(u10.a.i());
        authorization.setPassword(u10.a.j());
        authorization.setState(str);
        authorization.setScope("device_control");
        authorization.setNetwork(ExternalNetwork.amazon);
        createAuthorizationRequest.setAuthorization(authorization);
        UserContext userContextO = td0.c.o(aVarR);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(createAuthorizationRequest).userContext(userContextO).build(), new c(new b.C0358b().j(userContextO).f(), this, linkingInfoResult));
    }

    private final void L(SkillActiveParams skillActiveParams) throws UnsupportedEncodingException {
        this.loadingLiveData.postValue(Boolean.TRUE);
        zd0.a aVarR = zd0.a.r();
        LinkRequest linkRequestD0 = d0(skillActiveParams);
        UserContext userContextO = td0.c.o(aVarR);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(linkRequestD0).userContext(userContextO).build();
        kotlin.jvm.internal.j.g(iOTRequestBuild, "builder<Request>()\n     …ext)\n            .build()");
        ClientFactory.getAuthenticationClient().invoke(iOTRequestBuild, new d(new b.C0358b().j(userContextO).f(), this));
    }

    private final void M(SkillActiveParams skillActiveParams) {
        ze0.a aVarN = this.tapoAlexaCloudRepository.n(AppType.TAPO, skillActiveParams);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$doTapoA2ALActive$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.e0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarN.o(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.j
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.N(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.thirdpartlink.k
            @Override // df0.a
            public final void run() {
                ThirdPartLinkViewModel.O(this.f62360a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$doTapoA2ALActive$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.f("wss", "skill fail");
                this.this$0.X().postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.l
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.P(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.thirdpartlink.m
            @Override // df0.a
            public final void run() {
                ThirdPartLinkViewModel.Q(this.f62362a);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(ThirdPartLinkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.f("wss", "skill success");
        this$0.doLinkedLiveData.postValue(Boolean.TRUE);
        this$0.i0(ThirdPartLinkAppType.TAPO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(ThirdPartLinkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.loadingLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LinkRequest d0(SkillActiveParams skillActiveParams) throws UnsupportedEncodingException {
        LinkRequest linkRequest = new LinkRequest();
        linkRequest.setNetwork(ExternalNetwork.amazon);
        linkRequest.setState(skillActiveParams.getState());
        boolean zIsEmpty = TextUtils.isEmpty(skillActiveParams.getError());
        linkRequest.setPostProcessingRequired(Boolean.TRUE);
        linkRequest.setSuccess(Boolean.valueOf(zIsEmpty));
        if (zIsEmpty) {
            linkRequest.setAuthorizationCode(skillActiveParams.getCode());
            String strDecode = URLDecoder.decode(skillActiveParams.getScope(), "utf-8");
            kotlin.jvm.internal.j.g(strDecode, "decode(skillActiveParams.scope, \"utf-8\")");
            linkRequest.setAuthorizedPermissions(new Regex(SSLClient.WHITE_SPACE).split(strDecode, 0));
        } else {
            linkRequest.setErrorCode(skillActiveParams.getError());
        }
        return linkRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(ThirdPartLinkAppType thirdPartLinkAppType, LinkingInfoResult linkingInfoResult) {
        Map<ThirdPartLinkAppType, LinkingInfoResult> value = this.allLinkStateLiveData.getValue();
        if (value == null) {
            value = new EnumMap<>(ThirdPartLinkAppType.class);
        }
        if (linkingInfoResult == null) {
            linkingInfoResult = new LinkingInfoResult(false, null, null, null);
        }
        value.put(thirdPartLinkAppType, linkingInfoResult);
        this.allLinkStateLiveData.postValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(ThirdPartLinkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData = this$0.allLinkStateLiveData;
        Map<ThirdPartLinkAppType, LinkingInfoResult> value = mutableLiveData.getValue();
        if (value != null) {
            LinkingInfoResult linkingInfoResult = value.get(ThirdPartLinkAppType.TAPO);
            if (linkingInfoResult != null) {
                linkingInfoResult.setLinkStatus(false);
            }
        } else {
            value = null;
        }
        mutableLiveData.postValue(value);
        this$0.unlinkResultLiveData.postValue(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(ThirdPartLinkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData = this$0.allLinkStateLiveData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(ThirdPartLinkAppType.TAPO, new LinkingInfoResult(false, null, null, null, 14, null));
        mutableLiveData.postValue(linkedHashMap);
        this$0.unlinkResultLiveData.postValue(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final boolean I() {
        zp.a aVarG = u10.a.g();
        String cloudUserName = aVarG.e().getCloudUserName();
        if (TextUtils.isEmpty(cloudUserName)) {
            return false;
        }
        boolean zM = r10.d.H0().M(cloudUserName);
        if (!zM) {
            List<ALKasaDevice> value = ((TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class)).D1().getValue();
            if (!(value == null || value.isEmpty())) {
                zM = true;
            }
            r10.d.H0().u1(cloudUserName, zM);
        }
        return zM;
    }

    public final void K(ThirdPartLinkAppType appType, SkillActiveParams skillActiveParams) throws UnsupportedEncodingException {
        kotlin.jvm.internal.j.h(appType, "appType");
        kotlin.jvm.internal.j.h(skillActiveParams, "skillActiveParams");
        int i11 = b.f62342a[appType.ordinal()];
        if (i11 == 1) {
            M(skillActiveParams);
        } else {
            if (i11 != 2) {
                return;
            }
            L(skillActiveParams);
        }
    }

    public final void R() {
        zd0.a aVarR = zd0.a.r();
        IsLinkedRequest isLinkedRequest = new IsLinkedRequest();
        isLinkedRequest.setNetwork(ExternalNetwork.amazon);
        isLinkedRequest.setCreateAuthorization(Boolean.TRUE);
        UserContext userContextO = td0.c.o(aVarR);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(isLinkedRequest).userContext(userContextO).build();
        kotlin.jvm.internal.j.g(iOTRequestBuild, "builder<Request>()\n     …ext)\n            .build()");
        ClientFactory.getAuthenticationClient().invoke(iOTRequestBuild, new e(new b.C0358b().j(userContextO).f(), this));
    }

    public final void S() {
        ze0.q<AppToAppLinkStatusResult> qVarP = this.tapoAlexaCloudRepository.p(AppType.TAPO);
        final yf0.l<AppToAppLinkStatusResult, pf0.j> lVar = new yf0.l<AppToAppLinkStatusResult, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$getAlexaTapoSkillLinkInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AppToAppLinkStatusResult appToAppLinkStatusResult) {
                invoke2(appToAppLinkStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AppToAppLinkStatusResult appToAppLinkStatusResult) {
                AppToAppLinkStatusResult.AppToAppLinking.Platform android2;
                AppToAppLinkStatusResult.AppToAppLinking.Platform ios;
                LinkingInfoResult linkingInfoResult = null;
                appToAppLinkingUrl = null;
                String appToAppLinkingUrl = null;
                if (appToAppLinkStatusResult != null) {
                    boolean linkStatus = appToAppLinkStatusResult.getLinkStatus();
                    String authorizationUrl = appToAppLinkStatusResult.getAuthorizationUrl();
                    AppToAppLinkStatusResult.AppToAppLinking appToAppLinking = appToAppLinkStatusResult.getAppToAppLinking();
                    String appToAppLinkingUrl2 = (appToAppLinking == null || (ios = appToAppLinking.getIos()) == null) ? null : ios.getAppToAppLinkingUrl();
                    AppToAppLinkStatusResult.AppToAppLinking appToAppLinking2 = appToAppLinkStatusResult.getAppToAppLinking();
                    if (appToAppLinking2 != null && (android2 = appToAppLinking2.getAndroid()) != null) {
                        appToAppLinkingUrl = android2.getAppToAppLinkingUrl();
                    }
                    linkingInfoResult = new LinkingInfoResult(linkStatus, authorizationUrl, appToAppLinkingUrl2, appToAppLinkingUrl);
                }
                this.this$0.h0(ThirdPartLinkAppType.TAPO, linkingInfoResult);
            }
        };
        ze0.q<AppToAppLinkStatusResult> qVarG = qVarP.G(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.n
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.T(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$getAlexaTapoSkillLinkInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.h0(ThirdPartLinkAppType.TAPO, null);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.o
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.U(lVar2, obj);
            }
        }).L0();
    }

    public final void V(ThirdPartLinkNetworkType networkType) {
        kotlin.jvm.internal.j.h(networkType, "networkType");
        for (ThirdPartLinkAppType thirdPartLinkAppType : ThirdPartLinkAppType.values()) {
            c0(networkType, thirdPartLinkAppType);
        }
    }

    public final MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> W() {
        return this.allLinkStateLiveData;
    }

    public final SingleLiveEvent<Boolean> X() {
        return this.doLinkedLiveData;
    }

    public final void Y() {
        zd0.a aVarR = zd0.a.r();
        IsLinkedRequest isLinkedRequest = new IsLinkedRequest();
        isLinkedRequest.setAppType(AppType.TAPO);
        isLinkedRequest.setNetwork(ExternalNetwork.tplink);
        isLinkedRequest.setCreateAuthorization(Boolean.FALSE);
        isLinkedRequest.setRequestSource("app");
        isLinkedRequest.setClientId(q60.a.g(com.tplink.libtpgoogleassistant.config.AppType.KASA));
        UserContext userContextO = td0.c.o(aVarR);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(isLinkedRequest).userContext(userContextO).build();
        kotlin.jvm.internal.j.g(iOTRequestBuild, "builder<Request>()\n     …ext)\n            .build()");
        ClientFactory.getAuthenticationClient().invoke(iOTRequestBuild, new f(new b.C0358b().j(userContextO).f(), this));
    }

    @SuppressLint({"CheckResult"})
    public final void Z() {
        ze0.q<GoogleAssistantLinkInfoResult> qVarM = this.gaRepository.m(AppType.TAPO);
        final yf0.l<GoogleAssistantLinkInfoResult, pf0.j> lVar = new yf0.l<GoogleAssistantLinkInfoResult, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$getGoogleTapoLinkInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(GoogleAssistantLinkInfoResult googleAssistantLinkInfoResult) {
                invoke2(googleAssistantLinkInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GoogleAssistantLinkInfoResult googleAssistantLinkInfoResult) {
                ThirdPartLinkViewModel thirdPartLinkViewModel = this.this$0;
                ThirdPartLinkAppType thirdPartLinkAppType = ThirdPartLinkAppType.TAPO;
                Boolean linked = googleAssistantLinkInfoResult.getLinked();
                kotlin.jvm.internal.j.g(linked, "it.linked");
                thirdPartLinkViewModel.h0(thirdPartLinkAppType, new LinkingInfoResult(linked.booleanValue(), null, null, null, 14, null));
            }
        };
        df0.g<? super GoogleAssistantLinkInfoResult> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.a
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.a0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$getGoogleTapoLinkInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.h0(ThirdPartLinkAppType.TAPO, null);
            }
        };
        qVarM.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.i
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.b0(lVar2, obj);
            }
        });
    }

    public final void c0(ThirdPartLinkNetworkType networkType, ThirdPartLinkAppType appType) {
        kotlin.jvm.internal.j.h(networkType, "networkType");
        kotlin.jvm.internal.j.h(appType, "appType");
        this.loadingLiveData.postValue(Boolean.TRUE);
        int i11 = b.f62343b[networkType.ordinal()];
        if (i11 == 1) {
            int i12 = b.f62342a[appType.ordinal()];
            if (i12 == 1) {
                S();
                return;
            } else {
                if (i12 != 2) {
                    return;
                }
                R();
                return;
            }
        }
        if (i11 != 2) {
            return;
        }
        int i13 = b.f62342a[appType.ordinal()];
        if (i13 == 1) {
            Z();
        } else {
            if (i13 != 2) {
                return;
            }
            Y();
        }
    }

    public final SingleLiveEvent<Boolean> e0() {
        return this.loadingLiveData;
    }

    public final SingleLiveEvent<Integer> f0() {
        return this.unlinkResultLiveData;
    }

    public final void g0(ThirdPartLinkAppType appType, Uri uri) {
        LinkingInfoResult linkingInfoResult;
        kotlin.jvm.internal.j.h(appType, "appType");
        if (uri != null) {
            String queryParameter = uri.getQueryParameter("error");
            String queryParameter2 = uri.getQueryParameter("code");
            String queryParameter3 = uri.getQueryParameter(DefaultStatesBean.KEY_STATE);
            if ("access_denied".equals(queryParameter)) {
                this.loadingLiveData.postValue(Boolean.FALSE);
                return;
            }
            Map<ThirdPartLinkAppType, LinkingInfoResult> value = this.allLinkStateLiveData.getValue();
            String str = "";
            for (KeyValue keyValue : new URLBuilder((value == null || (linkingInfoResult = value.get(appType)) == null) ? null : linkingInfoResult.getAndroidUrl()).getQueryParams()) {
                if (kotlin.jvm.internal.j.c("scope", keyValue.getKey())) {
                    Object value2 = keyValue.getValue();
                    kotlin.jvm.internal.j.f(value2, "null cannot be cast to non-null type kotlin.String");
                    str = (String) value2;
                }
            }
            SkillActiveParams skillActiveParams = new SkillActiveParams();
            skillActiveParams.setCode(queryParameter2);
            skillActiveParams.setError(queryParameter);
            skillActiveParams.setScope(str);
            skillActiveParams.setState(queryParameter3);
            pf0.j jVar = pf0.j.f86523a;
            K(appType, skillActiveParams);
        }
    }

    public final void i0(ThirdPartLinkAppType appType) {
        kotlin.jvm.internal.j.h(appType, "appType");
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData = this.allLinkStateLiveData;
        Map<ThirdPartLinkAppType, LinkingInfoResult> value = mutableLiveData.getValue();
        if (value != null) {
            LinkingInfoResult linkingInfoResult = value.get(appType);
            if (linkingInfoResult != null) {
                linkingInfoResult.setLinkStatus(true);
            }
        } else {
            value = null;
        }
        mutableLiveData.postValue(value);
    }

    public final void j0(ThirdPartLinkAppType appType) {
        kotlin.jvm.internal.j.h(appType, "appType");
        int i11 = b.f62342a[appType.ordinal()];
        if (i11 == 1) {
            o0();
        } else {
            if (i11 != 2) {
                return;
            }
            k0();
        }
    }

    public final void k0() {
        KasaCloudRepository kasaCloudRepository = this.kasaCloudRepository;
        UserContext userContextO = td0.c.o(zd0.a.r());
        kotlin.jvm.internal.j.g(userContextO, "getUserContext(AppConfig.getAppConfig())");
        ze0.q<IOTResponse<?>> qVarJ = kasaCloudRepository.j(userContextO);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkAlexaKasaAccount$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.e0().postValue(Boolean.TRUE);
            }
        };
        ze0.q<IOTResponse<?>> qVarH = qVarJ.H(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.c
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.l0(lVar, obj);
            }
        });
        final yf0.l<IOTResponse<?>, pf0.j> lVar2 = new yf0.l<IOTResponse<?>, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkAlexaKasaAccount$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IOTResponse<?> iOTResponse) {
                invoke2(iOTResponse);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IOTResponse<?> iOTResponse) {
                if (!td0.c.c(iOTResponse, UnlinkResponse.class)) {
                    this.this$0.f0().postValue(-1);
                    return;
                }
                MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = this.this$0.W();
                Map<ThirdPartLinkAppType, LinkingInfoResult> value = this.this$0.W().getValue();
                if (value != null) {
                    LinkingInfoResult linkingInfoResult = value.get(ThirdPartLinkAppType.KASA);
                    if (linkingInfoResult != null) {
                        linkingInfoResult.setLinkStatus(false);
                    }
                } else {
                    value = null;
                }
                mutableLiveDataW.postValue(value);
                this.this$0.f0().postValue(1);
            }
        };
        ze0.q<IOTResponse<?>> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.d
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.m0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkAlexaKasaAccount$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                if ((th2 instanceof IoTException) && ((IoTException) th2).getErrCode() == -99149) {
                    this.this$0.f0().postValue(-2);
                } else {
                    this.this$0.f0().postValue(-1);
                }
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.e
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.n0(lVar3, obj);
            }
        }).L0();
    }

    public final void o0() {
        ze0.a aVarT = this.tapoAlexaCloudRepository.t(AppType.TAPO);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkAlexaTapoAccount$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.e0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarT.o(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.p
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.p0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.thirdpartlink.q
            @Override // df0.a
            public final void run() {
                ThirdPartLinkViewModel.q0(this.f62366a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkAlexaTapoAccount$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                if ((th2 instanceof NbuCloudException) && ((NbuCloudException) th2).getErrorCode() == -70004) {
                    this.this$0.f0().postValue(-2);
                } else {
                    this.this$0.f0().postValue(-1);
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.b
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.r0(lVar2, obj);
            }
        }).C();
    }

    public final void s0(ThirdPartLinkAppType thirdPartLinkAppType) {
        int i11 = thirdPartLinkAppType == null ? -1 : b.f62342a[thirdPartLinkAppType.ordinal()];
        if (i11 == 1) {
            u0();
        } else {
            if (i11 != 2) {
                return;
            }
            t0();
        }
    }

    public final void t0() {
        this.unlinkResultLiveData.postValue(-100);
        UnlinkRequest unlinkRequest = new UnlinkRequest();
        unlinkRequest.setNetwork(ExternalNetwork.tplink);
        unlinkRequest.setClientId(q60.a.g(com.tplink.libtpgoogleassistant.config.AppType.KASA));
        unlinkRequest.setNotifyPartner(Boolean.TRUE);
        UserContext userContextO = td0.c.o(zd0.a.r());
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(unlinkRequest).userContext(userContextO).build(), new g(new b.C0358b().j(userContextO).f(), this));
    }

    public final void u0() {
        ze0.a aVarO = this.gaRepository.o(AppType.TAPO);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkGoogleTapoAccount$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.f0().postValue(-100);
            }
        };
        ze0.a aVarL = aVarO.o(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.f
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.v0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.thirdpartlink.g
            @Override // df0.a
            public final void run() {
                ThirdPartLinkViewModel.w0(this.f62356a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel$unlinkGoogleTapoAccount$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.f0().postValue(-1);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.thirdpartlink.h
            @Override // df0.g
            public final void accept(Object obj) {
                ThirdPartLinkViewModel.x0(lVar2, obj);
            }
        }).C();
    }
}

package com.tplink.libkasaapi.repository;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libkasaapi.repository.KasaCloudRepository;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.UnlinkRequest;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import n7.b;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: KasaCloudRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004J\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/libkasaapi/repository/KasaCloudRepository;", "Ls7/a;", "Lcom/tplinkra/iotclient/CloudClient;", "cloudClient", "Lcom/tplinkra/iot/IOTRequest;", StreamControlType.REQUEST, "Lcom/tplinkra/android/AndroidResponseHandler;", "responseHandler", "Lpf0/j;", "f", "Lze0/q;", "Lcom/tplinkra/iot/IOTResponse;", "h", "Lcom/tplinkra/iot/UserContext;", "userContext", "j", "", "g", "()Ljava/lang/Boolean;", "Landroidx/lifecycle/MutableLiveData;", "e", "Landroidx/lifecycle/MutableLiveData;", "hasBindThirdClient", "Ln7/b;", "accountContext", "<init>", "(Ln7/b;)V", "libkasaapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCloudRepository extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> hasBindThirdClient;

    /* JADX INFO: compiled from: KasaCloudRepository.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/libkasaapi/repository/KasaCloudRepository$a", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "d", "g", "f", "libkasaapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r<IOTResponse<?>> f65692c;

        a(r<IOTResponse<?>> rVar) {
            this.f65692c = rVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            if (iOTResponse != null) {
                this.f65692c.onNext(iOTResponse);
            }
            this.f65692c.onComplete();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            if (iOTResponse == null) {
                this.f65692c.onError(new IoTException(-10004, "KasaClient postRequest onException response is null"));
            } else {
                Integer errorCode = iOTResponse.getErrorCode();
                this.f65692c.onError(new IoTException(errorCode == null ? -10003 : errorCode.intValue(), iOTResponse.getMsg()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            if (iOTResponse == null) {
                this.f65692c.onError(new IoTException(MediaException.INVALID_DATA, "KasaClient postRequest onFailed response is null"));
            } else {
                Integer errorCode = iOTResponse.getErrorCode();
                this.f65692c.onError(new IoTException(errorCode == null ? MediaException.CONNECTION_ERROR : errorCode.intValue(), iOTResponse.getMsg()));
            }
        }
    }

    public KasaCloudRepository(b bVar) {
        super(bVar);
        this.hasBindThirdClient = new MutableLiveData<>();
    }

    private final void f(CloudClient cloudClient, IOTRequest<?> iOTRequest, AndroidResponseHandler androidResponseHandler) {
        if (cloudClient == null) {
            androidResponseHandler.g(new IOTResponse(IOTResponseStatus.ERROR, "cloudClient is null"));
        } else {
            cloudClient.invoke(iOTRequest, androidResponseHandler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(KasaCloudRepository this$0, CloudClient cloudClient, IOTRequest request, r it) {
        j.h(this$0, "this$0");
        j.h(cloudClient, "$cloudClient");
        j.h(request, "$request");
        j.h(it, "it");
        this$0.f(cloudClient, request, new a(it));
    }

    public final Boolean g() {
        return this.hasBindThirdClient.getValue();
    }

    public final q<IOTResponse<?>> h(final CloudClient cloudClient, final IOTRequest<?> request) {
        j.h(cloudClient, "cloudClient");
        j.h(request, "request");
        q<IOTResponse<?>> qVarO = q.o(new s() { // from class: z10.a
            @Override // ze0.s
            public final void subscribe(r rVar) {
                KasaCloudRepository.i(this.f93505a, cloudClient, request, rVar);
            }
        });
        j.g(qVarO, "create {\n            doC…\n            })\n        }");
        return qVarO;
    }

    public final q<IOTResponse<?>> j(UserContext userContext) {
        j.h(userContext, "userContext");
        IOTRequest.RequestBuilder requestBuilderBuilder = IOTRequest.builder();
        UnlinkRequest unlinkRequest = new UnlinkRequest();
        unlinkRequest.setNetwork(ExternalNetwork.amazon);
        IOTRequest<?> alexaIOTRequest = requestBuilderBuilder.request(unlinkRequest).userContext(userContext).build();
        CloudClient cloudClient = ClientFactory.getAuthenticationClient();
        j.g(cloudClient, "cloudClient");
        j.g(alexaIOTRequest, "alexaIOTRequest");
        return h(cloudClient, alexaIOTRequest);
    }
}

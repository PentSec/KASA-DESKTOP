package zd;

import com.tplink.hellotp.util.b;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.IsLinkedRequest;
import com.tplinkra.iot.authentication.impl.IsLinkedResponse;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GoogleDeepLinkPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lzd/c;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lzd/b;", "Lzd/a;", "Lpf0/j;", "u3", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends com.tplink.hellotp.ui.mvp.a<b> implements zd.a {

    /* JADX INFO: compiled from: GoogleDeepLinkPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"zd/c$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f93772d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, c cVar) {
            super(bVar);
            this.f93772d = cVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (td0.c.c(iotResponse, IsLinkedResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.IsLinkedResponse");
                Boolean isLinked = ((IsLinkedResponse) data).getLinked();
                b bVarB8 = this.f93772d.B8();
                if (bVarB8 != null) {
                    j.g(isLinked, "isLinked");
                    bVarB8.Wg(isLinked.booleanValue());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
        }
    }

    @Override // zd.a
    public void u3() {
        IsLinkedRequest isLinkedRequest = new IsLinkedRequest();
        isLinkedRequest.setNetwork(ExternalNetwork.tplink);
        isLinkedRequest.setAppType(AppType.KASA);
        isLinkedRequest.setRequestSource("app");
        isLinkedRequest.setClientId(!m.j() ? "bc5ff2f0-f696-461b-9bdc-2ef0ce893250" : "be9b53b0-c777-4a2b-b16e-3c3b9a3d3bce");
        isLinkedRequest.setCreateAuthorization(Boolean.FALSE);
        UserContext userContextO = td0.c.o(zd0.a.r());
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(isLinkedRequest).userContext(userContextO).build(), new a(new b.C0358b().j(userContextO).f(), this));
    }
}

package zd;

import com.tplink.hellotp.util.b;
import com.tplink.libbaseui.base.core.m;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.UnlinkRequest;
import com.tplinkra.iot.authentication.impl.UnlinkResponse;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GoogleDeepLinkedPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lzd/i;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lzd/e;", "Lzd/d;", "", "errorCode", "Lpf0/j;", "E8", "y2", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class i extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: compiled from: GoogleDeepLinkedPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"zd/i$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f93777d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, i iVar) {
            super(bVar);
            this.f93777d = iVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            e eVarB8;
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (!td0.c.c(iotResponse, UnlinkResponse.class) || (eVarB8 = this.f93777d.B8()) == null) {
                return;
            }
            eVarB8.Hf();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            this.f93777d.E8(Utils.J(iotResponse.getErrorCode(), 0));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            this.f93777d.E8(Utils.J(iotResponse.getErrorCode(), 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E8(int i11) {
        if (i11 == -99149) {
            e eVarB8 = B8();
            if (eVarB8 != null) {
                eVarB8.qb();
                return;
            }
            return;
        }
        e eVarB82 = B8();
        if (eVarB82 != null) {
            eVarB82.C7();
        }
    }

    @Override // zd.d
    public void y2() {
        UnlinkRequest unlinkRequest = new UnlinkRequest();
        unlinkRequest.setNetwork(ExternalNetwork.tplink);
        unlinkRequest.setClientId(!m.j() ? "bc5ff2f0-f696-461b-9bdc-2ef0ce893250" : "be9b53b0-c777-4a2b-b16e-3c3b9a3d3bce");
        unlinkRequest.setNotifyPartner(Boolean.TRUE);
        UserContext userContextO = td0.c.o(zd0.a.r());
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(unlinkRequest).userContext(userContextO).build(), new a(new b.C0358b().j(userContextO).f(), this));
    }
}

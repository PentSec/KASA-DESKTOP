package com.tplink.hellotp.features.clientlist.smartrouter.setnickname;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.SetClientNicknameRequest;
import com.tplinkra.iot.devices.router.impl.SetClientNicknameResponse;
import com.tplinkra.iot.devices.router.impl.SetNickNameErrorStatus;
import u7.p;

/* JADX INFO: compiled from: SetNicknamePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.clientlist.smartrouter.setnickname.b> implements com.tplink.hellotp.features.clientlist.smartrouter.setnickname.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f12437e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    DeviceContext f12438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    UserContext f12439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Resources f12440d;

    /* JADX INFO: compiled from: SetNicknamePresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetClientNicknameResponse.class) && c.this.C8()) {
                c.this.B8().qg();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                if (iOTResponse.getData() != null && (iOTResponse.getData() instanceof SetClientNicknameResponse)) {
                    if (c.this.C8()) {
                        c.this.E8(iOTResponse);
                    }
                } else if (TextUtils.isEmpty(iOTResponse.getMsg()) && c.this.C8()) {
                    c.this.B8().b(iOTResponse.getMsg());
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().onFinish();
            }
        }
    }

    /* JADX INFO: compiled from: SetNicknamePresenter.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12442a;

        static {
            int[] iArr = new int[SetNickNameErrorStatus.values().length];
            f12442a = iArr;
            try {
                iArr[SetNickNameErrorStatus.NICKNAME_ALREADY_EXISTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext, Resources resources) {
        this.f12438b = deviceContext;
        this.f12439c = userContext;
        this.f12440d = resources;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E8(IOTResponse iOTResponse) {
        SetClientNicknameResponse setClientNicknameResponse = (SetClientNicknameResponse) iOTResponse.getData();
        if (setClientNicknameResponse.getSetNickNameErrorStatus() != null) {
            B8().b(G8(setClientNicknameResponse.getSetNickNameErrorStatus()));
        }
    }

    @Nullable
    private AbstractSmartDevice F8() {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(this.f12438b.getDeviceType(), this.f12438b.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f12437e, "Failed to resolve device", e11);
            return null;
        }
    }

    private String G8(SetNickNameErrorStatus setNickNameErrorStatus) {
        return b.f12442a[setNickNameErrorStatus.ordinal()] != 1 ? this.f12440d.getString(p.sr20_set_nickname_error_msg_2) : this.f12440d.getString(p.sr20_set_nickname_error_msg_1);
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.setnickname.a
    public void v0(String str, String str2) {
        SetClientNicknameRequest setClientNicknameRequest = new SetClientNicknameRequest();
        setClientNicknameRequest.setNickname(str);
        setClientNicknameRequest.setClientMacAddress(str2);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setClientNicknameRequest).withUserContext(this.f12439c).withDeviceContext(this.f12438b).build();
        AbstractSmartDevice abstractSmartDeviceF8 = F8();
        if (abstractSmartDeviceF8 == null) {
            return;
        }
        abstractSmartDeviceF8.invoke(iOTRequestBuild, new a());
    }
}

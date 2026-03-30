package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.os.AsyncTask;
import com.tplink.hellotp.model.LightPreferredState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SBEditPresetPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f17168c = "com.tplink.hellotp.features.devicesettings.smartbulb_old.f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x7.i f17169b;

    /* JADX INFO: compiled from: SBEditPresetPresenter.java */
    class a extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb_old.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SBEditPresetPresenter.java */
        class C0295a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ SmartBulb f17171c;

            C0295a(SmartBulb smartBulb) {
                this.f17171c = smartBulb;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                List<LightState> preferredStates = ((GetPreferredStateResponse) iOTResponse.getData()).getPreferredStates();
                ArrayList arrayList = new ArrayList();
                for (LightState lightState : preferredStates) {
                    LightPreferredState lightPreferredState = new LightPreferredState(lightState.getIndex().intValue(), lightState.getHue().intValue(), lightState.getSaturation().intValue(), lightState.getBrightness().intValue(), lightState.getColorTemperature().intValue());
                    if (this.f17171c.getColorCapacity() == SmartBulb.ColorCapacity.DIMMABLE) {
                        lightPreferredState.colorTemp = cn.f.f2111v.intValue();
                    }
                    arrayList.add(lightPreferredState);
                }
                if (f.this.C8()) {
                    f.this.B8().x9(arrayList);
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.b(f.f17168c, "Get preferred state exception: " + iOTResponse.getMsg());
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.b(f.f17168c, "Get preferred state failed: " + iOTResponse.getMsg());
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            SmartBulb smartBulb = (SmartBulb) zd0.c.i().b();
            new com.tplinkra.light.lball.SmartBulb(MessageBrokerFactory.getDefaultMessageBroker()).invoke(new IOTRequest(ContextFactory.b(td0.c.o(zd0.a.r()), smartBulb.getDeviceContext()), new GetPreferredStateRequest()), new C0295a(smartBulb));
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            super.onPostExecute(r12);
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
        }
    }

    public f(x7.i iVar) {
        this.f17169b = iVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.d
    public void k4() {
        new a().execute(new Void[0]);
    }
}

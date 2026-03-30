package o80;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlinx.coroutines.j0;
import ze0.q;

/* JADX INFO: compiled from: EmptyKasaCommonProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iKasaCommonProvider {
    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> A(DeviceContext deviceContext, j0 j0Var) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> D() {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public MutableLiveData<Integer> K() {
        return null;
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> L(DeviceContext deviceContext) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public MutableLiveData<Boolean> S() {
        return new MutableLiveData<>();
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Integer> X(int i11) {
        return q.h0(0);
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<List<LightState>> c0(DeviceContext deviceContext, boolean z11) {
        return q.h0(null);
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<RetrieveActivityResponse> f(String str) {
        return null;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyKasaCareProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> l(DeviceContext deviceContext, LightState lightState) {
        return null;
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public String v() {
        return "";
    }
}

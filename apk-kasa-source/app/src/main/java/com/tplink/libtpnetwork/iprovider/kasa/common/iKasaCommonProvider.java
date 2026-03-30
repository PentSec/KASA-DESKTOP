package com.tplink.libtpnetwork.iprovider.kasa.common;

import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlinx.coroutines.j0;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface iKasaCommonProvider extends IProvider {
    q<Boolean> A(DeviceContext deviceContext, j0 j0Var);

    q<Boolean> D();

    MutableLiveData<Integer> K();

    q<Boolean> L(DeviceContext deviceContext);

    MutableLiveData<Boolean> S();

    q<Integer> X(int i11);

    q<List<LightState>> c0(DeviceContext deviceContext, boolean z11);

    q<RetrieveActivityResponse> f(String str);

    q<Boolean> l(DeviceContext deviceContext, LightState lightState);

    String v();
}

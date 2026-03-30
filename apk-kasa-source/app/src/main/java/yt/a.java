package yt;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.iot.m;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider;
import ze0.q;

/* JADX INFO: compiled from: TapoCameraUtilsProvider.java */
/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/tapocamerautils/utils")
public class a implements ITapoCameraUtilsProvider {
    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public boolean I(String str) {
        return yz.b.h(str);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public ServiceList b(String str) {
        return m.w(str);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public q<ServiceList> i(String str) {
        return m.v(str);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.e("TapoCameraUtilsProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public boolean p(ComponentType componentType, String str) {
        return m.g(componentType, str);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public boolean t(String str) {
        return yz.b.f(str);
    }
}

package p80;

import android.content.Context;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider;
import ze0.q;

/* JADX INFO: compiled from: EmptyTapoCameraUtilsProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements ITapoCameraUtilsProvider {
    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public boolean I(String str) {
        return false;
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public ServiceList b(String str) {
        return null;
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public q<ServiceList> i(String str) {
        return q.K();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.e("EmptyTapoCameraUtilsProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public boolean p(ComponentType componentType, String str) {
        return false;
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider
    public boolean t(String str) {
        return false;
    }
}

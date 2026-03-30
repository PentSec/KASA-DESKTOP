package com.tplink.iot.adapter.iothub;

import android.app.Activity;
import com.tplink.iot.adapter.home.RoomDeviceListAdapter;
import com.tplink.iot.model.home.LocalDeviceBean;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nt.g;
import nt.k;

/* JADX INFO: loaded from: classes4.dex */
public class HubChildDeviceListAdapter extends RoomDeviceListAdapter {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, List<g>> f24382o;

    public HubChildDeviceListAdapter(Activity activity) {
        super(activity);
        this.f24382o = new LinkedHashMap();
    }

    @Override // com.tplink.iot.adapter.home.RoomDeviceListAdapter
    public void r(List<g> list) {
        this.f24311b.clear();
        this.f24382o.clear();
        if (list != null && !list.isEmpty()) {
            for (g gVar : list) {
                if (gVar instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                    if (localDeviceBean.g() != null) {
                        String strN = RoomDeviceListAdapter.n(this.f24310a, localDeviceBean.g().getDeviceType(), localDeviceBean.g());
                        List<g> list2 = this.f24382o.get(strN);
                        if (list2 == null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(gVar);
                            this.f24382o.put(strN, arrayList);
                        } else {
                            list2.add(gVar);
                        }
                    }
                }
            }
        }
        for (String str : this.f24382o.keySet()) {
            List<g> list3 = this.f24382o.get(str);
            if (list3 != null) {
                this.f24311b.add(new k(str + " (" + list3.size() + ")"));
                this.f24311b.addAll(list3);
            }
        }
        if (this.f24382o.size() == 1 && !this.f24317i) {
            this.f24311b.remove(0);
        }
        notifyDataSetChanged();
    }
}

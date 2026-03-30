package com.tplink.libtpmediastatistics.stat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConnInfoCollect {
    private List<CameraConnInfo> localConnInfoList = new ArrayList();
    private List<CameraConnInfo> relayConnInfoList = new ArrayList();
    private List<CameraConnInfo> p2pConnInfoList = new ArrayList();
    private List<CameraConnInfo> upnpConnInfoList = new ArrayList();

    public void addLocalConnInfoList(CameraConnInfo localConnInfo) {
        this.localConnInfoList.add(localConnInfo);
    }

    public void addP2pConnInfoList(CameraConnInfo p2pConnInfo) {
        this.p2pConnInfoList.add(p2pConnInfo);
    }

    public void addRelayConnInfoList(CameraConnInfo relayConnInfo) {
        this.relayConnInfoList.add(relayConnInfo);
    }

    public void addUpnpConnInfoList(CameraConnInfo upnpConnInfo) {
        this.upnpConnInfoList.add(upnpConnInfo);
    }

    public List<CameraConnInfo> getLocalConnInfoList() {
        return this.localConnInfoList;
    }

    public List<CameraConnInfo> getP2pConnInfoList() {
        return this.p2pConnInfoList;
    }

    public List<CameraConnInfo> getRelayConnInfoList() {
        return this.relayConnInfoList;
    }

    public List<CameraConnInfo> getUpnpConnInfoList() {
        return this.upnpConnInfoList;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        List<CameraConnInfo> list = this.localConnInfoList;
        if (list != null && !list.isEmpty()) {
            sb2.append("local:\n");
            Iterator<CameraConnInfo> it = this.localConnInfoList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                sb2.append("\n");
            }
        }
        List<CameraConnInfo> list2 = this.upnpConnInfoList;
        if (list2 != null && !list2.isEmpty()) {
            sb2.append("upnp:\n");
            Iterator<CameraConnInfo> it2 = this.upnpConnInfoList.iterator();
            while (it2.hasNext()) {
                sb2.append(it2.next().toString());
                sb2.append("\n");
            }
        }
        List<CameraConnInfo> list3 = this.p2pConnInfoList;
        if (list3 != null && !list3.isEmpty()) {
            sb2.append("p2p:\n");
            Iterator<CameraConnInfo> it3 = this.p2pConnInfoList.iterator();
            while (it3.hasNext()) {
                sb2.append(it3.next().toString());
                sb2.append("\n");
            }
        }
        List<CameraConnInfo> list4 = this.relayConnInfoList;
        if (list4 != null && !list4.isEmpty()) {
            sb2.append("relay:\n");
            Iterator<CameraConnInfo> it4 = this.relayConnInfoList.iterator();
            while (it4.hasNext()) {
                sb2.append(it4.next().toString());
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}

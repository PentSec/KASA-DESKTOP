package com.tplink.softapconfig;

import android.text.TextUtils;
import com.tplinkra.iot.devices.common.AccessPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import x7.l;

/* JADX INFO: loaded from: classes6.dex */
public class TPScanResult implements Serializable {
    public static final int KETYTYPE_UNKNOWN = -1;
    public static final int KEYTYPE_NONE = 0;
    public static final int KEYTYPE_WEP = 1;
    public static final int KEYTYPE_WPA2_PSK = 3;
    public static final int KEYTYPE_WPA_EAP = 4;
    public static final int KEYTYPE_WPA_PSK = 2;
    private static Comparator<TPScanResult> scanResultComparator = new a();
    private static final long serialVersionUID = 1232602213500646912L;
    private String bssid;
    private Integer channel;
    private Integer cipherType;
    private int keyType;
    private Integer rssi;
    private String ssid;

    class a implements Comparator<TPScanResult> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TPScanResult tPScanResult, TPScanResult tPScanResult2) {
            if (tPScanResult == null || tPScanResult2 == null || tPScanResult2.getRssi() == null || tPScanResult.getRssi() == null) {
                return -1;
            }
            return tPScanResult2.getRssi().compareTo(tPScanResult.getRssi());
        }
    }

    public TPScanResult(String str, int i11) {
        this.ssid = str;
        this.keyType = i11;
    }

    private static List<TPScanResult> getDuplicateScanResults(List<TPScanResult> list) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            TPScanResult tPScanResult = list.get(i11);
            String ssid = tPScanResult.getSSID();
            boolean[] zArr = {false, false};
            if (tPScanResult.getChannel() != null) {
                boolean zE = l.x().E(tPScanResult.getChannel().intValue());
                if (map.containsKey(ssid)) {
                    boolean[] zArr2 = (boolean[]) map.get(tPScanResult.getSSID());
                    Boolean boolValueOf = Boolean.valueOf(((boolean[]) map.get(tPScanResult.getSSID()))[0]);
                    Boolean boolValueOf2 = Boolean.valueOf(((boolean[]) map.get(tPScanResult.getSSID()))[1]);
                    if (boolValueOf.booleanValue() == zE || boolValueOf2.booleanValue() == (!zE)) {
                        arrayList.add(tPScanResult);
                    } else {
                        if (zE) {
                            zArr2[0] = true;
                        } else {
                            zArr2[1] = true;
                        }
                        map.put(ssid, zArr2);
                    }
                } else {
                    if (zE) {
                        zArr[0] = true;
                    } else {
                        zArr[1] = true;
                    }
                    map.put(ssid, zArr);
                }
            } else if (map.containsKey(ssid)) {
                arrayList.add(tPScanResult);
            } else {
                map.put(ssid, zArr);
            }
        }
        return arrayList;
    }

    public static void sortTPScanResults(List<TPScanResult> list, String str) {
        List<TPScanResult> duplicateScanResults = getDuplicateScanResults(list);
        if (duplicateScanResults.size() > 0) {
            list.removeAll(duplicateScanResults);
        }
        Collections.sort(list, scanResultComparator);
        for (TPScanResult tPScanResult : list) {
            if (tPScanResult.getSSID() != null && !TextUtils.isEmpty(str) && tPScanResult.getSSID().equals(str)) {
                list.remove(list.indexOf(tPScanResult));
                list.add(0, tPScanResult);
                return;
            }
        }
    }

    public String getBssid() {
        return this.bssid;
    }

    public Integer getChannel() {
        return this.channel;
    }

    public Integer getCipherType() {
        return this.cipherType;
    }

    public int getKeyType() {
        return this.keyType;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public String getSSID() {
        return this.ssid;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setChannel(Integer num) {
        this.channel = num;
    }

    public void setCipherType(Integer num) {
        this.cipherType = num;
    }

    public void setKeyType(int i11) {
        this.keyType = i11;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSSID(String str) {
        this.ssid = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public TPScanResult(AccessPoint accessPoint) {
        this.ssid = accessPoint.getSsid();
        this.bssid = accessPoint.getBssid();
        this.keyType = accessPoint.getKeyType().getId();
        if (accessPoint.getCipherType() != null) {
            this.cipherType = Integer.valueOf(accessPoint.getCipherType().getId());
        }
        this.channel = accessPoint.getChannel();
        this.rssi = accessPoint.getRssi();
    }
}

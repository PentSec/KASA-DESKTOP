package com.tplink.libtpmediastatistics.stat;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class StatInstance {
    private final Map<String, BasicConnInfo> basicConnInfoMap;
    private final Map<String, ConnInfoCollect> connInfoCollectMap;

    private static class SingletonHolder {
        private static final StatInstance INSTANCE = new StatInstance();

        private SingletonHolder() {
        }
    }

    public static StatInstance getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public static String getKey(String deviceIdMD5, StatStreamType streamType) {
        return deviceIdMD5 + "_" + streamType.value();
    }

    public static int getSucType(int connectionType) {
        if (connectionType == 0) {
            return 1;
        }
        if (connectionType == 256) {
            return 4;
        }
        if (connectionType != 16) {
            return connectionType != 17 ? 0 : 3;
        }
        return 2;
    }

    public BasicConnInfo getBasicConnInfo(String deviceIdMD5, StatStreamType streamType) {
        return this.basicConnInfoMap.get(getKey(deviceIdMD5, streamType));
    }

    public ConnInfoCollect getConnInfoCollect(String deviceIdMD5, StatStreamType streamType) {
        return this.connInfoCollectMap.get(getKey(deviceIdMD5, streamType));
    }

    public void insertBasicConnInfo(String deviceIdMD5, StatStreamType streamType, BasicConnInfo info) {
        this.basicConnInfoMap.put(getKey(deviceIdMD5, streamType), info);
    }

    public void insertConnInfoCollect(String deviceIdMD5, StatStreamType streamType, ConnInfoCollect collect) {
        this.connInfoCollectMap.put(getKey(deviceIdMD5, streamType), collect);
    }

    public BasicConnInfo removeBasicConnInfo(String deviceIdMD5, StatStreamType streamType) {
        return this.basicConnInfoMap.remove(getKey(deviceIdMD5, streamType));
    }

    public ConnInfoCollect removeConnInfoCollect(String deviceIdMD5, StatStreamType streamType) {
        return this.connInfoCollectMap.remove(getKey(deviceIdMD5, streamType));
    }

    private StatInstance() {
        this.basicConnInfoMap = new ConcurrentHashMap();
        this.connInfoCollectMap = new ConcurrentHashMap();
    }
}

package com.tplink.libtpmediastatistics;

import com.tplink.libtpmediastatistics.bean.StatisticsCameraDevice;
import com.tplink.libtpmediastatistics.utils.StatisticsRemoteServerInfoUtils;
import com.tplink.libtpmediastatistics.vo.BasicVO;
import com.tplink.libtpmediastatistics.vo.ConnectionInfoVO;
import com.tplink.libtpmediastatistics.vo.ConnectionVO;
import com.tplink.libtpmediastatistics.vo.OnceConnectionVO;
import df0.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import x40.h;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class StatisticsManager {
    private static final String TAG = "StatisticsManager";
    private static StatisticsManager instance;
    private Map<String, OnceConnectionVO> onceConnectionVOMap = new ConcurrentHashMap();
    private Map<String, ConnectionInfoVO> connectionInfoVOMap = new ConcurrentHashMap();
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    private StatisticsManager() {
    }

    public static StatisticsManager getInstance() {
        if (instance == null) {
            synchronized (StatisticsManager.class) {
                if (instance == null) {
                    instance = new StatisticsManager();
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFeedback(StatisticsCameraDevice deviceContext) {
        if (deviceContext == null || deviceContext.isLocalOnly()) {
            return;
        }
        FeedbackUploadManager.getInstance().initSSLClient(StatisticsRemoteServerInfoUtils.getStatServerName(o40.a.l()), 443, "TP-Link_Tapo_Android Android " + x40.a.a(), k40.a.e());
        String deviceIdMD5 = deviceContext.getDeviceIdMD5();
        BasicVO basicVO = new BasicVO();
        basicVO.setAppID(t40.b.f89911b.getUuid());
        basicVO.setClientType("Android " + x40.a.a());
        basicVO.setDevID(deviceContext.getDeviceId());
        if (deviceContext.getModel() != null) {
            basicVO.setDevModel(deviceContext.getModel());
        }
        basicVO.setNetworkType(h.a());
        basicVO.setFirmwareVersion(deviceContext.getSoftwareVersion());
        StatisticsStreamType statisticsStreamType = StatisticsStreamType.MIXED;
        ConnectionInfoVO connectionInfoVORemove = this.connectionInfoVOMap.remove(getConnectionInfoCacheKey(deviceIdMD5, statisticsStreamType));
        if (connectionInfoVORemove != null) {
            basicVO.setStreamType(statisticsStreamType.toString());
            connectionInfoVORemove.setConnectionBasicVO(basicVO.m107clone());
            FeedbackPayload feedbackPayload = new FeedbackPayload();
            feedbackPayload.setVersion("0.1");
            feedbackPayload.setType("appSession");
            feedbackPayload.addData("basic", connectionInfoVORemove.getConnectionBasicVO());
            feedbackPayload.addData("relay", connectionInfoVORemove.getRelayConnectionVO());
            ConnectionVO p2pConnectionVO = connectionInfoVORemove.getP2pConnectionVO();
            p2pConnectionVO.setNatTypeApp(Integer.valueOf(q90.b.h()));
            p2pConnectionVO.setNatTypeDev(Integer.valueOf(q90.b.i(deviceContext.getDeviceId())));
            feedbackPayload.addData("p2p", p2pConnectionVO);
            feedbackPayload.addData("upnp", connectionInfoVORemove.getUpnpConnectionVO());
            FeedbackUploadManager.getInstance().offerFeedbackPayload(MediaJsonUtils.toJSON(feedbackPayload));
            v70.d.i(TAG, MediaJsonUtils.toJSON(feedbackPayload));
        }
        StatisticsStreamType statisticsStreamType2 = StatisticsStreamType.SD_VOD;
        ConnectionInfoVO connectionInfoVORemove2 = this.connectionInfoVOMap.remove(getConnectionInfoCacheKey(deviceIdMD5, statisticsStreamType2));
        if (connectionInfoVORemove2 != null) {
            basicVO.setStreamType(statisticsStreamType2.toString());
            connectionInfoVORemove2.setConnectionBasicVO(basicVO.m107clone());
            FeedbackPayload feedbackPayload2 = new FeedbackPayload();
            feedbackPayload2.setVersion("0.1");
            feedbackPayload2.setType("appSession");
            feedbackPayload2.addData("basic", connectionInfoVORemove2.getConnectionBasicVO());
            feedbackPayload2.addData("relay", connectionInfoVORemove2.getRelayConnectionVO());
            ConnectionVO p2pConnectionVO2 = connectionInfoVORemove2.getP2pConnectionVO();
            p2pConnectionVO2.setNatTypeApp(Integer.valueOf(q90.b.h()));
            p2pConnectionVO2.setNatTypeDev(Integer.valueOf(q90.b.i(deviceContext.getDeviceId())));
            feedbackPayload2.addData("p2p", p2pConnectionVO2);
            feedbackPayload2.addData("upnp", connectionInfoVORemove2.getUpnpConnectionVO());
            FeedbackUploadManager.getInstance().offerFeedbackPayload(MediaJsonUtils.toJSON(feedbackPayload2));
            v70.d.i(TAG, MediaJsonUtils.toJSON(feedbackPayload2));
        }
        StatisticsStreamType statisticsStreamType3 = StatisticsStreamType.DOUBLE_TALK;
        ConnectionInfoVO connectionInfoVORemove3 = this.connectionInfoVOMap.remove(getConnectionInfoCacheKey(deviceIdMD5, statisticsStreamType3));
        if (connectionInfoVORemove3 != null) {
            basicVO.setStreamType(statisticsStreamType3.toString());
            connectionInfoVORemove3.setConnectionBasicVO(basicVO.m107clone());
            FeedbackPayload feedbackPayload3 = new FeedbackPayload();
            feedbackPayload3.setVersion("0.1");
            feedbackPayload3.setType("appSession");
            feedbackPayload3.addData("basic", connectionInfoVORemove3.getConnectionBasicVO());
            feedbackPayload3.addData("relay", connectionInfoVORemove3.getRelayConnectionVO());
            ConnectionVO p2pConnectionVO3 = connectionInfoVORemove3.getP2pConnectionVO();
            p2pConnectionVO3.setNatTypeApp(Integer.valueOf(q90.b.h()));
            p2pConnectionVO3.setNatTypeDev(Integer.valueOf(q90.b.i(deviceContext.getDeviceId())));
            feedbackPayload3.addData("p2p", p2pConnectionVO3);
            feedbackPayload3.addData("upnp", connectionInfoVORemove3.getUpnpConnectionVO());
            FeedbackUploadManager.getInstance().offerFeedbackPayload(MediaJsonUtils.toJSON(feedbackPayload3));
            v70.d.i(TAG, MediaJsonUtils.toJSON(feedbackPayload3));
        }
    }

    public OnceConnectionVO getAndRemoveOnceConnectionVO(String key) {
        return this.onceConnectionVOMap.remove(key);
    }

    public String getConnectionInfoCacheKey(String deviceIdMD5, StatisticsStreamType streamType) {
        return deviceIdMD5 + "_" + streamType.value();
    }

    public ConnectionInfoVO getConnectionInfoVO(String key) {
        return this.connectionInfoVOMap.get(key);
    }

    public String getOnceConnectionCacheKey(String deviceIdMD5, StatisticsStreamType streamType, int connectionType) {
        return deviceIdMD5 + "_" + streamType.value() + "_" + connectionType;
    }

    public OnceConnectionVO getOnceConnectionVO(String key) {
        return this.onceConnectionVOMap.get(key);
    }

    public void insertConnectionInfoVO(String key, ConnectionInfoVO connectionInfoVO) {
        this.connectionInfoVOMap.put(key, connectionInfoVO);
    }

    public void insertOnceConnectionVO(String key, OnceConnectionVO onceConnectionVO) {
        this.onceConnectionVOMap.put(key, onceConnectionVO);
    }

    public void removeConnectionInfoVO(String key) {
        this.connectionInfoVOMap.remove(key);
    }

    public void removeOnceConnectionVO(String key) {
        this.onceConnectionVOMap.remove(key);
    }

    public void sendFeedback(StatisticsCameraDevice device) {
        if (device == null) {
            return;
        }
        q.h0(device).R0(jf0.a.b(this.executorService)).G(new g() { // from class: com.tplink.libtpmediastatistics.d
            @Override // df0.g
            public final void accept(Object obj) {
                this.f70084a.requestFeedback((StatisticsCameraDevice) obj);
            }
        }).L0();
    }
}

package je0;

import androidx.core.app.NotificationManagerCompat;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TMPNetworkDefine.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<Byte, String> f79979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<Byte, String> f79980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<Byte, String> f79981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<Byte, String> f79982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<Byte, String> f79983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Map<Byte, String> f79984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map<Integer, String> f79985g;

    static {
        HashMap map = new HashMap();
        f79979a = map;
        map.put((byte) 0, "TMP_APPV2_ERR_NO_ERROR");
        map.put((byte) 1, "TMP_APPV2_ERR_UNKNOWN_ERROR");
        map.put((byte) 2, "TMP_APPV2_ERR_BUSINESS_TYPE");
        map.put((byte) 3, "TMP_APPV2_ERR_BUSINESS_VERSION");
        map.put((byte) 4, "TMP_APPV2_ERR_OPERATION");
        map.put((byte) 5, "TMP_APPV2_ERR_FLAGS");
        map.put((byte) 6, "TMP_APPV2_ERR_TRANS_ID");
        map.put((byte) 7, "TMP_APPV2_ERR_TRANS_CRC32");
        map.put((byte) 8, "TMP_APPV2_ERR_TRANS_TOTAL_BYTES");
        map.put((byte) 9, "TMP_APPV2_ERR_TRANS_START_BYTE");
        map.put((byte) 10, "TMP_APPV2_ERR_TOKEN_EXPIRED");
        map.put((byte) 11, "TMP_APPV2_ERR_TOKEN_ALLOC");
        map.put((byte) 12, "TMP_APPV2_ERR_BUSINESS_FAILED");
        HashMap map2 = new HashMap();
        f79980b = map2;
        map2.put((byte) 1, "TMP_APPV2_FLAGS_ACK");
        map2.put((byte) 2, "TMP_APPV2_FLAGS_PUSH");
        map2.put((byte) 4, "TMP_APPV2_FLAGS_PULL");
        map2.put((byte) 3, "TMP_APPV2_FLAGS_PUSH_ACK");
        map2.put((byte) 5, "TMP_APPV2_FLAGS_PULL_ACK");
        HashMap map3 = new HashMap();
        f79981c = map3;
        map3.put((byte) 0, "TMP_ERR_OK");
        map3.put((byte) 1, "TMP_ERR_FAILED");
        map3.put((byte) 2, "TMP_ERR_VERSION");
        map3.put((byte) 3, "TMP_ERR_PAYLOADLEN");
        map3.put((byte) 4, "TMP_ERR_SN");
        map3.put((byte) 5, "TMP_ERR_CHECKSUM");
        HashMap map4 = new HashMap();
        f79982d = map4;
        map4.put((byte) 0, "TMP_HDR_FLAG_NONE");
        map4.put((byte) 1, "TMP_HDR_FLAG_COMPRESS");
        map4.put((byte) 2, "TMP_HDR_FLAG_ENCRYPT");
        HashMap map5 = new HashMap();
        f79983e = map5;
        map5.put((byte) 0, "TMP_GPH_REASON_NO_REASON");
        map5.put((byte) 1, "TMP_GPH_REASON_UNKNOWN_REASON");
        map5.put((byte) 2, "TMP_GPH_REASON_HEART_BEAT_TIME_OUT");
        map5.put((byte) 3, "TMP_GPH_REASON_CLIENT_LIMIT");
        map5.put((byte) 4, "TMP_GPH_REASON_SYSTEM_REBOOT");
        map5.put((byte) 5, "TMP_GPH_REASON_WIRELESS_DOWN");
        map5.put((byte) 6, "TMP_GPH_REASON_SYSTEM_UPGRADE");
        HashMap map6 = new HashMap();
        f79984f = map6;
        map6.put((byte) 1, "TMP_GPH_CC_ASSOC_REQ");
        map6.put((byte) 2, "TMP_GPH_CC_ASSOC_ACCEPT");
        map6.put((byte) 3, "TMP_GPH_CC_ASSOC_REFUSE");
        map6.put((byte) 4, "TMP_GPH_CC_HELLO");
        map6.put((byte) 5, "TMP_GPH_CC_DATA_TRANSFER");
        map6.put((byte) 6, "TMP_GPH_CC_BYE");
        HashMap map7 = new HashMap();
        f79985g = map7;
        map7.put(0, "ERR_SUCCESS");
        map7.put(-1, "ERR_COMMON_FAILED");
        map7.put(Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED), "ERR_OPEN_TMPCLIENT_PARAMS_NULL");
        map7.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL), "ERR_INVALID_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY");
        map7.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL), "ERR_INVALID_TRANSPORT_PARAMS_USERNAME_EMPTY");
        map7.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_TRANSFER_FAIL), "ERR_INVALID_TRANSPORT_PARAMS_PASSWORD_EMPTY");
        map7.put(Integer.valueOf(FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY), "ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY");
        map7.put(-1005, "ERR_INVALID_TRANSPORT_PARAMS_DEVICEID_EMPTY");
        map7.put(-1006, "ERR_INVALID_TRANSPORT_PARAMS_BLETRANSPORT_CALLBACK_EMPTY");
        map7.put(-1007, "ERR_INVALID_TRANSPORT_PARAMS_TRANSPORT_TYPE_EMPTY");
        map7.put(-1100, "ERR_INVALID_ALL_PAYLOAD_CHECKSUM");
        map7.put(-1101, "ERR_TRANSACTION_HANDLING");
        map7.put(-1201, "ERR_UNKNOWN_TRANSPORT");
        map7.put(-1202, "ERR_INVALID_TMP_MAIN_VERSION");
        map7.put(-1203, "ERR_INVALID_TMP_SECOND_VERSION");
        map7.put(-1204, "ERR_INVALID_TMP_BYE_NO_RESON");
        map7.put(-1205, "ERR_INVALID_TMP_BYE_UNKNOWN_REASON");
        map7.put(-1206, "ERR_INVALID_TMP_BYE_HEART_BEAT_TIME_OUT");
        map7.put(-1207, "ERR_INVALID_TMP_BYE_CLIENT_LIMIT");
        map7.put(-1208, "ERR_INVALID_TMP_BYE_SYSTEM_REBOOT");
        map7.put(-1209, "ERR_INVALID_TMP_BYE_WIRELESS_DOWN");
        map7.put(-1210, "ERR_INVALID_TMP_BYE_SYSTEM_UPGRADE");
        map7.put(-1211, "ERR_INVALID_TMP_INVALID_CHECKSUM");
        map7.put(-1212, "ERR_INVALID_TMP_INVALID_BUSINESS_TYPE");
        map7.put(-1213, "ERR_INVALID_TMP_INVALID_BUSINESS_VER");
        map7.put(-1214, "ERR_INVALID_TMP_INVALID_BUSINESS_CONFIG_INFO_LACKED");
        map7.put(-1215, "ERR_INVALID_TMP_INVALID_TOTAL_PAYLOAD_LENGTH");
        map7.put(-1216, "ERR_INVALID_TMP_APPV2_TRANSACTION_HANDLER_NULL");
        map7.put(-1217, "ERR_INVALID_TMP_INVALID_APPV2_CONFIG_INFO_LACKED");
        map7.put(-1218, "ERR_INVALID_TMP_GENERAL_CONFIG_VERSION");
        map7.put(-1219, "ERR_INVALID_TMP_GENERAL_CONFIG_PAYLOADLEN");
        map7.put(-1220, "ERR_INVALID_TMP_GENERAL_CONFIG_SN");
        map7.put(-1221, "ERR_INVALID_TMP_GENERAL_CONFIG_CHECKSUM");
        map7.put(-1222, "ERR_TMP_APPV2_BUSINESS_TYPE");
        map7.put(-1223, "ERR_TMP_APPV2_BUSINESS_VERSION");
        map7.put(-1224, "ERR_TMP_APPV2_OPERATION");
        map7.put(-1225, "ERR_TMP_APPV2_FLAGS");
        map7.put(-1226, "ERR_TMP_APPV2_TRANS_ID");
        map7.put(-1227, "ERR_TMP_APPV2_TRANS_CRC32");
        map7.put(-1228, "ERR_TMP_APPV2_TRANS_TOTAL_BYTES");
        map7.put(-1229, "ERR_TMP_APPV2_TRANS_START_BYTE");
        map7.put(-1230, "ERR_TMP_APPV2_TOKEN_EXPIRED");
        map7.put(-1231, "ERR_TMP_APPV2_TOKEN_ALLOC");
        map7.put(-1232, "ERR_TMP_APPV2_BUSINESS_FAILED");
        map7.put(-1233, "ERR_TMP_VER_ASSOC_REFUSE");
        map7.put(-1234, "ERR_TMP_VER_ASSOC_FAIL");
        map7.put(-1235, "ERR_TMP_COMP_ASSOC_FAIL");
        map7.put(-1236, "ERR_TMP_BYE_USER_COUNT_EXCEED");
        map7.put(-1237, "ERR_TMP_BYE_AUTH_CHANGED");
        map7.put(-1238, "ERR_TMP_BYE_KICK_OUT");
        map7.put(-1239, "ERR_TMP_BYE_UNKNOWN");
        map7.put(-1240, "ERR_TMP_BYE_COMPONENT_CHANGED");
        map7.put(-1008, "ERR_NULL_AVAILABLE_TMPCLIENT");
        map7.put(-1009, "ERR_BUSINESSLAYER_NULL");
        map7.put(-1010, "ERR_CMD_COMMAND_CANCEL");
        map7.put(-1011, "ERR_TMPLAYER_NULL");
        map7.put(-1012, "ERR_INVALID_TRANSPORT_PARAMS_BLETRANSPORT_DEVICE_ADDRESS_EMPTY");
        map7.put(-1013, "ERR_CLIENT_MANUAL_CLOSED");
        map7.put(-1300, "ERR_ATA_DISCONNECTED_NETWORK");
        map7.put(-1301, "ERR_ATA_DISCONNECTED_HANDLING");
        map7.put(-1302, "ERR_ATA_DISCONNECTED_RAW_DATA");
        map7.put(-1303, "ERR_ATA_DISCONNECTED_SN");
        map7.put(-1304, "ERR_ATA_DISCONNECTED_CONNECT");
        map7.put(-1305, "ERR_ATA_DISCONNECTED_TOKEN_EXPIRED");
        map7.put(-1410, "ERR_SSH2_AUTH_FAIL");
        map7.put(-1411, "ERR_SSH2_TIMEOUT");
        map7.put(-1412, "ERR_SSH2_EXEC_SCP_FAIL");
    }
}

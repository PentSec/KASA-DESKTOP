package je0;

import com.tplink.tmp.exception.TPGeneralNetworkException;

/* JADX INFO: compiled from: NetworkErrorTransfer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static ne0.b a(byte b11) {
        if (b11 == 0) {
            return new ne0.b(0);
        }
        switch (b11) {
            case 2:
                return new ne0.b(-1222);
            case 3:
                return new ne0.b(-1223);
            case 4:
                return new ne0.b(-1224);
            case 5:
                return new ne0.b(-1225);
            case 6:
                return new ne0.b(-1226);
            case 7:
                return new ne0.b(-1227);
            case 8:
                return new ne0.b(-1228);
            case 9:
                return new ne0.b(-1229);
            case 10:
                return new ne0.b(-1230);
            case 11:
                return new ne0.b(-1231);
            case 12:
                return new ne0.b(-1232);
            default:
                return new ne0.b(-1);
        }
    }

    public static TPGeneralNetworkException b(byte b11) {
        return b11 != 7 ? b11 != 8 ? b11 != 16 ? b11 != 17 ? new TPGeneralNetworkException(-1239) : new TPGeneralNetworkException(-1240) : new TPGeneralNetworkException(-1238) : new TPGeneralNetworkException(-1237) : new TPGeneralNetworkException(-1236);
    }

    public static TPGeneralNetworkException c(byte b11) {
        return b11 != 0 ? b11 != 2 ? b11 != 3 ? b11 != 4 ? b11 != 5 ? b11 != 6 ? new TPGeneralNetworkException(-1205) : new TPGeneralNetworkException(-1210) : new TPGeneralNetworkException(-1209) : new TPGeneralNetworkException(-1208) : new TPGeneralNetworkException(-1207) : new TPGeneralNetworkException(-1206) : new TPGeneralNetworkException(-1204);
    }
}

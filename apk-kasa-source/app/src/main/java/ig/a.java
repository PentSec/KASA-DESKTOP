package ig;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import ih.b;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: DeviceFeatureTutorialFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static boolean a(DeviceContext deviceContext) {
        return (TextUtils.isEmpty(deviceContext.getModel()) || b(deviceContext) == null) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static b b(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String model = deviceContext.getModel();
        model.hashCode();
        byte b11 = -1;
        switch (model.hashCode()) {
            case -2084307272:
                if (model.equals(DeviceRegistry.IPCamera.KC410S)) {
                    b11 = 0;
                }
                break;
            case -2084307241:
                if (model.equals(DeviceRegistry.IPCamera.KC411S)) {
                    b11 = 1;
                }
                break;
            case -2069591485:
                if (model.equals(DeviceRegistry.SmartPlug.KS200M)) {
                    b11 = 2;
                }
                break;
            case -2069589563:
                if (model.equals(DeviceRegistry.SmartPlug.KS220M)) {
                    b11 = 3;
                }
                break;
            case -188985994:
                if (model.equals(DeviceRegistry.IPCamera.KC420WS)) {
                    b11 = 4;
                }
                break;
            case 2121688:
                if (model.equals(DeviceRegistry.IPCamera.EC60)) {
                    b11 = 5;
                }
                break;
            case 2121719:
                if (model.equals(DeviceRegistry.IPCamera.EC70)) {
                    b11 = 6;
                }
                break;
            case 2121720:
                if (model.equals(DeviceRegistry.IPCamera.EC71)) {
                    b11 = 7;
                }
                break;
            case 2134119:
                if (model.equals(DeviceRegistry.SmartPlug.EP40)) {
                    b11 = 8;
                }
                break;
            case 66157754:
                if (model.equals(DeviceRegistry.SmartPlug.EP40A)) {
                    b11 = 9;
                }
                break;
            case 66245217:
                if (model.equals(DeviceRegistry.SmartPlug.ES20M)) {
                    b11 = 10;
                }
                break;
            case 68616412:
                if (model.equals(DeviceRegistry.Light.KL400L5)) {
                    b11 = 11;
                }
                break;
            case 68675994:
                if (model.equals(DeviceRegistry.Light.KL420L5)) {
                    b11 = 12;
                }
                break;
            case 69014797:
                if (model.equals(DeviceRegistry.SmartPlug.HS107)) {
                    b11 = 13;
                }
                break;
            case 69015813:
                if (model.equals(DeviceRegistry.SmartPlug.HS220)) {
                    b11 = 14;
                }
                break;
            case 69016712:
                if (model.equals(DeviceRegistry.SmartPlug.HS300)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 71308697:
                if (model.equals(DeviceRegistry.IPCamera.KC100)) {
                    b11 = 16;
                }
                break;
            case 71308702:
                if (model.equals(DeviceRegistry.IPCamera.KC105)) {
                    b11 = 17;
                }
                break;
            case 71308728:
                if (model.equals(DeviceRegistry.IPCamera.KC110)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 71308733:
                if (model.equals(DeviceRegistry.IPCamera.KC115)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 71308759:
                if (model.equals(DeviceRegistry.IPCamera.KC120)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 71308764:
                if (model.equals(DeviceRegistry.IPCamera.KC125)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 71309658:
                if (model.equals(DeviceRegistry.IPCamera.KC200)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 71310619:
                if (model.equals("KC300")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 71310650:
                if (model.equals(DeviceRegistry.IPCamera.KC310)) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 71311580:
                if (model.equals(DeviceRegistry.IPCamera.KC400)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 71311581:
                if (model.equals(DeviceRegistry.IPCamera.KC401)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 71338519:
                if (model.equals(DeviceRegistry.IPCamera.KD110)) {
                    b11 = 27;
                }
                break;
            case 71579792:
                if (model.equals(DeviceRegistry.Light.KL430)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 71696941:
                if (model.equals(DeviceRegistry.SmartPlug.KP200)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 71697905:
                if (model.equals(DeviceRegistry.SmartPlug.KP303)) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 71698863:
                if (model.equals(DeviceRegistry.SmartPlug.KP400)) {
                    b11 = 31;
                }
                break;
            case 71698864:
                if (model.equals(DeviceRegistry.SmartPlug.KP401)) {
                    b11 = 32;
                }
                break;
            case 71698868:
                if (model.equals(DeviceRegistry.SmartPlug.KP405)) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 71786376:
                if (model.equals(DeviceRegistry.SmartPlug.KS220)) {
                    b11 = 34;
                }
                break;
            case 71786407:
                if (model.equals(DeviceRegistry.SmartPlug.KS230)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 2127108696:
                if (model.equals(DeviceRegistry.Light.KL400L10)) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
        }
        switch (b11) {
        }
        return null;
    }
}

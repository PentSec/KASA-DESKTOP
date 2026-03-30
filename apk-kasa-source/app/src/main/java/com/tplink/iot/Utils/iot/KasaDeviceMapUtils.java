package com.tplink.iot.Utils.iot;

import com.tplink.libbaseui.kasa.KasaDeviceOnboardingType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public class KasaDeviceMapUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Pair<String, String>, KasaDeviceOnboardingType> f23456a = new HashMap<Pair<String, String>, KasaDeviceOnboardingType>() { // from class: com.tplink.iot.Utils.iot.KasaDeviceMapUtils.1
        {
            EnumDeviceType enumDeviceType = EnumDeviceType.TAPO_REMODEL_KASA_SWITCH;
            put(new Pair(enumDeviceType.getDeviceType(), DeviceRegistry.SmartPlug.HS200), KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200_REMODEL);
            put(new Pair(enumDeviceType.getDeviceType(), DeviceRegistry.SmartPlug.HS220), KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220_REMODEL);
            EnumDeviceType enumDeviceType2 = EnumDeviceType.KASA_PLUG;
            put(new Pair(enumDeviceType2.getDeviceType(), DeviceRegistry.SmartPlug.HS200), KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200);
            put(new Pair(enumDeviceType2.getDeviceType(), DeviceRegistry.SmartPlug.HS220), KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220);
        }
    };

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static KasaDeviceOnboardingType a(String str) {
        if (str == null) {
            return null;
        }
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2084307272:
                if (str.equals(DeviceRegistry.IPCamera.KC410S)) {
                    b11 = 0;
                }
                break;
            case -2084307241:
                if (str.equals(DeviceRegistry.IPCamera.KC411S)) {
                    b11 = 1;
                }
                break;
            case -2076084973:
                if (str.equals(DeviceRegistry.Light.KL110B)) {
                    b11 = 2;
                }
                break;
            case -2076083051:
                if (str.equals(DeviceRegistry.Light.KL130B)) {
                    b11 = 3;
                }
                break;
            case -2072389762:
                if (str.equals(DeviceRegistry.SmartPlug.KP125M)) {
                    b11 = 4;
                }
                break;
            case -2069591485:
                if (str.equals(DeviceRegistry.SmartPlug.KS200M)) {
                    b11 = 5;
                }
                break;
            case -2069589563:
                if (str.equals(DeviceRegistry.SmartPlug.KS220M)) {
                    b11 = 6;
                }
                break;
            case -1269678972:
                if (str.equals(DeviceRegistry.SmartPlug.HS100_V2)) {
                    b11 = 7;
                }
                break;
            case -1268755451:
                if (str.equals(DeviceRegistry.SmartPlug.HS110_V2)) {
                    b11 = 8;
                }
                break;
            case -1241049821:
                if (str.equals(DeviceRegistry.SmartPlug.HS200_V2)) {
                    b11 = 9;
                }
                break;
            case -188985994:
                if (str.equals(DeviceRegistry.IPCamera.KC420WS)) {
                    b11 = 10;
                }
                break;
            case 2121688:
                if (str.equals(DeviceRegistry.IPCamera.EC60)) {
                    b11 = 11;
                }
                break;
            case 2121719:
                if (str.equals(DeviceRegistry.IPCamera.EC70)) {
                    b11 = 12;
                }
                break;
            case 2121720:
                if (str.equals(DeviceRegistry.IPCamera.EC71)) {
                    b11 = 13;
                }
                break;
            case 2134026:
                if (str.equals(DeviceRegistry.SmartPlug.EP10)) {
                    b11 = 14;
                }
                break;
            case 2134062:
                if (str.equals(DeviceRegistry.SmartPlug.EP25)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 2134119:
                if (str.equals(DeviceRegistry.SmartPlug.EP40)) {
                    b11 = 16;
                }
                break;
            case 2309052:
                if (str.equals(DeviceRegistry.Light.KL50)) {
                    b11 = 17;
                }
                break;
            case 2309083:
                if (str.equals(DeviceRegistry.Light.KL60)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 66157754:
                if (str.equals(DeviceRegistry.SmartPlug.EP40A)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 66157766:
                if (str.equals(DeviceRegistry.SmartPlug.EP40M)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 66245217:
                if (str.equals(DeviceRegistry.SmartPlug.ES20M)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 68616412:
                if (str.equals(DeviceRegistry.Light.KL400L5)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 68675994:
                if (str.equals(DeviceRegistry.Light.KL420L5)) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 69014790:
                if (str.equals(DeviceRegistry.SmartPlug.HS100)) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 69014793:
                if (str.equals(DeviceRegistry.SmartPlug.HS103)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 69014795:
                if (str.equals(DeviceRegistry.SmartPlug.HS105)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 69014797:
                if (str.equals(DeviceRegistry.SmartPlug.HS107)) {
                    b11 = 27;
                }
                break;
            case 69014821:
                if (str.equals(DeviceRegistry.SmartPlug.HS110)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 69015751:
                if (str.equals(DeviceRegistry.SmartPlug.HS200)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 69015782:
                if (str.equals(DeviceRegistry.SmartPlug.HS210)) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 69015813:
                if (str.equals(DeviceRegistry.SmartPlug.HS220)) {
                    b11 = 31;
                }
                break;
            case 69016712:
                if (str.equals(DeviceRegistry.SmartPlug.HS300)) {
                    b11 = 32;
                }
                break;
            case 71308697:
                if (str.equals(DeviceRegistry.IPCamera.KC100)) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 71308702:
                if (str.equals(DeviceRegistry.IPCamera.KC105)) {
                    b11 = 34;
                }
                break;
            case 71308728:
                if (str.equals(DeviceRegistry.IPCamera.KC110)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 71308733:
                if (str.equals(DeviceRegistry.IPCamera.KC115)) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 71308759:
                if (str.equals(DeviceRegistry.IPCamera.KC120)) {
                    b11 = 37;
                }
                break;
            case 71309658:
                if (str.equals(DeviceRegistry.IPCamera.KC200)) {
                    b11 = 38;
                }
                break;
            case 71310619:
                if (str.equals("KC300")) {
                    b11 = 39;
                }
                break;
            case 71310650:
                if (str.equals(DeviceRegistry.IPCamera.KC310)) {
                    b11 = 40;
                }
                break;
            case 71311580:
                if (str.equals(DeviceRegistry.IPCamera.KC400)) {
                    b11 = 41;
                }
                break;
            case 71311581:
                if (str.equals(DeviceRegistry.IPCamera.KC401)) {
                    b11 = 42;
                }
                break;
            case 71311585:
                if (str.equals(DeviceRegistry.IPCamera.KC405)) {
                    b11 = 43;
                }
                break;
            case 71338519:
                if (str.equals(DeviceRegistry.IPCamera.KD110)) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 71340441:
                if (str.equals(DeviceRegistry.IPCamera.KD310)) {
                    b11 = 45;
                }
                break;
            case 71368279:
                if (str.equals(DeviceRegistry.Energy.KE100)) {
                    b11 = 46;
                }
                break;
            case 71368310:
                if (str.equals(DeviceRegistry.Energy.KE110)) {
                    b11 = 47;
                }
                break;
            case 71457652:
                if (str.equals(DeviceRegistry.Hub.KH100)) {
                    b11 = 48;
                }
                break;
            case 71576847:
                if (str.equals(DeviceRegistry.Light.KL110)) {
                    b11 = 49;
                }
                break;
            case 71576878:
                if (str.equals(DeviceRegistry.Light.KL120)) {
                    b11 = 50;
                }
                break;
            case 71576883:
                if (str.equals(DeviceRegistry.Light.KL125)) {
                    b11 = 51;
                }
                break;
            case 71576909:
                if (str.equals(DeviceRegistry.Light.KL130)) {
                    b11 = 52;
                }
                break;
            case 71576914:
                if (str.equals(DeviceRegistry.Light.KL135)) {
                    b11 = 53;
                }
                break;
            case 71579792:
                if (str.equals(DeviceRegistry.Light.KL430)) {
                    b11 = 54;
                }
                break;
            case 71580678:
                if (str.equals(DeviceRegistry.Light.KL50B)) {
                    b11 = 55;
                }
                break;
            case 71581639:
                if (str.equals(DeviceRegistry.Light.KL60B)) {
                    b11 = 56;
                }
                break;
            case 71695980:
                if (str.equals(DeviceRegistry.SmartPlug.KP100)) {
                    b11 = 57;
                }
                break;
            case 71695985:
                if (str.equals(DeviceRegistry.SmartPlug.KP105)) {
                    b11 = HttpConstants.COLON;
                }
                break;
            case 71696016:
                if (str.equals(DeviceRegistry.SmartPlug.KP115)) {
                    b11 = HttpConstants.SEMICOLON;
                }
                break;
            case 71696047:
                if (str.equals(DeviceRegistry.SmartPlug.KP125)) {
                    b11 = 60;
                }
                break;
            case 71696941:
                if (str.equals(DeviceRegistry.SmartPlug.KP200)) {
                    b11 = HttpConstants.EQUALS;
                }
                break;
            case 71697905:
                if (str.equals(DeviceRegistry.SmartPlug.KP303)) {
                    b11 = 62;
                }
                break;
            case 71698863:
                if (str.equals(DeviceRegistry.SmartPlug.KP400)) {
                    b11 = 63;
                }
                break;
            case 71698864:
                if (str.equals(DeviceRegistry.SmartPlug.KP401)) {
                    b11 = 64;
                }
                break;
            case 71698868:
                if (str.equals(DeviceRegistry.SmartPlug.KP405)) {
                    b11 = 65;
                }
                break;
            case 71786314:
                if (str.equals(DeviceRegistry.SmartPlug.KS200)) {
                    b11 = 66;
                }
                break;
            case 71786319:
                if (str.equals(DeviceRegistry.SmartPlug.KS205)) {
                    b11 = 67;
                }
                break;
            case 71786376:
                if (str.equals(DeviceRegistry.SmartPlug.KS220)) {
                    b11 = 68;
                }
                break;
            case 71786381:
                if (str.equals(DeviceRegistry.SmartPlug.KS225)) {
                    b11 = 69;
                }
                break;
            case 71786407:
                if (str.equals(DeviceRegistry.SmartPlug.KS230)) {
                    b11 = 70;
                }
                break;
            case 71786438:
                if (str.equals(DeviceRegistry.SmartPlug.KS240)) {
                    b11 = 71;
                }
                break;
            case 72202427:
                if (str.equals(DeviceRegistry.Light.LB100)) {
                    b11 = 72;
                }
                break;
            case 72202458:
                if (str.equals(DeviceRegistry.Light.LB110)) {
                    b11 = 73;
                }
                break;
            case 72202489:
                if (str.equals(DeviceRegistry.Light.LB120)) {
                    b11 = 74;
                }
                break;
            case 72202520:
                if (str.equals(DeviceRegistry.Light.LB130)) {
                    b11 = 75;
                }
                break;
            case 72203388:
                if (str.equals(DeviceRegistry.Light.LB200)) {
                    b11 = 76;
                }
                break;
            case 72203481:
                if (str.equals(DeviceRegistry.Light.LB230)) {
                    b11 = 77;
                }
                break;
            case 2127108696:
                if (str.equals(DeviceRegistry.Light.KL400L10)) {
                    b11 = 78;
                }
                break;
            case 2127108727:
                if (str.equals(DeviceRegistry.Light.KL400L20)) {
                    b11 = 79;
                }
                break;
            case 2128955738:
                if (str.equals(DeviceRegistry.Light.KL420L10)) {
                    b11 = 80;
                }
                break;
        }
        switch (b11) {
        }
        return null;
    }

    public static KasaDeviceOnboardingType b(String str, String str2) {
        return c(str2) ? f23456a.get(new Pair(str, str2)) : a(str2);
    }

    private static boolean c(String str) {
        return DeviceRegistry.SmartPlug.HS220.equals(str) || DeviceRegistry.SmartPlug.HS200.equals(str);
    }
}

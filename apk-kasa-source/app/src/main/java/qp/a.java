package qp;

import android.content.Context;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.iot.Utils.iot.w;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceRegistry;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: CategoryUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int a(String str, KasaUserFormFactors kasaUserFormFactors) {
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2072389762:
                if (str.equals(DeviceRegistry.SmartPlug.KP125M)) {
                    b11 = 0;
                }
                break;
            case -680416405:
                if (str.equals("RV10 Lite")) {
                    b11 = 1;
                }
                break;
            case -680294313:
                if (str.equals("RV10 Plus")) {
                    b11 = 2;
                }
                break;
            case 2044622:
                if (str.equals("C100")) {
                    b11 = 3;
                }
                break;
            case 2044653:
                if (str.equals("C110")) {
                    b11 = 4;
                }
                break;
            case 2044689:
                if (str.equals("C125")) {
                    b11 = 5;
                }
                break;
            case 2045583:
                if (str.equals("C200")) {
                    b11 = 6;
                }
                break;
            case 2045614:
                if (str.equals("C210")) {
                    b11 = 7;
                }
                break;
            case 2045650:
                if (str.equals("C225")) {
                    b11 = 8;
                }
                break;
            case 2046575:
                if (str.equals("C310")) {
                    b11 = 9;
                }
                break;
            case 2047505:
                if (str.equals("C400")) {
                    b11 = 10;
                }
                break;
            case 2047567:
                if (str.equals("C420")) {
                    b11 = 11;
                }
                break;
            case 2048466:
                if (str.equals("C500")) {
                    b11 = 12;
                }
                break;
            case 2050450:
                if (str.equals("C720")) {
                    b11 = 13;
                }
                break;
            case 2075374:
                if (str.equals("D200")) {
                    b11 = 14;
                }
                break;
            case 2075467:
                if (str.equals("D230")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 2104204:
                if (str.equals("E100")) {
                    b11 = 16;
                }
                break;
            case 2134062:
                if (str.equals(DeviceRegistry.SmartPlug.EP25)) {
                    b11 = 17;
                }
                break;
            case 2193577:
                if (str.equals("H100")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2194538:
                if (str.equals("H200")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 2316616:
                if (str.equals("L510")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 2316647:
                if (str.equals("L520")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 2316678:
                if (str.equals("L530")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 2317577:
                if (str.equals("L610")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 2317639:
                if (str.equals("L630")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 2320429:
                if (str.equals("L900")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 2320491:
                if (str.equals("L920")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 2320522:
                if (str.equals("L930")) {
                    b11 = 27;
                }
                break;
            case 2431905:
                if (str.equals("P100")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 2431910:
                if (str.equals("P105")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 2431936:
                if (str.equals("P110")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 2431941:
                if (str.equals("P115")) {
                    b11 = 31;
                }
                break;
            case 2431972:
                if (str.equals("P125")) {
                    b11 = 32;
                }
                break;
            case 2432003:
                if (str.equals("P135")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 2433827:
                if (str.equals("P300")) {
                    b11 = 34;
                }
                break;
            case 2433833:
                if (str.equals("P306")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 2522270:
                if (str.equals("S210")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 2522301:
                if (str.equals("S220")) {
                    b11 = 37;
                }
                break;
            case 2525122:
                if (str.equals("S500")) {
                    b11 = 38;
                }
                break;
            case 2525127:
                if (str.equals("S505")) {
                    b11 = 39;
                }
                break;
            case 2527075:
                if (str.equals("RV10")) {
                    b11 = 40;
                }
                break;
            case 2527137:
                if (str.equals("RV30")) {
                    b11 = 41;
                }
                break;
            case 2551069:
                if (str.equals("T100")) {
                    b11 = 42;
                }
                break;
            case 2551100:
                if (str.equals("T110")) {
                    b11 = 43;
                }
                break;
            case 2552991:
                if (str.equals("T300")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 2553022:
                if (str.equals("T310")) {
                    b11 = 45;
                }
                break;
            case 2553027:
                if (str.equals("T315")) {
                    b11 = 46;
                }
                break;
            case 2568553:
                if (str.equals("TC60")) {
                    b11 = 47;
                }
                break;
            case 2568558:
                if (str.equals("TC65")) {
                    b11 = 48;
                }
                break;
            case 2568584:
                if (str.equals("TC70")) {
                    b11 = 49;
                }
                break;
            case 2577110:
                if (str.equals("TL31")) {
                    b11 = 50;
                }
                break;
            case 2577112:
                if (str.equals("TL33")) {
                    b11 = 51;
                }
                break;
            case 2580891:
                if (str.equals("TP10")) {
                    b11 = 52;
                }
                break;
            case 66157766:
                if (str.equals(DeviceRegistry.SmartPlug.EP40M)) {
                    b11 = 53;
                }
                break;
            case 71368279:
                if (str.equals(DeviceRegistry.Energy.KE100)) {
                    b11 = 54;
                }
                break;
            case 71368310:
                if (str.equals(DeviceRegistry.Energy.KE110)) {
                    b11 = 55;
                }
                break;
            case 75389132:
                if (str.equals("P100M")) {
                    b11 = 56;
                }
                break;
            case 75391209:
                if (str.equals("P125M")) {
                    b11 = 57;
                }
                break;
            case 75478505:
                if (str.equals("P400M")) {
                    b11 = HttpConstants.COLON;
                }
                break;
            case 78189475:
                if (str.equals("S200B")) {
                    b11 = HttpConstants.SEMICOLON;
                }
                break;
            case 78189477:
                if (str.equals("S200D")) {
                    b11 = 60;
                }
                break;
            case 78278850:
                if (str.equals("S500D")) {
                    b11 = HttpConstants.EQUALS;
                }
                break;
            case 78279005:
                if (str.equals("S505D")) {
                    b11 = 62;
                }
                break;
            case 1094713049:
                if (str.equals("RV30 Plus")) {
                    b11 = 63;
                }
                break;
            case 1966791146:
                if (str.equals("C320WS")) {
                    b11 = 64;
                }
                break;
            case 1966795934:
                if (str.equals("C325WB")) {
                    b11 = 65;
                }
                break;
        }
        switch (b11) {
            case 0:
            case 17:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 52:
            case 53:
            case 56:
            case 57:
            case 58:
                return com.tplink.iot.view.quicksetup.base.c.U0(str);
            case 1:
            case 40:
                return R.drawable.vac_rv10_category;
            case 2:
                return R.drawable.vac_rv10_plus_category;
            case 3:
            case 4:
            case 47:
                return R.mipmap.c100_category_new;
            case 5:
            case 8:
                return R.mipmap.c225_category_new;
            case 6:
            case 7:
            case 49:
                return R.mipmap.c200_category_new;
            case 9:
            case 48:
            case 64:
            case 65:
                return R.mipmap.c310_category_new;
            case 10:
                return R.drawable.c400_category_new;
            case 11:
                return R.drawable.c420_category_new;
            case 12:
                return R.drawable.c500_category_new;
            case 13:
                return R.mipmap.c720_category_new;
            case 14:
            case 15:
                return R.drawable.d230_category_new;
            case 16:
            case 54:
                return R.drawable.trv_e100_animate;
            case 18:
                return R.mipmap.h100_category_new;
            case 19:
                return R.drawable.h200_category_new;
            case 20:
                return R.mipmap.bulb_l510e_category_new;
            case 21:
                return R.mipmap.l520_category_new;
            case 22:
                return R.mipmap.bulb_l530e_category_new;
            case 23:
            case 50:
                return R.mipmap.bulb_l610_category_new;
            case 24:
            case 51:
                return R.mipmap.bulb_l630_category_new;
            case 25:
                return R.mipmap.l900_category_new;
            case 26:
            case 27:
                return R.mipmap.l920_category_new;
            case 36:
                return R.drawable.s210_category_new;
            case 37:
                return 2131235524;
            case 38:
            case 39:
                return 2131235528;
            case 41:
                return R.drawable.vac_rv30_category;
            case 42:
                return R.drawable.t100_category_new;
            case 43:
                return R.mipmap.t110_category_new;
            case 44:
                return R.drawable.t300_category_new;
            case 45:
                return R.mipmap.t310_category_new;
            case 46:
            case 55:
                return R.mipmap.t315_category_new;
            case 59:
            case 60:
                return sx.f.c(str);
            case 61:
            case 62:
                return 2131235532;
            case 63:
                return R.drawable.vac_rv30_plus_category;
            default:
                int iJ = w.j(str, false, kasaUserFormFactors);
                return iJ > 0 ? iJ : com.tplink.iot.view.quicksetup.base.c.U0(str);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String b(String str, Context context) {
        if (context == null) {
            return "";
        }
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2072389762:
                if (str.equals(DeviceRegistry.SmartPlug.KP125M)) {
                    b11 = 0;
                }
                break;
            case -680416405:
                if (str.equals("RV10 Lite")) {
                    b11 = 1;
                }
                break;
            case -680294313:
                if (str.equals("RV10 Plus")) {
                    b11 = 2;
                }
                break;
            case 2044622:
                if (str.equals("C100")) {
                    b11 = 3;
                }
                break;
            case 2044653:
                if (str.equals("C110")) {
                    b11 = 4;
                }
                break;
            case 2044689:
                if (str.equals("C125")) {
                    b11 = 5;
                }
                break;
            case 2045583:
                if (str.equals("C200")) {
                    b11 = 6;
                }
                break;
            case 2045614:
                if (str.equals("C210")) {
                    b11 = 7;
                }
                break;
            case 2045650:
                if (str.equals("C225")) {
                    b11 = 8;
                }
                break;
            case 2046575:
                if (str.equals("C310")) {
                    b11 = 9;
                }
                break;
            case 2047505:
                if (str.equals("C400")) {
                    b11 = 10;
                }
                break;
            case 2047567:
                if (str.equals("C420")) {
                    b11 = 11;
                }
                break;
            case 2048466:
                if (str.equals("C500")) {
                    b11 = 12;
                }
                break;
            case 2050450:
                if (str.equals("C720")) {
                    b11 = 13;
                }
                break;
            case 2075374:
                if (str.equals("D200")) {
                    b11 = 14;
                }
                break;
            case 2075467:
                if (str.equals("D230")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 2104204:
                if (str.equals("E100")) {
                    b11 = 16;
                }
                break;
            case 2134062:
                if (str.equals(DeviceRegistry.SmartPlug.EP25)) {
                    b11 = 17;
                }
                break;
            case 2193577:
                if (str.equals("H100")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2194538:
                if (str.equals("H200")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 2316616:
                if (str.equals("L510")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 2316647:
                if (str.equals("L520")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 2316678:
                if (str.equals("L530")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 2317577:
                if (str.equals("L610")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 2317639:
                if (str.equals("L630")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 2320429:
                if (str.equals("L900")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 2320491:
                if (str.equals("L920")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 2320522:
                if (str.equals("L930")) {
                    b11 = 27;
                }
                break;
            case 2431905:
                if (str.equals("P100")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 2431910:
                if (str.equals("P105")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 2431936:
                if (str.equals("P110")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 2431941:
                if (str.equals("P115")) {
                    b11 = 31;
                }
                break;
            case 2431972:
                if (str.equals("P125")) {
                    b11 = 32;
                }
                break;
            case 2432003:
                if (str.equals("P135")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 2433827:
                if (str.equals("P300")) {
                    b11 = 34;
                }
                break;
            case 2433833:
                if (str.equals("P306")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 2522270:
                if (str.equals("S210")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 2522301:
                if (str.equals("S220")) {
                    b11 = 37;
                }
                break;
            case 2525122:
                if (str.equals("S500")) {
                    b11 = 38;
                }
                break;
            case 2525127:
                if (str.equals("S505")) {
                    b11 = 39;
                }
                break;
            case 2527075:
                if (str.equals("RV10")) {
                    b11 = 40;
                }
                break;
            case 2527137:
                if (str.equals("RV30")) {
                    b11 = 41;
                }
                break;
            case 2551069:
                if (str.equals("T100")) {
                    b11 = 42;
                }
                break;
            case 2551100:
                if (str.equals("T110")) {
                    b11 = 43;
                }
                break;
            case 2552991:
                if (str.equals("T300")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 2553022:
                if (str.equals("T310")) {
                    b11 = 45;
                }
                break;
            case 2553027:
                if (str.equals("T315")) {
                    b11 = 46;
                }
                break;
            case 2568553:
                if (str.equals("TC60")) {
                    b11 = 47;
                }
                break;
            case 2568558:
                if (str.equals("TC65")) {
                    b11 = 48;
                }
                break;
            case 2568584:
                if (str.equals("TC70")) {
                    b11 = 49;
                }
                break;
            case 2577110:
                if (str.equals("TL31")) {
                    b11 = 50;
                }
                break;
            case 2577112:
                if (str.equals("TL33")) {
                    b11 = 51;
                }
                break;
            case 2580891:
                if (str.equals("TP10")) {
                    b11 = 52;
                }
                break;
            case 71368279:
                if (str.equals(DeviceRegistry.Energy.KE100)) {
                    b11 = 53;
                }
                break;
            case 71368310:
                if (str.equals(DeviceRegistry.Energy.KE110)) {
                    b11 = 54;
                }
                break;
            case 75389132:
                if (str.equals("P100M")) {
                    b11 = 55;
                }
                break;
            case 75391209:
                if (str.equals("P125M")) {
                    b11 = 56;
                }
                break;
            case 75478505:
                if (str.equals("P400M")) {
                    b11 = 57;
                }
                break;
            case 78189475:
                if (str.equals("S200B")) {
                    b11 = HttpConstants.COLON;
                }
                break;
            case 78189477:
                if (str.equals("S200D")) {
                    b11 = HttpConstants.SEMICOLON;
                }
                break;
            case 78278850:
                if (str.equals("S500D")) {
                    b11 = 60;
                }
                break;
            case 78279005:
                if (str.equals("S505D")) {
                    b11 = HttpConstants.EQUALS;
                }
                break;
            case 1094713049:
                if (str.equals("RV30 Plus")) {
                    b11 = 62;
                }
                break;
            case 1966791146:
                if (str.equals("C320WS")) {
                    b11 = 63;
                }
                break;
            case 1966795934:
                if (str.equals("C325WB")) {
                    b11 = 64;
                }
                break;
        }
        switch (b11) {
            case 0:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_kp125m);
            case 1:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.vac_rv10_lite);
            case 2:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.vac_rv10_plus);
            case 3:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c100);
            case 4:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c110);
            case 5:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c125);
            case 6:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c200);
            case 7:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c210);
            case 8:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c225);
            case 9:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c310);
            case 10:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c400);
            case 11:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c420);
            case 12:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c500);
            case 13:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c720);
            case 14:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.doorbell_d200);
            case 15:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_doorbell_d230);
            case 16:
                return context.getString(R.string.trv_e100);
            case 17:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_ep25);
            case 18:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.hub_h100);
            case 19:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.hub_h200);
            case 20:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.bulb_l510);
            case 21:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.bulb_l520);
            case 22:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.bulb_l530);
            case 23:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.bulb_l610);
            case 24:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.bulb_l630);
            case 25:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.light_strip_l900);
            case 26:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.light_strip_l920);
            case 27:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.light_strip_l930);
            case 28:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p100);
            case 29:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p105);
            case 30:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p110);
            case 31:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p115);
            case 32:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p125);
            case 33:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.dimmer_plug_p135);
            case 34:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p300);
            case 35:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p306);
            case 36:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.switch_s210);
            case 37:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.switch_s220);
            case 38:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.switch_s500);
            case 39:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.switch_s505);
            case 40:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.vac_rv10);
            case 41:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.vac_rv30);
            case 42:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.sensor_t100);
            case 43:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.sensor_t110);
            case 44:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.sensor_t300);
            case 45:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.sensor_t310);
            case 46:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.sensor_t315);
            case 47:
                return context.getString(R.string.camera_tc60);
            case 48:
                return context.getString(R.string.camera_tc65);
            case 49:
                return context.getString(R.string.camera_tc70);
            case 50:
                return context.getString(R.string.bulb_tl31);
            case 51:
                return context.getString(R.string.bulb_tl33);
            case 52:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_tp10);
            case 53:
                return context.getString(R.string.trv_ke100);
            case 54:
                return context.getString(R.string.trv_ke110);
            case 55:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p100m);
            case 56:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p125m);
            case 57:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.plug_p400m);
            case 58:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.button_s200b);
            case 59:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.button_s200d);
            case 60:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.switch_s500d);
            case 61:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.switch_s505d);
            case 62:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.vac_rv30_plus);
            case 63:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c320ws);
            case 64:
                return "Tapo" + SSLClient.WHITE_SPACE + context.getString(R.string.camera_c325ws);
            default:
                String strL = w.l(context, str);
                return !TextUtils.a(strL) ? strL : context.getString(R.string.plug);
        }
    }
}

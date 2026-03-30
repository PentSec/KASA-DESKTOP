package pi0;

import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.ItemTouchHelper;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import vi0.g0;

/* JADX INFO: loaded from: classes8.dex */
public class a implements org.bouncycastle.crypto.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f86594i = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, BinaryMemcacheOpcodes.INCREMENTQ, 4, -57, BinaryMemcacheOpcodes.GATK, -61, BinaryMemcacheOpcodes.FLUSHQ, -106, 5, -102, 7, BinaryMemcacheOpcodes.ADDQ, DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE, -30, -21, 39, -78, 117, 9, -125, HttpConstants.COMMA, BinaryMemcacheOpcodes.PREPENDQ, 27, 110, 90, -96, 82, HttpConstants.SEMICOLON, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, BinaryMemcacheOpcodes.SASL_AUTH, 16, -1, -13, -46, -51, 12, BinaryMemcacheOpcodes.REPLACEQ, -20, 95, -105, 68, BinaryMemcacheOpcodes.QUITQ, -60, -89, 126, HttpConstants.EQUALS, 100, 93, BinaryMemcacheOpcodes.APPENDQ, 115, 96, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 79, -36, 34, 42, -112, -120, 70, -18, -72, BinaryMemcacheOpcodes.DELETEQ, -34, 94, 11, -37, -32, 50, HttpConstants.COLON, 10, 73, 6, BinaryMemcacheOpcodes.GATKQ, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, BinaryMemcacheOpcodes.TOUCH, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, BinaryMemcacheOpcodes.GAT, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, BinaryMemcacheOpcodes.GATQ, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, BinaryMemcacheOpcodes.PREPEND, -80, 84, -69, BinaryMemcacheOpcodes.DECREMENTQ};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f86595j = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, BinaryMemcacheOpcodes.GATK, HttpConstants.EQUALS, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, BinaryMemcacheOpcodes.GATKQ, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, BinaryMemcacheOpcodes.DECREMENTQ, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, BinaryMemcacheOpcodes.INCREMENTQ, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, HttpConstants.COMMA, BinaryMemcacheOpcodes.GATQ, -113, -54, 63, BinaryMemcacheOpcodes.PREPEND, 2, -63, -81, -67, 3, 1, BinaryMemcacheOpcodes.REPLACEQ, -118, 107, HttpConstants.COLON, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, BinaryMemcacheOpcodes.TOUCH, 117, -33, 110, 71, -15, BinaryMemcacheOpcodes.PREPENDQ, 113, BinaryMemcacheOpcodes.GAT, 41, -59, -119, 111, -73, 98, 14, -86, BinaryMemcacheOpcodes.FLUSHQ, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, BinaryMemcacheOpcodes.ADDQ, 16, 89, 39, DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE, -20, 95, 96, 81, 127, -87, BinaryMemcacheOpcodes.APPENDQ, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, HttpConstants.SEMICOLON, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, BinaryMemcacheOpcodes.QUITQ, 43, 4, 126, -70, 119, -42, 38, -31, 105, BinaryMemcacheOpcodes.DELETEQ, 99, 85, BinaryMemcacheOpcodes.SASL_AUTH, 12, 125};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f86596k = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, BR.videoPlayViewModel, BR.relayEventSubject, 77, BR.onTimeChangedListener, 47, 94, BR.sortMode, 99, BR.subGViewModel, BR.onClickListener, 53, 106, BR.tvStartTime, BR.sendClickListener, BR.listener, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 239, BR.streamBitrateEventSubject, BR.moveListener};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f86597l = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f86598m = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[][] f86600b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f86601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f86603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f86604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f86605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f86606h;

    private static int c(int i11) {
        return (((i11 & (-2139062144)) >>> 7) * 27) ^ ((2139062143 & i11) << 1);
    }

    private static int e(int i11) {
        int i12 = (1061109567 & i11) << 2;
        int i13 = i11 & (-1061109568);
        int i14 = i13 ^ (i13 >>> 1);
        return (i14 >>> 5) ^ (i12 ^ (i14 >>> 2));
    }

    private void f(int[][] iArr) {
        int i11 = this.f86601c;
        int i12 = this.f86599a;
        int[] iArr2 = iArr[i12];
        char c11 = 0;
        int i13 = i11 ^ iArr2[0];
        int iK = this.f86602d ^ iArr2[1];
        int iK2 = this.f86603e ^ iArr2[2];
        int i14 = i12 - 1;
        int i15 = iArr2[3] ^ this.f86604f;
        for (int i16 = 1; i14 > i16; i16 = 1) {
            int[] iArr3 = f86598m;
            int iK3 = (((iArr3[i13 & 255] ^ k(iArr3[(i15 >> 8) & 255], 24)) ^ k(iArr3[(iK2 >> 16) & 255], 16)) ^ k(iArr3[(iK >> 24) & 255], 8)) ^ iArr[i14][c11];
            int iK4 = (((k(iArr3[(i13 >> 8) & 255], 24) ^ iArr3[iK & 255]) ^ k(iArr3[(i15 >> 16) & 255], 16)) ^ k(iArr3[(iK2 >> 24) & 255], 8)) ^ iArr[i14][i16];
            int iK5 = (((k(iArr3[(iK >> 8) & 255], 24) ^ iArr3[iK2 & 255]) ^ k(iArr3[(i13 >> 16) & 255], 16)) ^ k(iArr3[(i15 >> 24) & 255], 8)) ^ iArr[i14][2];
            int iK6 = k(iArr3[(i13 >> 24) & 255], 8) ^ ((iArr3[i15 & 255] ^ k(iArr3[(iK2 >> 8) & 255], 24)) ^ k(iArr3[(iK >> 16) & 255], 16));
            int i17 = i14 - 1;
            int i18 = iK6 ^ iArr[i14][3];
            int iK7 = (((iArr3[iK3 & 255] ^ k(iArr3[(i18 >> 8) & 255], 24)) ^ k(iArr3[(iK5 >> 16) & 255], 16)) ^ k(iArr3[(iK4 >> 24) & 255], 8)) ^ iArr[i17][0];
            iK = (((iArr3[iK4 & 255] ^ k(iArr3[(iK3 >> 8) & 255], 24)) ^ k(iArr3[(i18 >> 16) & 255], 16)) ^ k(iArr3[(iK5 >> 24) & 255], 8)) ^ iArr[i17][1];
            iK2 = (((iArr3[iK5 & 255] ^ k(iArr3[(iK4 >> 8) & 255], 24)) ^ k(iArr3[(iK3 >> 16) & 255], 16)) ^ k(iArr3[(i18 >> 24) & 255], 8)) ^ iArr[i17][2];
            int iK8 = ((iArr3[i18 & 255] ^ k(iArr3[(iK5 >> 8) & 255], 24)) ^ k(iArr3[(iK4 >> 16) & 255], 16)) ^ k(iArr3[(iK3 >> 24) & 255], 8);
            int i19 = i17 - 1;
            i15 = iArr[i17][3] ^ iK8;
            i13 = iK7;
            i14 = i19;
            c11 = 0;
        }
        int[] iArr4 = f86598m;
        int iK9 = (((iArr4[i13 & 255] ^ k(iArr4[(i15 >> 8) & 255], 24)) ^ k(iArr4[(iK2 >> 16) & 255], 16)) ^ k(iArr4[(iK >> 24) & 255], 8)) ^ iArr[i14][0];
        int iK10 = (((iArr4[iK & 255] ^ k(iArr4[(i13 >> 8) & 255], 24)) ^ k(iArr4[(i15 >> 16) & 255], 16)) ^ k(iArr4[(iK2 >> 24) & 255], 8)) ^ iArr[i14][1];
        int iK11 = (((iArr4[iK2 & 255] ^ k(iArr4[(iK >> 8) & 255], 24)) ^ k(iArr4[(i13 >> 16) & 255], 16)) ^ k(iArr4[(i15 >> 24) & 255], 8)) ^ iArr[i14][2];
        int iK12 = (k(iArr4[(i13 >> 24) & 255], 8) ^ ((iArr4[i15 & 255] ^ k(iArr4[(iK2 >> 8) & 255], 24)) ^ k(iArr4[(iK >> 16) & 255], 16))) ^ iArr[i14][3];
        byte[] bArr = f86595j;
        int i21 = bArr[iK9 & 255] & 255;
        byte[] bArr2 = this.f86606h;
        int i22 = ((i21 ^ ((bArr2[(iK12 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iK11 >> 16) & 255] & 255) << 16)) ^ (bArr[(iK10 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ);
        int[] iArr5 = iArr[0];
        this.f86601c = i22 ^ iArr5[0];
        this.f86602d = ((((bArr2[iK10 & 255] & 255) ^ ((bArr2[(iK9 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iK12 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iK11 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[1];
        this.f86603e = ((((bArr2[iK11 & 255] & 255) ^ ((bArr[(iK10 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iK9 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iK12 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[2];
        this.f86604f = ((((bArr[iK12 & 255] & 255) ^ ((bArr2[(iK11 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iK10 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iK9 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[3];
    }

    private void g(int[][] iArr) {
        int i11 = this.f86601c;
        char c11 = 0;
        int[] iArr2 = iArr[0];
        int i12 = i11 ^ iArr2[0];
        int i13 = 1;
        int i14 = this.f86602d ^ iArr2[1];
        int i15 = this.f86603e ^ iArr2[2];
        int i16 = iArr2[3] ^ this.f86604f;
        int i17 = 1;
        while (i17 < this.f86599a - i13) {
            int[] iArr3 = f86597l;
            int iK = (((iArr3[i12 & 255] ^ k(iArr3[(i14 >> 8) & 255], 24)) ^ k(iArr3[(i15 >> 16) & 255], 16)) ^ k(iArr3[(i16 >> 24) & 255], 8)) ^ iArr[i17][c11];
            int iK2 = (((k(iArr3[(i15 >> 8) & 255], 24) ^ iArr3[i14 & 255]) ^ k(iArr3[(i16 >> 16) & 255], 16)) ^ k(iArr3[(i12 >> 24) & 255], 8)) ^ iArr[i17][i13];
            int iK3 = (((k(iArr3[(i16 >> 8) & 255], 24) ^ iArr3[i15 & 255]) ^ k(iArr3[(i12 >> 16) & 255], 16)) ^ k(iArr3[(i14 >> 24) & 255], 8)) ^ iArr[i17][2];
            int iK4 = ((k(iArr3[(i12 >> 8) & 255], 24) ^ iArr3[i16 & 255]) ^ k(iArr3[(i14 >> 16) & 255], 16)) ^ k(iArr3[(i15 >> 24) & 255], 8);
            int i18 = i17 + 1;
            int i19 = iK4 ^ iArr[i17][3];
            int iK5 = (((iArr3[iK & 255] ^ k(iArr3[(iK2 >> 8) & 255], 24)) ^ k(iArr3[(iK3 >> 16) & 255], 16)) ^ k(iArr3[(i19 >> 24) & 255], 8)) ^ iArr[i18][0];
            int iK6 = (((iArr3[iK2 & 255] ^ k(iArr3[(iK3 >> 8) & 255], 24)) ^ k(iArr3[(i19 >> 16) & 255], 16)) ^ k(iArr3[(iK >> 24) & 255], 8)) ^ iArr[i18][1];
            int iK7 = (((iArr3[iK3 & 255] ^ k(iArr3[(i19 >> 8) & 255], 24)) ^ k(iArr3[(iK >> 16) & 255], 16)) ^ k(iArr3[(iK2 >> 24) & 255], 8)) ^ iArr[i18][2];
            int iK8 = ((iArr3[i19 & 255] ^ k(iArr3[(iK >> 8) & 255], 24)) ^ k(iArr3[(iK2 >> 16) & 255], 16)) ^ k(iArr3[(iK3 >> 24) & 255], 8);
            int i21 = i18 + 1;
            i16 = iArr[i18][3] ^ iK8;
            i12 = iK5;
            i14 = iK6;
            i15 = iK7;
            i13 = 1;
            i17 = i21;
            c11 = 0;
        }
        int[] iArr4 = f86597l;
        int iK9 = (((iArr4[i12 & 255] ^ k(iArr4[(i14 >> 8) & 255], 24)) ^ k(iArr4[(i15 >> 16) & 255], 16)) ^ k(iArr4[(i16 >> 24) & 255], 8)) ^ iArr[i17][0];
        int iK10 = (((iArr4[i14 & 255] ^ k(iArr4[(i15 >> 8) & 255], 24)) ^ k(iArr4[(i16 >> 16) & 255], 16)) ^ k(iArr4[(i12 >> 24) & 255], 8)) ^ iArr[i17][1];
        int iK11 = (((iArr4[i15 & 255] ^ k(iArr4[(i16 >> 8) & 255], 24)) ^ k(iArr4[(i12 >> 16) & 255], 16)) ^ k(iArr4[(i14 >> 24) & 255], 8)) ^ iArr[i17][2];
        int iK12 = (((k(iArr4[(i12 >> 8) & 255], 24) ^ iArr4[i16 & 255]) ^ k(iArr4[(i14 >> 16) & 255], 16)) ^ k(iArr4[(i15 >> 24) & 255], 8)) ^ iArr[i17][3];
        byte[] bArr = f86594i;
        int i22 = (bArr[iK9 & 255] & 255) ^ ((bArr[(iK10 >> 8) & 255] & 255) << 8);
        byte[] bArr2 = this.f86606h;
        int i23 = (i22 ^ ((bArr2[(iK11 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iK12 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ);
        int[] iArr5 = iArr[i17 + 1];
        this.f86601c = i23 ^ iArr5[0];
        this.f86602d = ((((bArr2[iK10 & 255] & 255) ^ ((bArr[(iK11 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iK12 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iK9 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[1];
        this.f86603e = ((((bArr2[iK11 & 255] & 255) ^ ((bArr[(iK12 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iK9 >> 16) & 255] & 255) << 16)) ^ (bArr[(iK10 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[2];
        this.f86604f = ((((bArr2[iK12 & 255] & 255) ^ ((bArr2[(iK9 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iK10 >> 16) & 255] & 255) << 16)) ^ (bArr[(iK11 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[3];
    }

    private int[][] h(byte[] bArr, boolean z11) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i11 = length >>> 2;
        int i12 = i11 + 6;
        this.f86599a = i12;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i12 + 1, 4);
        if (i11 == 4) {
            int iG = org.bouncycastle.util.f.g(bArr, 0);
            iArr[0][0] = iG;
            int iG2 = org.bouncycastle.util.f.g(bArr, 4);
            iArr[0][1] = iG2;
            int iG3 = org.bouncycastle.util.f.g(bArr, 8);
            iArr[0][2] = iG3;
            int iG4 = org.bouncycastle.util.f.g(bArr, 12);
            iArr[0][3] = iG4;
            for (int i13 = 1; i13 <= 10; i13++) {
                iG ^= l(k(iG4, 8)) ^ f86596k[i13 - 1];
                int[] iArr2 = iArr[i13];
                iArr2[0] = iG;
                iG2 ^= iG;
                iArr2[1] = iG2;
                iG3 ^= iG2;
                iArr2[2] = iG3;
                iG4 ^= iG3;
                iArr2[3] = iG4;
            }
        } else if (i11 == 6) {
            int iG5 = org.bouncycastle.util.f.g(bArr, 0);
            iArr[0][0] = iG5;
            int iG6 = org.bouncycastle.util.f.g(bArr, 4);
            iArr[0][1] = iG6;
            int iG7 = org.bouncycastle.util.f.g(bArr, 8);
            iArr[0][2] = iG7;
            int iG8 = org.bouncycastle.util.f.g(bArr, 12);
            iArr[0][3] = iG8;
            int iG9 = org.bouncycastle.util.f.g(bArr, 16);
            iArr[1][0] = iG9;
            int iG10 = org.bouncycastle.util.f.g(bArr, 20);
            iArr[1][1] = iG10;
            int iL = iG5 ^ (l(k(iG10, 8)) ^ 1);
            int[] iArr3 = iArr[1];
            iArr3[2] = iL;
            int i14 = iG6 ^ iL;
            iArr3[3] = i14;
            int i15 = iG7 ^ i14;
            int[] iArr4 = iArr[2];
            iArr4[0] = i15;
            int i16 = iG8 ^ i15;
            iArr4[1] = i16;
            int i17 = iG9 ^ i16;
            iArr4[2] = i17;
            int i18 = iG10 ^ i17;
            iArr4[3] = i18;
            int i19 = 2;
            for (int i21 = 3; i21 < 12; i21 += 3) {
                int iL2 = l(k(i18, 8)) ^ i19;
                int i22 = i19 << 1;
                int i23 = iL ^ iL2;
                int[] iArr5 = iArr[i21];
                iArr5[0] = i23;
                int i24 = i14 ^ i23;
                iArr5[1] = i24;
                int i25 = i15 ^ i24;
                iArr5[2] = i25;
                int i26 = i16 ^ i25;
                iArr5[3] = i26;
                int i27 = i17 ^ i26;
                int i28 = i21 + 1;
                int[] iArr6 = iArr[i28];
                iArr6[0] = i27;
                int i29 = i18 ^ i27;
                iArr6[1] = i29;
                int iL3 = l(k(i29, 8)) ^ i22;
                i19 = i22 << 1;
                iL = i23 ^ iL3;
                int[] iArr7 = iArr[i28];
                iArr7[2] = iL;
                i14 = i24 ^ iL;
                iArr7[3] = i14;
                i15 = i25 ^ i14;
                int[] iArr8 = iArr[i21 + 2];
                iArr8[0] = i15;
                i16 = i26 ^ i15;
                iArr8[1] = i16;
                i17 = i27 ^ i16;
                iArr8[2] = i17;
                i18 = i29 ^ i17;
                iArr8[3] = i18;
            }
            int iL4 = (l(k(i18, 8)) ^ i19) ^ iL;
            int[] iArr9 = iArr[12];
            iArr9[0] = iL4;
            int i31 = iL4 ^ i14;
            iArr9[1] = i31;
            int i32 = i31 ^ i15;
            iArr9[2] = i32;
            iArr9[3] = i32 ^ i16;
        } else {
            if (i11 != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iG11 = org.bouncycastle.util.f.g(bArr, 0);
            iArr[0][0] = iG11;
            int iG12 = org.bouncycastle.util.f.g(bArr, 4);
            iArr[0][1] = iG12;
            int iG13 = org.bouncycastle.util.f.g(bArr, 8);
            iArr[0][2] = iG13;
            int iG14 = org.bouncycastle.util.f.g(bArr, 12);
            iArr[0][3] = iG14;
            int iG15 = org.bouncycastle.util.f.g(bArr, 16);
            iArr[1][0] = iG15;
            int iG16 = org.bouncycastle.util.f.g(bArr, 20);
            iArr[1][1] = iG16;
            int iG17 = org.bouncycastle.util.f.g(bArr, 24);
            iArr[1][2] = iG17;
            int iG18 = org.bouncycastle.util.f.g(bArr, 28);
            iArr[1][3] = iG18;
            int i33 = 1;
            for (int i34 = 2; i34 < 14; i34 += 2) {
                int iL5 = l(k(iG18, 8)) ^ i33;
                i33 <<= 1;
                iG11 ^= iL5;
                int[] iArr10 = iArr[i34];
                iArr10[0] = iG11;
                iG12 ^= iG11;
                iArr10[1] = iG12;
                iG13 ^= iG12;
                iArr10[2] = iG13;
                iG14 ^= iG13;
                iArr10[3] = iG14;
                iG15 ^= l(iG14);
                int[] iArr11 = iArr[i34 + 1];
                iArr11[0] = iG15;
                iG16 ^= iG15;
                iArr11[1] = iG16;
                iG17 ^= iG16;
                iArr11[2] = iG17;
                iG18 ^= iG17;
                iArr11[3] = iG18;
            }
            int iL6 = (l(k(iG18, 8)) ^ i33) ^ iG11;
            int[] iArr12 = iArr[14];
            iArr12[0] = iL6;
            int i35 = iL6 ^ iG12;
            iArr12[1] = i35;
            int i36 = i35 ^ iG13;
            iArr12[2] = i36;
            iArr12[3] = i36 ^ iG14;
        }
        if (!z11) {
            for (int i37 = 1; i37 < this.f86599a; i37++) {
                for (int i38 = 0; i38 < 4; i38++) {
                    int[] iArr13 = iArr[i37];
                    iArr13[i38] = i(iArr13[i38]);
                }
            }
        }
        return iArr;
    }

    private static int i(int i11) {
        int iK = k(i11, 8) ^ i11;
        int iC = i11 ^ c(iK);
        int iE = iK ^ e(iC);
        return iC ^ (iE ^ k(iE, 16));
    }

    private void j(byte[] bArr, int i11) {
        int i12 = i11 + 1;
        int i13 = this.f86601c;
        bArr[i11] = (byte) i13;
        int i14 = i12 + 1;
        bArr[i12] = (byte) (i13 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i13 >> 16);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (i13 >> 24);
        int i17 = i16 + 1;
        int i18 = this.f86602d;
        bArr[i16] = (byte) i18;
        int i19 = i17 + 1;
        bArr[i17] = (byte) (i18 >> 8);
        int i21 = i19 + 1;
        bArr[i19] = (byte) (i18 >> 16);
        int i22 = i21 + 1;
        bArr[i21] = (byte) (i18 >> 24);
        int i23 = i22 + 1;
        int i24 = this.f86603e;
        bArr[i22] = (byte) i24;
        int i25 = i23 + 1;
        bArr[i23] = (byte) (i24 >> 8);
        int i26 = i25 + 1;
        bArr[i25] = (byte) (i24 >> 16);
        int i27 = i26 + 1;
        bArr[i26] = (byte) (i24 >> 24);
        int i28 = i27 + 1;
        int i29 = this.f86604f;
        bArr[i27] = (byte) i29;
        int i31 = i28 + 1;
        bArr[i28] = (byte) (i29 >> 8);
        bArr[i31] = (byte) (i29 >> 16);
        bArr[i31 + 1] = (byte) (i29 >> 24);
    }

    private static int k(int i11, int i12) {
        return (i11 << (-i12)) | (i11 >>> i12);
    }

    private static int l(int i11) {
        byte[] bArr = f86594i;
        return (bArr[(i11 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i11 & 255] & 255) | ((bArr[(i11 >> 8) & 255] & 255) << 8) | ((bArr[(i11 >> 16) & 255] & 255) << 16);
    }

    private void m(byte[] bArr, int i11) {
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = (bArr[i11] & 255) | ((bArr[i12] & 255) << 8);
        int i15 = i13 + 1;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        int i17 = i15 + 1;
        this.f86601c = i16 | (bArr[i15] << BinaryMemcacheOpcodes.FLUSHQ);
        int i18 = i17 + 1;
        int i19 = bArr[i17] & 255;
        int i21 = i18 + 1;
        int i22 = ((bArr[i18] & 255) << 8) | i19;
        int i23 = i21 + 1;
        int i24 = i22 | ((bArr[i21] & 255) << 16);
        int i25 = i23 + 1;
        this.f86602d = i24 | (bArr[i23] << BinaryMemcacheOpcodes.FLUSHQ);
        int i26 = i25 + 1;
        int i27 = bArr[i25] & 255;
        int i28 = i26 + 1;
        int i29 = ((bArr[i26] & 255) << 8) | i27;
        int i31 = i28 + 1;
        int i32 = i29 | ((bArr[i28] & 255) << 16);
        int i33 = i31 + 1;
        this.f86603e = i32 | (bArr[i31] << BinaryMemcacheOpcodes.FLUSHQ);
        int i34 = i33 + 1;
        int i35 = bArr[i33] & 255;
        int i36 = i34 + 1;
        int i37 = ((bArr[i34] & 255) << 8) | i35;
        int i38 = i37 | ((bArr[i36] & 255) << 16);
        this.f86604f = (bArr[i36 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | i38;
    }

    @Override // org.bouncycastle.crypto.c
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) {
        if (!(eVar instanceof g0)) {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + eVar.getClass().getName());
        }
        this.f86600b = h(((g0) eVar).a(), z11);
        this.f86605g = z11;
        if (z11) {
            this.f86606h = org.bouncycastle.util.a.g(f86594i);
        } else {
            this.f86606h = org.bouncycastle.util.a.g(f86595j);
        }
    }

    @Override // org.bouncycastle.crypto.c
    public String b() {
        return "AES";
    }

    @Override // org.bouncycastle.crypto.c
    public int d(byte[] bArr, int i11, byte[] bArr2, int i12) {
        if (this.f86600b == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        if (i11 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i12 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        boolean z11 = this.f86605g;
        m(bArr, i11);
        int[][] iArr = this.f86600b;
        if (z11) {
            g(iArr);
        } else {
            f(iArr);
        }
        j(bArr2, i12);
        return 16;
    }

    @Override // org.bouncycastle.crypto.c
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.c
    public void reset() {
    }
}

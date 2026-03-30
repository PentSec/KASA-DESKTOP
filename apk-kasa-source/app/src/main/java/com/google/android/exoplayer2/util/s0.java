package com.google.android.exoplayer2.util;

import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.firebase.messaging.Constants;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.dns.DnsRecord;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f6669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f6670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f6671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f6674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f6675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f6676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f6677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f6678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static HashMap<String, String> f6679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f6680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f6681m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f6682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f6683o;

    static {
        String str = Build.VERSION.CODENAME;
        int i11 = ExifInterface.LATITUDE_SOUTH.equals(str) ? 31 : "R".equals(str) ? 30 : Build.VERSION.SDK_INT;
        f6669a = i11;
        String str2 = Build.DEVICE;
        f6670b = str2;
        String str3 = Build.MANUFACTURER;
        f6671c = str3;
        String str4 = Build.MODEL;
        f6672d = str4;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 17 + String.valueOf(str4).length() + String.valueOf(str3).length());
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str4);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(i11);
        f6673e = sb2.toString();
        f6674f = new byte[0];
        f6675g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f6676h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f6677i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f6678j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f6680l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f6681m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f6682n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f6683o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, BR.liveTagLiveData, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, BR.visible, BR.wirelessInfo, 238, 233, 252, 251, 242, 245, BR.videoPlayViewModel, BR.viewmodel, BR.untrustDeviceClickListener, BR.tip, BR.stopTrackingListener, BR.step, BR.supportMap, BR.talkViewModel, BR.monthSelectedListener, BR.onClickListener, BR.playProperly, BR.onLongClickListener, BR.maybeLater, BR.markPointName, BR.longClickListener, BR.maintenance, BR.rearranging, BR.rightBtnVisible, BR.privacyOnHintText, BR.position, 180, BR.sendClickListener, BR.sirenDuration, BR.sortable, BR.summary, BR.speedTagValue, BR.supportLanguage, BR.text, BR.viewHolder, BR.viewListener, BR.type, BR.turnOnMFAClickListener, 255, 248, 241, 246, BR.f785vm, BR.vodViewModel, 237, 234, BR.settingVM, BR.robotSetupViewModel, BR.showNextDay, BR.specialFunctionVisiable, BR.relayEventSubject, BR.resolutionEventSubject, BR.previewCoverVisibility, BR.positionName, BR.monthDateClickListener, BR.mapNameVisible, BR.location, BR.maintenanceImgId, BR.name, BR.needCleaning, BR.openQuestion3, BR.onTimeChangedListener, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, BR.listener, 122, BR.mapNumber, BR.memoriesViewModel, BR.mapName, 128, BR.nightModeSetting, BR.multiVM, BR.openQuestion1, BR.openQuestion2, BR.scheduleDays, BR.settingEnabled, BR.speedTagLiveData, BR.showDivider, BR.resolutionVisible, BR.recordDuration, BR.presenter, BR.previewCoverEvent, 249, DnsRecord.CLASS_NONE, 247, 240, BR.volumeHintProgress, BR.visibleSmartHqLq, 235, 236, BR.speedTagVisible, BR.subGViewModel, BR.textWatcher, 200, BR.viewModel, BR.viewChangeEventSubject, BR.tvEndTime, BR.tvStartTime, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, BR.liveTagVisible, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, BR.richNotificationStatus, BR.recommendVisible, BR.playbackViewModel, BR.privacyPolicyChecked, BR.screenSetting, BR.setting, BR.sortMode, BR.smartInfo, BR.onBoardingViewModel, BR.moveListener, BR.onItemClickListener, BR.playVM, BR.mapValid, BR.memoriesFilterViewModel, BR.mainViewModel, BR.macAddress, BR.viewState, BR.videoResolution, BR.timeChangedListener, BR.verifyClickListener, BR.ssid, BR.streamBitrateEventSubject, BR.talkVM, BR.tabIndex, BR.weeklyReportStatus, BR.visibleOfFloodLight, 232, 239, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 253, 244, 243};
    }

    private static HashMap<String, String> A() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f6680l.length);
        int i11 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f6680l;
            if (i11 >= strArr.length) {
                return map;
            }
            map.put(strArr[i11], strArr[i11 + 1]);
            i11 += 2;
        }
    }

    public static long A0(String value) throws ParserException {
        Matcher matcher = f6675g.matcher(value);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(value);
            throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "Invalid date/time format: ".concat(strValueOf) : new String("Invalid date/time format: "), null);
        }
        int i11 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i11 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i11 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            String strValueOf2 = String.valueOf(matcher.group(8));
            gregorianCalendar.set(14, new BigDecimal(strValueOf2.length() != 0 ? "0.".concat(strValueOf2) : new String("0.")).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i11 != 0 ? timeInMillis - ((long) (i11 * 60000)) : timeInMillis;
    }

    public static String B(String format, Object... args) {
        return String.format(Locale.US, format, args);
    }

    public static boolean B0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static String C(byte[] bytes) {
        return new String(bytes, com.google.common.base.c.f7131c);
    }

    public static boolean C0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static String D(byte[] bytes, int offset, int length) {
        return new String(bytes, offset, length, com.google.common.base.c.f7131c);
    }

    public static <T> void D0(List<T> list, int fromIndex, int toIndex) {
        if (fromIndex < 0 || toIndex > list.size() || fromIndex > toIndex) {
            throw new IllegalArgumentException();
        }
        if (fromIndex != toIndex) {
            list.subList(fromIndex, toIndex).clear();
        }
    }

    public static int E(int channelCount) {
        switch (channelCount) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return BR.talkVM;
            case 5:
                return BR.viewListener;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i11 = f6669a;
                return (i11 < 23 && i11 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    public static long E0(long timestamp, long multiplier, long divisor) {
        if (divisor >= multiplier && divisor % multiplier == 0) {
            return timestamp / (divisor / multiplier);
        }
        if (divisor < multiplier && multiplier % divisor == 0) {
            return timestamp * (multiplier / divisor);
        }
        return (long) (timestamp * (multiplier / divisor));
    }

    public static int F(ByteBuffer buffer, int index) {
        int i11 = buffer.getInt(index);
        return buffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    public static void F0(long[] timestamps, long multiplier, long divisor) {
        int i11 = 0;
        if (divisor >= multiplier && divisor % multiplier == 0) {
            long j11 = divisor / multiplier;
            while (i11 < timestamps.length) {
                timestamps[i11] = timestamps[i11] / j11;
                i11++;
            }
            return;
        }
        if (divisor >= multiplier || multiplier % divisor != 0) {
            double d11 = multiplier / divisor;
            while (i11 < timestamps.length) {
                timestamps[i11] = (long) (timestamps[i11] * d11);
                i11++;
            }
            return;
        }
        long j12 = multiplier / divisor;
        while (i11 < timestamps.length) {
            timestamps[i11] = timestamps[i11] * j12;
            i11++;
        }
    }

    public static int G(@Nullable String codecs, int trackType) {
        int i11 = 0;
        for (String str : K0(codecs)) {
            if (trackType == w.m(str)) {
                i11++;
            }
        }
        return i11;
    }

    public static void G0(Throwable t11) throws Throwable {
        H0(t11);
    }

    @Nullable
    public static String H(@Nullable String codecs, int trackType) {
        String[] strArrK0 = K0(codecs);
        if (strArrK0.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArrK0) {
            if (trackType == w.m(str)) {
                if (sb2.length() > 0) {
                    sb2.append(SSLClient.COMMA);
                }
                sb2.append(str);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    public static String I(Object[] objects) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < objects.length; i11++) {
            sb2.append(objects[i11].getClass().getSimpleName());
            if (i11 < objects.length - 1) {
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    public static String[] I0(String value, String regex) {
        return value.split(regex, -1);
    }

    public static String J(@Nullable Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return com.google.common.base.a.g(networkCountryIso);
            }
        }
        return com.google.common.base.a.g(Locale.getDefault().getCountry());
    }

    public static String[] J0(String value, String regex) {
        return value.split(regex, 2);
    }

    public static Point K(Context context) {
        DisplayManager displayManager;
        Display display = (f6669a < 17 || (displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return L(context, display);
    }

    public static String[] K0(@Nullable String codecs) {
        return TextUtils.isEmpty(codecs) ? new String[0] : I0(codecs.trim(), "(\\s*,\\s*)");
    }

    public static Point L(Context context, Display display) {
        int i11 = f6669a;
        if (i11 <= 29 && display.getDisplayId() == 0 && p0(context)) {
            if ("Sony".equals(f6671c) && f6672d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
            String strE0 = i11 < 28 ? e0("sys.display-size") : e0("vendor.display-size");
            if (!TextUtils.isEmpty(strE0)) {
                try {
                    String[] strArrI0 = I0(strE0.trim(), "x");
                    if (strArrI0.length == 2) {
                        int i12 = Integer.parseInt(strArrI0[0]);
                        int i13 = Integer.parseInt(strArrI0[1]);
                        if (i12 > 0 && i13 > 0) {
                            return new Point(i12, i13);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                String strValueOf = String.valueOf(strE0);
                s.c("Util", strValueOf.length() != 0 ? "Invalid display size: ".concat(strValueOf) : new String("Invalid display size: "));
            }
        }
        Point point = new Point();
        int i14 = f6669a;
        if (i14 >= 23) {
            P(display, point);
        } else if (i14 >= 17) {
            O(display, point);
        } else {
            N(display, point);
        }
        return point;
    }

    @Nullable
    public static ComponentName L0(Context context, Intent intent) {
        return f6669a >= 26 ? context.startForegroundService(intent) : context.startService(intent);
    }

    public static Looper M() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static long M0(long x11, long y11, long overflowResult) {
        long j11 = x11 - y11;
        return ((x11 ^ j11) & (y11 ^ x11)) < 0 ? overflowResult : j11;
    }

    private static void N(Display display, Point outSize) {
        display.getSize(outSize);
    }

    public static boolean N0(SQLiteDatabase database, String tableName) {
        return DatabaseUtils.queryNumEntries(database, "sqlite_master", "tbl_name = ?", new String[]{tableName}) > 0;
    }

    @RequiresApi(17)
    private static void O(Display display, Point outSize) {
        display.getRealSize(outSize);
    }

    public static byte[] O0(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    @RequiresApi(23)
    private static void P(Display display, Point outSize) {
        Display.Mode mode = display.getMode();
        outSize.x = mode.getPhysicalWidth();
        outSize.y = mode.getPhysicalHeight();
    }

    public static long P0(int mostSignificantBits, int leastSignificantBits) {
        return Q0(leastSignificantBits) | (Q0(mostSignificantBits) << 32);
    }

    public static int Q(@Nullable String diagnosticsInfo) {
        String[] strArrI0;
        int length;
        if (diagnosticsInfo == null || (length = (strArrI0 = I0(diagnosticsInfo, "_")).length) < 2) {
            return 0;
        }
        String str = strArrI0[length - 1];
        boolean z11 = length >= 3 && "neg".equals(strArrI0[length - 2]);
        try {
            int i11 = Integer.parseInt((String) a.e(str));
            return z11 ? -i11 : i11;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long Q0(int x11) {
        return ((long) x11) & 4294967295L;
    }

    public static String R(Locale locale) {
        return f6669a >= 21 ? S(locale) : locale.toString();
    }

    public static CharSequence R0(CharSequence sequence, int maxLength) {
        return sequence.length() <= maxLength ? sequence : sequence.subSequence(0, maxLength);
    }

    @RequiresApi(21)
    private static String S(Locale locale) {
        return locale.toLanguageTag();
    }

    @Nullable
    public static String S0(String fileName) {
        int length = fileName.length();
        int iEnd = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (fileName.charAt(i12) == '%') {
                i11++;
            }
        }
        if (i11 == 0) {
            return fileName;
        }
        int i13 = length - (i11 * 2);
        StringBuilder sb2 = new StringBuilder(i13);
        Matcher matcher = f6677i.matcher(fileName);
        while (i11 > 0 && matcher.find()) {
            char c11 = (char) Integer.parseInt((String) a.e(matcher.group(1)), 16);
            sb2.append((CharSequence) fileName, iEnd, matcher.start());
            sb2.append(c11);
            iEnd = matcher.end();
            i11--;
        }
        if (iEnd < length) {
            sb2.append((CharSequence) fileName, iEnd, length);
        }
        if (sb2.length() != i13) {
            return null;
        }
        return sb2.toString();
    }

    public static long T(long playoutDuration, float speed) {
        return speed == 1.0f ? playoutDuration : Math.round(playoutDuration * ((double) speed));
    }

    public static void T0(Parcel parcel, boolean z11) {
        parcel.writeInt(z11 ? 1 : 0);
    }

    public static long U(long elapsedRealtimeEpochOffsetMs) {
        return elapsedRealtimeEpochOffsetMs == -9223372036854775807L ? System.currentTimeMillis() : elapsedRealtimeEpochOffsetMs + SystemClock.elapsedRealtime();
    }

    public static int V(int bitDepth) {
        if (bitDepth == 8) {
            return 3;
        }
        if (bitDepth == 16) {
            return 2;
        }
        if (bitDepth != 24) {
            return bitDepth != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    public static Format W(int pcmEncoding, int channels, int sampleRate) {
        return new Format.b().e0(MediaMimeType.AUDIO_RAW).H(channels).f0(sampleRate).Y(pcmEncoding).E();
    }

    public static int X(int pcmEncoding, int channelCount) {
        if (pcmEncoding != 2) {
            if (pcmEncoding == 3) {
                return channelCount;
            }
            if (pcmEncoding != 4) {
                if (pcmEncoding != 268435456) {
                    if (pcmEncoding == 536870912) {
                        return channelCount * 3;
                    }
                    if (pcmEncoding != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return channelCount * 4;
        }
        return channelCount * 2;
    }

    public static long Y(long mediaDuration, float speed) {
        return speed == 1.0f ? mediaDuration : Math.round(mediaDuration / ((double) speed));
    }

    public static int Z(int usage) {
        if (usage == 13) {
            return 1;
        }
        switch (usage) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static String a0(StringBuilder builder, Formatter formatter, long timeMs) {
        if (timeMs == -9223372036854775807L) {
            timeMs = 0;
        }
        String str = timeMs < 0 ? "-" : "";
        long jAbs = (Math.abs(timeMs) + 500) / 1000;
        long j11 = jAbs % 60;
        long j12 = (jAbs / 60) % 60;
        long j13 = jAbs / 3600;
        builder.setLength(0);
        return j13 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j13), Long.valueOf(j12), Long.valueOf(j11)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j12), Long.valueOf(j11)).toString();
    }

    public static long b(long x11, long y11, long overflowResult) {
        long j11 = x11 + y11;
        return ((x11 ^ j11) & (y11 ^ j11)) < 0 ? overflowResult : j11;
    }

    public static String[] b0() {
        String[] strArrC0 = c0();
        for (int i11 = 0; i11 < strArrC0.length; i11++) {
            strArrC0[i11] = v0(strArrC0[i11]);
        }
        return strArrC0;
    }

    public static boolean c(@Nullable Object o12, @Nullable Object o22) {
        return o12 == null ? o22 == null : o12.equals(o22);
    }

    private static String[] c0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f6669a >= 24 ? d0(configuration) : new String[]{R(configuration.locale)};
    }

    public static <T extends Comparable<? super T>> int d(List<? extends Comparable<? super T>> list, T value, boolean inclusive, boolean stayInBounds) {
        int i11;
        int iBinarySearch = Collections.binarySearch(list, value);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            int size = list.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (list.get(iBinarySearch).compareTo(value) == 0);
            i11 = inclusive ? iBinarySearch - 1 : iBinarySearch;
        }
        return stayInBounds ? Math.min(list.size() - 1, i11) : i11;
    }

    @RequiresApi(24)
    private static String[] d0(Configuration config) {
        return I0(config.getLocales().toLanguageTags(), SSLClient.COMMA);
    }

    public static int e(long[] array, long value, boolean inclusive, boolean stayInBounds) {
        int i11;
        int iBinarySearch = Arrays.binarySearch(array, value);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            do {
                iBinarySearch++;
                if (iBinarySearch >= array.length) {
                    break;
                }
            } while (array[iBinarySearch] == value);
            i11 = inclusive ? iBinarySearch - 1 : iBinarySearch;
        }
        return stayInBounds ? Math.min(array.length - 1, i11) : i11;
    }

    @Nullable
    private static String e0(String name) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, name);
        } catch (Exception e11) {
            String strValueOf = String.valueOf(name);
            s.d("Util", strValueOf.length() != 0 ? "Failed to read system property ".concat(strValueOf) : new String("Failed to read system property "), e11);
            return null;
        }
    }

    public static int f(t longArray, long value, boolean inclusive, boolean stayInBounds) {
        int i11;
        int iC = longArray.c() - 1;
        int i12 = 0;
        while (i12 <= iC) {
            int i13 = (i12 + iC) >>> 1;
            if (longArray.b(i13) < value) {
                i12 = i13 + 1;
            } else {
                iC = i13 - 1;
            }
        }
        if (inclusive && (i11 = iC + 1) < longArray.c() && longArray.b(i11) == value) {
            return i11;
        }
        if (stayInBounds && iC == -1) {
            return 0;
        }
        return iC;
    }

    public static String f0(Context context, String applicationName) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "?";
        }
        String str2 = Build.VERSION.RELEASE;
        StringBuilder sb2 = new StringBuilder(String.valueOf(applicationName).length() + 38 + String.valueOf(str).length() + String.valueOf(str2).length());
        sb2.append(applicationName);
        sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        sb2.append(str);
        sb2.append(" (Linux;Android ");
        sb2.append(str2);
        sb2.append(") ");
        sb2.append("ExoPlayerLib/2.15.0");
        return sb2.toString();
    }

    public static <T extends Comparable<? super T>> int g(List<? extends Comparable<? super T>> list, T value, boolean inclusive, boolean stayInBounds) {
        int i11;
        int iBinarySearch = Collections.binarySearch(list, value);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (list.get(iBinarySearch).compareTo(value) == 0);
            i11 = inclusive ? iBinarySearch + 1 : iBinarySearch;
        }
        return stayInBounds ? Math.max(0, i11) : i11;
    }

    public static byte[] g0(String value) {
        return value.getBytes(com.google.common.base.c.f7131c);
    }

    public static int h(int[] array, int value, boolean inclusive, boolean stayInBounds) {
        int i11;
        int iBinarySearch = Arrays.binarySearch(array, value);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (array[iBinarySearch] == value);
            i11 = inclusive ? iBinarySearch + 1 : iBinarySearch;
        }
        return stayInBounds ? Math.max(0, i11) : i11;
    }

    public static int h0(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null && com.google.common.base.a.a("rtsp", scheme)) {
            return 3;
        }
        String path = uri.getPath();
        if (path == null) {
            return 4;
        }
        return i0(path);
    }

    public static int i(long[] array, long value, boolean inclusive, boolean stayInBounds) {
        int i11;
        int iBinarySearch = Arrays.binarySearch(array, value);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (array[iBinarySearch] == value);
            i11 = inclusive ? iBinarySearch + 1 : iBinarySearch;
        }
        return stayInBounds ? Math.max(0, i11) : i11;
    }

    public static int i0(String fileName) {
        String strE = com.google.common.base.a.e(fileName);
        if (strE.endsWith(".mpd")) {
            return 0;
        }
        if (strE.endsWith(".m3u8")) {
            return 2;
        }
        Matcher matcher = f6678j.matcher(strE);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup == null) {
            return 1;
        }
        if (strGroup.contains("format=mpd-time-csf")) {
            return 0;
        }
        return strGroup.contains("format=m3u8-aapl") ? 2 : 1;
    }

    public static int j0(Uri uri, @Nullable String mimeType) {
        if (mimeType == null) {
            return h0(uri);
        }
        switch (mimeType) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    public static boolean k0(d0 input, d0 output, @Nullable Inflater inflater) {
        if (input.a() <= 0) {
            return false;
        }
        if (output.b() < input.a()) {
            output.c(input.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(input.d(), input.e(), input.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(output.d(), iInflate, output.b() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    }
                    if (iInflate == output.b()) {
                        output.c(output.b() * 2);
                    }
                } else {
                    output.O(iInflate);
                    inflater.reset();
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    public static int l(int numerator, int denominator) {
        return ((numerator + denominator) - 1) / denominator;
    }

    public static boolean l0(int encoding) {
        return encoding == 536870912 || encoding == 805306368 || encoding == 4;
    }

    public static void m(@Nullable com.google.android.exoplayer2.upstream.a dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean m0(int encoding) {
        return encoding == 3 || encoding == 2 || encoding == 268435456 || encoding == 536870912 || encoding == 805306368 || encoding == 4;
    }

    public static void n(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean n0(int c11) {
        return c11 == 10 || c11 == 13;
    }

    public static int o(long left, long right) {
        if (left < right) {
            return -1;
        }
        return left == right ? 0 : 1;
    }

    public static boolean o0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    public static float p(float value, float min, float max) {
        return Math.max(min, Math.min(value, max));
    }

    public static boolean p0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static int q(int value, int min, int max) {
        return Math.max(min, Math.min(value, max));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread q0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static long r(long value, long min, long max) {
        return Math.max(min, Math.min(value, max));
    }

    public static int r0(int[] array, int value) {
        for (int i11 = 0; i11 < array.length; i11++) {
            if (array[i11] == value) {
                return i11;
            }
        }
        return -1;
    }

    public static boolean s(Object[] items, @Nullable Object item) {
        for (Object obj : items) {
            if (c(obj, item)) {
                return true;
            }
        }
        return false;
    }

    private static String s0(String languageTag) {
        int i11 = 0;
        while (true) {
            String[] strArr = f6681m;
            if (i11 >= strArr.length) {
                return languageTag;
            }
            if (languageTag.startsWith(strArr[i11])) {
                String strValueOf = String.valueOf(strArr[i11 + 1]);
                String strValueOf2 = String.valueOf(languageTag.substring(strArr[i11].length()));
                return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
            }
            i11 += 2;
        }
    }

    public static int t(byte[] bytes, int start, int end, int initialValue) {
        while (start < end) {
            initialValue = f6682n[((initialValue >>> 24) ^ (bytes[start] & 255)) & 255] ^ (initialValue << 8);
            start++;
        }
        return initialValue;
    }

    public static <T> void t0(List<T> items, int fromIndex, int toIndex, int newFromIndex) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i11 = (toIndex - fromIndex) - 1; i11 >= 0; i11--) {
            arrayDeque.addFirst(items.remove(fromIndex + i11));
        }
        items.addAll(Math.min(newFromIndex, items.size()), arrayDeque);
    }

    public static int u(byte[] bytes, int start, int end, int initialValue) {
        while (start < end) {
            initialValue = f6683o[initialValue ^ (bytes[start] & 255)];
            start++;
        }
        return initialValue;
    }

    public static ExecutorService u0(final String threadName) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.google.android.exoplayer2.util.r0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return s0.q0(threadName, runnable);
            }
        });
    }

    public static Handler v(Looper looper, @Nullable Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static String v0(String language) {
        if (language == null) {
            return null;
        }
        String strReplace = language.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            language = strReplace;
        }
        String strE = com.google.common.base.a.e(language);
        String str = J0(strE, "-")[0];
        if (f6679k == null) {
            f6679k = A();
        }
        String str2 = f6679k.get(str);
        if (str2 != null) {
            String strValueOf = String.valueOf(strE.substring(str.length()));
            strE = strValueOf.length() != 0 ? str2.concat(strValueOf) : new String(str2);
            str = str2;
        }
        return ("no".equals(str) || "i".equals(str) || "zh".equals(str)) ? s0(strE) : strE;
    }

    public static Handler w() {
        return x(null);
    }

    public static <T> T[] w0(T[] tArr, T t11) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t11;
        return (T[]) k(objArrCopyOf);
    }

    public static Handler x(@Nullable Handler.Callback callback) {
        return v((Looper) a.i(Looper.myLooper()), callback);
    }

    public static <T> T[] x0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static Handler y() {
        return z(null);
    }

    public static <T> T[] y0(T[] tArr, int i11) {
        a.a(i11 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i11);
    }

    public static Handler z(@Nullable Handler.Callback callback) {
        return v(M(), callback);
    }

    public static <T> T[] z0(T[] tArr, int i11, int i12) {
        a.a(i11 >= 0);
        a.a(i12 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i11, i12);
    }

    private static <T extends Throwable> void H0(Throwable t11) throws Throwable {
        throw t11;
    }

    public static <T> T j(@Nullable T value) {
        return value;
    }

    public static <T> T[] k(T[] value) {
        return value;
    }
}

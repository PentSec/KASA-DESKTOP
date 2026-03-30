package bs;

import androidx.annotation.DrawableRes;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaHubUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lbs/a;", "", "Lcom/tplink/libtpnetwork/enumerate/EnumKasaHubAvatarType;", "avatarType", "", "isActivated", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1497a = new a();

    /* JADX INFO: renamed from: bs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaHubUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0036a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1498a;

        static {
            int[] iArr = new int[EnumKasaHubAvatarType.values().length];
            try {
                iArr[EnumKasaHubAvatarType.KASA_HUB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumKasaHubAvatarType.KASA_ALARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumKasaHubAvatarType.KASA_ALARM_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumKasaHubAvatarType.KASA_DOORBELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumKasaHubAvatarType.KASA_CLOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumKasaHubAvatarType.KASA_CLOCK_2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumKasaHubAvatarType.KASA_GATEWAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f1498a = iArr;
        }
    }

    private a() {
    }

    @DrawableRes
    public static final int a(EnumKasaHubAvatarType avatarType, boolean isActivated) {
        switch (avatarType == null ? -1 : C0036a.f1498a[avatarType.ordinal()]) {
            case 1:
                if (isActivated) {
                    return R.drawable.kasa_iot_icon_kh100_on;
                }
                break;
            case 2:
                return isActivated ? R.drawable.kasa_iot_icon_alarm_on : R.drawable.kasa_iot_icon_alarm_off;
            case 3:
                return isActivated ? R.drawable.kasa_iot_icon_alarm_2_on : R.drawable.kasa_iot_icon_alarm_2_off;
            case 4:
                return isActivated ? R.drawable.kasa_iot_icon_doorbell_on : R.drawable.kasa_iot_icon_doorbell_off;
            case 5:
                return isActivated ? R.drawable.kasa_iot_icon_clock_on : R.drawable.kasa_iot_icon_clock_off;
            case 6:
                return isActivated ? R.drawable.kasa_iot_icon_clock_2_on : R.drawable.kasa_iot_icon_clock_2_off;
            case 7:
                return isActivated ? R.drawable.kasa_iot_icon_gateway_on : R.drawable.kasa_iot_icon_gateway_off;
            default:
                if (isActivated) {
                    return R.drawable.kasa_iot_icon_kh100_on;
                }
                break;
        }
        return R.drawable.kasa_iot_icon_kh100_off;
    }
}

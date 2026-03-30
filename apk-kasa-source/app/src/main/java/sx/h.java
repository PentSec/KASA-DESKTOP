package sx;

import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import sx.a;
import sx.b;
import sx.c;
import sx.d;
import sx.g;
import sx.i;
import sx.j;
import sx.k;
import sx.l;

/* JADX INFO: compiled from: SubDeviceSetupResourcesFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\r"}, d2 = {"Lsx/h;", "", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "model", "Lsx/g;", "b", "", "Lsx/i;", "c", "Lsx/b;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f89471a = new h();

    /* JADX INFO: compiled from: SubDeviceSetupResourcesFactory.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f89472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f89473b;

        static {
            int[] iArr = new int[EnumCountry.values().length];
            try {
                iArr[EnumCountry.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f89472a = iArr;
            int[] iArr2 = new int[SubDeviceModel.values().length];
            try {
                iArr2[SubDeviceModel.SENSOR_T100.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[SubDeviceModel.SENSOR_T110.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SubDeviceModel.SENSOR_T300.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SubDeviceModel.SENSOR_T310.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SubDeviceModel.SENSOR_T315.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SubDeviceModel.BUTTON_S200B.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SubDeviceModel.BUTTON_S200D.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SubDeviceModel.SWITCH_S210.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[SubDeviceModel.SWITCH_S220.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SubDeviceModel.TRV_E100.ordinal()] = 10;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[SubDeviceModel.TRV_KE100.ordinal()] = 11;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[SubDeviceModel.TRV_KE110.ordinal()] = 12;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[SubDeviceModel.SENSOR_OTHER.ordinal()] = 13;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[SubDeviceModel.CAMERA_C420.ordinal()] = 14;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[SubDeviceModel.CAMERA_C400.ordinal()] = 15;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[SubDeviceModel.CAMERA_DOORBELL_D230.ordinal()] = 16;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[SubDeviceModel.DOORBELL_D200.ordinal()] = 17;
            } catch (NoSuchFieldError unused18) {
            }
            f89473b = iArr2;
        }
    }

    private h() {
    }

    public static final b a(SubDeviceModel model) {
        kotlin.jvm.internal.j.h(model, "model");
        g gVarB = b(model);
        return gVarB instanceof b ? (b) gVarB : b.C0732b.f89462a;
    }

    public static final g b(SubDeviceModel model) {
        kotlin.jvm.internal.j.h(model, "model");
        switch (a.f89473b[model.ordinal()]) {
            case 1:
                return d.a.f89465a;
            case 2:
                return c.a.f89464a;
            case 3:
                return l.a.f89481a;
            case 4:
                return k.a.f89479a;
            case 5:
                return k.b.f89480a;
            case 6:
                return a.C0731a.f89458a;
            case 7:
                return a.f89472a[com.tplink.iot.view.quicksetup.base.f.a().ordinal()] == 1 ? a.c.f89460a : a.b.f89459a;
            case 8:
                return i.a.f89474a;
            case 9:
                return i.b.f89475a;
            case 10:
                return j.a.f89476a;
            case 11:
                return j.b.f89477a;
            case 12:
                return j.c.f89478a;
            case 13:
                return g.a.f89470a;
            case 14:
                return b.C0732b.f89462a;
            case 15:
                return b.a.f89461a;
            case 16:
            case 17:
                return b.c.f89463a;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final i c(String model) {
        SubDeviceModel subDeviceModelFromValue = SubDeviceModel.fromValue(model);
        int i11 = subDeviceModelFromValue == null ? -1 : a.f89473b[subDeviceModelFromValue.ordinal()];
        return i11 != 8 ? i11 != 9 ? i.a.f89474a : i.b.f89475a : i.a.f89474a;
    }
}

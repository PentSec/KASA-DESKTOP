package pm;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import zm.OutBoundLinkConfig;

/* JADX INFO: compiled from: ThirdPartyIntegrationUIResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lpm/a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: pm.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ThirdPartyIntegrationUIResolver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J%\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J+\u0010\u0010\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lpm/a$a;", "", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "", "isIntegrated", "", "savedCountryCode", "Lzm/b;", "d", "(Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;Ljava/lang/Boolean;Ljava/lang/String;)Lzm/b;", "b", "a", "(Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;Ljava/lang/Boolean;)Ljava/lang/String;", "", "c", "e", "(Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;Ljava/lang/Boolean;Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: pm.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ThirdPartyIntegrationUIResolver.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0680a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f86727a;

            static {
                int[] iArr = new int[AddDeviceViewType.values().length];
                try {
                    iArr[AddDeviceViewType.AMAZON_ALEXA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AddDeviceViewType.SAMSUNG_SMARTTHINGS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AddDeviceViewType.GOOGLE_ASSISTANT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f86727a = iArr;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final String a(AddDeviceViewType addDeviceViewType, Boolean isIntegrated) {
            if ((addDeviceViewType == null ? -1 : C0680a.f86727a[addDeviceViewType.ordinal()]) != 2) {
                return null;
            }
            j.c(isIntegrated, Boolean.TRUE);
            return "SmartThings.Connect";
        }

        private final String b(AddDeviceViewType addDeviceViewType) {
            if ((addDeviceViewType == null ? -1 : C0680a.f86727a[addDeviceViewType.ordinal()]) == 2) {
                return "ThirdPartyIntegrations";
            }
            return null;
        }

        private final OutBoundLinkConfig d(AddDeviceViewType addDeviceViewType, Boolean isIntegrated, String savedCountryCode) {
            OutBoundLinkConfig.a aVar = new OutBoundLinkConfig.a();
            String strB = b(addDeviceViewType);
            String strA = a(addDeviceViewType, isIntegrated);
            if (strB != null && strA != null) {
                aVar.d(strB).a(strA);
            }
            if (savedCountryCode != null) {
                aVar.c(savedCountryCode);
            } else {
                String upperCase = "us".toUpperCase();
                j.g(upperCase, "this as java.lang.String).toUpperCase()");
                aVar.c(upperCase);
            }
            return aVar.b();
        }

        public final int c(AddDeviceViewType addDeviceViewType) {
            int i11 = addDeviceViewType == null ? -1 : C0680a.f86727a[addDeviceViewType.ordinal()];
            if (i11 == 1) {
                return p.amazon_alexa;
            }
            if (i11 == 2) {
                return p.samsung_smartthings_short_name;
            }
            if (i11 != 3) {
                return 0;
            }
            return p.google_assistant;
        }

        public final String e(AddDeviceViewType addDeviceViewType, Boolean isIntegrated, String savedCountryCode) {
            int i11 = addDeviceViewType == null ? -1 : C0680a.f86727a[addDeviceViewType.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "https://www.tp-link.com/faq-1534.html" : new zm.a(d(addDeviceViewType, isIntegrated, savedCountryCode)).a() : "https://www.tp-link.com/faq-944.html";
        }

        private Companion() {
        }
    }
}

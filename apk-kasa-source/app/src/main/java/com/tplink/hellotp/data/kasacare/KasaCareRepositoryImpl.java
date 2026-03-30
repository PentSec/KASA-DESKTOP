package com.tplink.hellotp.data.kasacare;

import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.WorkRequest;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.common.money.Currency;
import com.tplinkra.common.money.SubscriptionAmount;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.featureregistry.model.Feature;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.kasacare.v3.impl.KCRetrieveActiveAccountSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse;
import com.tplinkra.kasacare.v3.model.KCBillingCycle;
import com.tplinkra.kasacare.v3.model.KCCountryStatus;
import com.tplinkra.kasacare.v3.model.KCPlan;
import com.tplinkra.kasacare.v3.model.KCSubscription;
import eo.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import org.joda.time.LocalDateTime;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: KasaCareRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001KB'\u0012\u0006\u00105\u001a\u000202\u0012\u0006\u00109\u001a\u000206\u0012\u0006\u0010=\u001a\u00020:\u0012\u0006\u0010A\u001a\u00020>¢\u0006\u0004\bH\u0010IJ9\u0010\n\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ\u0014\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0002J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002J\u0015\u0010 \u001a\u0004\u0018\u00010\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0014\u0010#\u001a\u00020\u00142\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\"H\u0002J\n\u0010$\u001a\u0004\u0018\u00010\bH\u0016J\u001d\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020%H\u0096@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0)2\u0006\u0010&\u001a\u00020%H\u0016J\u0013\u0010+\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0004\b+\u0010!J\u0011\u0010,\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140)H\u0016J\n\u0010/\u001a\u0004\u0018\u00010\u001dH\u0016J\u0015\u00100\u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b0\u0010!J\u0010\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0)H\u0016R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006L"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/KasaCareRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/kasacare/d;", "Lcom/tplinkra/iot/UserContext;", "userContext", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "", "X0", "(Lcom/tplinkra/iot/UserContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "e1", "Lcom/tplinkra/kasacare/v3/impl/KCRetrieveActiveAccountSubscriptionResponse;", StreamControlType.RESPONSE, "b1", "Lcom/tplinkra/kasacare/v3/model/KCSubscription;", "subscription", "Lcom/tplinkra/common/money/SubscriptionAmount;", "d1", "", "f1", "", "Lcom/tplinkra/featureregistry/model/Feature;", "features", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFeature;", "Y0", "", "value", "Lcom/tplinkra/kasacare/v3/model/KCCountryStatus;", "c1", "Lcom/tplinkra/kasacare/v3/impl/KCRetrieveKasaCareInfoResponse;", "a1", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/IOTResponse;", "h1", "C", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "q0", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "x", "g1", "k0", "()Ljava/lang/Boolean;", "Y", "a0", "i1", "v", "Leo/a;", "l", "Leo/a;", "cacheStorage", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplinkra/iotclient/CloudClient;", "n", "Lcom/tplinkra/iotclient/CloudClient;", "kasaCareClient", "Lcom/tplink/hellotp/data/kasacare/c;", "o", "Lcom/tplink/hellotp/data/kasacare/c;", "kasaCareInformtionPersistence", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "p", "Lpf0/f;", "Z0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "<init>", "(Leo/a;Lzd0/a;Lcom/tplinkra/iotclient/CloudClient;Lcom/tplink/hellotp/data/kasacare/c;)V", "q", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareRepositoryImpl extends l8.a implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final eo.a cacheStorage;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final CloudClient kasaCareClient;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final c kasaCareInformtionPersistence;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/KasaCareRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "kasa_care_informations");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(WorkRequest.MIN_BACKOFF_MILLIS, file, 1));
        }

        private Companion() {
        }
    }

    public KasaCareRepositoryImpl(eo.a cacheStorage, zd0.a appConfig, CloudClient kasaCareClient, c kasaCareInformtionPersistence) {
        j.h(cacheStorage, "cacheStorage");
        j.h(appConfig, "appConfig");
        j.h(kasaCareClient, "kasaCareClient");
        j.h(kasaCareInformtionPersistence, "kasaCareInformtionPersistence");
        this.cacheStorage = cacheStorage;
        this.appConfig = appConfig;
        this.kasaCareClient = kasaCareClient;
        this.kasaCareInformtionPersistence = kasaCareInformtionPersistence;
        this.cache = kotlin.b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$cache$2

            /* JADX INFO: compiled from: KasaCareRepository.kt */
            @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/data/kasacare/KasaCareRepositoryImpl$cache$2$a", "Lcom/tplink/hellotp/util/cache/c;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a extends com.tplink.hellotp.util.cache.c {
                a(eo.a aVar) {
                    super(aVar);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> void c(String key, T result) {
                    j.h(key, "key");
                    if (result instanceof KasaCarePlan) {
                        super.c(key, (KasaCarePlan) result);
                    }
                }

                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> T d(String key, Class<T> returnDataType) {
                    j.h(key, "key");
                    j.h(returnDataType, "returnDataType");
                    T t11 = (T) ((KasaCarePlan) super.d(key, KasaCarePlan.class));
                    if (t11 != null) {
                        return t11;
                    }
                    return null;
                }
            }

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CoroutinesCache invoke() {
                return new CoroutinesCache(new a(this.this$0.cacheStorage), false, 2, null);
            }
        });
    }

    private final Object X0(UserContext userContext, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<KasaCarePlan>>, ? extends Object>> cVar) {
        return new KasaCareRepositoryImpl$fromSource$2(this, userContext, null);
    }

    private final List<KasaCareFeature> Y0(List<? extends Feature> features) {
        ArrayList arrayList = new ArrayList();
        for (Feature feature : features) {
            if (feature != null) {
                KasaCareFeature kasaCareFeature = new KasaCareFeature();
                kasaCareFeature.setKey(feature.getId());
                kasaCareFeature.setTitle(feature.getTitle());
                kasaCareFeature.setDesc(feature.getDescription());
                arrayList.add(kasaCareFeature);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutinesCache Z0() {
        return (CoroutinesCache) this.cache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a1(kotlin.coroutines.c<? super KCRetrieveKasaCareInfoResponse> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareRepositoryImpl$getKasaCareInfo$2(this, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KasaCarePlan b1(KCRetrieveActiveAccountSubscriptionResponse response) {
        KCSubscription subscription;
        List listI;
        if (response != null && (subscription = response.getSubscription()) != null) {
            List<DeviceContextImpl> devices = subscription.getDevices();
            if (devices != null) {
                j.g(devices, "devices");
                List<DeviceContextImpl> list = devices;
                listI = new ArrayList(s.s(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listI.add(((DeviceContextImpl) it.next()).getDeviceId());
                }
            } else {
                listI = r.i();
            }
            List list2 = listI;
            KCPlan plan = subscription.getPlan();
            if (plan != null) {
                j.g(plan, "plan");
                List<Feature> includedFeatures = plan.getIncludedFeatures();
                j.g(includedFeatures, "it.includedFeatures");
                List<KasaCareFeature> listY0 = Y0(includedFeatures);
                String id2 = subscription.getId();
                String id3 = plan.getId();
                String strName = plan.getType().name();
                String title = plan.getTitle();
                String description = plan.getDescription();
                boolean zF1 = f1(subscription);
                Long lValueOf = subscription.getTrialStartedOn() == null ? null : Long.valueOf(subscription.getTrialStartedOn().getTime());
                Long lValueOf2 = subscription.getTrialEndsOn() == null ? null : Long.valueOf(subscription.getTrialEndsOn().getTime());
                Date currentPeriodEndsOn = subscription.getCurrentPeriodEndsOn();
                Long lValueOf3 = currentPeriodEndsOn != null ? Long.valueOf(currentPeriodEndsOn.getTime()) : null;
                String strName2 = subscription.getStatus().name();
                Currency currency = subscription.getCurrency();
                KCBillingCycle billingCycle = subscription.getBillingCycle();
                Double unitAmount = subscription.getUnitAmount();
                SubscriptionAmount subscriptionAmountD1 = d1(subscription);
                j.g(id2, "id");
                j.g(id3, "id");
                j.g(title, "title");
                j.g(description, "description");
                j.g(currency, "currency");
                j.g(billingCycle, "billingCycle");
                j.g(unitAmount, "unitAmount");
                return new KasaCarePlan(id2, id3, strName, title, description, listY0, list2, zF1, lValueOf, lValueOf2, lValueOf3, strName2, currency, billingCycle, unitAmount.doubleValue(), subscriptionAmountD1);
            }
        }
        return null;
    }

    private final KCCountryStatus c1(String value) {
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        KCCountryStatus kCCountryStatus = KCCountryStatus.available;
        if (!j.c(value, kCCountryStatus.name())) {
            kCCountryStatus = KCCountryStatus.comingSoon;
            if (!j.c(value, kCCountryStatus.name())) {
                kCCountryStatus = KCCountryStatus.unavailable;
                if (!j.c(value, kCCountryStatus.name())) {
                    return null;
                }
            }
        }
        return kCCountryStatus;
    }

    private final SubscriptionAmount d1(KCSubscription subscription) {
        List<SubscriptionAmount> monthlyPrice = subscription.getPlan().getMonthlyPrice();
        Currency currency = subscription.getCurrency();
        for (SubscriptionAmount subscriptionAmount : monthlyPrice) {
            if (subscriptionAmount.getCurrency() == currency) {
                return subscriptionAmount;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e1(UserContext userContext, kotlin.coroutines.c<? super KasaCarePlan> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareRepositoryImpl$invoke$2(userContext, this, null), cVar);
    }

    private final boolean f1(KCSubscription subscription) {
        long time = new LocalDateTime().toDate().getTime();
        Date trialStartedOn = subscription.getTrialStartedOn();
        if (time > (trialStartedOn != null ? trialStartedOn.getTime() : time + 1)) {
            Date trialEndsOn = subscription.getTrialEndsOn();
            if (time < (trialEndsOn != null ? trialEndsOn.getTime() : time - 1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h1(IOTResponse<?> response) {
        Integer errorCode;
        return response.getStatus() == IOTResponseStatus.FAILED && (errorCode = response.getErrorCode()) != null && errorCode.intValue() == -99527;
    }

    @Override // com.tplink.hellotp.data.kasacare.d
    public KasaCarePlan C() {
        String userEmailSHA = Utils.b0(td0.c.o(this.appConfig).getEmail());
        com.tplink.hellotp.util.cache.a cacheIOHandler = Z0().getCacheIOHandler();
        j.g(userEmailSHA, "userEmailSHA");
        return (KasaCarePlan) cacheIOHandler.d(userEmailSHA, KasaCarePlan.class);
    }

    @Override // com.tplink.hellotp.data.kasacare.d
    public p000do.b<Boolean> Y() {
        return io.b.b(L0(), null, null, new KasaCareRepositoryImpl$isFreeTrialConsumedCompat$1(this, null), 3, null);
    }

    @Override // com.tplink.hellotp.data.kasacare.d
    public KCCountryStatus a0() {
        return c1(this.kasaCareInformtionPersistence.a());
    }

    public Object g1(kotlin.coroutines.c<? super Boolean> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareRepositoryImpl$isFreeTrialConsumed$2(this, null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object i1(kotlin.coroutines.c<? super com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$retrieveKasaCareInfo$1
            if (r0 == 0) goto L13
            r0 = r5
            com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$retrieveKasaCareInfo$1 r0 = (com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$retrieveKasaCareInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$retrieveKasaCareInfo$1 r0 = new com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$retrieveKasaCareInfo$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl r0 = (com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl) r0
            pf0.g.b(r5)
            goto L44
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            pf0.g.b(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.a1(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            r0 = r4
        L44:
            com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse r5 = (com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse) r5
            if (r5 == 0) goto L4d
            java.lang.String r1 = r5.getKasaCareStatus()
            goto L4e
        L4d:
            r1 = 0
        L4e:
            com.tplinkra.kasacare.v3.model.KCCountryStatus r1 = r0.c1(r1)
            if (r1 == 0) goto L5d
            com.tplink.hellotp.data.kasacare.c r2 = r0.kasaCareInformtionPersistence
            java.lang.String r1 = r1.name()
            r2.d(r1)
        L5d:
            if (r5 == 0) goto L68
            com.tplink.hellotp.data.kasacare.c r0 = r0.kasaCareInformtionPersistence
            boolean r1 = r5.getIsAccountFreeTrialConsumed()
            r0.c(r1)
        L68:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl.i1(kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.data.kasacare.d
    public Boolean k0() {
        return this.kasaCareInformtionPersistence.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.tplink.hellotp.data.kasacare.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object q0(com.tplink.hellotp.util.cache.CachePolicy.Type r19, kotlin.coroutines.c<? super com.tplink.hellotp.data.kasacare.model.KasaCarePlan> r20) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl.q0(com.tplink.hellotp.util.cache.CachePolicy$Type, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.data.kasacare.d
    public p000do.b<KCRetrieveKasaCareInfoResponse> v() {
        return io.b.b(L0(), null, null, new KasaCareRepositoryImpl$retrieveKasaCareInfoCompat$1(this, null), 3, null);
    }

    @Override // com.tplink.hellotp.data.kasacare.d
    public p000do.b<KasaCarePlan> x(CachePolicy.Type cachePolicyType) {
        j.h(cachePolicyType, "cachePolicyType");
        return io.b.b(L0(), null, null, new KasaCareRepositoryImpl$getCurrentAccountKasaCarePlanCompat$1(this, cachePolicyType, null), 3, null);
    }
}

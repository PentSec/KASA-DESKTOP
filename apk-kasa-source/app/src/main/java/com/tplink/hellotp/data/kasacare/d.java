package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse;
import com.tplinkra.kasacare.v3.model.KCCountryStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaCareRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H&J\u0010\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0004H&J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/d;", "Ll8/b;", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "q0", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "x", "", "Y", "Lcom/tplinkra/kasacare/v3/impl/KCRetrieveKasaCareInfoResponse;", "v", "C", "k0", "()Ljava/lang/Boolean;", "Lcom/tplinkra/kasacare/v3/model/KCCountryStatus;", "a0", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface d extends l8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f10782a;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.kasacare.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/d$a;", "", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f10782a = new Companion();

        private Companion() {
        }
    }

    KasaCarePlan C();

    p000do.b<Boolean> Y();

    KCCountryStatus a0();

    Boolean k0();

    Object q0(CachePolicy.Type type, kotlin.coroutines.c<? super KasaCarePlan> cVar);

    p000do.b<KCRetrieveKasaCareInfoResponse> v();

    p000do.b<KasaCarePlan> x(CachePolicy.Type cachePolicyType);
}

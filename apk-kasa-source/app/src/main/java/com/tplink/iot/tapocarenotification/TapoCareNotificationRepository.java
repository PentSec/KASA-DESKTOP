package com.tplink.iot.tapocarenotification;

import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.tapocarenotification.TapoCareNotificationRepository;
import com.tplink.iot.tapocarenotification.network.bean.params.UpdateNotificationStatusParams;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.repository.AppUrlRepository;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import df0.g;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import uo.z;
import yf0.l;
import ze0.e;
import ze0.q;

/* JADX INFO: compiled from: TapoCareNotificationRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\bR#\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015RC\u0010\u001a\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0017j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b`\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u0014\u0010\u0019¨\u0006 "}, d2 = {"Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository;", "Lcom/tplink/libiotcloud/repository/AppUrlRepository;", "Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository$NotificationType;", "notificationType", "", PreviewAudio.AUDIO_ENABLE, "Lpf0/j;", "r", "Landroidx/lifecycle/MutableLiveData;", "q", "n", "Lsu/a;", "kotlin.jvm.PlatformType", "Lpf0/f;", "o", "()Lsu/a;", "mNotificationApi", "Landroidx/lifecycle/MutableLiveData;", "mLoadingLiveData", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "p", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mErrorLiveData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "()Ljava/util/HashMap;", "mNotificationLiveDataMap", "Lzp/a;", "accountContext", "<init>", "(Lzp/a;)V", "NotificationType", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoCareNotificationRepository extends AppUrlRepository {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final f mNotificationApi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mLoadingLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> mErrorLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mNotificationLiveDataMap;

    /* JADX INFO: compiled from: TapoCareNotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository$NotificationType;", "", "type", "", "(Ljava/lang/String;II)V", "fromType", "getTypeValue", "WEEKLY_REPORT", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum NotificationType {
        WEEKLY_REPORT(0);

        private final int type;

        NotificationType(int i11) {
            this.type = i11;
        }

        public final NotificationType fromType(int type) {
            NotificationType notificationType = WEEKLY_REPORT;
            if (type == notificationType.type) {
                return notificationType;
            }
            return null;
        }

        /* JADX INFO: renamed from: getTypeValue, reason: from getter */
        public final int getType() {
            return this.type;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoCareNotificationRepository(final zp.a accountContext) {
        super(accountContext);
        j.h(accountContext, "accountContext");
        this.mNotificationApi = kotlin.b.b(new yf0.a<su.a>() { // from class: com.tplink.iot.tapocarenotification.TapoCareNotificationRepository$mNotificationApi$2
            {
                super(0);
            }

            @Override // yf0.a
            public final su.a invoke() {
                return (su.a) accountContext.p().w1(su.a.class);
            }
        });
        this.mLoadingLiveData = new MutableLiveData<>();
        this.mErrorLiveData = new SingleLiveEvent<>();
        this.mNotificationLiveDataMap = kotlin.b.b(new yf0.a<HashMap<NotificationType, MutableLiveData<Boolean>>>() { // from class: com.tplink.iot.tapocarenotification.TapoCareNotificationRepository$mNotificationLiveDataMap$2
            @Override // yf0.a
            public final HashMap<TapoCareNotificationRepository.NotificationType, MutableLiveData<Boolean>> invoke() {
                HashMap<TapoCareNotificationRepository.NotificationType, MutableLiveData<Boolean>> map = new HashMap<>();
                for (TapoCareNotificationRepository.NotificationType notificationType : TapoCareNotificationRepository.NotificationType.values()) {
                    map.put(notificationType, new MutableLiveData<>());
                }
                return map;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final su.a o() {
        return (su.a) this.mNotificationApi.getValue();
    }

    private final HashMap<NotificationType, MutableLiveData<Boolean>> p() {
        return (HashMap) this.mNotificationLiveDataMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e t(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(boolean z11, TapoCareNotificationRepository this$0, NotificationType notificationType) {
        j.h(this$0, "this$0");
        j.h(notificationType, "$notificationType");
        z.h(z11);
        this$0.mLoadingLiveData.postValue(Boolean.FALSE);
        this$0.q(notificationType).postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Boolean> n() {
        return this.mLoadingLiveData;
    }

    public final MutableLiveData<Boolean> q(NotificationType notificationType) {
        j.h(notificationType, "notificationType");
        MutableLiveData<Boolean> mutableLiveData = p().get(notificationType);
        if (mutableLiveData != null) {
            return mutableLiveData;
        }
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        p().put(notificationType, mutableLiveData2);
        return mutableLiveData2;
    }

    public final void r(final NotificationType notificationType, final boolean z11) {
        j.h(notificationType, "notificationType");
        q<String> qVarR0 = f().R0(jf0.a.c());
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.tapocarenotification.TapoCareNotificationRepository$setNotificationEnable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.mLoadingLiveData.postValue(Boolean.TRUE);
            }
        };
        q<String> qVarH = qVarR0.H(new g() { // from class: com.tplink.iot.tapocarenotification.a
            @Override // df0.g
            public final void accept(Object obj) {
                TapoCareNotificationRepository.s(lVar, obj);
            }
        });
        final l<String, e> lVar2 = new l<String, e>() { // from class: com.tplink.iot.tapocarenotification.TapoCareNotificationRepository$setNotificationEnable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final e invoke(String it) {
                j.h(it, "it");
                UpdateNotificationStatusParams updateNotificationStatusParams = new UpdateNotificationStatusParams();
                TapoCareNotificationRepository.NotificationType notificationType2 = notificationType;
                boolean z12 = z11;
                updateNotificationStatusParams.setType(notificationType2.getType());
                updateNotificationStatusParams.setEnable(Boolean.valueOf(z12));
                return this.this$0.o().a(it, updateNotificationStatusParams);
            }
        };
        ze0.a aVarL = qVarH.T(new df0.l() { // from class: com.tplink.iot.tapocarenotification.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return TapoCareNotificationRepository.t(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.tapocarenotification.c
            @Override // df0.a
            public final void run() {
                TapoCareNotificationRepository.u(z11, this, notificationType);
            }
        });
        final l<Throwable, pf0.j> lVar3 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.tapocarenotification.TapoCareNotificationRepository$setNotificationEnable$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.q(notificationType).postValue(Boolean.valueOf(!z11));
                this.this$0.mErrorLiveData.postValue(Boolean.TRUE);
                qb0.a.e("setNotificationEnable failed: " + th2.getMessage());
            }
        };
        aVarL.m(new g() { // from class: com.tplink.iot.tapocarenotification.d
            @Override // df0.g
            public final void accept(Object obj) {
                TapoCareNotificationRepository.v(lVar3, obj);
            }
        }).C();
    }
}

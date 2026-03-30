package com.tplink.libkasanetwork.kasaudp;

import android.util.Log;
import com.tplink.libkasanetwork.kasaudp.KasaUDPHelper;
import com.tplink.libkasanetwork.kasaudp.a;
import com.tplinkra.iot.context.DeviceContextImpl;
import df0.g;
import df0.l;
import java.util.Collections;
import java.util.List;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public enum KasaUDPHelper {
    INSTANCE;

    public static final String TAG = "KasaUDPHelper";

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            Log.i(KasaUDPHelper.TAG, th2.getMessage());
        }
    }

    class c implements s<List<DeviceContextImpl>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f65755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f65756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f65757c;

        class a implements a.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f65759a;

            a(r rVar) {
                this.f65759a = rVar;
            }

            @Override // com.tplink.libkasanetwork.kasaudp.a.b
            public void a(DeviceContextImpl deviceContextImpl) {
                if (deviceContextImpl == null) {
                    this.f65759a.onComplete();
                    if (c.this.f65755a) {
                        xc0.c.D(-1);
                        return;
                    } else {
                        xc0.c.E(-1);
                        return;
                    }
                }
                qb0.a.d(KasaUDPHelper.TAG, "onDiscoverNewDevice:" + deviceContextImpl.getDeviceAlias());
                qb0.a.m(xc0.b.i(deviceContextImpl));
                this.f65759a.onNext(Collections.singletonList(deviceContextImpl));
                if (c.this.f65755a) {
                    xc0.c.D(1);
                } else {
                    xc0.c.E(1);
                }
            }
        }

        c(boolean z11, int i11, int i12) {
            this.f65755a = z11;
            this.f65756b = i11;
            this.f65757c = i12;
        }

        @Override // ze0.s
        public void subscribe(r<List<DeviceContextImpl>> rVar) throws Exception {
            new com.tplink.libkasanetwork.kasaudp.a(new a(rVar)).e(this.f65756b, this.f65757c, this.f65755a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t lambda$startKasaREUDPBroadcastOnce$1(int i11, int i12, Integer num) throws Exception {
        return q.h0(new com.tplink.libkasanetwork.kasaudp.a(null).e(i11, i12, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t lambda$startKasaUDPBroadcastOnce$0(int i11, int i12, Integer num) throws Exception {
        return q.h0(new com.tplink.libkasanetwork.kasaudp.a(null).d(i11, i12));
    }

    public q<List<DeviceContextImpl>> startKasaREUDPBroadcastOnce(final int i11, final int i12) {
        return q.h0(1).R0(jf0.a.c()).P(new l() { // from class: c20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaUDPHelper.lambda$startKasaREUDPBroadcastOnce$1(i11, i12, (Integer) obj);
            }
        });
    }

    public q<List<DeviceContextImpl>> startKasaUDPBroadcastInTime(int i11, int i12, boolean z11) {
        return q.o(new c(z11, i11, i12)).R0(jf0.a.c()).E(new b()).A(new a());
    }

    public q<List<DeviceContextImpl>> startKasaUDPBroadcastOnce(final int i11, final int i12) {
        return q.h0(1).R0(jf0.a.c()).P(new l() { // from class: c20.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaUDPHelper.lambda$startKasaUDPBroadcastOnce$0(i11, i12, (Integer) obj);
            }
        });
    }

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
        }
    }
}

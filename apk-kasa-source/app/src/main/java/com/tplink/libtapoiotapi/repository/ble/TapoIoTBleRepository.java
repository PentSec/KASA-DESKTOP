package com.tplink.libtapoiotapi.repository.ble;

import android.annotation.SuppressLint;
import android.app.Application;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.parent.QuickSetupRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSetupRepository;
import df0.g;
import df0.l;
import java.util.concurrent.TimeUnit;
import oe0.w;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class TapoIoTBleRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f67031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TPIoTClientManager f67032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private io.reactivex.disposables.b f67033l;

    class a implements l<String, t<i80.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ le0.b f67034a;

        /* JADX INFO: renamed from: com.tplink.libtapoiotapi.repository.ble.TapoIoTBleRepository$a$a, reason: collision with other inner class name */
        class C0410a implements l<Boolean, i80.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ThingContext f67036a;

            C0410a(ThingContext thingContext) {
                this.f67036a = thingContext;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i80.a apply(Boolean bool) throws Exception {
                return new i80.a(bool.booleanValue(), bool.booleanValue() ? this.f67036a : null);
            }
        }

        a(le0.b bVar) {
            this.f67034a = bVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<i80.a> apply(String str) throws Exception {
            if (ac0.b.d(str)) {
                return q.h0(new i80.a(-1500, (ThingContext) null));
            }
            TapoIoTBleRepository.this.f67031j.h();
            this.f67034a.q(str);
            ThingContext thingContextT1 = TapoIoTBleRepository.this.f67032k.t1(str);
            return ((QuickSetupRepository) d.c(thingContextT1, QuickSetupRepository.class)).T1(this.f67034a).i0(new C0410a(thingContextT1));
        }
    }

    class b implements g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f67038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f67039b;

        b(String str, boolean z11) {
            this.f67038a = str;
            this.f67039b = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            TapoIoTBleRepository.this.k(this.f67038a, this.f67039b);
        }
    }

    class c implements l<String, t<i80.b>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ le0.b f67041a;

        class a implements l<Boolean, i80.b> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPRobotDeviceContext f67043a;

            a(TPRobotDeviceContext tPRobotDeviceContext) {
                this.f67043a = tPRobotDeviceContext;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i80.b apply(Boolean bool) throws Exception {
                return new i80.b(bool.booleanValue(), bool.booleanValue() ? this.f67043a : null);
            }
        }

        c(le0.b bVar) {
            this.f67041a = bVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<i80.b> apply(String str) throws Exception {
            if (ac0.b.d(str)) {
                return q.h0(new i80.b(-1500, (TPBaseDeviceContext) null));
            }
            TapoIoTBleRepository.this.f67031j.h();
            this.f67041a.q(str);
            TPRobotDeviceContext tPRobotDeviceContextU1 = TapoIoTBleRepository.this.f67032k.u1(str);
            return ((RobotSetupRepository) d.d(tPRobotDeviceContextU1, RobotSetupRepository.class)).v2(this.f67041a).i0(new a(tPRobotDeviceContextU1));
        }
    }

    public TapoIoTBleRepository(zp.a aVar) {
        super(aVar);
        this.f67031j = w.c();
        this.f67032k = (TPIoTClientManager) s7.b.c(aVar).a(TPIoTClientManager.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void k(String str, boolean z11) {
        if (z11) {
            ((RobotSetupRepository) d.h(str, RobotSetupRepository.class)).hearBeat().C();
        } else {
            ((QuickSetupRepository) d.h(str, QuickSetupRepository.class)).hearBeat().C();
        }
    }

    public q<i80.a> i(Application application, oe0.t tVar, le0.b bVar) {
        return this.f67031j.f(application, tVar).o0(bf0.a.a()).P(new a(bVar));
    }

    public q<i80.b> j(Application application, oe0.t tVar, le0.b bVar) {
        return this.f67031j.f(application, tVar).o0(bf0.a.a()).P(new c(bVar));
    }

    @SuppressLint({"CheckResult"})
    public void l(String str, boolean z11) {
        m();
        this.f67033l = q.c0(3L, 20L, TimeUnit.SECONDS).M0(new b(str, z11));
    }

    public void m() {
        io.reactivex.disposables.b bVar = this.f67033l;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f67033l.dispose();
    }
}

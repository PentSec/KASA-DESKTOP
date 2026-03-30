package com.tplink.hellotp.model;

import android.os.Handler;
import cn.p;
import cn.q;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.ValueEnum;
import com.tplink.hellotp.util.r;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LocationAssistantManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f21644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f21645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f21646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f21647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f21653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21655l;

    private class CircularList<E> extends LinkedList<E> {
        private int limit;

        public CircularList(int i11) {
            this.limit = i11;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(E e11) {
            boolean zAdd = super.add(e11);
            while (zAdd && size() > this.limit) {
                super.remove();
            }
            return zAdd;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationAssistantManager locationAssistantManager = LocationAssistantManager.this;
            locationAssistantManager.A(locationAssistantManager.f21644a.c().getPhoneRssi());
            LocationAssistantManager.this.f21645b.postDelayed(LocationAssistantManager.this.f21646c, 1000L);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21657a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21657a = iArr;
            try {
                iArr[SubTaskEnum.GET_UPLINK_RSSI_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CircularList<Integer> f21658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CircularList<Integer> f21659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CircularList<Integer> f21660c;

        public c() {
            this.f21658a = LocationAssistantManager.this.new CircularList<>(10);
            this.f21659b = LocationAssistantManager.this.new CircularList<>(10);
            this.f21660c = LocationAssistantManager.this.new CircularList<>(5);
        }

        private Double e(CircularList<Integer> circularList) {
            Double dValueOf = Double.valueOf(0.0d);
            try {
                if (circularList.size() > 2) {
                }
            } catch (NoSuchElementException unused) {
            }
            int i11 = 0;
            for (Integer num : circularList) {
                if (!num.equals(0)) {
                    dValueOf = Double.valueOf(dValueOf.doubleValue() + ((double) num.intValue()));
                    i11++;
                }
            }
            return Double.valueOf(dValueOf.doubleValue() / ((double) i11));
        }

        public void a(int i11) {
            this.f21658a.add(Integer.valueOf(i11));
        }

        public void b(int i11) {
            this.f21659b.add(Integer.valueOf(i11));
        }

        public void c(int i11) {
            this.f21660c.add(Integer.valueOf(i11));
        }

        public Integer d() {
            if (this.f21658a.isEmpty() && this.f21659b.isEmpty()) {
                r.b("LocationAssistantManager", "device 2G and 5G rssi data not ready");
                return -1;
            }
            LocationAssistantManager locationAssistantManager = LocationAssistantManager.this;
            locationAssistantManager.f21652i = locationAssistantManager.f21644a.l().Y();
            LocationAssistantManager locationAssistantManager2 = LocationAssistantManager.this;
            locationAssistantManager2.f21653j = locationAssistantManager2.f21644a.l().Z();
            LocationAssistantManager locationAssistantManager3 = LocationAssistantManager.this;
            locationAssistantManager3.f21654k = locationAssistantManager3.f21644a.l().f21717r.optBoolean("KEY_UPLINK_2G_IS_CONNECTED");
            LocationAssistantManager locationAssistantManager4 = LocationAssistantManager.this;
            locationAssistantManager4.f21655l = locationAssistantManager4.f21644a.l().f21717r.optBoolean("KEY_UPLINK_5G_IS_CONNECTED");
            Double dE = e(this.f21658a);
            Double dE2 = e(this.f21659b);
            Double dValueOf = Double.valueOf(-90.0d);
            LocationAssistantManager.this.f21648e = !dE.isNaN();
            LocationAssistantManager.this.f21649f = !dE2.isNaN();
            if (LocationAssistantManager.this.f21652i && !LocationAssistantManager.this.f21648e) {
                if (LocationAssistantManager.this.f21653j) {
                    return (LocationAssistantManager.this.f21649f && LocationAssistantManager.this.f21655l) ? 59 : -2;
                }
                return -2;
            }
            if (LocationAssistantManager.this.f21653j && !LocationAssistantManager.this.f21649f) {
                if (LocationAssistantManager.this.f21652i) {
                    return (LocationAssistantManager.this.f21648e && LocationAssistantManager.this.f21654k) ? 59 : -2;
                }
                return -2;
            }
            if (LocationAssistantManager.this.f21648e && LocationAssistantManager.this.f21649f) {
                dE = LocationAssistantManager.this.t(dE, dE2);
                if (!LocationAssistantManager.this.f21654k && !LocationAssistantManager.this.f21655l) {
                    return -2;
                }
            } else if (LocationAssistantManager.this.f21648e) {
                if (!LocationAssistantManager.this.f21654k) {
                    return -2;
                }
            } else if (!LocationAssistantManager.this.f21649f) {
                dE = dValueOf;
            } else {
                if (!LocationAssistantManager.this.f21655l) {
                    return -2;
                }
                dE = dE2;
            }
            Integer numValueOf = Integer.valueOf(Double.valueOf((dE.doubleValue() + 90.0d) * 2.0d).intValue());
            if (numValueOf.intValue() < 0) {
                return 0;
            }
            return numValueOf;
        }

        public Integer f() {
            Double dE = e(this.f21660c);
            if (this.f21660c.isEmpty()) {
                r.b("LocationAssistantManager", "phone rssi data not ready");
                return -1;
            }
            Double dValueOf = Double.valueOf(-90.0d);
            if (dE.compareTo(Double.valueOf(0.0d)) == 0) {
                dE = dValueOf;
            }
            Integer numValueOf = Integer.valueOf(Double.valueOf((dE.doubleValue() + 90.0d) * 2.0d).intValue());
            if (numValueOf.intValue() > 100) {
                return 100;
            }
            if (numValueOf.intValue() < 0) {
                return 0;
            }
            return numValueOf;
        }

        public Integer g() {
            if (this.f21658a.isEmpty() && this.f21659b.isEmpty()) {
                r.b("LocationAssistantManager", "device 2G and 5G rssi data not ready");
                return -1;
            }
            Double dE = e(this.f21658a);
            Double dE2 = e(this.f21659b);
            Double dValueOf = Double.valueOf(-90.0d);
            LocationAssistantManager.this.f21648e = !dE.isNaN();
            LocationAssistantManager.this.f21649f = !dE2.isNaN();
            if (LocationAssistantManager.this.f21648e && LocationAssistantManager.this.f21649f) {
                dE = LocationAssistantManager.this.t(dE, dE2);
            } else if (!LocationAssistantManager.this.f21648e) {
                dE = LocationAssistantManager.this.f21649f ? dE2 : dValueOf;
            }
            Integer numValueOf = Integer.valueOf(Double.valueOf((dE.doubleValue() + 90.0d) * 2.0d).intValue());
            if (numValueOf.intValue() > 100) {
                numValueOf = 100;
            } else if (numValueOf.intValue() < 0) {
                numValueOf = 0;
            }
            r.a("LocationAssistantManager", "Raw Rssi " + numValueOf);
            return numValueOf;
        }
    }

    public LocationAssistantManager(i iVar) {
        r.e("LocationAssistantManager", "manager created");
        this.f21644a = iVar;
        this.f21647d = new c();
        this.f21651h = true;
        this.f21650g = true;
        this.f21649f = true;
        this.f21648e = true;
        this.f21645b = new Handler();
        this.f21646c = new a();
        ve0.c.b().n(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Integer num) {
        this.f21647d.c(num.intValue());
        r(ValueEnum.SIGNAL_PHONE, String.valueOf(this.f21647d.f()));
    }

    private void r(ValueEnum valueEnum, String str) {
        ve0.c.b().i(new q(valueEnum, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Double t(Double d11, Double d12) {
        return (d11.doubleValue() < -75.0d || d12.doubleValue() < -75.0d) ? Double.valueOf(-85.0d) : Double.valueOf((d11.doubleValue() + d12.doubleValue()) / 2.0d);
    }

    private void x() {
        this.f21645b.removeCallbacks(this.f21646c);
    }

    private void y() {
        this.f21644a.q().p(10);
    }

    private void z() {
        this.f21647d.a(this.f21644a.l().getUplinkRssi2G());
        this.f21647d.b(this.f21644a.l().getUplinkRssi5G());
        r(ValueEnum.SIGNAL_DEVICE, String.valueOf(this.f21647d.d()));
    }

    public Integer getRawSignalStrength() {
        return this.f21647d.g();
    }

    public Integer getSignalStrength() {
        return this.f21647d.d();
    }

    public void onEvent(p pVar) {
        r.e("LocationAssistantManager", "on TaskManagerEvent: " + pVar.f2164b);
        if (b.f21657a[pVar.f2164b.ordinal()] != 1) {
            return;
        }
        z();
    }

    public boolean s() {
        int iIntValue = this.f21647d.d().intValue();
        this.f21644a.l().setRawUpLinkRssi(iIntValue);
        r.b("LocationAssistantManager", "Rssi: " + iIntValue);
        if (iIntValue >= 100 || iIntValue <= 60) {
            this.f21644a.l().setInBadSignal(true);
            return true;
        }
        this.f21644a.l().setInBadSignal(false);
        return false;
    }

    public void u() {
        y();
    }

    public void v() {
        r.e("LocationAssistantManager", "manager started");
        y();
    }

    public void w() {
        r.e("LocationAssistantManager", "manager stopped");
        x();
    }
}

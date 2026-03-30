package om;

import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.conditions.TimeCondition;
import java.util.concurrent.TimeUnit;
import km.d;

/* JADX INFO: compiled from: SmartActionsUISelectionsRuleBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements vl.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouterRuleType f84236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f84237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f84238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f84239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Schedule f84240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TimeCondition f84241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f84242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f84243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f84244i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rule f84245j;

    /* JADX INFO: renamed from: om.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartActionsUISelectionsRuleBuilder.java */
    static /* synthetic */ class C0641a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84246a;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f84246a = iArr;
            try {
                iArr[RouterRuleType.SCENE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84246a[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84246a[RouterRuleType.CONTROL_WITH_SWITCH_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84246a[RouterRuleType.TIMER_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // vl.a
    public RouterRuleType a() {
        return this.f84236a;
    }

    public vl.a c(Rule rule, RouterRuleType routerRuleType) {
        this.f84245j = rule;
        int i11 = C0641a.f84246a[routerRuleType.ordinal()];
        long minutes = 0;
        boolean z11 = true;
        if (i11 == 2) {
            boolean zN = d.n(rule, 1);
            minutes = TimeUnit.MILLISECONDS.toMinutes(Utils.L(d.c(rule, 1), 0L));
            z11 = zN;
        } else if (i11 == 4) {
            minutes = TimeUnit.MILLISECONDS.toMinutes(Utils.L(d.c(rule, 0), 0L));
        }
        setName(rule.getAlias()).j(d.f(rule)).k(d.g(rule)).i(d.j(rule)).l(lm.a.b(rule.getSchedule())).m(d.m(rule)).h((int) minutes).g(z11).b(routerRuleType);
        return this;
    }

    public Rule d() {
        lm.a aVarI = lm.a.a().N(this.f84245j).I(this.f84237b);
        int i11 = C0641a.f84246a[this.f84236a.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                lm.a aVarJ = aVarI.J(this.f84242g);
                int i12 = this.f84243h;
                aVarJ.K(i12 != 0 ? Long.valueOf(TimeUnit.MINUTES.toMillis(i12)) : null).H(this.f84244i).L(this.f84238c).P(this.f84241f);
            } else if (i11 == 3) {
                aVarI.J(this.f84242g).M(this.f84239d).L(this.f84238c);
            } else if (i11 == 4) {
                lm.a aVarJ2 = aVarI.J(this.f84242g);
                int i13 = this.f84243h;
                aVarJ2.K(i13 != 0 ? Long.valueOf(TimeUnit.MINUTES.toMillis(i13)) : null).L(this.f84238c);
            }
        } else {
            aVarI.O(lm.a.c(this.f84240e)).L(this.f84238c);
        }
        return aVarI.p(SmartActionType.INSTANCE.b(this.f84236a));
    }

    @Override // vl.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a b(RouterRuleType routerRuleType) {
        this.f84236a = routerRuleType;
        return this;
    }

    @Override // vl.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a setName(String str) {
        this.f84237b = str;
        return this;
    }

    public a g(boolean z11) {
        this.f84244i = z11;
        return this;
    }

    @Override // vl.a
    public String getName() {
        return this.f84237b;
    }

    public a h(int i11) {
        this.f84243h = i11;
        return this;
    }

    public a i(String str) {
        this.f84242g = str;
        return this;
    }

    public a j(String str) {
        this.f84238c = str;
        return this;
    }

    public a k(String str) {
        this.f84239d = str;
        return this;
    }

    public a l(Schedule schedule) {
        this.f84240e = schedule;
        return this;
    }

    public a m(TimeCondition timeCondition) {
        this.f84241f = timeCondition;
        return this;
    }

    @Override // vl.a
    public void reset() {
        setName(null).h(0).i(null).j(null).k(null).l(null);
    }
}

package com.tplink.iot.robot.setting.model;

import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataEnum.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a;", "", "<init>", "()V", "a", "b", "c", "d", "e", "f", "g", "h", "Lcom/tplink/iot/robot/setting/model/a$a;", "Lcom/tplink/iot/robot/setting/model/a$c;", "Lcom/tplink/iot/robot/setting/model/a$d;", "Lcom/tplink/iot/robot/setting/model/a$e;", "Lcom/tplink/iot/robot/setting/model/a$f;", "Lcom/tplink/iot/robot/setting/model/a$g;", "Lcom/tplink/iot/robot/setting/model/a$h;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f47979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f47981d;

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$a;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "NAME", "g", "d", "INTRODUCE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0383a extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C0383a f47982e = new C0383a();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        static {
            String strB = q.b(R.string.robot_cleaning_liquid);
            j.g(strB, "getString(R.string.robot_cleaning_liquid)");
            NAME = strB;
            String strB2 = q.b(R.string.robot_cleaning_liquid_explain);
            j.g(strB2, "getString(R.string.robot_cleaning_liquid_explain)");
            INTRODUCE = strB2;
        }

        private C0383a() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.model.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$b;", "", "", "TEXT_ESTIMATED_REMAINING_TIME", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TEXT_PERCENT", "c", "TEXT_NEED_REPLACE", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return a.f47979b;
        }

        public final String b() {
            return a.f47981d;
        }

        public final String c() {
            return a.f47980c;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$c;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "INTRODUCE", "g", "e", "NAME", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f47985e = new c();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        static {
            String strB = q.b(R.string.robot_dust_bag_explain);
            j.g(strB, "getString(R.string.robot_dust_bag_explain)");
            INTRODUCE = strB;
            String strB2 = q.b(R.string.robot_dust_bag);
            j.g(strB2, "getString(R.string.robot_dust_bag)");
            NAME = strB2;
        }

        private c() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }
    }

    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$d;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "NAME", "g", "d", "INTRODUCE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f47988e = new d();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        static {
            String strB = q.b(R.string.robot_heap_filter);
            j.g(strB, "getString(R.string.robot_heap_filter)");
            NAME = strB;
            String strB2 = q.b(R.string.robot_filter_explain);
            j.g(strB2, "getString(R.string.robot_filter_explain)");
            INTRODUCE = strB2;
        }

        private d() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }
    }

    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$e;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "NAME", "g", "d", "INTRODUCE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f47991e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        static {
            String strB = q.b(R.string.robot_main_brush);
            j.g(strB, "getString(R.string.robot_main_brush)");
            NAME = strB;
            String strB2 = q.b(R.string.robot_main_brush_explain);
            j.g(strB2, "getString(R.string.robot_main_brush_explain)");
            INTRODUCE = strB2;
        }

        private e() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }
    }

    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$f;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "NAME", "g", "d", "INTRODUCE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f47994e = new f();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        static {
            String strB = q.b(R.string.robot_mop);
            j.g(strB, "getString(R.string.robot_mop)");
            NAME = strB;
            String strB2 = q.b(R.string.robot_mop_explain);
            j.g(strB2, "getString(R.string.robot_mop_explain)");
            INTRODUCE = strB2;
        }

        private f() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }
    }

    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$g;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "NAME", "g", "d", "INTRODUCE", "h", "TEXT_WORKS_WELL", "i", "TEXT_ADVICE_CLEANING", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final g f47997e = new g();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private static final String TEXT_WORKS_WELL;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private static final String TEXT_ADVICE_CLEANING;

        static {
            String strB = q.b(R.string.robot_sensor);
            j.g(strB, "getString(R.string.robot_sensor)");
            NAME = strB;
            String strB2 = q.b(R.string.robot_sensor_explain);
            j.g(strB2, "getString(R.string.robot_sensor_explain)");
            INTRODUCE = strB2;
            String strB3 = q.b(R.string.robot_maintenance_works_well);
            j.g(strB3, "getString(R.string.robot_maintenance_works_well)");
            TEXT_WORKS_WELL = strB3;
            String strB4 = q.b(R.string.robot_maintenance_advice_cleaning);
            j.g(strB4, "getString(R.string.robot…ntenance_advice_cleaning)");
            TEXT_ADVICE_CLEANING = strB4;
        }

        private g() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }

        public final String f() {
            return TEXT_ADVICE_CLEANING;
        }

        public final String g() {
            return TEXT_WORKS_WELL;
        }
    }

    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/a$h;", "Lcom/tplink/iot/robot/setting/model/a;", "", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "NAME", "g", "d", "INTRODUCE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final h f48002e = new h();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final String NAME;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final String INTRODUCE;

        static {
            String strB = q.b(R.string.robot_side_brush);
            j.g(strB, "getString(R.string.robot_side_brush)");
            NAME = strB;
            String strB2 = q.b(R.string.robot_side_brush_explain);
            j.g(strB2, "getString(R.string.robot_side_brush_explain)");
            INTRODUCE = strB2;
        }

        private h() {
            super(null);
        }

        public final String d() {
            return INTRODUCE;
        }

        public final String e() {
            return NAME;
        }
    }

    static {
        String strB = q.b(R.string.robot_maintenance_estimated_remaining_time);
        j.g(strB, "getString(R.string.robot…estimated_remaining_time)");
        f47979b = strB;
        String strB2 = q.b(R.string.percentage_symbol);
        j.g(strB2, "getString(R.string.percentage_symbol)");
        f47980c = strB2;
        String strB3 = q.b(R.string.robot_maintenance_need_to_be_replaced2);
        j.g(strB3, "getString(R.string.robot…nce_need_to_be_replaced2)");
        f47981d = strB3;
    }

    public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
        this();
    }

    private a() {
    }
}

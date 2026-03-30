package com.tplinkra.common.json;

import com.google.gson.l;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.eval.Result;
import com.tplinkra.common.eval.ResultType;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.tuple.DoublePair;
import com.tplinkra.common.tuple.FloatPair;
import com.tplinkra.common.tuple.IntegerPair;
import com.tplinkra.common.tuple.LongPair;
import com.tplinkra.common.utils.Utils;
import java.util.List;
import java.util.regex.Pattern;
import w4.d;
import w4.e;

/* JADX INFO: loaded from: classes7.dex */
public class JsonPathCondition {
    private static final int EXCEPTION = -99803;
    private static final int FAILED_TO_SATISFY_CONDITION = -99801;
    private static final int INVALID_CONDITION = -99800;
    private static final int SKIP_BY_CONFIG = -99802;
    private static final SDKLogger logger = SDKLogger.v(JsonPathCondition.class);
    private String attribute;
    private Boolean booleanEq;
    private Boolean booleanNe;
    private DoublePair doubleBetween;
    private Double doubleEq;
    private Double doubleGt;
    private Double doubleGte;
    private List<Double> doubleIn;
    private Double doubleLt;
    private Double doubleLte;
    private Double doubleNe;
    private DoublePair doubleNotBetween;
    private List<Double> doubleNotIn;
    private String eval;
    private FloatPair floatBetween;
    private Float floatEq;
    private Float floatGt;
    private Float floatGte;
    private List<Float> floatIn;
    private Float floatLt;
    private Float floatLte;
    private Float floatNe;
    private FloatPair floatNotBetween;
    private List<Float> floatNotIn;
    private IntegerPair integerBetween;
    private Integer integerEq;
    private Integer integerGt;
    private Integer integerGte;
    private List<Integer> integerIn;
    private Integer integerLt;
    private Integer integerLte;
    private Integer integerNe;
    private IntegerPair integerNotBetween;
    private List<Integer> integerNotIn;
    private String key;
    private LongPair longBetween;
    private Long longEq;
    private Long longGt;
    private Long longGte;
    private List<Long> longIn;
    private Long longLt;
    private Long longLte;
    private Long longNe;
    private LongPair longNotBetween;
    private List<Long> longNotIn;
    private String path;
    private Result result;
    private Boolean skipNoValue;
    private String stringContains;
    private String stringEndsWith;
    private String stringEq;
    private List<String> stringIn;
    private String stringNe;
    private List<String> stringNotIn;
    private String stringRegex;
    private String stringStartsWith;

    public class Expr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class f72341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Op f72342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f72343c;

        public Expr() {
        }
    }

    public static final class JsonPathConditionBuilder {
        private Long A;
        private Long B;
        private Long C;
        private LongPair D;
        private LongPair E;
        private List<Long> F;
        private List<Long> G;
        private Double H;
        private Double I;
        private Double J;
        private Double K;
        private Double L;
        private Double M;
        private DoublePair N;
        private DoublePair O;
        private List<Double> P;
        private List<Double> Q;
        private Float R;
        private Float S;
        private Float T;
        private Float U;
        private Float V;
        private Float W;
        private FloatPair X;
        private FloatPair Y;
        private List<Float> Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72345a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        private List<Float> f72346a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72347b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        private Boolean f72348b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72349c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        private Boolean f72350c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f72351d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        private Result f72352d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f72353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f72354f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f72355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f72356h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f72357i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f72358j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f72359k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<String> f72360l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<String> f72361m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Integer f72362n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Integer f72363o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Integer f72364p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Integer f72365q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Integer f72366r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Integer f72367s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private IntegerPair f72368t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private IntegerPair f72369u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List<Integer> f72370v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List<Integer> f72371w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Long f72372x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Long f72373y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Long f72374z;

        /* synthetic */ JsonPathConditionBuilder(a aVar) {
            this();
        }

        public JsonPathConditionBuilder a(String str) {
            this.f72347b = str;
            return this;
        }

        public JsonPathConditionBuilder b(Boolean bool) {
            this.f72348b0 = bool;
            return this;
        }

        public JsonPathCondition c() {
            JsonPathCondition jsonPathCondition = new JsonPathCondition();
            jsonPathCondition.setKey(this.f72345a);
            jsonPathCondition.setAttribute(this.f72347b);
            jsonPathCondition.setPath(this.f72349c);
            jsonPathCondition.setEval(this.f72351d);
            jsonPathCondition.setSkipNoValue(this.f72353e);
            jsonPathCondition.setStringEq(this.f72354f);
            jsonPathCondition.setStringNe(this.f72355g);
            jsonPathCondition.setStringContains(this.f72356h);
            jsonPathCondition.setStringStartsWith(this.f72357i);
            jsonPathCondition.setStringEndsWith(this.f72358j);
            jsonPathCondition.setStringRegex(this.f72359k);
            jsonPathCondition.setStringIn(this.f72360l);
            jsonPathCondition.setStringNotIn(this.f72361m);
            jsonPathCondition.setIntegerEq(this.f72362n);
            jsonPathCondition.setIntegerNe(this.f72363o);
            jsonPathCondition.setIntegerLt(this.f72364p);
            jsonPathCondition.setIntegerGt(this.f72365q);
            jsonPathCondition.setIntegerLte(this.f72366r);
            jsonPathCondition.setIntegerGte(this.f72367s);
            jsonPathCondition.setIntegerBetween(this.f72368t);
            jsonPathCondition.setIntegerNotBetween(this.f72369u);
            jsonPathCondition.setIntegerIn(this.f72370v);
            jsonPathCondition.setIntegerNotIn(this.f72371w);
            jsonPathCondition.setLongEq(this.f72372x);
            jsonPathCondition.setLongNe(this.f72373y);
            jsonPathCondition.setLongLt(this.f72374z);
            jsonPathCondition.setLongGt(this.A);
            jsonPathCondition.setLongLte(this.B);
            jsonPathCondition.setLongGte(this.C);
            jsonPathCondition.setLongBetween(this.D);
            jsonPathCondition.setLongNotBetween(this.E);
            jsonPathCondition.setLongIn(this.F);
            jsonPathCondition.setLongNotIn(this.G);
            jsonPathCondition.setDoubleEq(this.H);
            jsonPathCondition.setDoubleNe(this.I);
            jsonPathCondition.setDoubleLt(this.J);
            jsonPathCondition.setDoubleGt(this.K);
            jsonPathCondition.setDoubleLte(this.L);
            jsonPathCondition.setDoubleGte(this.M);
            jsonPathCondition.setDoubleBetween(this.N);
            jsonPathCondition.setDoubleNotBetween(this.O);
            jsonPathCondition.setDoubleIn(this.P);
            jsonPathCondition.setDoubleNotIn(this.Q);
            jsonPathCondition.setFloatEq(this.R);
            jsonPathCondition.setFloatNe(this.S);
            jsonPathCondition.setFloatLt(this.T);
            jsonPathCondition.setFloatGt(this.U);
            jsonPathCondition.setFloatLte(this.V);
            jsonPathCondition.setFloatGte(this.W);
            jsonPathCondition.setFloatBetween(this.X);
            jsonPathCondition.setFloatNotBetween(this.Y);
            jsonPathCondition.setFloatIn(this.Z);
            jsonPathCondition.setFloatNotIn(this.f72346a0);
            jsonPathCondition.setBooleanEq(this.f72348b0);
            jsonPathCondition.setBooleanNe(this.f72350c0);
            jsonPathCondition.setResult(this.f72352d0);
            return jsonPathCondition;
        }

        public JsonPathConditionBuilder d(String str) {
            this.f72345a = str;
            return this;
        }

        private JsonPathConditionBuilder() {
        }
    }

    public enum Op {
        eq,
        contains,
        startsWith,
        endsWith,
        regex,
        ne,
        lt,
        gt,
        lte,
        gte,
        between,
        notBetween,
        in,
        notIn
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f72380a;

        static {
            int[] iArr = new int[Op.values().length];
            f72380a = iArr;
            try {
                iArr[Op.eq.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72380a[Op.ne.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f72380a[Op.contains.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f72380a[Op.startsWith.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f72380a[Op.endsWith.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f72380a[Op.regex.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f72380a[Op.between.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f72380a[Op.notBetween.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f72380a[Op.in.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f72380a[Op.notIn.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f72380a[Op.gt.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f72380a[Op.gte.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f72380a[Op.lt.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f72380a[Op.lte.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public static JsonPathConditionBuilder builder() {
        return new JsonPathConditionBuilder(null);
    }

    public boolean eval(String str, JsonPathCondition jsonPathCondition, String str2) {
        try {
            String path = jsonPathCondition.getPath();
            if (Utils.h0(path)) {
                jsonPathCondition.setResult(Result.a().e(ResultType.skipped).c(-99800).d("path is required").a());
                return true;
            }
            Object objA = d.b(str2).a(path, new e[0]);
            boolean zO = Utils.O(jsonPathCondition.getSkipNoValue(), false);
            if (objA == null) {
                if (zO) {
                    jsonPathCondition.setResult(Result.a().e(ResultType.skipped).c(Integer.valueOf(SKIP_BY_CONFIG)).b("path resulted in null value").a());
                    return true;
                }
                jsonPathCondition.setResult(Result.a().e(ResultType.failed).c(-99801).b("path resulted in null value").a());
                return false;
            }
            Expr exprResolve = jsonPathCondition.resolve();
            boolean zEval = eval(objA, exprResolve);
            String str3 = Utils.A0(objA) + SSLClient.WHITE_SPACE + exprResolve.f72342b + SSLClient.WHITE_SPACE + Utils.A0(exprResolve.f72343c);
            if (zEval) {
                jsonPathCondition.setResult(Result.a().e(ResultType.success).b(str3).a());
            } else {
                jsonPathCondition.setResult(Result.a().e(ResultType.failed).c(-99801).b(str3).a());
            }
            return zEval;
        } catch (Exception e11) {
            logger.c(str, Utils.A(e11), e11);
            jsonPathCondition.setResult(Result.a().e(ResultType.error).c(Integer.valueOf(EXCEPTION)).b(Utils.A(e11)).a());
            return false;
        }
    }

    public String getAttribute() {
        return this.attribute;
    }

    public Boolean getBooleanEq() {
        return this.booleanEq;
    }

    public Boolean getBooleanNe() {
        return this.booleanNe;
    }

    public DoublePair getDoubleBetween() {
        return this.doubleBetween;
    }

    public Double getDoubleEq() {
        return this.doubleEq;
    }

    public Double getDoubleGt() {
        return this.doubleGt;
    }

    public Double getDoubleGte() {
        return this.doubleGte;
    }

    public List<Double> getDoubleIn() {
        return this.doubleIn;
    }

    public Double getDoubleLt() {
        return this.doubleLt;
    }

    public Double getDoubleLte() {
        return this.doubleLte;
    }

    public Double getDoubleNe() {
        return this.doubleNe;
    }

    public DoublePair getDoubleNotBetween() {
        return this.doubleNotBetween;
    }

    public List<Double> getDoubleNotIn() {
        return this.doubleNotIn;
    }

    public String getEval() {
        return this.eval;
    }

    public FloatPair getFloatBetween() {
        return this.floatBetween;
    }

    public Float getFloatEq() {
        return this.floatEq;
    }

    public Float getFloatGt() {
        return this.floatGt;
    }

    public Float getFloatGte() {
        return this.floatGte;
    }

    public List<Float> getFloatIn() {
        return this.floatIn;
    }

    public Float getFloatLt() {
        return this.floatLt;
    }

    public Float getFloatLte() {
        return this.floatLte;
    }

    public Float getFloatNe() {
        return this.floatNe;
    }

    public FloatPair getFloatNotBetween() {
        return this.floatNotBetween;
    }

    public List<Float> getFloatNotIn() {
        return this.floatNotIn;
    }

    public IntegerPair getIntegerBetween() {
        return this.integerBetween;
    }

    public Integer getIntegerEq() {
        return this.integerEq;
    }

    public Integer getIntegerGt() {
        return this.integerGt;
    }

    public Integer getIntegerGte() {
        return this.integerGte;
    }

    public List<Integer> getIntegerIn() {
        return this.integerIn;
    }

    public Integer getIntegerLt() {
        return this.integerLt;
    }

    public Integer getIntegerLte() {
        return this.integerLte;
    }

    public Integer getIntegerNe() {
        return this.integerNe;
    }

    public IntegerPair getIntegerNotBetween() {
        return this.integerNotBetween;
    }

    public List<Integer> getIntegerNotIn() {
        return this.integerNotIn;
    }

    public String getKey() {
        return this.key;
    }

    public LongPair getLongBetween() {
        return this.longBetween;
    }

    public Long getLongEq() {
        return this.longEq;
    }

    public Long getLongGt() {
        return this.longGt;
    }

    public Long getLongGte() {
        return this.longGte;
    }

    public List<Long> getLongIn() {
        return this.longIn;
    }

    public Long getLongLt() {
        return this.longLt;
    }

    public Long getLongLte() {
        return this.longLte;
    }

    public Long getLongNe() {
        return this.longNe;
    }

    public LongPair getLongNotBetween() {
        return this.longNotBetween;
    }

    public List<Long> getLongNotIn() {
        return this.longNotIn;
    }

    public String getPath() {
        return this.path;
    }

    public Result getResult() {
        return this.result;
    }

    public Boolean getSkipNoValue() {
        return this.skipNoValue;
    }

    public String getStringContains() {
        return this.stringContains;
    }

    public String getStringEndsWith() {
        return this.stringEndsWith;
    }

    public String getStringEq() {
        return this.stringEq;
    }

    public List<String> getStringIn() {
        return this.stringIn;
    }

    public String getStringNe() {
        return this.stringNe;
    }

    public List<String> getStringNotIn() {
        return this.stringNotIn;
    }

    public String getStringRegex() {
        return this.stringRegex;
    }

    public String getStringStartsWith() {
        return this.stringStartsWith;
    }

    public boolean isBoolean() {
        return (this.booleanEq == null && this.booleanNe == null) ? false : true;
    }

    public boolean isDouble() {
        return (this.doubleEq == null && this.doubleBetween == null && this.doubleGt == null && this.doubleGte == null && this.doubleLt == null && this.doubleLte == null && this.doubleNe == null) ? false : true;
    }

    public boolean isFloat() {
        return (this.floatEq == null && this.floatBetween == null && this.floatGt == null && this.floatGte == null && this.floatLt == null && this.floatLte == null && this.floatNe == null) ? false : true;
    }

    public boolean isInteger() {
        return (this.integerEq == null && this.integerBetween == null && this.integerGt == null && this.integerGte == null && this.integerLt == null && this.integerLte == null && this.integerNe == null) ? false : true;
    }

    public boolean isLong() {
        return (this.longEq == null && this.longBetween == null && this.longGt == null && this.longGte == null && this.longLt == null && this.longLte == null && this.longNe == null) ? false : true;
    }

    public boolean isSkipNoValue() {
        return Utils.O(this.skipNoValue, false);
    }

    public boolean isString() {
        return (Utils.h0(this.stringEq) && Utils.h0(this.stringContains) && Utils.h0(this.stringStartsWith) && Utils.h0(this.stringEndsWith) && Utils.h0(this.stringRegex)) ? false : true;
    }

    public Expr resolve() {
        Op opWhich = which();
        Class clsType = type();
        Object objWhat = what();
        if (opWhich == null || clsType == null || objWhat == null) {
            return null;
        }
        Expr expr = new Expr();
        expr.f72342b = opWhich;
        expr.f72341a = clsType;
        expr.f72343c = objWhat;
        return expr;
    }

    public void setAttribute(String str) {
        this.attribute = str;
    }

    public void setBooleanEq(Boolean bool) {
        this.booleanEq = bool;
    }

    public void setBooleanNe(Boolean bool) {
        this.booleanNe = bool;
    }

    public void setDoubleBetween(DoublePair doublePair) {
        this.doubleBetween = doublePair;
    }

    public void setDoubleEq(Double d11) {
        this.doubleEq = d11;
    }

    public void setDoubleGt(Double d11) {
        this.doubleGt = d11;
    }

    public void setDoubleGte(Double d11) {
        this.doubleGte = d11;
    }

    public void setDoubleIn(List<Double> list) {
        this.doubleIn = list;
    }

    public void setDoubleLt(Double d11) {
        this.doubleLt = d11;
    }

    public void setDoubleLte(Double d11) {
        this.doubleLte = d11;
    }

    public void setDoubleNe(Double d11) {
        this.doubleNe = d11;
    }

    public void setDoubleNotBetween(DoublePair doublePair) {
        this.doubleNotBetween = doublePair;
    }

    public void setDoubleNotIn(List<Double> list) {
        this.doubleNotIn = list;
    }

    public void setEval(String str) {
        this.eval = str;
    }

    public void setFloatBetween(FloatPair floatPair) {
        this.floatBetween = floatPair;
    }

    public void setFloatEq(Float f11) {
        this.floatEq = f11;
    }

    public void setFloatGt(Float f11) {
        this.floatGt = f11;
    }

    public void setFloatGte(Float f11) {
        this.floatGte = f11;
    }

    public void setFloatIn(List<Float> list) {
        this.floatIn = list;
    }

    public void setFloatLt(Float f11) {
        this.floatLt = f11;
    }

    public void setFloatLte(Float f11) {
        this.floatLte = f11;
    }

    public void setFloatNe(Float f11) {
        this.floatNe = f11;
    }

    public void setFloatNotBetween(FloatPair floatPair) {
        this.floatNotBetween = floatPair;
    }

    public void setFloatNotIn(List<Float> list) {
        this.floatNotIn = list;
    }

    public void setIntegerBetween(IntegerPair integerPair) {
        this.integerBetween = integerPair;
    }

    public void setIntegerEq(Integer num) {
        this.integerEq = num;
    }

    public void setIntegerGt(Integer num) {
        this.integerGt = num;
    }

    public void setIntegerGte(Integer num) {
        this.integerGte = num;
    }

    public void setIntegerIn(List<Integer> list) {
        this.integerIn = list;
    }

    public void setIntegerLt(Integer num) {
        this.integerLt = num;
    }

    public void setIntegerLte(Integer num) {
        this.integerLte = num;
    }

    public void setIntegerNe(Integer num) {
        this.integerNe = num;
    }

    public void setIntegerNotBetween(IntegerPair integerPair) {
        this.integerNotBetween = integerPair;
    }

    public void setIntegerNotIn(List<Integer> list) {
        this.integerNotIn = list;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLongBetween(LongPair longPair) {
        this.longBetween = longPair;
    }

    public void setLongEq(Long l11) {
        this.longEq = l11;
    }

    public void setLongGt(Long l11) {
        this.longGt = l11;
    }

    public void setLongGte(Long l11) {
        this.longGte = l11;
    }

    public void setLongIn(List<Long> list) {
        this.longIn = list;
    }

    public void setLongLt(Long l11) {
        this.longLt = l11;
    }

    public void setLongLte(Long l11) {
        this.longLte = l11;
    }

    public void setLongNe(Long l11) {
        this.longNe = l11;
    }

    public void setLongNotBetween(LongPair longPair) {
        this.longNotBetween = longPair;
    }

    public void setLongNotIn(List<Long> list) {
        this.longNotIn = list;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public void setSkipNoValue(Boolean bool) {
        this.skipNoValue = bool;
    }

    public void setStringContains(String str) {
        this.stringContains = str;
    }

    public void setStringEndsWith(String str) {
        this.stringEndsWith = str;
    }

    public void setStringEq(String str) {
        this.stringEq = str;
    }

    public void setStringIn(List<String> list) {
        this.stringIn = list;
    }

    public void setStringNe(String str) {
        this.stringNe = str;
    }

    public void setStringNotIn(List<String> list) {
        this.stringNotIn = list;
    }

    public void setStringRegex(String str) {
        this.stringRegex = str;
    }

    public void setStringStartsWith(String str) {
        this.stringStartsWith = str;
    }

    public Class type() {
        if (isInteger()) {
            return Integer.class;
        }
        if (isString()) {
            return String.class;
        }
        if (isDouble()) {
            return Double.class;
        }
        if (isLong()) {
            return Long.class;
        }
        if (isFloat()) {
            return Float.class;
        }
        if (isBoolean()) {
            return Boolean.class;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0131 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object what() {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.common.json.JsonPathCondition.what():java.lang.Object");
    }

    public Op which() {
        if (this.stringEq != null || this.integerEq != null || this.doubleEq != null || this.floatEq != null || this.longEq != null || this.booleanEq != null) {
            return Op.eq;
        }
        if (!Utils.h0(this.stringNe) || this.integerNe != null || this.doubleNe != null || this.floatNe != null || this.longNe != null || this.booleanNe != null) {
            return Op.ne;
        }
        if (!Utils.h0(this.stringContains)) {
            return Op.contains;
        }
        if (!Utils.h0(this.stringStartsWith)) {
            return Op.startsWith;
        }
        if (!Utils.h0(this.stringEndsWith)) {
            return Op.endsWith;
        }
        if (!Utils.h0(this.stringRegex)) {
            return Op.regex;
        }
        if (this.integerBetween != null || this.doubleBetween != null || this.floatBetween != null || this.longBetween != null) {
            return Op.between;
        }
        if (this.integerNotBetween != null || this.doubleNotBetween != null || this.floatNotBetween != null || this.longNotBetween != null) {
            return Op.notBetween;
        }
        if (this.stringIn != null || this.integerIn != null || this.doubleIn != null || this.floatIn != null || this.longIn != null) {
            return Op.in;
        }
        if (this.stringNotIn != null || this.integerNotIn != null || this.doubleNotIn != null || this.floatNotIn != null || this.longNotIn != null) {
            return Op.notIn;
        }
        if (this.integerGt != null || this.doubleGt != null || this.floatGt != null || this.longGt != null) {
            return Op.gt;
        }
        if (this.integerGte != null || this.doubleGte != null || this.floatGte != null || this.longGte != null) {
            return Op.gte;
        }
        if (this.integerLt != null || this.doubleLt != null || this.floatLt != null || this.longLt != null) {
            return Op.lt;
        }
        if (this.integerLte == null && this.doubleLte == null && this.floatLte == null && this.longLte == null) {
            return null;
        }
        return Op.lte;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean eval(Object obj, Expr expr) {
        switch (a.f72380a[expr.f72342b.ordinal()]) {
            case 1:
                if (Integer.class.isAssignableFrom(expr.f72341a)) {
                    return Integer.valueOf(((l) obj).c()).intValue() == ((Integer) expr.f72343c).intValue();
                }
                if (Float.class.isAssignableFrom(expr.f72341a)) {
                    return Float.valueOf(((l) obj).o()).floatValue() == ((Float) expr.f72343c).floatValue();
                }
                if (Double.class.isAssignableFrom(expr.f72341a)) {
                    return Double.valueOf(((l) obj).b()).doubleValue() == ((Double) expr.f72343c).doubleValue();
                }
                if (Long.class.isAssignableFrom(expr.f72341a)) {
                    return Long.valueOf(((l) obj).h()).longValue() == ((Long) expr.f72343c).longValue();
                }
                if (String.class.isAssignableFrom(expr.f72341a)) {
                    return ((l) obj).j().equals(expr.f72343c);
                }
                return false;
            case 2:
                if (Integer.class.isAssignableFrom(expr.f72341a)) {
                    return Integer.valueOf(((l) obj).c()).intValue() != ((Integer) expr.f72343c).intValue();
                }
                if (Float.class.isAssignableFrom(expr.f72341a)) {
                    return Float.valueOf(((l) obj).o()).floatValue() != ((Float) expr.f72343c).floatValue();
                }
                if (Double.class.isAssignableFrom(expr.f72341a)) {
                    return Double.valueOf(((l) obj).b()).doubleValue() != ((Double) expr.f72343c).doubleValue();
                }
                if (Long.class.isAssignableFrom(expr.f72341a)) {
                    return Long.valueOf(((l) obj).h()).longValue() != ((Long) expr.f72343c).longValue();
                }
                if (String.class.isAssignableFrom(expr.f72341a)) {
                    return !((l) obj).j().equals(expr.f72343c);
                }
                return false;
            case 3:
                return ((l) obj).j().trim().toLowerCase().contains(((String) expr.f72343c).trim().toLowerCase());
            case 4:
                return ((l) obj).j().trim().toLowerCase().startsWith(((String) expr.f72343c).trim().toLowerCase());
            case 5:
                return ((l) obj).j().trim().toLowerCase().endsWith(((String) expr.f72343c).trim().toLowerCase());
            case 6:
                return Pattern.matches(((String) expr.f72343c).trim(), ((l) obj).j().trim());
            case 7:
                if (Integer.class.isAssignableFrom(expr.f72341a)) {
                    return ((IntegerPair) expr.f72343c).a(Integer.valueOf(Integer.valueOf(((l) obj).c()).intValue()));
                }
                if (Float.class.isAssignableFrom(expr.f72341a)) {
                    return ((FloatPair) expr.f72343c).a(Float.valueOf(Float.valueOf(((l) obj).o()).floatValue()));
                }
                if (Double.class.isAssignableFrom(expr.f72341a)) {
                    return ((DoublePair) expr.f72343c).a(Double.valueOf(Double.valueOf(((l) obj).b()).doubleValue()));
                }
                if (Long.class.isAssignableFrom(expr.f72341a)) {
                    return ((LongPair) expr.f72343c).a(Long.valueOf(Long.valueOf(((l) obj).h()).longValue()));
                }
                return false;
            case 8:
                if (Integer.class.isAssignableFrom(expr.f72341a)) {
                    return ((IntegerPair) expr.f72343c).b(Integer.valueOf(Integer.valueOf(((l) obj).c()).intValue()));
                }
                if (Float.class.isAssignableFrom(expr.f72341a)) {
                    return ((FloatPair) expr.f72343c).b(Float.valueOf(Float.valueOf(((l) obj).o()).floatValue()));
                }
                if (Double.class.isAssignableFrom(expr.f72341a)) {
                    return ((DoublePair) expr.f72343c).b(Double.valueOf(Double.valueOf(((l) obj).b()).doubleValue()));
                }
                if (Long.class.isAssignableFrom(expr.f72341a)) {
                    return ((LongPair) expr.f72343c).b(Long.valueOf(Long.valueOf(((l) obj).h()).longValue()));
                }
                return false;
            case 9:
                if (String.class.isAssignableFrom(expr.f72341a)) {
                    return ((List) expr.f72343c).contains(((l) obj).j());
                }
                if (Integer.class.isAssignableFrom(expr.f72341a)) {
                    return ((List) expr.f72343c).contains(Integer.valueOf(((l) obj).c()));
                }
                if (Float.class.isAssignableFrom(expr.f72341a)) {
                    return ((List) expr.f72343c).contains(Float.valueOf(((l) obj).o()));
                }
                if (Double.class.isAssignableFrom(expr.f72341a)) {
                    return ((List) expr.f72343c).contains(Double.valueOf(((l) obj).b()));
                }
                if (Long.class.isAssignableFrom(expr.f72341a)) {
                    return ((List) expr.f72343c).contains(Long.valueOf(((l) obj).h()));
                }
                return false;
            case 10:
                if (String.class.isAssignableFrom(expr.f72341a)) {
                    return !((List) expr.f72343c).contains(((l) obj).j());
                }
                if (Integer.class.isAssignableFrom(expr.f72341a)) {
                    return !((List) expr.f72343c).contains(Integer.valueOf(((l) obj).c()));
                }
                if (Float.class.isAssignableFrom(expr.f72341a)) {
                    return !((List) expr.f72343c).contains(Float.valueOf(((l) obj).o()));
                }
                if (Double.class.isAssignableFrom(expr.f72341a)) {
                    return !((List) expr.f72343c).contains(Double.valueOf(((l) obj).b()));
                }
                if (Long.class.isAssignableFrom(expr.f72341a)) {
                    return !((List) expr.f72343c).contains(Long.valueOf(((l) obj).h()));
                }
                return false;
            case 11:
                return Integer.class.isAssignableFrom(expr.f72341a) ? Integer.valueOf(((l) obj).c()).intValue() > ((Integer) expr.f72343c).intValue() : Float.class.isAssignableFrom(expr.f72341a) ? Float.valueOf(((l) obj).o()).floatValue() > ((Float) expr.f72343c).floatValue() : Double.class.isAssignableFrom(expr.f72341a) ? Double.valueOf(((l) obj).b()).doubleValue() > ((Double) expr.f72343c).doubleValue() : Long.class.isAssignableFrom(expr.f72341a) && Long.valueOf(((l) obj).h()).longValue() > ((Long) expr.f72343c).longValue();
            case 12:
                return Integer.class.isAssignableFrom(expr.f72341a) ? Integer.valueOf(((l) obj).c()).intValue() >= ((Integer) expr.f72343c).intValue() : Float.class.isAssignableFrom(expr.f72341a) ? Float.valueOf(((l) obj).o()).floatValue() >= ((Float) expr.f72343c).floatValue() : Double.class.isAssignableFrom(expr.f72341a) ? Double.valueOf(((l) obj).b()).doubleValue() >= ((Double) expr.f72343c).doubleValue() : Long.class.isAssignableFrom(expr.f72341a) && Long.valueOf(((l) obj).h()).longValue() >= ((Long) expr.f72343c).longValue();
            case 13:
                return Integer.class.isAssignableFrom(expr.f72341a) ? Integer.valueOf(((l) obj).c()).intValue() < ((Integer) expr.f72343c).intValue() : Float.class.isAssignableFrom(expr.f72341a) ? Float.valueOf(((l) obj).o()).floatValue() < ((Float) expr.f72343c).floatValue() : Double.class.isAssignableFrom(expr.f72341a) ? Double.valueOf(((l) obj).b()).doubleValue() < ((Double) expr.f72343c).doubleValue() : Long.class.isAssignableFrom(expr.f72341a) && Long.valueOf(((l) obj).h()).longValue() < ((Long) expr.f72343c).longValue();
            case 14:
                return Integer.class.isAssignableFrom(expr.f72341a) ? Integer.valueOf(((l) obj).c()).intValue() <= ((Integer) expr.f72343c).intValue() : Float.class.isAssignableFrom(expr.f72341a) ? Float.valueOf(((l) obj).o()).floatValue() <= ((Float) expr.f72343c).floatValue() : Double.class.isAssignableFrom(expr.f72341a) ? Double.valueOf(((l) obj).b()).doubleValue() <= ((Double) expr.f72343c).doubleValue() : Long.class.isAssignableFrom(expr.f72341a) && Long.valueOf(((l) obj).h()).longValue() <= ((Long) expr.f72343c).longValue();
            default:
                return false;
        }
    }
}

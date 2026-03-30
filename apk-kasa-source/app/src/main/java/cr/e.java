package cr;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.iot.devices.lightstrip.lightingeffect.common.KasaLightState;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.LightStripLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.ColorHSBAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.IntegerRange;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.LongAttributeValue;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.LongRange;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ColorSequence;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Direction;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ExpansionStrategy;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectSettings;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Segment;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectRequest;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: LightingEffectsHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: compiled from: LightingEffectsHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f74031b;

        static {
            int[] iArr = new int[ExpansionStrategy.values().length];
            f74031b = iArr;
            try {
                iArr[ExpansionStrategy.REPEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74031b[ExpansionStrategy.STRETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Direction.values().length];
            f74030a = iArr2;
            try {
                iArr2[Direction.FORWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74030a[Direction.BACKWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74030a[Direction.PINGPONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74030a[Direction.RANDOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private ColorSequence A(List<KasaLightState> list) {
        if (list == null) {
            return null;
        }
        return ColorSequence.builder().seq(k(list)).build();
    }

    private Integer[] B(LongAttributeValue longAttributeValue) {
        LongRange range;
        if (longAttributeValue == null || (range = longAttributeValue.getRange()) == null) {
            return null;
        }
        Long from = range.getFrom();
        Long to2 = range.getTo();
        if (from == null || to2 == null) {
            return null;
        }
        return new Integer[]{Integer.valueOf(from.intValue()), Integer.valueOf(to2.intValue())};
    }

    private Integer C(LongAttributeValue longAttributeValue) {
        if (longAttributeValue == null || longAttributeValue.getAbsolute() == null) {
            return null;
        }
        return Integer.valueOf(longAttributeValue.getAbsolute().intValue());
    }

    private List<ColorHSBAttributeValue> M(Integer[][] numArr) {
        return i(numArr);
    }

    private Integer[][] O(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2) {
        return j(list, list2);
    }

    private List<KasaLightState> P(List<Segment> list, ColorSequence colorSequence, List<ColorHSBAttributeValue> list2) {
        ArrayList arrayList = new ArrayList();
        for (Segment segment : list) {
            arrayList.add(KasaLightState.builder().t(segment.getStart()).p(segment.getEnd()).o());
        }
        if (colorSequence != null && colorSequence.getSeq() != null && !colorSequence.getSeq().isEmpty()) {
            Integer[][] numArrJ = j(colorSequence.getSeq(), list2);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ColorHSBAttributeValue colorHSBAttributeValueG = g(numArrJ[i11]);
                KasaLightState kasaLightState = (KasaLightState) arrayList.get(i11);
                kasaLightState.setHue(colorHSBAttributeValueG.getH().getAbsolute());
                kasaLightState.setSaturation(colorHSBAttributeValueG.getS().getAbsolute());
                kasaLightState.setBrightness(colorHSBAttributeValueG.getB().getAbsolute());
            }
        }
        return arrayList;
    }

    private ColorHSBAttributeValue V(String str, List<ColorHSBAttributeValue> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            for (ColorHSBAttributeValue colorHSBAttributeValue : list) {
                String id2 = colorHSBAttributeValue.getId();
                if (!TextUtils.isEmpty(id2) && str.equals(id2)) {
                    return colorHSBAttributeValue;
                }
            }
        }
        return null;
    }

    private boolean a(ColorHSBAttributeValue colorHSBAttributeValue, ColorHSBAttributeValue colorHSBAttributeValue2) {
        org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
        if (colorHSBAttributeValue.getH() != null && colorHSBAttributeValue2.getH() != null) {
            aVar.g(colorHSBAttributeValue.getH().getAbsolute(), colorHSBAttributeValue2.getH().getAbsolute());
            if (colorHSBAttributeValue.getH().getRange() != null && colorHSBAttributeValue2.getH().getRange() != null) {
                aVar.g(colorHSBAttributeValue.getH().getRange().getFrom(), colorHSBAttributeValue2.getH().getRange().getFrom());
                aVar.g(colorHSBAttributeValue.getH().getRange().getTo(), colorHSBAttributeValue2.getH().getRange().getTo());
            }
        }
        if (colorHSBAttributeValue.getS() != null && colorHSBAttributeValue2.getS() != null) {
            aVar.g(colorHSBAttributeValue.getS().getAbsolute(), colorHSBAttributeValue2.getS().getAbsolute());
            if (colorHSBAttributeValue.getS().getRange() != null && colorHSBAttributeValue2.getS().getRange() != null) {
                aVar.g(colorHSBAttributeValue.getS().getRange().getFrom(), colorHSBAttributeValue2.getS().getRange().getFrom());
                aVar.g(colorHSBAttributeValue.getS().getRange().getTo(), colorHSBAttributeValue2.getS().getRange().getTo());
            }
        }
        if (colorHSBAttributeValue.getB() != null && colorHSBAttributeValue2.getB() != null) {
            aVar.g(colorHSBAttributeValue.getB().getAbsolute(), colorHSBAttributeValue2.getB().getAbsolute());
            if (colorHSBAttributeValue.getB().getRange() != null && colorHSBAttributeValue2.getB().getRange() != null) {
                aVar.g(colorHSBAttributeValue.getB().getRange().getFrom(), colorHSBAttributeValue2.getB().getRange().getFrom());
                aVar.g(colorHSBAttributeValue.getB().getRange().getTo(), colorHSBAttributeValue2.getB().getRange().getTo());
            }
        }
        return aVar.t() == 0;
    }

    private Integer[][] d(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2) {
        return j(list, list2);
    }

    private List<ColorHSBAttributeValue> e(Integer[][] numArr) {
        return i(numArr);
    }

    private ColorHSBAttributeValue g(Integer[] numArr) {
        if (numArr == null) {
            return null;
        }
        return ColorHSBAttributeValue.builder().h(IntegerAttributeValue.builder().absolute(numArr[0]).build()).s(IntegerAttributeValue.builder().absolute(numArr[1]).build()).b(IntegerAttributeValue.builder().absolute(numArr[2]).build()).build();
    }

    private List<ColorHSBAttributeValue> i(Integer[][] numArr) {
        if (numArr == null || numArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer[] numArr2 : numArr) {
            arrayList.add(g(numArr2));
        }
        return arrayList;
    }

    @Nullable
    private Integer[][] j(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Integer[][] numArr = (Integer[][]) Array.newInstance((Class<?>) Integer.class, list.size(), 3);
        for (int i11 = 0; i11 < list.size(); i11++) {
            ColorHSBAttributeValue colorHSBAttributeValue = list.get(i11);
            if (colorHSBAttributeValue != null) {
                ColorHSBAttributeValue colorHSBAttributeValueV = V(colorHSBAttributeValue.getId(), list2);
                if (colorHSBAttributeValueV != null && colorHSBAttributeValueV.getH() != null && colorHSBAttributeValueV.getH().getAbsolute() != null) {
                    numArr[i11][0] = y(colorHSBAttributeValueV.getH());
                } else if (colorHSBAttributeValue.getH() != null && colorHSBAttributeValue.getH().getAbsolute() != null) {
                    numArr[i11][0] = y(colorHSBAttributeValue.getH());
                }
                if (colorHSBAttributeValueV != null && colorHSBAttributeValueV.getS() != null && colorHSBAttributeValueV.getS().getAbsolute() != null) {
                    numArr[i11][1] = y(colorHSBAttributeValueV.getS());
                } else if (colorHSBAttributeValue.getS() != null && colorHSBAttributeValue.getS().getAbsolute() != null) {
                    numArr[i11][1] = colorHSBAttributeValue.getS().getAbsolute();
                }
                if (colorHSBAttributeValueV != null && colorHSBAttributeValueV.getB() != null && colorHSBAttributeValueV.getB().getAbsolute() != null) {
                    numArr[i11][2] = y(colorHSBAttributeValueV.getB());
                } else if (colorHSBAttributeValue.getB() != null && colorHSBAttributeValue.getB().getAbsolute() != null) {
                    numArr[i11][2] = colorHSBAttributeValue.getB().getAbsolute();
                }
            }
        }
        return numArr;
    }

    private List<ColorHSBAttributeValue> k(List<KasaLightState> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Integer[][] numArr = new Integer[list.size()][];
        for (int i11 = 0; i11 < list.size(); i11++) {
            KasaLightState kasaLightState = list.get(i11);
            numArr[i11] = new Integer[]{kasaLightState.getHue(), kasaLightState.getSaturation(), kasaLightState.getBrightness()};
        }
        return M(numArr);
    }

    private LightingEffectSettings v(Integer[] numArr) {
        if (numArr == null || numArr.length <= 0) {
            return null;
        }
        return LightingEffectSettings.builder().color(g(numArr)).build();
    }

    private Integer[] x(IntegerAttributeValue integerAttributeValue) {
        IntegerRange range;
        if (integerAttributeValue == null || (range = integerAttributeValue.getRange()) == null) {
            return null;
        }
        Integer from = range.getFrom();
        Integer to2 = range.getTo();
        if (from == null || to2 == null) {
            return null;
        }
        return new Integer[]{from, to2};
    }

    private Integer y(IntegerAttributeValue integerAttributeValue) {
        if (integerAttributeValue == null || integerAttributeValue.getAbsolute() == null) {
            return null;
        }
        return integerAttributeValue.getAbsolute();
    }

    private List<Segment> z(List<KasaLightState> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (KasaLightState kasaLightState : list) {
            arrayList.add(Segment.builder().start(kasaLightState.getStartIndex()).end(kasaLightState.getEndIndex()).build());
        }
        return arrayList;
    }

    public String D(LightingEffectMeta lightingEffectMeta) {
        if (lightingEffectMeta == null) {
            return null;
        }
        return lightingEffectMeta.getAlias();
    }

    public Integer E(IntegerAttributeValue integerAttributeValue) {
        return y(integerAttributeValue);
    }

    public Integer F(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        if (str.equals("always")) {
            return 0;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    @Nullable
    public String G(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() != 0 ? String.valueOf(num) : "always";
    }

    @Nullable
    public Integer[] H(ColorHSBAttributeValue colorHSBAttributeValue, List<ColorHSBAttributeValue> list) {
        if (colorHSBAttributeValue == null) {
            return null;
        }
        ColorHSBAttributeValue colorHSBAttributeValueV = V(colorHSBAttributeValue.getId(), list);
        if (colorHSBAttributeValueV != null && colorHSBAttributeValueV.getS() != null && colorHSBAttributeValueV.getS().getRange() != null) {
            return x(colorHSBAttributeValueV.getS());
        }
        if (colorHSBAttributeValue.getS() == null || colorHSBAttributeValue.getS().getRange() == null) {
            return null;
        }
        return x(colorHSBAttributeValue.getS());
    }

    @Nullable
    public Integer I(List<Segment> list) {
        if (list != null && !list.isEmpty()) {
            Segment segment = list.get(0);
            if (list.size() == 1) {
                return Integer.valueOf(segment.getEnd().intValue() + 1);
            }
        }
        return null;
    }

    public List<Segment> J(Integer[] numArr, Integer[][] numArr2, Integer num) {
        if (numArr == null || numArr.length <= 0) {
            if (num == null) {
                return null;
            }
            Segment segmentBuild = Segment.builder().start(0).end(Integer.valueOf(num.intValue() - 1)).build();
            ArrayList arrayList = new ArrayList();
            arrayList.add(segmentBuild);
            if (numArr2 == null || numArr2.length <= 0) {
                return arrayList;
            }
            segmentBuild.setInitialState(v(numArr2[0]));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        while (i11 < numArr.length) {
            arrayList2.add(Segment.builder().start(Integer.valueOf(i11 > 0 ? numArr[i11 - 1].intValue() + 1 : 0)).end(numArr[i11]).build());
            i11++;
        }
        if (numArr2 == null || numArr2.length <= 0) {
            return arrayList2;
        }
        for (int i12 = 0; i12 < numArr2.length; i12++) {
            ((Segment) arrayList2.get(i12)).setInitialState(v(numArr2[i12]));
        }
        return arrayList2;
    }

    @Nullable
    public Integer[] K(List<Segment> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Integer[] numArr = new Integer[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            numArr[i11] = list.get(i11).getEnd();
        }
        return numArr;
    }

    public ColorSequence L(Integer[][] numArr) {
        List<ColorHSBAttributeValue> listM = M(numArr);
        if (listM == null) {
            return null;
        }
        return ColorSequence.builder().seq(listM).build();
    }

    public Integer[][] N(ColorSequence colorSequence, List<ColorHSBAttributeValue> list) {
        if (colorSequence == null) {
            return null;
        }
        return O(colorSequence.getSeq(), list);
    }

    public LightStripLightingEffect Q(com.tplink.iot.devices.lightstrip.lightingeffect.common.a aVar) {
        ArrayList arrayList = new ArrayList();
        List<KasaLightState> listB = aVar.b();
        ColorSequence colorSequenceA = A(listB);
        if (colorSequenceA != null) {
            Y(colorSequenceA.getSeq(), arrayList, 1);
        }
        return LightStripLightingEffect.builder().onOff(aVar.c()).expansionStrategy(ExpansionStrategy.REPEAT).colorRegistry(arrayList).type(Type.STATIC).settings(LightingEffectSettings.builder().colorSequence(colorSequenceA).build()).segments(z(listB)).build();
    }

    @Nullable
    public LongAttributeValue R(Integer num, Integer[] numArr) {
        if (numArr != null) {
            return LongAttributeValue.builder().range(LongRange.builder().from(Long.valueOf(numArr[0].longValue())).to(Long.valueOf(numArr[1].longValue())).build()).build();
        }
        if (num == null) {
            return null;
        }
        return LongAttributeValue.builder().absolute(Long.valueOf(num.longValue())).build();
    }

    @Nullable
    public Integer S(LongAttributeValue longAttributeValue) {
        return C(longAttributeValue);
    }

    @Nullable
    public Integer[] T(LongAttributeValue longAttributeValue) {
        return B(longAttributeValue);
    }

    public Type U(String str) {
        if (TextUtils.isEmpty(str)) {
            return Type.SEQUENCE;
        }
        Type type = Type.SEQUENCE;
        for (Type type2 : Type.values()) {
            if (type2.toString().equalsIgnoreCase(str)) {
                return type2;
            }
        }
        return type;
    }

    public List<ColorHSBAttributeValue> W(List<Segment> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Segment> it = list.iterator();
        while (it.hasNext()) {
            LightingEffectSettings initialState = it.next().getInitialState();
            if (initialState != null && initialState.getColor() != null) {
                arrayList.add(initialState.getColor());
            }
        }
        return arrayList;
    }

    public Integer X(ColorHSBAttributeValue colorHSBAttributeValue, List<ColorHSBAttributeValue> list, Integer num) {
        if (colorHSBAttributeValue == null) {
            return num;
        }
        for (ColorHSBAttributeValue colorHSBAttributeValue2 : list) {
            if (a(colorHSBAttributeValue2, colorHSBAttributeValue)) {
                colorHSBAttributeValue.setId(colorHSBAttributeValue2.getId());
                colorHSBAttributeValue.setH(null);
                colorHSBAttributeValue.setS(null);
                colorHSBAttributeValue.setB(null);
                return num;
            }
        }
        String str = "color" + String.valueOf(num);
        ColorHSBAttributeValue colorHSBAttributeValueBuild = ColorHSBAttributeValue.builder().id(str).h(colorHSBAttributeValue.getH()).s(colorHSBAttributeValue.getS()).b(colorHSBAttributeValue.getB()).build();
        colorHSBAttributeValue.setId(str);
        colorHSBAttributeValue.setH(null);
        colorHSBAttributeValue.setS(null);
        colorHSBAttributeValue.setB(null);
        list.add(colorHSBAttributeValueBuild);
        return Integer.valueOf(num.intValue() + 1);
    }

    public Integer Y(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2, Integer num) {
        if (list == null) {
            return num;
        }
        Iterator<ColorHSBAttributeValue> it = list.iterator();
        while (it.hasNext()) {
            num = X(it.next(), list2, num);
        }
        return num;
    }

    public ColorSequence b(Integer[][] numArr) {
        List<ColorHSBAttributeValue> listE = e(numArr);
        if (listE == null) {
            return null;
        }
        return ColorSequence.builder().seq(listE).build();
    }

    public Integer[][] c(ColorSequence colorSequence, List<ColorHSBAttributeValue> list) {
        if (colorSequence == null) {
            return null;
        }
        return d(colorSequence.getSeq(), list);
    }

    @Nullable
    public Integer[] f(ColorHSBAttributeValue colorHSBAttributeValue, List<ColorHSBAttributeValue> list) {
        if (colorHSBAttributeValue == null) {
            return null;
        }
        ColorHSBAttributeValue colorHSBAttributeValueV = V(colorHSBAttributeValue.getId(), list);
        if (colorHSBAttributeValueV != null && colorHSBAttributeValueV.getB() != null && colorHSBAttributeValueV.getB().getRange() != null) {
            return x(colorHSBAttributeValueV.getB());
        }
        if (colorHSBAttributeValue.getB() == null || colorHSBAttributeValue.getB().getRange() == null) {
            return null;
        }
        return x(colorHSBAttributeValue.getB());
    }

    @Nullable
    public ColorHSBAttributeValue h(Integer[] numArr, Integer[] numArr2, Integer[] numArr3, Integer num) {
        IntegerAttributeValue integerAttributeValueBuild;
        IntegerAttributeValue integerAttributeValueBuild2;
        IntegerAttributeValue integerAttributeValueBuild3;
        if (numArr != null) {
            integerAttributeValueBuild = IntegerAttributeValue.builder().range(IntegerRange.builder().from(numArr[0]).to(numArr[1]).build()).build();
        } else {
            integerAttributeValueBuild = null;
        }
        if (numArr2 != null) {
            integerAttributeValueBuild2 = IntegerAttributeValue.builder().range(IntegerRange.builder().from(numArr2[0]).to(numArr2[1]).build()).build();
        } else {
            integerAttributeValueBuild2 = null;
        }
        if (numArr3 == null && num == null) {
            integerAttributeValueBuild3 = null;
        } else {
            integerAttributeValueBuild3 = IntegerAttributeValue.builder().build();
            if (numArr3 != null) {
                integerAttributeValueBuild3.setRange(IntegerRange.builder().from(numArr3[0]).to(numArr3[1]).build());
            }
            if (num != null) {
                integerAttributeValueBuild3.setAbsolute(num);
            }
        }
        if (integerAttributeValueBuild == null && integerAttributeValueBuild2 == null && integerAttributeValueBuild3 == null) {
            return null;
        }
        return ColorHSBAttributeValue.builder().h(integerAttributeValueBuild).s(integerAttributeValueBuild2).b(integerAttributeValueBuild3).build();
    }

    public Integer l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (ExpandLightingEffectRequest.PREDEFINED.equalsIgnoreCase(str)) {
            return 0;
        }
        return "custom".equalsIgnoreCase(str) ? 1 : null;
    }

    public String m(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() != 1 ? ExpandLightingEffectRequest.PREDEFINED : "custom";
    }

    public Integer n(LongAttributeValue longAttributeValue) {
        return C(longAttributeValue);
    }

    @Nullable
    public Direction o(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return Direction.FORWARD;
        }
        if (iIntValue == 2) {
            return Direction.BACKWARD;
        }
        if (iIntValue == 3) {
            return Direction.PINGPONG;
        }
        if (iIntValue != 4) {
            return null;
        }
        return Direction.RANDOM;
    }

    @Nullable
    public Integer p(Direction direction) {
        if (direction == null) {
            return null;
        }
        int i11 = a.f74030a[direction.ordinal()];
        if (i11 == 1) {
            return 1;
        }
        if (i11 == 2) {
            return 2;
        }
        if (i11 != 3) {
            return i11 != 4 ? null : 4;
        }
        return 3;
    }

    public ExpansionStrategy q(Integer num) {
        if (num == null) {
            return ExpansionStrategy.REPEAT;
        }
        int iIntValue = num.intValue();
        return iIntValue != 1 ? iIntValue != 2 ? ExpansionStrategy.REPEAT : ExpansionStrategy.STRETCH : ExpansionStrategy.REPEAT;
    }

    public Integer r(ExpansionStrategy expansionStrategy) {
        int i11;
        return (expansionStrategy == null || (i11 = a.f74031b[expansionStrategy.ordinal()]) == 1 || i11 != 2) ? 1 : 2;
    }

    public Integer s(LongAttributeValue longAttributeValue) {
        return C(longAttributeValue);
    }

    public com.tplink.iot.devices.lightstrip.lightingeffect.common.a t(LightStripLightingEffect lightStripLightingEffect) {
        com.tplink.iot.devices.lightstrip.lightingeffect.common.a aVar = new com.tplink.iot.devices.lightstrip.lightingeffect.common.a();
        aVar.g(lightStripLightingEffect.getOnOff());
        List<ColorHSBAttributeValue> colorRegistry = lightStripLightingEffect.getColorRegistry();
        List<Segment> segments = lightStripLightingEffect.getSegments();
        LightingEffectSettings settings = lightStripLightingEffect.getSettings();
        if (settings == null) {
            settings = LightingEffectSettings.builder().build();
        }
        aVar.h(S(settings.getTransition()));
        aVar.e(P(segments, settings.getColorSequence(), colorRegistry));
        return aVar;
    }

    @Nullable
    public Integer[] u(ColorHSBAttributeValue colorHSBAttributeValue, List<ColorHSBAttributeValue> list) {
        if (colorHSBAttributeValue == null) {
            return null;
        }
        ColorHSBAttributeValue colorHSBAttributeValueV = V(colorHSBAttributeValue.getId(), list);
        if (colorHSBAttributeValueV != null && colorHSBAttributeValueV.getH() != null && colorHSBAttributeValueV.getH().getRange() != null) {
            return x(colorHSBAttributeValueV.getH());
        }
        if (colorHSBAttributeValue.getH() == null || colorHSBAttributeValue.getH().getRange() == null) {
            return null;
        }
        return x(colorHSBAttributeValue.getH());
    }

    @Nullable
    public Integer[][] w(List<ColorHSBAttributeValue> list, List<ColorHSBAttributeValue> list2) {
        return j(list, list2);
    }
}

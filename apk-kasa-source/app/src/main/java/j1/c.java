package j1;

import androidx.exifinterface.media.ExifInterface;
import com.cronutils.model.field.constraint.FieldConstraints;
import com.cronutils.model.field.expression.Always;
import com.cronutils.model.field.expression.And;
import com.cronutils.model.field.expression.Between;
import com.cronutils.model.field.expression.Every;
import com.cronutils.model.field.expression.FieldExpression;
import com.cronutils.model.field.expression.On;
import com.cronutils.model.field.expression.QuestionMark;
import com.cronutils.model.field.value.FieldValue;
import com.cronutils.model.field.value.IntegerFieldValue;
import com.cronutils.model.field.value.SpecialChar;
import com.cronutils.model.field.value.SpecialCharFieldValue;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.util.internal.StringUtil;
import java.util.Set;
import java.util.regex.Pattern;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: FieldParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f79724b = {'/', '-', StringUtil.COMMA};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f79725c = Pattern.compile("[0-9]L", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f79726d = Pattern.compile("[0-9]W", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FieldConstraints f79727a;

    public c(FieldConstraints fieldConstraints) {
        this.f79727a = (FieldConstraints) k1.a.b(fieldConstraints, "FieldConstraints must not be null");
    }

    private FieldExpression a(String str, String str2) {
        String strTrim = str.trim();
        return ("*".equals(strTrim) && str2.equals("1")) ? g(str) : ("*".equals(strTrim) || "".equals(str.trim())) ? new Every(new IntegerFieldValue(Integer.parseInt(str2))) : new Every(new On(new IntegerFieldValue(Integer.parseInt(str))), new IntegerFieldValue(Integer.parseInt(str2)));
    }

    private FieldExpression b(String[] strArr) {
        And and = new And();
        for (String str : strArr) {
            and.and(h(str));
        }
        return and;
    }

    private FieldExpression c(String str, String[] strArr) {
        return strArr.length > 1 ? i(strArr) : q(str, str.split(MqttTopic.TOPIC_LEVEL_SEPARATOR));
    }

    private FieldExpression g(String str) {
        return "*".equals(str) ? new Always() : "?".equals(str) ? new QuestionMark() : j(str);
    }

    private FieldExpression q(String str, String[] strArr) {
        if (strArr.length == 2) {
            return a(strArr[0], strArr[1]);
        }
        if (strArr.length == 1) {
            throw new IllegalArgumentException("Missing steps for expression: " + str);
        }
        throw new IllegalArgumentException("Invalid expression: " + str);
    }

    protected int d(Integer num) {
        Integer intMappingValue = this.f79727a.getIntMappingValue(num);
        return intMappingValue != null ? intMappingValue.intValue() : num.intValue();
    }

    protected FieldValue<?> e(String str) {
        for (SpecialChar specialChar : SpecialChar.values()) {
            if (specialChar.toString().equals(str)) {
                return new SpecialCharFieldValue(specialChar);
            }
        }
        return new IntegerFieldValue(r(str));
    }

    protected IntegerFieldValue f(String str) {
        try {
            return new IntegerFieldValue(d(Integer.valueOf(r(str))));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("Invalid value. Expected some integer, found %s", str));
        }
    }

    public FieldExpression h(String str) {
        if (k1.b.a(str, f79724b)) {
            String[] strArrSplit = str.split(SSLClient.COMMA);
            if (strArrSplit.length > 1) {
                return b(strArrSplit);
            }
            String[] strArrSplit2 = str.split("-");
            return strArrSplit2[0].equalsIgnoreCase("L") ? m(strArrSplit2[0], f(strArrSplit2[1])) : c(str, strArrSplit2);
        }
        if (!str.contains("?") || this.f79727a.getSpecialChars().contains(SpecialChar.QUESTION_MARK)) {
            return g(str);
        }
        throw new IllegalArgumentException("Invalid expression: " + str);
    }

    protected FieldExpression i(String[] strArr) {
        if (strArr[0].isEmpty() || strArr[1].isEmpty()) {
            throw new IllegalArgumentException(String.format("Invalid expression! Expression: %s-%s does not describe a range. Negative numbers are not allowed.", strArr[0], strArr[1]));
        }
        if (!strArr[1].contains(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
            return new Between(e(strArr[0]), e(strArr[1]));
        }
        String[] strArrSplit = strArr[1].split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        return new Every(new Between(e(strArr[0]), e(strArrSplit[0])), f(strArrSplit[1]));
    }

    protected On j(String str) {
        return "?".equals(str) ? o(str) : str.contains("#") ? k(str) : str.contains("LW") ? n(str) : (f79725c.matcher(str).find() || str.equalsIgnoreCase("L")) ? l(str) : f79726d.matcher(str).find() ? p(str) : new On(f(str), new SpecialCharFieldValue(SpecialChar.NONE), new IntegerFieldValue(-1));
    }

    protected On k(String str) {
        Set<SpecialChar> specialChars = this.f79727a.getSpecialChars();
        SpecialChar specialChar = SpecialChar.HASH;
        if (!specialChars.contains(specialChar)) {
            throw new IllegalArgumentException("Invalid expression: " + str);
        }
        SpecialCharFieldValue specialCharFieldValue = new SpecialCharFieldValue(specialChar);
        String[] strArrSplit = str.split("#");
        IntegerFieldValue integerFieldValueF = f(strArrSplit[1]);
        if (strArrSplit[0].isEmpty()) {
            throw new IllegalArgumentException("Time should be specified!");
        }
        return new On(f(strArrSplit[0]), specialCharFieldValue, integerFieldValueF);
    }

    protected On l(String str) {
        return m(str, new IntegerFieldValue(-1));
    }

    protected On m(String str, IntegerFieldValue integerFieldValue) {
        SpecialCharFieldValue specialCharFieldValue = new SpecialCharFieldValue(SpecialChar.L);
        String strReplace = str.replace("L", "");
        IntegerFieldValue integerFieldValue2 = new IntegerFieldValue(-1);
        if (!"".equals(strReplace)) {
            integerFieldValue2 = f(strReplace);
        }
        return new On(integerFieldValue2, specialCharFieldValue, integerFieldValue);
    }

    protected On n(String str) {
        SpecialCharFieldValue specialCharFieldValue = new SpecialCharFieldValue(SpecialChar.LW);
        String strReplace = str.replace("LW", "");
        if ("".equals(strReplace)) {
            return new On(new IntegerFieldValue(-1), specialCharFieldValue, new IntegerFieldValue(-1));
        }
        throw new IllegalArgumentException(String.format("Expected: LW, found: %s", strReplace));
    }

    protected On o(String str) {
        SpecialCharFieldValue specialCharFieldValue = new SpecialCharFieldValue(SpecialChar.QUESTION_MARK);
        String strReplace = str.replace("?", "");
        if ("".equals(strReplace)) {
            return new On(new IntegerFieldValue(-1), specialCharFieldValue, new IntegerFieldValue(-1));
        }
        throw new IllegalArgumentException(String.format("Expected: '?', found: %s", strReplace));
    }

    protected On p(String str) {
        return new On(f(str.replace(ExifInterface.LONGITUDE_WEST, "")), new SpecialCharFieldValue(SpecialChar.W), new IntegerFieldValue(-1));
    }

    protected int r(String str) {
        Integer stringMappingValue = this.f79727a.getStringMappingValue(str);
        if (stringMappingValue != null) {
            return stringMappingValue.intValue();
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("Invalid chars in expression! Expression: %s Invalid chars: %s", str, new d1.b(this.f79727a).d(str)));
        }
    }
}

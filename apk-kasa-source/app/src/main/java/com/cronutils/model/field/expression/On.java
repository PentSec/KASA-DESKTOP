package com.cronutils.model.field.expression;

import androidx.exifinterface.media.ExifInterface;
import com.cronutils.model.field.value.IntegerFieldValue;
import com.cronutils.model.field.value.SpecialChar;
import com.cronutils.model.field.value.SpecialCharFieldValue;

/* JADX INFO: loaded from: classes.dex */
public class On extends FieldExpression {
    private static final int DEFAULT_NTH_VALUE = -1;
    private IntegerFieldValue nth;
    private SpecialCharFieldValue specialChar;
    private IntegerFieldValue time;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3600a;

        static {
            int[] iArr = new int[SpecialChar.values().length];
            f3600a = iArr;
            try {
                iArr[SpecialChar.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3600a[SpecialChar.HASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3600a[SpecialChar.W.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3600a[SpecialChar.L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private On(On on2) {
        this(on2.time, on2.specialChar, on2.nth);
    }

    private boolean isDefault(IntegerFieldValue integerFieldValue) {
        return integerFieldValue.getValue().intValue() == -1;
    }

    @Override // com.cronutils.model.field.expression.FieldExpression
    public String asString() {
        int i11 = a.f3600a[this.specialChar.getValue().ordinal()];
        if (i11 == 1) {
            return getTime().toString();
        }
        if (i11 == 2) {
            return String.format("%s#%s", getTime(), getNth());
        }
        if (i11 == 3) {
            return isDefault(getTime()) ? ExifInterface.LONGITUDE_WEST : String.format("%sW", getTime());
        }
        if (i11 != 4) {
            return this.specialChar.toString();
        }
        if (!isDefault(getTime())) {
            return String.format("%sL", getTime());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("L");
        sb2.append(getNth().getValue().intValue() > 0 ? String.format("-%sL", getNth()) : "");
        return sb2.toString();
    }

    public IntegerFieldValue getNth() {
        return this.nth;
    }

    public SpecialCharFieldValue getSpecialChar() {
        return this.specialChar;
    }

    public IntegerFieldValue getTime() {
        return this.time;
    }

    public On(SpecialCharFieldValue specialCharFieldValue) {
        this(new IntegerFieldValue(-1), specialCharFieldValue);
    }

    public On(IntegerFieldValue integerFieldValue) {
        this(integerFieldValue, new SpecialCharFieldValue(SpecialChar.NONE));
    }

    public On(IntegerFieldValue integerFieldValue, SpecialCharFieldValue specialCharFieldValue) {
        this(integerFieldValue, specialCharFieldValue, new IntegerFieldValue(-1));
        k1.a.a(!specialCharFieldValue.getValue().equals(SpecialChar.HASH), "value missing for a#b cron expression");
    }

    public On(IntegerFieldValue integerFieldValue, SpecialCharFieldValue specialCharFieldValue, IntegerFieldValue integerFieldValue2) {
        k1.a.b(integerFieldValue, "time must not be null");
        k1.a.b(specialCharFieldValue, "special char must not null");
        k1.a.b(integerFieldValue2, "nth value must not be null");
        this.time = integerFieldValue;
        this.specialChar = specialCharFieldValue;
        this.nth = integerFieldValue2;
    }
}

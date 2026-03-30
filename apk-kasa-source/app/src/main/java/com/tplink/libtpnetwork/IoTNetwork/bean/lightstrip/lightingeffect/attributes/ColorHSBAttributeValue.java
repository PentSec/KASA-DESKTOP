package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

import android.text.TextUtils;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.apache.commons.lang.f;

/* JADX INFO: loaded from: classes6.dex */
public class ColorHSBAttributeValue {
    private static final int HEX_CHAR_COUNT = 16;
    private static final int MULTIPLIER;
    public static final char[] TOKEN_CHARS;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IntegerAttributeValue f70248b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IntegerAttributeValue f70249h;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f70250id = generateId();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private IntegerAttributeValue f70251s;

    public static final class ColorHSBAttributeValueBuilder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IntegerAttributeValue f70252b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private IntegerAttributeValue f70253h;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f70254id;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private IntegerAttributeValue f70255s;

        public static ColorHSBAttributeValueBuilder aColorHSBAttributeValue() {
            return new ColorHSBAttributeValueBuilder();
        }

        public ColorHSBAttributeValueBuilder b(IntegerAttributeValue integerAttributeValue) {
            this.f70252b = integerAttributeValue;
            return this;
        }

        public ColorHSBAttributeValue build() {
            ColorHSBAttributeValue colorHSBAttributeValue = new ColorHSBAttributeValue();
            if (TextUtils.isEmpty(this.f70254id)) {
                colorHSBAttributeValue.setId(ColorHSBAttributeValue.generateId());
            } else {
                colorHSBAttributeValue.setId(this.f70254id);
            }
            colorHSBAttributeValue.setH(this.f70253h);
            colorHSBAttributeValue.setS(this.f70255s);
            colorHSBAttributeValue.setB(this.f70252b);
            return colorHSBAttributeValue;
        }

        public ColorHSBAttributeValueBuilder h(IntegerAttributeValue integerAttributeValue) {
            this.f70253h = integerAttributeValue;
            return this;
        }

        public ColorHSBAttributeValueBuilder id(String str) {
            this.f70254id = str;
            return this;
        }

        public ColorHSBAttributeValueBuilder s(IntegerAttributeValue integerAttributeValue) {
            this.f70255s = integerAttributeValue;
            return this;
        }

        private ColorHSBAttributeValueBuilder() {
        }
    }

    static {
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        TOKEN_CHARS = charArray;
        MULTIPLIER = charArray.length / 16;
    }

    public static ColorHSBAttributeValueBuilder builder() {
        return new ColorHSBAttributeValueBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateId() {
        String upperCase = UUID.randomUUID().toString().toUpperCase();
        StringBuilder sb2 = new StringBuilder(upperCase.length());
        for (int i11 = 0; i11 < upperCase.length(); i11++) {
            char cCharAt = upperCase.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(TOKEN_CHARS[(randomInt(MULTIPLIER) * 16) + (cCharAt - '0')]);
            } else if (isAlphabeticCompat(cCharAt)) {
                sb2.append(TOKEN_CHARS[(randomInt(MULTIPLIER) * 16) + 10 + (cCharAt - 'A')]);
            }
        }
        return sb2.toString();
    }

    public static boolean isAlphabeticCompat(int i11) {
        return f.h(1.7f) ? Character.isAlphabetic(i11) : Character.isLetter(i11) || Character.getType(i11) == 10;
    }

    public static int randomInt(int i11) {
        return new Random().nextInt(i11);
    }

    public IntegerAttributeValue getB() {
        return this.f70248b;
    }

    public IntegerAttributeValue getH() {
        return this.f70249h;
    }

    public String getId() {
        return this.f70250id;
    }

    public IntegerAttributeValue getS() {
        return this.f70251s;
    }

    public boolean isRegisteredIn(List<ColorHSBAttributeValue> list) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(this.f70250id)) {
            for (ColorHSBAttributeValue colorHSBAttributeValue : list) {
                if (colorHSBAttributeValue != null && !TextUtils.isEmpty(colorHSBAttributeValue.getId()) && colorHSBAttributeValue.getId().equals(this.f70250id)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isValid() {
        IntegerAttributeValue integerAttributeValue;
        return (TextUtils.isEmpty(this.f70250id) || (integerAttributeValue = this.f70249h) == null || this.f70251s == null || this.f70248b == null || !integerAttributeValue.isValid() || !this.f70251s.isValid() || !this.f70248b.isValid()) ? false : true;
    }

    public void setB(IntegerAttributeValue integerAttributeValue) {
        this.f70248b = integerAttributeValue;
    }

    public void setH(IntegerAttributeValue integerAttributeValue) {
        this.f70249h = integerAttributeValue;
    }

    public void setId(String str) {
        this.f70250id = str;
    }

    public void setS(IntegerAttributeValue integerAttributeValue) {
        this.f70251s = integerAttributeValue;
    }
}

package com.tplinkra.common.attributes;

import com.tplinkra.common.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ColorHSBAttributeValue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IntegerAttributeValue f72302b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IntegerAttributeValue f72303h;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72304id = Utils.G();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private IntegerAttributeValue f72305s;

    public static final class ColorHSBAttributeValueBuilder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IntegerAttributeValue f72306b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private IntegerAttributeValue f72307h;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72308id;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private IntegerAttributeValue f72309s;

        public static ColorHSBAttributeValueBuilder aColorHSBAttributeValue() {
            return new ColorHSBAttributeValueBuilder();
        }

        public ColorHSBAttributeValueBuilder b(IntegerAttributeValue integerAttributeValue) {
            this.f72306b = integerAttributeValue;
            return this;
        }

        public ColorHSBAttributeValue build() {
            ColorHSBAttributeValue colorHSBAttributeValue = new ColorHSBAttributeValue();
            if (Utils.h0(this.f72308id)) {
                colorHSBAttributeValue.setId(Utils.G());
            } else {
                colorHSBAttributeValue.setId(this.f72308id);
            }
            colorHSBAttributeValue.setH(this.f72307h);
            colorHSBAttributeValue.setS(this.f72309s);
            colorHSBAttributeValue.setB(this.f72306b);
            return colorHSBAttributeValue;
        }

        public ColorHSBAttributeValueBuilder h(IntegerAttributeValue integerAttributeValue) {
            this.f72307h = integerAttributeValue;
            return this;
        }

        public ColorHSBAttributeValueBuilder id(String str) {
            this.f72308id = str;
            return this;
        }

        public ColorHSBAttributeValueBuilder s(IntegerAttributeValue integerAttributeValue) {
            this.f72309s = integerAttributeValue;
            return this;
        }

        private ColorHSBAttributeValueBuilder() {
        }
    }

    public static ColorHSBAttributeValueBuilder builder() {
        return new ColorHSBAttributeValueBuilder();
    }

    public IntegerAttributeValue getB() {
        return this.f72302b;
    }

    public IntegerAttributeValue getH() {
        return this.f72303h;
    }

    public String getId() {
        return this.f72304id;
    }

    public IntegerAttributeValue getS() {
        return this.f72305s;
    }

    public boolean isRegisteredIn(List<ColorHSBAttributeValue> list) {
        if (!Utils.i0(list) && !Utils.h0(this.f72304id)) {
            for (ColorHSBAttributeValue colorHSBAttributeValue : list) {
                if (colorHSBAttributeValue != null && !Utils.h0(colorHSBAttributeValue.getId()) && colorHSBAttributeValue.getId().equals(this.f72304id)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isValid() {
        IntegerAttributeValue integerAttributeValue;
        return (Utils.h0(this.f72304id) || (integerAttributeValue = this.f72303h) == null || this.f72305s == null || this.f72302b == null || !integerAttributeValue.isValid() || !this.f72305s.isValid() || !this.f72302b.isValid()) ? false : true;
    }

    public void setB(IntegerAttributeValue integerAttributeValue) {
        this.f72302b = integerAttributeValue;
    }

    public void setH(IntegerAttributeValue integerAttributeValue) {
        this.f72303h = integerAttributeValue;
    }

    public void setId(String str) {
        this.f72304id = str;
    }

    public void setS(IntegerAttributeValue integerAttributeValue) {
        this.f72305s = integerAttributeValue;
    }
}

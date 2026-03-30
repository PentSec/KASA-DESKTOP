package com.tplink.hellotp.features.device.light;

import ae.e;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.util.h;
import com.tplink.hellotp.util.r;
import java.text.NumberFormat;
import java.text.ParseException;

/* JADX INFO: loaded from: classes3.dex */
public class LightStateButton extends RadioButtonPlus {
    public LightStateButton(Context context) {
        super(context);
    }

    public int getBrightness() {
        String strValueOf = String.valueOf(getText());
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setParseIntegerOnly(true);
        percentInstance.setMaximumIntegerDigits(3);
        percentInstance.setMaximumFractionDigits(2);
        try {
            return Double.valueOf(percentInstance.parse(strValueOf).doubleValue() * 100.0d).intValue();
        } catch (ParseException e11) {
            r.b(e.class.getSimpleName(), Log.getStackTraceString(e11));
            return 100;
        }
    }

    public String getHexColor() {
        return h.e(getDrawableTint().getDefaultColor());
    }

    public LightStateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LightStateButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}

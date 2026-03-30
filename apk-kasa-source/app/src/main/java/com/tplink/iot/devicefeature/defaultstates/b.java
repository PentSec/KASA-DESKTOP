package com.tplink.iot.devicefeature.defaultstates;

import android.content.Context;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: DefaultStatesUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Landroid/content/Context;", "context", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "Lcom/tplink/iot/devicefeature/defaultstates/a;", "helper", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final String a(Context context, DefaultStatesBean defaultStatesBean, a helper) {
        j.h(context, "context");
        j.h(helper, "helper");
        if (defaultStatesBean == null) {
            return "";
        }
        String type = defaultStatesBean.getType();
        DefaultStatesStateBean state = defaultStatesBean.getState();
        int brightness = state != null ? state.getBrightness() : 100;
        if (!helper.a()) {
            if (j.c(type, "custom")) {
                DefaultStatesStateBean state2 = defaultStatesBean.getState();
                String string = context.getString(state2 != null ? state2.isOn() : false ? R.string.common_on : R.string.common_off);
                j.g(string, "{\n                val is…common_off)\n            }");
                return string;
            }
            if (j.c(type, "toggle_states")) {
                String string2 = context.getString(R.string.repower_type_toggle);
                j.g(string2, "{\n                contex…ype_toggle)\n            }");
                return string2;
            }
            String string3 = context.getString(R.string.last_on_state);
            j.g(string3, "{\n                // 默认为…t_on_state)\n            }");
            return string3;
        }
        if (defaultStatesBean.isSupportRepowerType()) {
            return "";
        }
        if (!j.c(type, "custom")) {
            String string4 = context.getString(R.string.last_on_state);
            j.g(string4, "{\n                contex…t_on_state)\n            }");
            return string4;
        }
        StringBuilder sb2 = new StringBuilder();
        p pVar = p.f81172a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{context.getString(R.string.common_custom), String.valueOf(brightness)}, 2));
        j.g(str, "format(format, *args)");
        sb2.append(str);
        sb2.append('%');
        return sb2.toString();
    }
}

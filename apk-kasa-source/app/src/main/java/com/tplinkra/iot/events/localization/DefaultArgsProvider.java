package com.tplinkra.iot.events.localization;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.events.EPath;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iot.events.Message;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultArgsProvider implements LocalizationArgsProvider {
    private List<String> _extractArguments(Locale locale, String str, Message message) {
        Object[] objArrExtractArguments = extractArguments(locale, str, message);
        if (objArrExtractArguments == null || objArrExtractArguments.length == 0) {
            return null;
        }
        String[] strArr = new String[objArrExtractArguments.length];
        int length = objArrExtractArguments.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            strArr[i12] = String.valueOf(objArrExtractArguments[i11]);
            i11++;
            i12++;
        }
        return Arrays.asList(strArr);
    }

    private Object[] extractArguments(Locale locale, String str, Message message) {
        String key = getKey(locale, str + "_args");
        if (Utils.h0(key)) {
            return null;
        }
        List list = (List) Utils.C(key, List.class);
        EPath ePath = new EPath(message);
        Object[] objArr = new Object[list.size()];
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object objEval = ePath.eval((String) it.next());
            if (objEval != null) {
                objArr[i11] = objEval;
                i11++;
            } else {
                objArr[i11] = "";
                i11++;
            }
        }
        return objArr;
    }

    private ResourceBundle getBundle(Locale locale) {
        return ResourceBundle.getBundle("IotEventLocalization", locale);
    }

    private String getDescription(Locale locale, Message message) {
        EventType eventType = message.extractor().getEventType();
        if (eventType == null) {
            return null;
        }
        return getEvaluatedKey(locale, eventType.localizationPrefix() + "_desc", message);
    }

    private String getEvaluatedKey(Locale locale, String str, Message message) {
        String key = getKey(locale, str);
        if (Utils.h0(key)) {
            return null;
        }
        return !key.contains("%") ? key : String.format(key, extractArguments(locale, str, message));
    }

    private String getKey(Locale locale, String str) {
        ResourceBundle bundle = getBundle(locale);
        if (bundle == null || !bundle.containsKey(str)) {
            return null;
        }
        String string = bundle.getString(str);
        if (Utils.h0(string)) {
            return null;
        }
        return string;
    }

    private String getTitle(Locale locale, Message message) {
        EventType eventType = message.extractor().getEventType();
        if (eventType == null) {
            return null;
        }
        return getEvaluatedKey(locale, eventType.localizationPrefix() + "_title", message);
    }

    @Override // com.tplinkra.iot.events.localization.LocalizationArgsProvider
    public String description(Locale locale, Message message) {
        return getDescription(locale, message);
    }

    @Override // com.tplinkra.iot.events.localization.LocalizationArgsProvider
    public List<String> descriptionArgs(String str, Message message) {
        return _extractArguments(Locale.getDefault(), str, message);
    }

    @Override // com.tplinkra.iot.events.localization.LocalizationArgsProvider
    public String title(Locale locale, Message message) {
        return getTitle(locale, message);
    }

    @Override // com.tplinkra.iot.events.localization.LocalizationArgsProvider
    public List<String> titleArgs(String str, Message message) {
        return _extractArguments(Locale.getDefault(), str, message);
    }

    @Override // com.tplinkra.iot.events.localization.LocalizationArgsProvider
    public String description(String str, Message message) {
        return getEvaluatedKey(Locale.getDefault(), str, message);
    }

    @Override // com.tplinkra.iot.events.localization.LocalizationArgsProvider
    public String title(String str, Message message) {
        return getEvaluatedKey(Locale.getDefault(), str, message);
    }
}

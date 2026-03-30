package com.tplinkra.iot.events.localization;

import com.tplinkra.iot.events.Message;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public interface LocalizationArgsProvider {
    String description(String str, Message message);

    String description(Locale locale, Message message);

    List<String> descriptionArgs(String str, Message message);

    String title(String str, Message message);

    String title(Locale locale, Message message);

    List<String> titleArgs(String str, Message message);
}

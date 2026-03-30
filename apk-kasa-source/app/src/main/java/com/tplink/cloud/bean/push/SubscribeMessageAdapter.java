package com.tplink.cloud.bean.push;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.tplink.cloud.bean.push.params.SubscribeItemParams;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SubscribeMessageAdapter extends TypeAdapter<List<SubscribeItemParams>> {
    private static final String SUBSCRIBE_MESSAGE_SEPARATOR = ":";

    @Override // com.google.gson.TypeAdapter
    public List<SubscribeItemParams> read(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            String strNextString = jsonReader.nextString();
            if (strNextString.contains(":")) {
                String[] strArrSplit = strNextString.split(":");
                SubscribeItemParams subscribeItemParams = (SubscribeItemParams) map.get(strArrSplit[0]);
                if (subscribeItemParams == null) {
                    subscribeItemParams = new SubscribeItemParams();
                    subscribeItemParams.setDeviceId(strArrSplit[0]);
                    map.put(strArrSplit[0], subscribeItemParams);
                }
                subscribeItemParams.addMessageType(strArrSplit[1]);
            }
        }
        jsonReader.nextString();
        jsonReader.endArray();
        return new ArrayList(map.values());
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<SubscribeItemParams> list) throws IOException {
        jsonWriter.beginArray();
        for (SubscribeItemParams subscribeItemParams : list) {
            Iterator<String> it = subscribeItemParams.getMessageTypeList().iterator();
            while (it.hasNext()) {
                jsonWriter.value(subscribeItemParams.getDeviceId() + ":" + it.next());
            }
        }
        jsonWriter.endArray();
    }
}

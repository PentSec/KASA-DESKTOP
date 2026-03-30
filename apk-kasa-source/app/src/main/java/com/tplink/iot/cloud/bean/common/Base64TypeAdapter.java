package com.tplink.iot.cloud.bean.common;

import ac0.a;
import ac0.b;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class Base64TypeAdapter extends TypeAdapter<String> {
    @Override // com.google.gson.TypeAdapter
    public String read(JsonReader jsonReader) throws IOException {
        String strNextString = jsonReader.nextString();
        if (b.d(strNextString) || strNextString.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$")) {
            return a.a(strNextString);
        }
        qb0.a.p("Attention!!! illegal base64 string");
        return strNextString;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, String str) throws IOException {
        if (str != null) {
            jsonWriter.value(a.c(str));
        }
    }
}

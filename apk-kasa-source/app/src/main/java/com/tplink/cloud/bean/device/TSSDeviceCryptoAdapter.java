package com.tplink.cloud.bean.device;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.tplink.cloud.bean.device.result.TSSDeviceCryptoResult;
import java.io.IOException;
import pb0.a;

/* JADX INFO: loaded from: classes3.dex */
public class TSSDeviceCryptoAdapter extends TypeAdapter<TSSDeviceCryptoResult> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public TSSDeviceCryptoResult read(JsonReader jsonReader) throws IOException {
        if (jsonReader != null) {
            return (TSSDeviceCryptoResult) a.a().l(jsonReader.nextString(), TSSDeviceCryptoResult.class);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, TSSDeviceCryptoResult tSSDeviceCryptoResult) throws IOException {
        if (tSSDeviceCryptoResult != null) {
            jsonWriter.value(a.a().u(tSSDeviceCryptoResult));
        }
    }
}

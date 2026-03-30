package com.tplink.ata.common;

import android.util.Base64;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ByteArrayBase64TypeAdapter extends TypeAdapter<byte[]> {
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] read(JsonReader jsonReader) throws IOException {
        String strNextString = jsonReader.nextString();
        return (strNextString == null || strNextString.isEmpty()) ? new byte[0] : Base64.decode(strNextString, 2);
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, byte[] bArr) throws IOException {
        if (bArr == null || bArr.length <= 0) {
            jsonWriter.value("");
        } else {
            jsonWriter.value(Base64.encodeToString(bArr, 2));
        }
    }
}

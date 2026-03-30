package al0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

/* JADX INFO: compiled from: GsonResponseBodyConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class c<T> implements f<ResponseBody, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f640b;

    c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f639a = gson;
        this.f640b = typeAdapter;
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader jsonReaderR = this.f639a.r(responseBody.charStream());
        try {
            T t11 = this.f640b.read(jsonReaderR);
            if (jsonReaderR.peek() == JsonToken.END_DOCUMENT) {
                return t11;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}

package al0;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.f;

/* JADX INFO: compiled from: GsonRequestBodyConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class b<T> implements f<T, RequestBody> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final MediaType f635c = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f636d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f638b;

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f637a = gson;
        this.f638b = typeAdapter;
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(T t11) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter jsonWriterS = this.f637a.s(new OutputStreamWriter(buffer.outputStream(), f636d));
        this.f638b.write(jsonWriterS, t11);
        jsonWriterS.close();
        return RequestBody.create(f635c, buffer.readByteString());
    }
}

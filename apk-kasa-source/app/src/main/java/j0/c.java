package j0;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: GifDrawableEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements y.g<GifDrawable> {
    @Override // y.g
    @NonNull
    public EncodeStrategy a(@NonNull y.e eVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // y.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull s<GifDrawable> sVar, @NonNull File file, @NonNull y.e eVar) throws Throwable {
        try {
            r0.a.e(sVar.get().c(), file);
            return true;
        } catch (IOException e11) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e11);
            }
            return false;
        }
    }
}

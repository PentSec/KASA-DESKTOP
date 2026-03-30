package g3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HlsPlaylist.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements b3.b<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f76319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76320c;

    protected d(String baseUri, List<String> tags, boolean hasIndependentSegments) {
        this.f76318a = baseUri;
        this.f76319b = Collections.unmodifiableList(tags);
        this.f76320c = hasIndependentSegments;
    }
}

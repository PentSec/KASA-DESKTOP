package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.g;
import f.c;
import f.l;
import k.b;
import n.f;

/* JADX INFO: loaded from: classes.dex */
public class MergePaths implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MergePathsMode f2417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2418c;

    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i11) {
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z11) {
        this.f2416a = str;
        this.f2417b = mergePathsMode;
        this.f2418c = z11;
    }

    @Override // k.b
    @Nullable
    public c a(g gVar, com.airbnb.lottie.model.layer.a aVar) {
        if (gVar.l()) {
            return new l(this);
        }
        f.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public MergePathsMode b() {
        return this.f2417b;
    }

    public String c() {
        return this.f2416a;
    }

    public boolean d() {
        return this.f2418c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f2417b + '}';
    }
}

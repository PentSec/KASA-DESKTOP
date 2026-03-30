package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SimpleCacheSpan.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends t3.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f6516g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f6517i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f6518k = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private h(String key, long position, long length, long lastTouchTimestamp, @Nullable File file) {
        super(key, position, length, lastTouchTimestamp, file);
    }

    @Nullable
    public static h f(File file, long length, long lastTouchTimestamp, f index) {
        File file2;
        String strK;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File fileL = l(file, index);
            if (fileL == null) {
                return null;
            }
            file2 = fileL;
            name = fileL.getName();
        }
        Matcher matcher = f6518k.matcher(name);
        if (!matcher.matches() || (strK = index.k(Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))))) == null) {
            return null;
        }
        long length2 = length == -1 ? file2.length() : length;
        if (length2 == 0) {
            return null;
        }
        return new h(strK, Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))), length2, lastTouchTimestamp == -9223372036854775807L ? Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(3))) : lastTouchTimestamp, file2);
    }

    @Nullable
    public static h g(File file, long length, f index) {
        return f(file, length, -9223372036854775807L, index);
    }

    public static h h(String key, long position, long length) {
        return new h(key, position, length, -9223372036854775807L, null);
    }

    public static h i(String key, long position) {
        return new h(key, position, -1L, -9223372036854775807L, null);
    }

    public static File k(File cacheDir, int id2, long position, long timestamp) {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append(id2);
        sb2.append(".");
        sb2.append(position);
        sb2.append(".");
        sb2.append(timestamp);
        sb2.append(".v3.exo");
        return new File(cacheDir, sb2.toString());
    }

    @Nullable
    private static File l(File file, f index) {
        String strS0;
        String name = file.getName();
        Matcher matcher = f6517i.matcher(name);
        if (matcher.matches()) {
            strS0 = s0.S0((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
        } else {
            matcher = f6516g.matcher(name);
            strS0 = matcher.matches() ? (String) com.google.android.exoplayer2.util.a.e(matcher.group(1)) : null;
        }
        if (strS0 == null) {
            return null;
        }
        File fileK = k((File) com.google.android.exoplayer2.util.a.i(file.getParentFile()), index.f(strS0), Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))), Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(3))));
        if (file.renameTo(fileK)) {
            return fileK;
        }
        return null;
    }

    public h d(File file, long lastTouchTimestamp) {
        com.google.android.exoplayer2.util.a.g(this.f89882d);
        return new h(this.f89879a, this.f89880b, this.f89881c, lastTouchTimestamp, file);
    }
}

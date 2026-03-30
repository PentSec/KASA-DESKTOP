package k2;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.util.s0;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GaplessInfoHolder.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f80545c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80546a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80547b = -1;

    private boolean b(String data) {
        Matcher matcher = f80545c.matcher(data);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i11 = Integer.parseInt((String) s0.j(matcher.group(1)), 16);
            int i12 = Integer.parseInt((String) s0.j(matcher.group(2)), 16);
            if (i11 <= 0 && i12 <= 0) {
                return false;
            }
            this.f80546a = i11;
            this.f80547b = i12;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f80546a == -1 || this.f80547b == -1) ? false : true;
    }

    public boolean c(Metadata metadata) {
        for (int i11 = 0; i11 < metadata.d(); i11++) {
            Metadata.Entry entryC = metadata.c(i11);
            if (entryC instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryC;
                if ("iTunSMPB".equals(commentFrame.f4937c) && b(commentFrame.f4938d)) {
                    return true;
                }
            } else if (entryC instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryC;
                if ("com.apple.iTunes".equals(internalFrame.f4944b) && "iTunSMPB".equals(internalFrame.f4945c) && b(internalFrame.f4946d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean d(int value) {
        int i11 = value >> 12;
        int i12 = value & 4095;
        if (i11 <= 0 && i12 <= 0) {
            return false;
        }
        this.f80546a = i11;
        this.f80547b = i12;
        return true;
    }
}

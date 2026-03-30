package org.apache.commons.io.filefilter;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class SizeFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 7388077430788600069L;
    private final boolean acceptLarger;
    private final long size;

    public SizeFileFilter(long j11) {
        this(j11, true);
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.c, java.io.FileFilter
    public boolean accept(File file) {
        boolean z11 = file.length() < this.size;
        return this.acceptLarger ? !z11 : z11;
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        return super.toString() + "(" + (this.acceptLarger ? SimpleComparison.GREATER_THAN_EQUAL_TO_OPERATION : SimpleComparison.LESS_THAN_OPERATION) + this.size + ")";
    }

    public SizeFileFilter(long j11, boolean z11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("The size must be non-negative");
        }
        this.size = j11;
        this.acceptLarger = z11;
    }
}

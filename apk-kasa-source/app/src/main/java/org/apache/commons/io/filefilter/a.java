package org.apache.commons.io.filefilter;

import java.io.File;

/* JADX INFO: compiled from: AbstractFileFilter.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements c {
    @Override // org.apache.commons.io.filefilter.c, java.io.FileFilter
    public boolean accept(File file) {
        return accept(file.getParentFile(), file.getName());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // org.apache.commons.io.filefilter.c, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return accept(new File(file, str));
    }
}

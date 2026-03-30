package org.apache.commons.io.filefilter;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class OrFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 5767770777065432721L;
    private final List<c> fileFilters;

    public OrFileFilter() {
        this.fileFilters = new ArrayList();
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.c, java.io.FileFilter
    public boolean accept(File file) {
        Iterator<c> it = this.fileFilters.iterator();
        while (it.hasNext()) {
            if (it.next().accept(file)) {
                return true;
            }
        }
        return false;
    }

    public void addFileFilter(c cVar) {
        this.fileFilters.add(cVar);
    }

    public List<c> getFileFilters() {
        return Collections.unmodifiableList(this.fileFilters);
    }

    public boolean removeFileFilter(c cVar) {
        return this.fileFilters.remove(cVar);
    }

    public void setFileFilters(List<c> list) {
        this.fileFilters.clear();
        this.fileFilters.addAll(list);
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        if (this.fileFilters != null) {
            for (int i11 = 0; i11 < this.fileFilters.size(); i11++) {
                if (i11 > 0) {
                    sb2.append(SSLClient.COMMA);
                }
                c cVar = this.fileFilters.get(i11);
                sb2.append(cVar == null ? "null" : cVar.toString());
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public OrFileFilter(List<c> list) {
        if (list == null) {
            this.fileFilters = new ArrayList();
        } else {
            this.fileFilters = new ArrayList(list);
        }
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.c, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        Iterator<c> it = this.fileFilters.iterator();
        while (it.hasNext()) {
            if (it.next().accept(file, str)) {
                return true;
            }
        }
        return false;
    }

    public OrFileFilter(c cVar, c cVar2) {
        if (cVar != null && cVar2 != null) {
            this.fileFilters = new ArrayList(2);
            addFileFilter(cVar);
            addFileFilter(cVar2);
            return;
        }
        throw new IllegalArgumentException("The filters must not be null");
    }
}

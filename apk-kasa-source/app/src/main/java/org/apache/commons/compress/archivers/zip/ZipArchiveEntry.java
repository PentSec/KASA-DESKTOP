package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: classes8.dex */
public class ZipArchiveEntry extends ZipEntry {

    public enum CommentSource {
        COMMENT,
        UNICODE_EXTRA_FIELD
    }

    public enum NameSource {
        NAME,
        NAME_WITH_EFS_FLAG,
        UNICODE_EXTRA_FIELD
    }
}

package com.tplinkra.common.media;

import com.tplinkra.common.utils.Utils;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class VideoClassification {
    private String classification;

    public static final class Builder {
        private String classification;

        public VideoClassification build() {
            VideoClassification videoClassification = new VideoClassification();
            videoClassification.setClassification(this.classification);
            return videoClassification;
        }

        public Builder classification(String str) {
            this.classification = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Utils.z(this.classification, ((VideoClassification) obj).getClassification());
    }

    public String getClassification() {
        return this.classification;
    }

    public int hashCode() {
        return Objects.hash(this.classification);
    }

    public void setClassification(String str) {
        this.classification = str;
    }
}

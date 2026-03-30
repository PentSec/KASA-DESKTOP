package com.tplinkra.common.eval;

/* JADX INFO: loaded from: classes7.dex */
public class Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResultType f72330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72332c;

    public static final class ResultBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ResultType f72333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72335c;

        public Result a() {
            Result result = new Result();
            ResultType resultType = this.f72333a;
            if (resultType == null) {
                throw new IllegalArgumentException("type is required");
            }
            result.setType(resultType);
            result.setReasonCode(this.f72334b);
            result.setReason(this.f72335c);
            return result;
        }

        public ResultBuilder b(String str) {
            this.f72335c = str;
            return this;
        }

        public ResultBuilder c(Integer num) {
            this.f72334b = String.valueOf(num);
            return this;
        }

        public ResultBuilder d(String str) {
            this.f72334b = str;
            return this;
        }

        public ResultBuilder e(ResultType resultType) {
            this.f72333a = resultType;
            return this;
        }

        private ResultBuilder() {
        }
    }

    public static ResultBuilder a() {
        return new ResultBuilder();
    }

    public String getReason() {
        return this.f72332c;
    }

    public String getReasonCode() {
        return this.f72331b;
    }

    public ResultType getType() {
        return this.f72330a;
    }

    public void setReason(String str) {
        this.f72332c = str;
    }

    public void setReasonCode(String str) {
        this.f72331b = str;
    }

    public void setType(ResultType resultType) {
        this.f72330a = resultType;
    }
}

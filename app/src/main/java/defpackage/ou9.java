package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum ou9 implements ky8 {
    V("UNKNOWN_FORMAT"),
    W("NV16"),
    X("NV21"),
    Y("YV12"),
    Z("YUV_420_888"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("JPEG"),
    a0("BITMAP"),
    /* JADX INFO: Fake field, exist only in values array */
    EF77("CM_SAMPLE_BUFFER_REF"),
    /* JADX INFO: Fake field, exist only in values array */
    EF84("UI_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF93("CV_PIXEL_BUFFER_REF");

    public final int U;

    ou9(String str) {
        this.U = i;
    }

    @Override // defpackage.ky8
    public final int zza() {
        return this.U;
    }
}

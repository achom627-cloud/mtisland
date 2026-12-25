package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum p5a implements ky8 {
    /* JADX INFO: Fake field, exist only in values array */
    EF1("UNRECOGNIZED"),
    V("CODE_128"),
    W("CODE_39"),
    X("CODE_93"),
    Y("CODABAR"),
    Z("DATA_MATRIX"),
    a0("EAN_13"),
    b0("EAN_8"),
    c0("ITF"),
    d0("QR_CODE"),
    e0("UPC_A"),
    f0("UPC_E"),
    g0("PDF417"),
    h0("AZTEC"),
    /* JADX INFO: Fake field, exist only in values array */
    EF152("DATABAR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF167("TEZ_CODE");

    public final int U;

    p5a(String str) {
        this.U = i;
    }

    @Override // defpackage.ky8
    public final int zza() {
        return this.U;
    }
}

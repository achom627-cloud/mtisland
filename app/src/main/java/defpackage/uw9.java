package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum uw9 implements ky8 {
    V("FORMAT_UNKNOWN"),
    W("FORMAT_CODE_128"),
    X("FORMAT_CODE_39"),
    Y("FORMAT_CODE_93"),
    Z("FORMAT_CODABAR"),
    a0("FORMAT_DATA_MATRIX"),
    b0("FORMAT_EAN_13"),
    c0("FORMAT_EAN_8"),
    d0("FORMAT_ITF"),
    e0("FORMAT_QR_CODE"),
    f0("FORMAT_UPC_A"),
    g0("FORMAT_UPC_E"),
    h0("FORMAT_PDF417"),
    i0("FORMAT_AZTEC");

    public final int U;

    uw9(String str) {
        this.U = i;
    }

    @Override // defpackage.ky8
    public final int zza() {
        return this.U;
    }
}

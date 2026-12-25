package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ty8 extends yy8 {
    public final char[] d;

    public ty8(ry8 ry8Var) {
        super(ry8Var, (Character) null);
        this.d = new char[512];
        if (ry8Var.b.length != 16) {
            b66.j();
            throw null;
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr = this.d;
            char[] cArr2 = ry8Var.b;
            cArr[i] = cArr2[i >>> 4];
            cArr[i | 256] = cArr2[i & 15];
        }
    }
}

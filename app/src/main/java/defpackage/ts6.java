package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ts6 extends cg7 {
    public final short c;
    public final short d;

    public ts6(cg7 cg7Var, int i, int i2) {
        super(cg7Var);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // defpackage.cg7
    public final void a(b40 b40Var, byte[] bArr) {
        b40Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

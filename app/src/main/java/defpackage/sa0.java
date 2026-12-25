package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sa0 extends gu5 {
    public static final sa0 c = new sa0(yb0.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        na0 na0Var = (na0) obj;
        na0Var.getClass();
        byte bL = bl1Var.l(this.b, i);
        na0Var.b(na0Var.d() + 1);
        byte[] bArr = na0Var.a;
        int i2 = na0Var.b;
        na0Var.b = i2 + 1;
        bArr[i2] = bL;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        na0 na0Var = new na0();
        na0Var.a = bArr;
        na0Var.b = bArr.length;
        na0Var.b(10);
        return na0Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new byte[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        e27Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            byte b = bArr[i2];
            fu5 fu5Var = this.b;
            fu5Var.getClass();
            e27Var.g(fu5Var, i2);
            e27Var.d(b);
        }
    }
}

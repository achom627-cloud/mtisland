package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk7 extends gu5 {
    public static final hk7 c = new hk7(ik7.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        return ((fk7) obj).U.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        gk7 gk7Var = (gk7) obj;
        gk7Var.getClass();
        byte bS = bl1Var.c(this.b, i).s();
        gk7Var.b(gk7Var.d() + 1);
        byte[] bArr = gk7Var.a;
        int i2 = gk7Var.b;
        gk7Var.b = i2 + 1;
        bArr[i2] = bS;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        byte[] bArr = ((fk7) obj).U;
        gk7 gk7Var = new gk7();
        gk7Var.a = bArr;
        gk7Var.b = bArr.length;
        gk7Var.b(10);
        return gk7Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new fk7(new byte[0]);
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        byte[] bArr = ((fk7) obj).U;
        e27Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.k(this.b, i2).d(bArr[i2]);
        }
    }
}

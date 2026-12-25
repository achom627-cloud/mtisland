package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y94 {
    public static final o94 a = new o94(null, 0, false, 0.0f, new x94(0), 0.0f, false, l69.a(gr2.U), la9.a(), jn1.b(0, 0, 0, 0, 15), 0, kr2.U, 0, 0, 0, vd5.U, 0, 0);

    public static final v94 a(final int i, final int i2, int i3, ra3 ra3Var) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        Object[] objArr = new Object[0];
        e26 e26Var = v94.y;
        boolean zD = ra3Var.d(i) | ra3Var.d(i2);
        Object objO = ra3Var.O();
        if (zD || objO == wk1.a) {
            objO = new x83() { // from class: w94
                @Override // defpackage.x83
                public final Object c() {
                    return new v94(i, i2);
                }
            };
            ra3Var.k0(objO);
        }
        return (v94) iw9.d(objArr, e26Var, (x83) objO, ra3Var, 0);
    }
}

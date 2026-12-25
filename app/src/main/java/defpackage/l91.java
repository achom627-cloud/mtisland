package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l91 extends gu5 {
    public static final l91 c = new l91(r91.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        g91 g91Var = (g91) obj;
        g91Var.getClass();
        char cK = bl1Var.k(this.b, i);
        g91Var.b(g91Var.d() + 1);
        char[] cArr = g91Var.a;
        int i2 = g91Var.b;
        g91Var.b = i2 + 1;
        cArr[i2] = cK;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        g91 g91Var = new g91();
        g91Var.a = cArr;
        g91Var.b = cArr.length;
        g91Var.b(10);
        return g91Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new char[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        e27Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            char c2 = cArr[i2];
            fu5 fu5Var = this.b;
            fu5Var.getClass();
            e27Var.g(fu5Var, i2);
            e27Var.e(c2);
        }
    }
}

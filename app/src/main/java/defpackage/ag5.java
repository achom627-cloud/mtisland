package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag5 implements y74 {
    public final ug5 a;
    public final int b;

    public ag5(ug5 ug5Var, int i) {
        this.a = ug5Var;
        this.b = i;
    }

    @Override // defpackage.y74
    public final int a() {
        return this.a.m();
    }

    @Override // defpackage.y74
    public final int b() {
        ug5 ug5Var = this.a;
        return Math.min(ug5Var.m() - 1, ((wn4) df1.P(ug5Var.l().a)).a + this.b);
    }

    @Override // defpackage.y74
    public final boolean c() {
        return !this.a.l().a.isEmpty();
    }

    @Override // defpackage.y74
    public final int d() {
        int i;
        ug5 ug5Var = this.a;
        if (ug5Var.l().a.size() == 0) {
            return 0;
        }
        int iB = i89.b(ug5Var.l());
        int i2 = ug5Var.l().b + ug5Var.l().c;
        if (i2 != 0 && (i = iB / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.y74
    public final int e() {
        return Math.max(0, this.a.e - this.b);
    }
}

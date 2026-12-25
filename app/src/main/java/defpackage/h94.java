package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h94 implements y74 {
    public final v94 a;

    public h94(v94 v94Var) {
        this.a = v94Var;
    }

    @Override // defpackage.y74
    public final int a() {
        return this.a.j().o;
    }

    @Override // defpackage.y74
    public final int b() {
        return Math.min(a() - 1, ((p94) df1.P(this.a.j().l)).a);
    }

    @Override // defpackage.y74
    public final boolean c() {
        return !this.a.j().l.isEmpty();
    }

    @Override // defpackage.y74
    public final int d() {
        int i;
        v94 v94Var = this.a;
        if (v94Var.j().l.isEmpty()) {
            return 0;
        }
        o94 o94VarJ = v94Var.j();
        int i2 = (int) (o94VarJ.p == vd5.U ? o94VarJ.i() & 4294967295L : o94VarJ.i() >> 32);
        int iG = m9a.g(v94Var.j());
        if (iG != 0 && (i = i2 / iG) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.y74
    public final int e() {
        return Math.max(0, this.a.h());
    }
}

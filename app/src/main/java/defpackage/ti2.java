package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ti2 extends ku4 implements m64 {
    public gb i0;
    public n93 j0;
    public vd5 k0;
    public boolean l0;

    @Override // defpackage.ku4
    public final void Q0() {
        this.l0 = false;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(j);
        boolean z = true;
        if (!vn4Var.v() || !this.l0) {
            ch5 ch5Var = (ch5) this.j0.k(new tx3((((long) tl5VarE.U) << 32) | (((long) tl5VarE.V) & 4294967295L)), new in1(j));
            c92 c92Var = (c92) ch5Var.U;
            Object obj = ch5Var.V;
            gb gbVar = this.i0;
            c92 c92VarG = gbVar.g();
            ji5 ji5Var = (ji5) gbVar.f;
            if (!oz3.d(c92VarG, c92Var)) {
                ((ji5) gbVar.g).setValue(c92Var);
                az4 az4Var = (az4) gbVar.c;
                ez4 ez4Var = az4Var.b;
                ez4 ez4Var2 = az4Var.b;
                boolean zF = ez4Var.f();
                if (zF) {
                    try {
                        cb cbVar = (cb) gbVar.k;
                        float f = gbVar.g().f(obj);
                        if (!Float.isNaN(f)) {
                            cbVar.a(f, 0.0f);
                            ji5Var.setValue(null);
                        }
                        gbVar.o(obj);
                        ((ji5) gbVar.e).setValue(obj);
                        ez4Var2.g(null);
                    } catch (Throwable th) {
                        ez4Var2.g(null);
                        throw th;
                    }
                }
                if (!zF) {
                    ji5Var.setValue(obj);
                }
            }
            this.l0 = true;
        }
        if (!vn4Var.v() && !this.l0) {
            z = false;
        }
        this.l0 = z;
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new ni(16, vn4Var, this, tl5VarE));
    }
}

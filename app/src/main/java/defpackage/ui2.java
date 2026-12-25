package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ui2 extends ku4 implements m64 {
    public fb i0;
    public a0 j0;
    public vd5 k0;
    public boolean l0;

    @Override // defpackage.ku4
    public final void Q0() {
        this.l0 = false;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(j);
        if (!vn4Var.v() || !this.l0) {
            ch5 ch5Var = (ch5) this.j0.k(new tx3((((long) tl5VarE.V) & 4294967295L) | (((long) tl5VarE.U) << 32)), new in1(j));
            fb fbVar = this.i0;
            ll4 ll4Var = (ll4) ch5Var.U;
            Object obj = ch5Var.V;
            if (!oz3.d(fbVar.d(), ll4Var)) {
                fbVar.m.setValue(ll4Var);
                ez4 ez4Var = fbVar.e.b;
                boolean zF = ez4Var.f();
                if (zF) {
                    try {
                        bb bbVar = fbVar.n;
                        float fD = fbVar.d().d(obj);
                        if (!Float.isNaN(fD)) {
                            bb.a(bbVar, fD);
                            fbVar.h(null);
                        }
                        fbVar.g(obj);
                        ez4Var.g(null);
                    } catch (Throwable th) {
                        ez4Var.g(null);
                        throw th;
                    }
                }
                if (!zF) {
                    fbVar.h(obj);
                }
            }
        }
        this.l0 = vn4Var.v() || this.l0;
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new ni(17, vn4Var, this, tl5VarE));
    }
}

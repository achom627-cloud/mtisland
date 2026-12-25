package defpackage;

import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kt7 extends ku4 implements m64 {
    public float i0;
    public int j0;
    public final RuntimeShader k0;
    public final lj l0;
    public final lj m0;
    public dz6 n0;
    public dz6 o0;
    public final y97 p0;

    public kt7(int i, float f) {
        this.i0 = f;
        this.j0 = i;
        vl2.g();
        this.k0 = vl2.b((String) ok7.v.getValue());
        this.l0 = pk4.a(0.0f);
        this.m0 = pk4.a(0.0f);
        this.p0 = new y97(9, this);
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        if (this.h0) {
            X0();
            dz6 dz6Var = this.n0;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.n0 = t7a.e(L0(), null, null, new jt7(this, null, 0), 3);
        }
    }

    public final void X0() {
        if (this.h0) {
            dz6 dz6Var = this.o0;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.o0 = t7a.e(L0(), null, null, new jt7(this, null, 1), 3);
        }
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        nn4Var.getClass();
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new yj7(10, tl5VarE, this));
    }
}

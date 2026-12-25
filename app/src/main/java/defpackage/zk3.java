package defpackage;

import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zk3 extends ku4 implements m64 {
    public float i0;
    public final RuntimeShader j0;
    public final lj k0;
    public dz6 l0;
    public final ip1 m0;

    public zk3(float f) {
        this.i0 = f;
        vl2.g();
        this.j0 = vl2.b((String) ok7.h.getValue());
        this.k0 = pk4.a(0.0f);
        this.m0 = new ip1(20, this);
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        if (this.h0) {
            dz6 dz6Var = this.l0;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.l0 = t7a.e(L0(), null, null, new yk3(this, null, 0), 3);
        }
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        nn4Var.getClass();
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new s61(25, tl5VarE, this));
    }
}

package defpackage;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zi4 extends zg5 {
    public ui4 l0;
    public final ji5 Z = a5a.k(null);
    public final fi5 a0 = new fi5(0.0f);
    public final ji5 b0 = a5a.k(false);
    public final ji5 c0 = a5a.k(false);
    public final ji5 d0 = a5a.k(false);
    public final ji5 e0 = a5a.k(k36.U);
    public final ji5 f0 = a5a.k(false);
    public final ji5 g0 = a5a.k(null);
    public final ji5 h0 = a5a.k(true);
    public final ji5 i0 = a5a.k(null);
    public final ji5 j0 = a5a.k(hu.U);
    public final ji5 k0 = a5a.k(false);
    public final ti4 m0 = new ti4();
    public final Matrix n0 = new Matrix();

    @Override // defpackage.zg5
    public final long i() {
        ji4 ji4Var = (ji4) this.Z.getValue();
        if (ji4Var == null) {
            return 9205357640488583168L;
        }
        return e4a.b(ji4Var.k.width(), ji4Var.k.height());
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        lj2Var.getClass();
        ji4 ji4Var = (ji4) this.Z.getValue();
        if (ji4Var == null) {
            return;
        }
        am0 am0VarQ = lj2Var.J().q();
        long jB = e4a.b(ji4Var.k.width(), ji4Var.k.height());
        long jA = m6a.a(ln4.i(ht6.e(lj2Var.d())), ln4.i(ht6.b(lj2Var.d())));
        Matrix matrix = this.n0;
        matrix.reset();
        matrix.preScale(((int) (jA >> 32)) / ht6.e(jB), ((int) (jA & 4294967295L)) / ht6.b(jB));
        boolean zBooleanValue = ((Boolean) this.d0.getValue()).booleanValue();
        ti4 ti4Var = this.m0;
        HashSet hashSet = (HashSet) ti4Var.b0.U;
        wi4 wi4Var = wi4.U;
        boolean zAdd = zBooleanValue ? hashSet.add(wi4Var) : hashSet.remove(wi4Var);
        if (ti4Var.U != null && zAdd) {
            ti4Var.c();
        }
        ti4Var.k0 = (k36) this.e0.getValue();
        ti4Var.d();
        ti4Var.A0 = (hu) this.j0.getValue();
        ti4Var.n(ji4Var);
        Map map = (Map) this.i0.getValue();
        if (map != ti4Var.a0) {
            ti4Var.a0 = map;
            ti4Var.invalidateSelf();
        }
        ji5 ji5Var = this.g0;
        ui4 ui4Var = (ui4) ji5Var.getValue();
        ui4 ui4Var2 = this.l0;
        if (ui4Var != ui4Var2) {
            if (ui4Var2 != null) {
                ui4Var2.b(ti4Var);
            }
            ui4 ui4Var3 = (ui4) ji5Var.getValue();
            if (ui4Var3 != null) {
                ui4Var3.a(ti4Var);
            }
            this.l0 = (ui4) ji5Var.getValue();
        }
        boolean zBooleanValue2 = ((Boolean) this.b0.getValue()).booleanValue();
        if (ti4Var.g0 != zBooleanValue2) {
            ti4Var.g0 = zBooleanValue2;
            jl1 jl1Var = ti4Var.e0;
            if (jl1Var != null) {
                jl1Var.p(zBooleanValue2);
            }
        }
        ti4Var.h0 = ((Boolean) this.c0.getValue()).booleanValue();
        ti4Var.c0 = ((Boolean) this.f0.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) this.h0.getValue()).booleanValue();
        if (zBooleanValue3 != ti4Var.d0) {
            ti4Var.d0 = zBooleanValue3;
            jl1 jl1Var2 = ti4Var.e0;
            if (jl1Var2 != null) {
                jl1Var2.K = zBooleanValue3;
            }
            ti4Var.invalidateSelf();
        }
        boolean zBooleanValue4 = ((Boolean) this.k0.getValue()).booleanValue();
        if (zBooleanValue4 != ti4Var.j0) {
            ti4Var.j0 = zBooleanValue4;
            ti4Var.invalidateSelf();
        }
        ti4Var.p(this.a0.i());
        ti4Var.setBounds(0, 0, ji4Var.k.width(), ji4Var.k.height());
        ti4Var.f(zb.a(am0VarQ), matrix);
    }
}

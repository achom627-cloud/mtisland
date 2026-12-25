package defpackage;

import android.graphics.RuntimeShader;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wd3 extends ku4 implements m64 {
    public final RuntimeShader i0;
    public final lj j0;
    public dz6 k0;
    public final ip1 l0;

    public wd3() {
        RuntimeShader runtimeShaderB;
        try {
            vl2.g();
            runtimeShaderB = vl2.b((String) ok7.j.getValue());
        } catch (Exception e) {
            Log.e("GlitterModifier", "Failed to compile AGSL Shader", e);
            runtimeShaderB = null;
        }
        this.i0 = runtimeShaderB;
        this.j0 = pk4.a(0.0f);
        this.l0 = new ip1(14, this);
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        if (this.h0) {
            dz6 dz6Var = this.k0;
            rp1 rp1Var = null;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.k0 = t7a.e(L0(), null, null, new r3(this, rp1Var, 24), 3);
        }
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        nn4Var.getClass();
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new s61(22, this, tl5VarE));
    }
}

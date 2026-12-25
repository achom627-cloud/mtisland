package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c74 implements n37 {
    public d64 U = d64.V;
    public float V;
    public float W;
    public final /* synthetic */ i74 X;

    public c74(i74 i74Var) {
        this.X = i74Var;
    }

    @Override // defpackage.n37
    public final List M(n93 n93Var, Object obj) {
        i74 i74Var = this.X;
        i74Var.h();
        u64 u64Var = i74Var.U;
        q64 q64Var = u64Var.A0.d;
        q64 q64Var2 = q64.W;
        q64 q64Var3 = q64.U;
        if (q64Var != q64Var3 && q64Var != q64Var2 && q64Var != q64.V && q64Var != q64.X) {
            vv3.b("subcompose can only be used inside the measure or layout blocks");
        }
        hy4 hy4Var = i74Var.a0;
        Object objG = hy4Var.g(obj);
        if (objG == null) {
            objG = (u64) i74Var.d0.k(obj);
            if (objG != null) {
                if (i74Var.i0 <= 0) {
                    vv3.b("Check failed.");
                }
                i74Var.i0--;
            } else {
                objG = i74Var.n(obj);
                if (objG == null) {
                    int i = i74Var.X;
                    u64 u64Var2 = new u64(2);
                    u64Var.k0 = true;
                    u64Var.B(i, u64Var2);
                    u64Var.k0 = false;
                    objG = u64Var2;
                }
            }
            hy4Var.m(obj, objG);
        }
        u64 u64Var3 = (u64) objG;
        if (df1.I(i74Var.X, u64Var.o()) != u64Var3) {
            int iL = ((ty4) ((wx4) u64Var.o()).V).l(u64Var3);
            if (iL < i74Var.X) {
                vv3.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = i74Var.X;
            if (i2 != iL) {
                i74Var.j(iL, i2);
            }
        }
        i74Var.X++;
        i74Var.m(u64Var3, obj, false, n93Var);
        return (q64Var == q64Var3 || q64Var == q64Var2) ? u64Var3.m() : u64Var3.l();
    }

    @Override // defpackage.vn4
    public final un4 U(int i, int i2, Map map, z83 z83Var, z83 z83Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            vv3.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new b74(i, i2, map, z83Var, this, this.X, z83Var2);
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.V;
    }

    @Override // defpackage.fz3
    public final d64 getLayoutDirection() {
        return this.U;
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.W;
    }

    @Override // defpackage.fz3
    public final boolean v() {
        q64 q64Var = this.X.U.A0.d;
        return q64Var == q64.X || q64Var == q64.V;
    }
}

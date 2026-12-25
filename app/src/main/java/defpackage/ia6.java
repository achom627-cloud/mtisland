package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia6 implements ha6 {
    public static final e26 Y = new e26(4, new r05(10), new sn5(24));
    public final Map U;
    public final hy4 V;
    public ka6 W;
    public final wv5 X;

    public ia6(Map map) {
        this.U = map;
        long[] jArr = rb6.a;
        this.V = new hy4();
        this.X = new wv5(13, this);
    }

    @Override // defpackage.ha6
    public final void b(Object obj, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(533563200);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(this) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ra3Var.d0(obj);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                wv5 wv5Var = this.X;
                if (!((Boolean) wv5Var.n(obj)).booleanValue()) {
                    b66.m("Type of the key ", obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.");
                    return;
                }
                Map map = (Map) this.U.get(obj);
                i07 i07Var = ma6.a;
                na6 na6Var = new na6(new la6(map, wv5Var));
                ra3Var.k0(na6Var);
                objO = na6Var;
            }
            na6 na6Var2 = (na6) objO;
            e39.b(new gx5[]{ma6.a.a(na6Var2), hf4.a.a(na6Var2)}, ij1Var, ra3Var, (i2 & 112) | 8);
            boolean zH = ra3Var.h(this) | ra3Var.h(obj) | ra3Var.h(na6Var2);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new u45(i3, this, obj, na6Var2);
                ra3Var.k0(objO2);
            }
            f79.a(mm7.a, (z83) objO2, ra3Var);
            if (ra3Var.y && ra3Var.G.i == ra3Var.z) {
                ra3Var.z = -1;
                ra3Var.y = false;
            }
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 17, this, obj, ij1Var);
        }
    }

    @Override // defpackage.ha6
    public final void c(Object obj) {
        if (this.V.k(obj) == null) {
            this.U.remove(obj);
        }
    }
}

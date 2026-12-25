package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t21 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ m85 V;

    public /* synthetic */ t21(m85 m85Var, int i) {
        this.U = i;
        this.V = m85Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        int i2 = 3;
        boolean z = true;
        boolean z2 = false;
        rp1 rp1Var = null;
        m85 m85Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                xq7.I(m85Var, new j85(m85Var, z, rp1Var, 4));
                break;
            case 1:
                m85Var.l.setValue(Boolean.valueOf(!m85Var.f()));
                break;
            case 2:
                xq7.I(m85Var, new g85(m85Var, (rp1) null, 2));
                break;
            case 3:
                xq7.I(m85Var, new hn3(m85Var, new rt0(), rp1Var, 20));
                break;
            case 4:
                xq7.I(m85Var, new g85(m85Var, (rp1) null, 2));
                break;
            case 5:
                xq7.I(m85Var, new g85(m85Var, (rp1) null, 3));
                break;
            case 6:
                List list = td2.b;
                m85Var.e(new jl7(td2.c(rh3.d0)));
                break;
            case 7:
                m85Var.l.setValue(Boolean.valueOf(!m85Var.f()));
                break;
            case 8:
                List list2 = td2.b;
                m85Var.e(new jl7(td2.c(rh3.e0)));
                break;
            case 9:
                xq7.I(m85Var, new g85(m85Var, (rp1) null, 0));
                break;
            case 10:
                m85Var.l.setValue(Boolean.valueOf(!m85Var.f()));
                break;
            case 11:
                m85Var.g.e();
                break;
            case 12:
                m85 m85Var2 = this.V;
                rp1 rp1Var2 = null;
                xq7.I(m85Var2, new i85(m85Var2, 3000L, null, 0));
                xq7.I(m85Var2, new hn3(m85Var2, j21.U, rp1Var2, 26));
                xq7.I(m85Var2, new j85(m85Var2, null == true ? 1 : 0, rp1Var2, i2));
                xq7.I(m85Var2, new j85(m85Var2, z, rp1Var2, 5));
                break;
            case 13:
                xq7.I(m85Var, new j85(m85Var, z2, rp1Var, null == true ? 1 : 0));
                break;
            case 14:
                m85Var.g.f();
                break;
            case 15:
                m85Var.e(new jl7("notification_apps"));
                break;
            default:
                m85Var.j.setValue(0);
                break;
        }
        return mm7Var;
    }
}

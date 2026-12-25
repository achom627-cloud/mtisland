package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xo0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ z83 W;

    public /* synthetic */ xo0(z83 z83Var, boolean z) {
        this.U = 4;
        this.V = z;
        this.W = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                paa.f(z, z83Var, (ra3) obj, hv9.j(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                h79.a(z, z83Var, (ra3) obj, hv9.j(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                p09.c(z, z83Var, (ra3) obj, hv9.j(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                m4a.a(z, z83Var, (ra3) obj, hv9.j(1));
                break;
            case 4:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_sun_scaled);
                        r67 r67Var = r67.V;
                        objO = qz8.l(new p67(numValueOf, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var, null, null, null, 502));
                        ra3Var.k0(objO);
                    }
                    List list = (List) objO;
                    lu4 lu4VarE = nt6.e(nt6.n(ze9.l(iu4.b, 16.0f, 0.0f, 24.0f, 0.0f), 80.0f), 40.0f);
                    i07 i07Var = jn4.a;
                    ra4 ra4Var = new ra4(new ef1(((hn4) ra3Var.j(i07Var)).a.b), new ef1(((hn4) ra3Var.j(i07Var)).a.q), new ef1(((hn4) ra3Var.j(i07Var)).a.a), new ef1(((hn4) ra3Var.j(i07Var)).a.H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
                    boolean zF = ra3Var.f(z83Var);
                    Object objO2 = ra3Var.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new xd4(20, z83Var);
                        ra3Var.k0(objO2);
                    }
                    gt9.b(lu4VarE, list, this.V ? 1 : 0, ra4Var, false, false, false, (z83) objO2, ra3Var, 0, 112);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                nz3.a(z, z83Var, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xo0(int i, int i2, z83 z83Var, boolean z) {
        this.U = i2;
        this.V = z;
        this.W = z83Var;
    }
}

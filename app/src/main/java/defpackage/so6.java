package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so6 implements r93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;

    public /* synthetic */ so6(int i, List list) {
        this.U = i;
        this.V = list;
    }

    @Override // defpackage.r93
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        long j;
        long j2;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        List list = this.V;
        switch (i) {
            case 0:
                s70 s70Var = (s70) obj;
                int iIntValue = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                lu4 lu4Var = (lu4) obj4;
                ra3 ra3Var = (ra3) obj5;
                int iIntValue2 = ((Integer) obj6).intValue();
                b30 b30Var = ro3.Z;
                s70Var.getClass();
                lu4Var.getClass();
                int i2 = (iIntValue2 & 6) == 0 ? (ra3Var.f(s70Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= ra3Var.g(zBooleanValue) ? 256 : 128;
                }
                if ((iIntValue2 & 3072) == 0) {
                    i2 |= ra3Var.f(lu4Var) ? 2048 : 1024;
                }
                if (!ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
                    ra3Var.U();
                } else {
                    er3 er3Var = (er3) list.get(iIntValue);
                    if (zBooleanValue) {
                        ra3Var.a0(-1741663788);
                        j = ((hn4) ra3Var.j(jn4.a)).a.a;
                    } else {
                        ra3Var.a0(-1741662538);
                        j = ((hn4) ra3Var.j(jn4.a)).a.f;
                    }
                    ra3Var.p(false);
                    long j3 = j;
                    if (er3Var != er3.U) {
                        ra3Var.a0(1843465243);
                        bu1 bu1VarB = wd5.b(er3Var, ra3Var, 0);
                        int i3 = st6.a;
                        lu4 lu4VarI = nt6.i(lu4Var, 48.0f);
                        Object objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ri6(10);
                            ra3Var.k0(objO);
                        }
                        o70.a(s70Var.a(r48.d(j89.b(lu4VarI, (z83) objO), j3, bu1VarB), b30Var), ra3Var, 0);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1843107038);
                        uq3.a(no8.e(R.drawable.ic_effect2_default, ra3Var, 6), null, s70Var.a(lu4Var, b30Var), j3, ra3Var, 48, 0);
                        ra3Var.p(false);
                    }
                }
                break;
            default:
                s70 s70Var2 = (s70) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                lu4 lu4Var2 = (lu4) obj4;
                ra3 ra3Var2 = (ra3) obj5;
                int iIntValue4 = ((Integer) obj6).intValue();
                s70Var2.getClass();
                lu4Var2.getClass();
                int i4 = (iIntValue4 & 6) == 0 ? (ra3Var2.f(s70Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i4 |= ra3Var2.d(iIntValue3) ? 32 : 16;
                }
                if ((iIntValue4 & 384) == 0) {
                    i4 |= ra3Var2.g(zBooleanValue2) ? 256 : 128;
                }
                if ((iIntValue4 & 3072) == 0) {
                    i4 |= ra3Var2.f(lu4Var2) ? 2048 : 1024;
                }
                if (!ra3Var2.R(i4 & 1, (i4 & 9363) != 9362)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarA = s70Var2.a(lu4Var2, ro3.Z);
                    kt3 kt3VarE = no8.e(((dh6) list.get(iIntValue3)).b, ra3Var2, 6);
                    if (zBooleanValue2) {
                        ra3Var2.a0(1795596481);
                        j2 = ((hn4) ra3Var2.j(jn4.a)).a.a;
                    } else {
                        ra3Var2.a0(1795597731);
                        j2 = ((hn4) ra3Var2.j(jn4.a)).a.q;
                    }
                    ra3Var2.p(false);
                    uq3.a(kt3VarE, null, lu4VarA, j2, ra3Var2, 48, 0);
                }
                break;
        }
        return mm7Var;
    }
}

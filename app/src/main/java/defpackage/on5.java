package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class on5 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ on5(int i, Object obj, Object obj2, qz6 qz6Var, qz6 qz6Var2, Object obj3, int i2) {
        this.U = i2;
        this.V = i;
        this.W = obj;
        this.X = obj2;
        this.Y = qz6Var;
        this.Z = qz6Var2;
        this.a0 = obj3;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.a0;
        qz6 qz6Var = this.Z;
        qz6 qz6Var2 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                yp5 yp5Var = (yp5) obj6;
                tm5 tm5Var = (tm5) obj5;
                z83 z83Var = (z83) obj4;
                k21 k21Var = (k21) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                k21Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarE = bd9.e(nt6.q(iu4Var, 3), 8.0f, 0.0f, 2);
                    long j = ((ef1) qz6Var2.getValue()).a;
                    long j2 = ((ef1) qz6Var.getValue()).a;
                    g77 g77Var = k21.h1;
                    lg9.g(lu4VarE, this.V, k21Var, yp5Var, tm5Var, j, j2, z83Var, ra3Var, ((iIntValue << 6) & 896) | 33286);
                }
                break;
            case 1:
                yp5 yp5Var2 = (yp5) obj6;
                tm5 tm5Var2 = (tm5) obj5;
                z83 z83Var2 = (z83) obj4;
                k21 k21Var2 = (k21) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                k21Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var2.f(k21Var2) : ra3Var2.h(k21Var2) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarQ = nt6.q(iu4Var, 3);
                    long j3 = ((ef1) qz6Var2.getValue()).a;
                    long j4 = ((ef1) qz6Var.getValue()).a;
                    g77 g77Var2 = k21.h1;
                    lg9.g(lu4VarQ, this.V, k21Var2, yp5Var2, tm5Var2, j3, j4, z83Var2, ra3Var2, ((iIntValue2 << 6) & 896) | 33286);
                }
                break;
            default:
                dt7 dt7Var = (dt7) obj6;
                oy4 oy4Var = (oy4) obj5;
                oy4 oy4Var2 = (oy4) qz6Var2;
                oy4 oy4Var3 = (oy4) qz6Var;
                oy4 oy4Var4 = (oy4) obj4;
                s70 s70Var = (s70) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var3.f(s70Var) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var3.U();
                } else {
                    int size = ((List) oy4Var2.getValue()).size();
                    Object objO = ra3Var3.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        objO = new rh(oy4Var3, 20);
                        ra3Var3.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    int i2 = this.V;
                    boolean zD = ra3Var3.d(i2) | ra3Var3.h(dt7Var);
                    Object objO2 = ra3Var3.O();
                    if (zD || objO2 == lo8Var) {
                        objO2 = new oo2(i2, oy4Var4, dt7Var, 0);
                        ra3Var3.k0(objO2);
                    }
                    x83 x83Var2 = (x83) objO2;
                    boolean zF = ra3Var3.f(oy4Var);
                    Object objO3 = ra3Var3.O();
                    if (zF || objO3 == lo8Var) {
                        objO3 = new rh(oy4Var, 21);
                        ra3Var3.k0(objO3);
                    }
                    j2a.a(s70Var, i2, size, x83Var, x83Var2, R.string.dynamic_cards_edit_selected, (x83) objO3, p6a.c(R.string.player_mini_templates_title, ra3Var3), ra3Var3, (iIntValue3 & 14) | 3072, 0);
                }
                break;
        }
        return mm7Var;
    }
}

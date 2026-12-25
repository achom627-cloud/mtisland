package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z91 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ k21 W;

    public /* synthetic */ z91(k21 k21Var, boolean z, int i) {
        this.U = 3;
        this.W = k21Var;
        this.V = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    xz2 xz2Var = nt6.c;
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new gg1(2);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new gg1(2);
                        ra3Var.k0(objO2);
                    }
                    g77 g77Var = k21.h1;
                    g58.a(xz2Var, 20.0f, this.V, this.W, x83Var, (x83) objO2, ra3Var, 225286);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarK = ze9.k(nt6.c, 20.0f, 0.0f, 2);
                    l25 l25VarD = cs4.d(ra3Var2);
                    g77 g77Var2 = k21.h1;
                    n39.a(lu4VarK, this.V, this.W, l25VarD, ra3Var2, 512);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    String strC = p6a.c(R.string.test_progress_title, ra3Var3);
                    String strC2 = p6a.c(R.string.test_progress_description, ra3Var3);
                    String strC3 = p6a.c(R.string.test_progress_button_1, ra3Var3);
                    String strC4 = p6a.c(R.string.test_progress_button_2, ra3Var3);
                    Object objO3 = ra3Var3.O();
                    if (objO3 == lo8Var) {
                        mw5 mw5Var = new mw5(null, null, 0, strC, strC2, null, null, null, null, null, 0.6f, false, 0L, null, qz8.l(new a75(strC3, null, null), new a75(strC4, null, null)), 194511);
                        ra3Var3.k0(mw5Var);
                        objO3 = mw5Var;
                    }
                    mw5 mw5Var2 = (mw5) objO3;
                    Object objO4 = ra3Var3.O();
                    if (objO4 == lo8Var) {
                        objO4 = new g1(8);
                        ra3Var3.k0(objO4);
                    }
                    z83 z83Var = (z83) objO4;
                    Object objO5 = ra3Var3.O();
                    if (objO5 == lo8Var) {
                        objO5 = new gg1(2);
                        ra3Var3.k0(objO5);
                    }
                    x83 x83Var2 = (x83) objO5;
                    g77 g77Var3 = k21.h1;
                    qi9.a(this.V, this.W, mw5Var2, 20.0f, 20.0f, z83Var, x83Var2, ra3Var3, 1797696);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ti9.b(this.W, this.V, (ra3) obj, hv9.j(9));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ z91(boolean z, k21 k21Var, int i) {
        this.U = i;
        this.V = z;
        this.W = k21Var;
    }
}

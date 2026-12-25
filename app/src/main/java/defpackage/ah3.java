package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah3 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    public /* synthetic */ ah3(String str, int i) {
        this.U = 1;
        this.V = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    uq3.a(no8.e(R.drawable.ic_mode_0, ra3Var, 6), this.V, null, 0L, ra3Var, 0, 12);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                oaa.b(this.V, (ra3) obj, hv9.j(1));
                break;
            case 2:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    ln4.b(this.V, null, null, null, "transcribeLanguage", null, t29.f, ra3Var2, 1597440, 46);
                }
                break;
            default:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    nc7.b(this.V, null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var3, 0, 0, 262142);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ah3(String str, int i, byte b) {
        this.U = i;
        this.V = str;
    }
}

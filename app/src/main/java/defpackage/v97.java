package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v97 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ v97(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                long j = ((ef1) obj).a;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    wd1.e0.m((Drawable) obj4, ra3Var, 48);
                }
                break;
            case 1:
                long j2 = ((ef1) obj).a;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    wd1.e0.m((Drawable) obj4, ra3Var2, 48);
                }
                break;
            default:
                long j3 = ((ef1) obj).a;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var3.e(j3) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var3.U();
                } else {
                    ta2.b(((w97) obj4).c, (iIntValue3 << 3) & 112, j3, ra3Var3);
                }
                break;
        }
        return mm7Var;
    }
}

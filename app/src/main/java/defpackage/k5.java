package defpackage;

import android.graphics.Bitmap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k5 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ zf W;
    public final /* synthetic */ r5 X;
    public final /* synthetic */ q05 Y;
    public final /* synthetic */ int Z;

    public k5(List list, qz6 qz6Var, zf zfVar, r5 r5Var, q05 q05Var, int i) {
        this.U = list;
        this.V = qz6Var;
        this.W = zfVar;
        this.X = r5Var;
        this.Y = q05Var;
        this.Z = i;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        sq1 sq1Var;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        int i2 = 0;
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            oq3 oq3Var = (oq3) this.U.get(iIntValue);
            ra3Var.a0(597521453);
            boolean zF = ra3Var.f(oq3Var);
            Object objO = ra3Var.O();
            int i3 = this.Z;
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new ye(oq3Var.b(i3));
                ra3Var.k0(objO);
            }
            ye yeVar = (ye) objO;
            boolean zF2 = ra3Var.f(oq3Var);
            Object objO2 = ra3Var.O();
            if (zF2 || objO2 == lo8Var) {
                Bitmap bitmapC = oq3Var.c(i3);
                objO2 = bitmapC != null ? new ye(bitmapC) : null;
                ra3Var.k0(objO2);
            }
            ye yeVar2 = (ye) objO2;
            qz6 qz6Var = this.V;
            if (iIntValue == 0 && ((List) qz6Var.getValue()).size() == 1) {
                sq1Var = sq1.Y;
            } else if (iIntValue == 0) {
                sq1Var = sq1.V;
            } else {
                sq1Var = iIntValue == ((List) qz6Var.getValue()).size() - 1 ? sq1.X : sq1.W;
            }
            sq1 sq1Var2 = sq1Var;
            lu4 lu4VarM = ze9.m(iu4.b, 0.0f, (sq1Var2 == sq1.W || sq1Var2 == sq1.X) ? 2.0f : 0.0f, 0.0f, 0.0f, 13);
            String str = oq3Var.a;
            String str2 = oq3Var.b;
            r5 r5Var = this.X;
            boolean zH = ra3Var.h(r5Var) | ra3Var.h(oq3Var);
            q05 q05Var = this.Y;
            boolean zH2 = zH | ra3Var.h(q05Var);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == lo8Var) {
                objO3 = new h5(i2, r5Var, oq3Var, q05Var);
                ra3Var.k0(objO3);
            }
            zz9.b(lu4VarM, yeVar, yeVar2, str, str2, this.W, sq1Var2, (x83) objO3, ra3Var, 0);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}

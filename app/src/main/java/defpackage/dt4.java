package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dt4 extends ku4 implements kl1, m64 {
    public LinkedHashMap i0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        float f = ((ch2) d39.b(this, ty3.c)).U;
        if (f < 0.0f) {
            f = 0.0f;
        }
        tl5 tl5VarE = nn4Var.e(j);
        boolean z = this.h0 && !Float.isNaN(f) && ch2.a(f, 0.0f) > 0;
        int iW = !Float.isNaN(f) ? vn4Var.W(f) : 0;
        int iMax = tl5VarE.U;
        if (z) {
            iMax = Math.max(iMax, iW);
        }
        int iMax2 = tl5VarE.V;
        if (z) {
            iMax2 = Math.max(iMax2, iW);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.i0;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.i0 = linkedHashMap;
            }
            at7 at7Var = ty3.b;
            int iRound = Math.round((iW - tl5VarE.U) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(at7Var, Integer.valueOf(iRound));
            dl3 dl3Var = ty3.a;
            int iRound2 = Math.round((iW - tl5VarE.V) / 2.0f);
            linkedHashMap.put(dl3Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.i0;
        if (map == null) {
            map = lr2.U;
        }
        return vn4Var.p0(iMax, iMax2, map, new pk3(iMax, iMax2, tl5VarE));
    }
}

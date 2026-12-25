package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pj1 implements t93 {
    @Override // defpackage.t93
    public final Object d(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, ra3 ra3Var, Integer num) {
        int i;
        String str = (String) obj;
        boolean zBooleanValue = bool.booleanValue();
        lp1 lp1Var = (lp1) obj2;
        o93 o93Var = (o93) obj3;
        x83 x83Var = (x83) obj4;
        int iIntValue = num.intValue();
        int i2 = iIntValue & 6;
        iu4 iu4Var = iu4.b;
        if (i2 == 0) {
            i = (ra3Var.f(iu4Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= ra3Var.f(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= ra3Var.g(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= ra3Var.f(lp1Var) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i |= ra3Var.h(o93Var) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i |= ra3Var.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i & 1, (599187 & i) != 599186)) {
            op1.c(str, zBooleanValue, lp1Var, iu4Var, o93Var, x83Var, ra3Var, (i & 458752) | ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i));
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}

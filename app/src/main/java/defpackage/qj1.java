package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qj1 implements q93 {
    public final /* synthetic */ int U;

    public /* synthetic */ qj1(int i) {
        this.U = i;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ca7 ca7Var = (ca7) obj;
                q97 q97Var = (q97) obj2;
                x83 x83Var = (x83) obj3;
                ra3 ra3Var = (ra3) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                int i2 = (iIntValue & 6) == 0 ? iIntValue | ((iIntValue & 8) == 0 ? ra3Var.f(ca7Var) : ra3Var.h(ca7Var) ? 4 : 2) : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= (iIntValue & 64) == 0 ? ra3Var.f(q97Var) : ra3Var.h(q97Var) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i2 |= ra3Var.h(x83Var) ? 256 : 128;
                }
                if (!ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
                    ra3Var.U();
                } else {
                    ta2.c(ca7Var, q97Var, x83Var, ra3Var, i2 & 1022);
                }
                break;
            case 1:
                ca7 ca7Var2 = (ca7) obj;
                q97 q97Var2 = (q97) obj2;
                x83 x83Var2 = (x83) obj3;
                ra3 ra3Var2 = (ra3) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? ra3Var2.f(ca7Var2) : ra3Var2.h(ca7Var2) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i3 |= (iIntValue2 & 64) == 0 ? ra3Var2.f(q97Var2) : ra3Var2.h(q97Var2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i3 |= ra3Var2.h(x83Var2) ? 256 : 128;
                }
                if (!ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
                    ra3Var2.U();
                } else {
                    ta2.c(ca7Var2, q97Var2, x83Var2, ra3Var2, i3 & 1022);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ad7 ad7Var = (ad7) obj5;
                String string = ((CharSequence) obj4).subSequence(ad7.f(ad7Var.a), ad7.e(ad7Var.a)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return mm7Var;
    }
}

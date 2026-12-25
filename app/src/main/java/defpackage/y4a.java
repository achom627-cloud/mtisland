package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y4a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Collection collection, rp1 rp1Var) {
        zx zxVar;
        Iterator it;
        int i;
        if (rp1Var instanceof zx) {
            zxVar = (zx) rp1Var;
            int i2 = zxVar.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zxVar.a0 = i2 - Integer.MIN_VALUE;
            } else {
                zxVar = new zx(rp1Var);
            }
        } else {
            zxVar = new zx(rp1Var);
        }
        Object obj = zxVar.Z;
        int i3 = zxVar.a0;
        if (i3 == 0) {
            fy9.e(obj);
            it = collection.iterator();
            i = 0;
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = zxVar.Y;
            it = zxVar.X;
            fy9.e(obj);
        }
        while (it.hasNext()) {
            t04 t04Var = (t04) it.next();
            zxVar.X = it;
            zxVar.Y = i;
            zxVar.a0 = 1;
            Object objS0 = t04Var.s0(zxVar);
            hr1 hr1Var = hr1.U;
            if (objS0 == hr1Var) {
                return hr1Var;
            }
        }
        return mm7.a;
    }

    public static final int c(String str, int i) {
        char cCharAt = str.charAt(i);
        return (cCharAt << 7) + str.charAt(i + 1);
    }

    public abstract void a();
}

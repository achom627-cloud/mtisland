package defpackage;

import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ef implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ ef(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        Object value;
        Object value2;
        Object objB;
        Object objE;
        a23 a23Var;
        switch (this.U) {
            case 0:
                fw3 fw3Var = (fw3) this.V;
                if (Build.VERSION.SDK_INT >= 34) {
                    fw3Var.m().startStylusHandwriting((View) fw3Var.V);
                }
                return mm7.a;
            case 1:
                y31 y31Var = (y31) obj;
                u10 u10Var = (u10) this.V;
                if (y31Var.a.c == x31.W) {
                    u10Var.b.b(y31Var.b);
                }
                tz6 tz6Var = u10Var.j;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, y31.a(y31Var)));
                tz6 tz6Var2 = u10Var.k;
                do {
                    value2 = tz6Var2.getValue();
                } while (!tz6Var2.j(value2, n31.a((n31) value2, false, false, false, 0, 0, null, 30718)));
                return mm7.a;
            case 2:
                Object objH = ((lj) this.V).h(rp1Var, new Float(ny.a.a(((dy) obj).c)));
                return objH == hr1.U ? objH : mm7.a;
            case 3:
                qk0 qk0Var = (qk0) obj;
                kf0 kf0Var = (kf0) this.V;
                tz6 tz6Var3 = kf0Var.Z;
                mm7 mm7Var = mm7.a;
                if (qk0Var instanceof mk0) {
                    tz6Var3.b(qk0Var, rp1Var);
                    return mm7Var;
                }
                if (!(qk0Var instanceof ok0)) {
                    return ((qk0Var instanceof nk0) && (objB = kf0Var.b0.b(mm7Var, rp1Var)) == hr1.U) ? objB : mm7Var;
                }
                tz6Var3.b(qk0Var, rp1Var);
                return mm7Var;
            case 4:
                ((fi5) this.V).k(((Number) obj).floatValue());
                return mm7.a;
            case 5:
                ((Number) obj).intValue();
                z83 z83Var = (z83) this.V;
                if (z83Var != null) {
                    z83Var.n(et7.b0);
                }
                return mm7.a;
            case 6:
                ((qx0) this.V).n = ((Boolean) obj).booleanValue();
                return mm7.a;
            case 7:
                p61.e((p61) this.V);
                return mm7.a;
            case 8:
                mm7 mm7Var2 = mm7.a;
                nz1 nz1Var = (nz1) this.V;
                return ((nz1Var.a0.b() instanceof b03) || (objE = nz1.e(nz1Var, true, rp1Var)) != hr1.U) ? mm7Var2 : objE;
            case 9:
                if (rp1Var instanceof a23) {
                    a23Var = (a23) rp1Var;
                    int i = a23Var.Z;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        a23Var.Z = i - Integer.MIN_VALUE;
                    } else {
                        a23Var = new a23(this, rp1Var);
                    }
                } else {
                    a23Var = new a23(this, rp1Var);
                }
                Object obj2 = a23Var.X;
                hr1 hr1Var = hr1.U;
                int i2 = a23Var.Z;
                if (i2 == 0) {
                    fy9.e(obj2);
                    cv5 cv5Var = (cv5) this.V;
                    if (obj == null) {
                        obj = xc9.a;
                    }
                    a23Var.Z = 1;
                    if (cv5Var.Z.b(a23Var, obj) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj2);
                }
                return mm7.a;
            case 10:
                ((zu4) this.V).W.k(((Number) obj).floatValue());
                return mm7.a;
            case 11:
                zj0 zj0Var = (zj0) obj;
                cv7 cv7Var = (cv7) this.V;
                synchronized (cv7Var.e) {
                    try {
                        if (zj0Var instanceof ek0) {
                            xu7 xu7Var = new xu7((tb) ((ek0) zj0Var).a);
                            cv7Var.g = xu7Var;
                            cv7Var.b(new ek0(xu7Var));
                        } else {
                            cv7Var.b(zj0Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return mm7.a;
            case 12:
                ry6 ry6Var = (ry6) obj;
                if (ry6Var instanceof oy6) {
                    String string = r27.Z(((oy6) ry6Var).a).toString();
                    String str = string.length() > 0 ? string : null;
                    if (str != null) {
                        ((ArrayList) this.V).add(str);
                    }
                } else if (ry6Var instanceof ny6) {
                    throw new IllegalStateException(((ny6) ry6Var).toString());
                }
                return mm7.a;
            default:
                List list = (List) obj;
                tz6 tz6Var4 = ((rx7) this.V).m;
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ch5((sx7) it.next(), Boolean.FALSE));
                }
                tz6Var4.getClass();
                tz6Var4.l(null, arrayList);
                return mm7.a;
        }
    }
}

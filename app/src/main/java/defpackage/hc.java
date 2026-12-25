package defpackage;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hc implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j26 V;

    public /* synthetic */ hc(int i, j26 j26Var) {
        this.U = i;
        this.V = j26Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        boolean z = true;
        mm7 mm7Var = mm7.a;
        j26 j26Var = this.V;
        switch (i) {
            case 0:
                j26Var.U = (b53) obj;
                return Boolean.TRUE;
            case 1:
                String str = (String) obj;
                str.getClass();
                ((oy4) j26Var.U).setValue(str);
                return mm7Var;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                ((oy4) j26Var.U).setValue(str2);
                return mm7Var;
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                ((oy4) j26Var.U).setValue(str3);
                return mm7Var;
            case 4:
                rb3 rb3Var = (rb3) obj;
                if (oz3.d(rb3Var.z0(), "waiting")) {
                    j26Var.U = rb3Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                ((oy4) j26Var.U).setValue(str4);
                return mm7Var;
            case 6:
                String str5 = (String) obj;
                str5.getClass();
                ((oy4) j26Var.U).setValue(str5);
                return mm7Var;
            case 7:
                String str6 = (String) obj;
                str6.getClass();
                ((oy4) j26Var.U).setValue(str6);
                return mm7Var;
            case 8:
                nl3 nl3Var = (nl3) obj;
                Object obj2 = j26Var.U;
                if (obj2 == null && nl3Var.k0) {
                    j26Var.U = nl3Var;
                } else if (obj2 != null) {
                    nl3Var.getClass();
                }
                return Boolean.TRUE;
            case 9:
                String str7 = (String) obj;
                str7.getClass();
                Object obj3 = j26Var.U;
                if (obj3 != null && ((Bundle) obj3).containsKey(str7)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 10:
                Object obj4 = (oi7) obj;
                if (((ku4) obj4).U.h0) {
                    j26Var.U = obj4;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                j26Var.U = us6.a((us6) j26Var.U, (a75) obj);
                return mm7Var;
            default:
                oi7 oi7Var = (oi7) obj;
                oi7Var.getClass();
                w84 w84Var = ((qi7) oi7Var).i0;
                List listM = (List) j26Var.U;
                if (listM != null) {
                    listM.add(w84Var);
                } else {
                    listM = qz8.m(w84Var);
                }
                j26Var.U = listM;
                return ni7.V;
        }
    }
}

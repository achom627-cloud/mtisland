package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ak4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q05 V;

    public /* synthetic */ ak4(q05 q05Var, int i) {
        this.U = i;
        this.V = q05Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i;
        int i2 = this.U;
        boolean z = false;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.V;
        switch (i2) {
            case 0:
                xq7.S(q05Var, "events");
                return mm7Var;
            case 1:
                xq7.S(q05Var, "dynamic_cards");
                return mm7Var;
            case 2:
                xq7.S(q05Var, "gestures");
                return mm7Var;
            case 3:
                xq7.S(q05Var, "notifications");
                return mm7Var;
            case 4:
                xq7.S(q05Var, "notes_tab");
                return mm7Var;
            case 5:
                xq7.T(q05Var, "gestures", false);
                return mm7Var;
            case 6:
                xq7.V(q05Var);
                return mm7Var;
            case 7:
                gy gyVar = q05Var.f;
                if (q05Var.g) {
                    rs rsVar = q05Var.b.f;
                    if (rsVar == null || !rsVar.isEmpty()) {
                        Iterator it = rsVar.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((uz4) it.next()).V instanceof m05) && (i = i + 1) < 0) {
                                qz8.p();
                                throw null;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z = true;
                    }
                }
                gyVar.f(z);
                return mm7Var;
            case 8:
                xq7.U(q05Var);
                return mm7Var;
            case 9:
                List list = td2.b;
                xq7.S(q05Var, td2.c(rh3.g0));
                return mm7Var;
            case 10:
                xq7.U(q05Var);
                return mm7Var;
            case 11:
                q05Var.d();
                return mm7Var;
            case 12:
                xq7.V(q05Var);
                return mm7Var;
            case 13:
                xq7.V(q05Var);
                return mm7Var;
            case 14:
                q05Var.b("main_menu", new in(q05Var, 2));
                return mm7Var;
            case 15:
                xq7.V(q05Var);
                return mm7Var;
            case 16:
                xq7.V(q05Var);
                return mm7Var;
            case 17:
                xq7.V(q05Var);
                return mm7Var;
            case 18:
                xq7.V(q05Var);
                return mm7Var;
            case 19:
                xq7.V(q05Var);
                return mm7Var;
            case 20:
                xq7.V(q05Var);
                return mm7Var;
            case 21:
                xq7.U(q05Var);
                return mm7Var;
            case 22:
                xq7.U(q05Var);
                return mm7Var;
            case 23:
                xq7.U(q05Var);
                return mm7Var;
            case 24:
                q05Var.d();
                return mm7Var;
            case 25:
                xq7.U(q05Var);
                return mm7Var;
            case 26:
                xq7.U(q05Var);
                return mm7Var;
            default:
                xq7.U(q05Var);
                return mm7Var;
        }
    }
}

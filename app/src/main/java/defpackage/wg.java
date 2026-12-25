package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ wg(x83 x83Var, boolean z, ye yeVar, o40 o40Var) {
        this.U = 0;
        this.W = x83Var;
        this.V = z;
        this.X = yeVar;
        this.Y = o40Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Y;
        Object obj3 = this.W;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                ye yeVar = (ye) obj4;
                o40 o40Var = (o40) obj2;
                w64 w64Var = (w64) obj;
                w64Var.a();
                cm0 cm0Var = w64Var.U;
                if (((Boolean) ((x83) obj3).c()).booleanValue()) {
                    if (z) {
                        long jD0 = cm0Var.d0();
                        ic1 ic1Var = cm0Var.V;
                        long jY = ic1Var.y();
                        ic1Var.q().m();
                        try {
                            ((i36) ic1Var.V).S(-1.0f, 1.0f, jD0);
                            lj2.D0(w64Var, yeVar, 0L, 0.0f, o40Var, 0, 46);
                        } finally {
                            uq1.r(ic1Var, jY);
                        }
                    } else {
                        lj2.D0(w64Var, yeVar, 0L, 0.0f, o40Var, 0, 46);
                    }
                }
                return mm7Var;
            case 1:
                oy4 oy4Var = (oy4) obj3;
                ArrayList arrayList = (ArrayList) obj4;
                List list = (List) obj2;
                sl5 sl5Var = (sl5) obj;
                sl5Var.U = true;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((p94) arrayList.get(i2)).n(sl5Var, z);
                }
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ((p94) list.get(i3)).n(sl5Var, z);
                }
                sl5Var.U = false;
                oy4Var.getValue();
                return mm7Var;
            case 2:
                return new cu4((du4) obj, (dc2) obj3, (z83) obj4, (yl) obj2, this.V);
            default:
                return new sq6((Set) obj4, (x83) obj3, (tq6) obj, (z83) obj2, this.V);
        }
    }

    public /* synthetic */ wg(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
        this.V = z;
    }

    public /* synthetic */ wg(Set set, x83 x83Var, x83 x83Var2, z83 z83Var, boolean z) {
        this.U = 3;
        this.X = set;
        this.W = x83Var;
        this.Y = z83Var;
        this.V = z;
    }
}

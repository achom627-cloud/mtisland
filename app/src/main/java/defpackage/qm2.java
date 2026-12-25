package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qm2 implements on1 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ qm2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.on1
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((on1) this.b).getClass();
                ((on1) this.b).accept(obj);
                return;
            case 1:
                a63 a63Var = (a63) obj;
                if (a63Var == null) {
                    a63Var = new a63(-3);
                }
                ((fw3) this.b).x(a63Var);
                return;
            case 2:
                a63 a63Var2 = (a63) obj;
                synchronized (b63.c) {
                    try {
                        rs6 rs6Var = b63.d;
                        ArrayList arrayList = (ArrayList) rs6Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        rs6Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((on1) arrayList.get(i)).accept(a63Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 3:
                z30 z30Var = (z30) obj;
                ArrayList arrayList2 = new ArrayList();
                new ArrayList();
                q30 q30Var = (q30) this.b;
                z30Var.getClass();
                wl0 wl0Var = q30Var.U;
                if (wl0Var.w() instanceof p45) {
                    if (z30Var.a == 0) {
                        wl0Var.j(arrayList2);
                        return;
                    } else {
                        wl0Var.j(new g66(new k30(kq5.n("Query failed: ", z30Var.a))));
                        return;
                    }
                }
                return;
            default:
                ((m30) this.b).a((z30) obj);
                return;
        }
    }

    public /* synthetic */ qm2() {
        this.a = 0;
    }
}

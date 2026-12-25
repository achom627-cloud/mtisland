package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rg0 extends qg0 {
    public final /* synthetic */ int a;
    public final Object b;

    public rg0(List list) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qg0 qg0Var = (qg0) it.next();
            if (!(qg0Var instanceof sg0)) {
                ((ArrayList) this.b).add(qg0Var);
            }
        }
    }

    @Override // defpackage.qg0
    public void a(int i) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((qg0) obj).a(i);
                }
                break;
        }
    }

    @Override // defpackage.qg0
    public final void b(int i, wg0 wg0Var) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((qg0) obj).b(i, wg0Var);
                }
                return;
            case 1:
                gr4 gr4Var = (gr4) this.b;
                synchronized (gr4Var.U) {
                    try {
                        if (gr4Var.Y) {
                            return;
                        }
                        gr4Var.c0.put(wg0Var.c(), new xg0(wg0Var));
                        gr4Var.i();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                zu7 zu7Var = (zu7) ((WeakReference) this.b).get();
                if (zu7Var != null) {
                    Iterator it = zu7Var.U.iterator();
                    while (it.hasNext()) {
                        jm6 jm6Var = ((to7) it.next()).o;
                        Iterator it2 = jm6Var.g.d.iterator();
                        while (it2.hasNext()) {
                            ((qg0) it2.next()).b(i, new jj4(wg0Var, jm6Var.g.e, -1L));
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.qg0
    public void c(int i, lo8 lo8Var) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((qg0) obj).c(i, lo8Var);
                }
                break;
        }
    }

    @Override // defpackage.qg0
    public void d(int i, int i2) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((qg0) obj).d(i, i2);
                }
                break;
        }
    }

    @Override // defpackage.qg0
    public void e(int i) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((qg0) obj).e(i);
                }
                break;
        }
    }

    public rg0(zu7 zu7Var) {
        this.a = 2;
        this.b = new WeakReference(zu7Var);
    }

    public rg0(gr4 gr4Var) {
        this.a = 1;
        this.b = gr4Var;
    }
}

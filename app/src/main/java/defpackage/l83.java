package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l83 {
    public static final nu i;
    public final long a;
    public final long b;
    public final long c;
    public final i83 d;
    public final pd4 e;
    public final ou f;
    public final lu g;
    public final CopyOnWriteArrayList h;

    static {
        nu nuVar = new nu();
        nuVar.a = 0L;
        i = nuVar;
    }

    public l83(z46 z46Var, long j, long j2, Set set) {
        Object next;
        z46Var.getClass();
        set.getClass();
        this.a = j;
        this.b = j2;
        nu nuVar = i;
        nuVar.getClass();
        this.c = nu.b.incrementAndGet(nuVar);
        this.d = new i83(this);
        pd4 pd4VarG = qz8.g();
        Iterator it = z46Var.U().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i2 = ((u17) it.next()).a;
            Iterator it2 = set.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((sk0) next).a != i2);
            sk0 sk0Var = (sk0) next;
            if (sk0Var != null) {
                ArrayList arrayList = sk0Var.b;
                lu luVarB = f4a.b(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    pd4VarG.add(new j83(this, i2, ((s17) arrayList.get(i3)).a, luVarB));
                }
            }
        }
        pd4 pd4VarF = qz8.f(pd4VarG);
        this.e = pd4VarF;
        this.f = f4a.c(k83.U);
        ArrayList arrayList2 = new ArrayList(ye1.r(pd4VarF, 10));
        ListIterator listIterator = pd4VarF.listIterator(0);
        while (true) {
            hk3 hk3Var = (hk3) listIterator;
            if (!hk3Var.hasNext()) {
                this.g = f4a.b(df1.m0(df1.q0(arrayList2)).size());
                this.h = new CopyOnWriteArrayList();
                return;
            }
            arrayList2.add(new u17(((j83) hk3Var.next()).c));
        }
    }

    public final String toString() {
        return "Frame-" + ((Object) ("FrameId(value=" + this.c + ')')) + '(' + this.a + '@' + this.b + ')';
    }
}

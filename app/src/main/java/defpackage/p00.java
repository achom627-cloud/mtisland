package defpackage;

import android.graphics.RenderEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p00 implements uj, p27 {
    public final /* synthetic */ int a;
    public Object b;

    public p00(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new HashMap();
                break;
            case 3:
                lx4 lx4Var = kx3.a;
                this.b = new lx4();
                break;
            case 4:
                this.b = new xi4();
                break;
            case 5:
                break;
            case 6:
                this.b = new Object();
                break;
            case 7:
                z51 z51Var = new z51();
                z51Var.U = z51.c0;
                z51Var.V = z51.d0;
                z51Var.X = z51.e0;
                this.b = z51Var;
                break;
            case 8:
                this.b = a5a.k(Boolean.FALSE);
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    public abstract z83 A(il6 il6Var);

    public abstract void B(q81 q81Var);

    public abstract void C(Object obj);

    public abstract void D(fi7 fi7Var);

    public abstract void E();

    public void F(String str) {
        str.getClass();
    }

    public void G(String str) {
        str.getClass();
    }

    @Override // defpackage.p27
    public Set a() {
        Set setEntrySet = ((Map) this.b).entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    @Override // defpackage.p27
    public List b(String str) {
        str.getClass();
        return (List) ((Map) this.b).get(str);
    }

    @Override // defpackage.p27
    public boolean c() {
        return true;
    }

    @Override // defpackage.p27
    public void clear() {
        ((Map) this.b).clear();
    }

    @Override // defpackage.p27
    public boolean contains(String str) {
        str.getClass();
        return ((Map) this.b).containsKey(str);
    }

    @Override // defpackage.p27
    public void d(String str, List list) {
        str.getClass();
        list.getClass();
        List listQ = q(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            G((String) it.next());
        }
        df1.w(listQ, list);
    }

    @Override // defpackage.uj
    public List f() {
        return (List) this.b;
    }

    @Override // defpackage.uj
    public boolean g() {
        List list = (List) this.b;
        return list.isEmpty() || (list.size() == 1 && ((l44) list.get(0)).c());
    }

    public void h(String str, String str2) {
        str.getClass();
        str2.getClass();
        G(str2);
        q(str).add(str2);
    }

    public void i(o27 o27Var) {
        o27Var.getClass();
        o27Var.d(new aw4(18, this));
    }

    @Override // defpackage.p27
    public boolean isEmpty() {
        return ((Map) this.b).isEmpty();
    }

    public boolean j(int i, ta3 ta3Var, Object obj) {
        ArrayList arrayList = ta3Var.a;
        if (arrayList == null) {
            k(i, ta3Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof ma3)) {
                if (!(obj2 instanceof ta3)) {
                    ev2.i(obj2, "Unexpected child source info ");
                    break;
                }
                if (j(i, (ta3) obj2, obj)) {
                    k(0, ta3Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                k(0, ta3Var, obj2);
                return true;
            }
        }
        return false;
    }

    public void k(int i, ta3 ta3Var, Object obj) {
        ((ArrayList) this.b).add(new ok1(i, null, null));
    }

    public abstract void l(il6 il6Var);

    public abstract void m();

    public abstract Object n(Object obj);

    @Override // defpackage.p27
    public Set names() {
        return ((Map) this.b).keySet();
    }

    public abstract RenderEffect o();

    public abstract void p();

    public List q(String str) {
        Map map = (Map) this.b;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        F(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public Object r(Object obj) {
        HashMap map = (HashMap) this.b;
        synchronized (map) {
            try {
                if (map.containsKey(obj)) {
                    return map.get(obj);
                }
                Object objN = n(obj);
                map.put(obj, objN);
                return objN;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String s(String str) {
        List listB = b(str);
        if (listB != null) {
            return (String) df1.H(listB);
        }
        return null;
    }

    public abstract o84 t(int i, int i2, int i3, long j);

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public abstract Object u();

    public List v(n84 n84Var, int i, long j) {
        lx4 lx4Var = (lx4) this.b;
        List list = (List) lx4Var.b(i);
        if (list != null) {
            return list;
        }
        List listA = n84Var.a(i);
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((nn4) listA.get(i2)).e(j));
        }
        lx4Var.i(i, arrayList);
        return arrayList;
    }

    public abstract Object w();

    public abstract Object x(xi4 xi4Var);

    public Object y(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        xi4 xi4Var = (xi4) this.b;
        xi4Var.a = f;
        xi4Var.b = f2;
        xi4Var.c = obj;
        xi4Var.d = obj2;
        xi4Var.e = f3;
        xi4Var.f = f4;
        xi4Var.g = f5;
        return x(xi4Var);
    }

    public void z(int i, Object obj, ta3 ta3Var, Object obj2) {
        if (oz3.d(obj, wk1.a)) {
            k(i, ta3Var, null);
        }
    }

    public p00(List list) {
        this.a = 0;
        this.b = list;
    }
}

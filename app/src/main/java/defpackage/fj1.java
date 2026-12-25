package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fj1 extends jy9 {
    public final zt2 e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final AtomicReference f = new AtomicReference();

    public fj1(ArrayList arrayList, ArrayList arrayList2) {
        zt2 zt2Var = new zt2();
        new HashMap();
        zt2Var.a = new ArrayDeque();
        this.e = zt2Var;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(ki1.b(zt2Var, zt2.class, q37.class, by5.class));
        int i = 0;
        arrayList3.add(ki1.b(this, fj1.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ki1 ki1Var = (ki1) obj;
            if (ki1Var != null) {
                arrayList3.add(ki1Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((jx5) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(componentRegistrar.a());
                        it.remove();
                    }
                } catch (a04 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.b.isEmpty()) {
                d89.b(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.b.keySet());
                arrayList6.addAll(arrayList3);
                d89.b(arrayList6);
            }
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                final ki1 ki1Var2 = (ki1) obj3;
                this.b.put(ki1Var2, new n74(new jx5(this, ki1Var2) { // from class: dj1
                    public final fj1 a;
                    public final ki1 b;

                    {
                        this.a = this;
                        this.b = ki1Var2;
                    }

                    @Override // defpackage.jx5
                    public final Object get() {
                        ki1 ki1Var3 = this.b;
                        return ki1Var3.d.j(new d66(ki1Var3, this.a));
                    }
                }));
            }
            arrayList5.addAll(i(arrayList3));
            arrayList5.addAll(j());
            h();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj4 = arrayList5.get(i);
            i++;
            ((Runnable) obj4).run();
        }
        Boolean bool = (Boolean) this.f.get();
        if (bool != null) {
            g(this.b, bool.booleanValue());
        }
    }

    @Override // defpackage.jy9
    public final synchronized jx5 d(Class cls) {
        return (jx5) this.c.get(cls);
    }

    @Override // defpackage.jy9
    public final synchronized jx5 f(Class cls) {
        ba4 ba4Var = (ba4) this.d.get(cls);
        if (ba4Var != null) {
            return ba4Var;
        }
        return ej1.b;
    }

    public final void g(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            ki1 ki1Var = (ki1) entry.getKey();
            ki1Var.getClass();
        }
        zt2 zt2Var = this.e;
        synchronized (zt2Var) {
            try {
                arrayDeque = zt2Var.a;
                if (arrayDeque != null) {
                    zt2Var.a = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw uq1.h(it);
            }
        }
    }

    public final void h() {
        for (ki1 ki1Var : this.b.keySet()) {
            for (hc2 hc2Var : ki1Var.b) {
                if (hc2Var.b == 2 && !this.d.containsKey(hc2Var.a)) {
                    HashMap map = this.d;
                    Class cls = hc2Var.a;
                    Set set = Collections.EMPTY_SET;
                    ba4 ba4Var = new ba4();
                    ba4Var.b = null;
                    ba4Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    ba4Var.a.addAll(set);
                    map.put(cls, ba4Var);
                } else if (this.c.containsKey(hc2Var.a)) {
                    continue;
                } else {
                    int i = hc2Var.b;
                    if (i == 1) {
                        throw new ic2("Unsatisfied dependency for component " + ki1Var + ": " + hc2Var.a);
                    }
                    if (i != 2) {
                        HashMap map2 = this.c;
                        Class cls2 = hc2Var.a;
                        sv4 sv4Var = sv4.Z;
                        ej1 ej1Var = ej1.c;
                        qd5 qd5Var = new qd5();
                        qd5Var.a = sv4Var;
                        qd5Var.b = ej1Var;
                        map2.put(cls2, qd5Var);
                    }
                }
            }
        }
    }

    public final ArrayList i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ki1 ki1Var = (ki1) obj;
            if (ki1Var.c == 0) {
                jx5 jx5Var = (jx5) this.b.get(ki1Var);
                for (Class cls : ki1Var.a) {
                    HashMap map = this.c;
                    if (map.containsKey(cls)) {
                        arrayList2.add(new ju8(2, (qd5) ((jx5) map.get(cls)), jx5Var));
                    } else {
                        map.put(cls, jx5Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList j() {
        HashMap map = this.d;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.b.entrySet()) {
            ki1 ki1Var = (ki1) entry.getKey();
            if (ki1Var.c != 0) {
                jx5 jx5Var = (jx5) entry.getValue();
                for (Class cls : ki1Var.a) {
                    if (!map2.containsKey(cls)) {
                        map2.put(cls, new HashSet());
                    }
                    ((Set) map2.get(cls)).add(jx5Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                ba4 ba4Var = (ba4) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ca3(3, ba4Var, (jx5) it.next()));
                }
            } else {
                Class cls2 = (Class) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                ba4 ba4Var2 = new ba4();
                ba4Var2.b = null;
                ba4Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                ba4Var2.a.addAll(set);
                map.put(cls2, ba4Var2);
            }
        }
        return arrayList;
    }
}

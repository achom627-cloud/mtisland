package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uj0 implements zy3 {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();
    public final HashSet c = new HashSet();
    public le4 d;
    public ie0 e;
    public gb f;

    @Override // defpackage.zy3
    public final void a(List list) {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.f.i(str));
            }
            synchronized (this.a) {
                try {
                    HashSet hashSet2 = new HashSet(this.b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((oi0) this.b.get((String) it.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList2 = (ArrayList) list;
                    int size = arrayList2.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        String str2 = (String) obj;
                        if (this.b.containsKey(str2)) {
                            linkedHashMap.put(str2, (oi0) this.b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (oi0) map.get(str2));
                        }
                    }
                    this.b.clear();
                    this.b.putAll(linkedHashMap);
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        oi0 oi0Var = (oi0) obj2;
                        if (oi0Var != null) {
                            oi0Var.j();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (xk0 e) {
            throw new yk0("Failed to create CameraInternal", e);
        }
    }

    public final oi0 b(String str) {
        oi0 oi0Var;
        synchronized (this.a) {
            try {
                oi0Var = (oi0) this.b.get(str);
                if (oi0Var == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oi0Var;
    }

    public final LinkedHashSet c() {
        LinkedHashSet linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet(this.b.values());
        }
        return linkedHashSet;
    }

    public final void d(gb gbVar) {
        this.f = gbVar;
        synchronized (this.a) {
            try {
                for (String str : gbVar.h()) {
                    cba.b("CameraRepository", "Added camera: " + str);
                    oi0 oi0Var = (oi0) this.b.put(str, gbVar.i(str));
                    if (oi0Var != null) {
                        oi0Var.a();
                    }
                }
            } catch (xk0 e) {
                throw new nv3(e);
            }
        }
    }
}

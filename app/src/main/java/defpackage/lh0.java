package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lh0 implements zy3 {
    public final oh0 a;
    public final Object b;
    public uj0 c;
    public final ArrayList d;
    public int e;
    public boolean f;

    public lh0(cj0 cj0Var, oh0 oh0Var) {
        oh0Var.getClass();
        this.a = oh0Var;
        this.b = new Object();
        this.d = new ArrayList();
    }

    @Override // defpackage.zy3
    public final void a(List list) throws yk0 {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Set<Set> setC = oh0.c(this.a);
            if (setC == null) {
                setC = qr2.U;
            }
            for (Set set : setC) {
                Set set2 = set;
                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ii0) it.next()).a);
                }
                Set setR0 = df1.r0(arrayList);
                if (list.containsAll(setR0)) {
                    List listM0 = df1.m0(set);
                    if (listM0.size() >= 2) {
                        String str = ((ii0) listM0.get(0)).a;
                        String str2 = ((ii0) listM0.get(1)).a;
                        try {
                            if (u9a.e(this.a, str) && u9a.e(this.a, str2)) {
                                linkedHashSet.add(set);
                                if (!linkedHashMap.containsKey(str)) {
                                    linkedHashMap.put(str, new ArrayList());
                                }
                                Object obj = linkedHashMap.get(str);
                                obj.getClass();
                                ((List) obj).add(str2);
                                if (!linkedHashMap.containsKey(str2)) {
                                    linkedHashMap.put(str2, new ArrayList());
                                }
                                Object obj2 = linkedHashMap.get(str2);
                                obj2.getClass();
                                ((List) obj2).add(str);
                            }
                        } catch (nv3 e) {
                            if (cba.f("CXCP", 5)) {
                                Log.w("CXCP", "Skipping incompatible concurrent pair: " + set + " due to " + e.getMessage());
                            }
                        }
                    }
                } else if (cba.f("CXCP", 5)) {
                    Log.w("CXCP", "Failed to retrieve concurrent camera: " + setR0 + " from " + list);
                }
            }
            synchronized (this.b) {
            }
        } catch (Exception e2) {
            throw new yk0("Failed to retrieve concurrent camera id info for camera-pipe.", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kr2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [lh0] */
    public final void b(uj0 uj0Var) throws yk0 {
        ?? arrayList;
        uj0Var.getClass();
        synchronized (this.b) {
            this.c = uj0Var;
        }
        ArrayList arrayListA = oh0.a(this.a);
        if (arrayListA != null) {
            arrayList = new ArrayList(ye1.r(arrayListA, 10));
            int size = arrayListA.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                arrayList.add(((ii0) obj).a);
            }
        } else {
            arrayList = kr2.U;
        }
        a(arrayList);
    }
}

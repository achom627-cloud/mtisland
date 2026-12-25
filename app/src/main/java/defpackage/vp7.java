package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vp7 {
    public final uo7 a;
    public final bk0 b;
    public final qg3 c;
    public final uo7 d;
    public final g77 e;
    public final g77 f;

    public vp7(uo7 uo7Var, bk0 bk0Var, qg3 qg3Var, uo7 uo7Var2) {
        this.a = uo7Var;
        this.b = bk0Var;
        this.c = qg3Var;
        this.d = uo7Var2;
        final int i = 0;
        this.e = new g77(new x83(this) { // from class: up7
            public final /* synthetic */ vp7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                vp7 vp7Var = this.V;
                switch (i2) {
                    case 0:
                        return (ci0) vp7Var.a.get();
                    default:
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((Map) vp7Var.d.get()).entrySet()) {
                            rk0 rk0Var = (rk0) entry.getKey();
                            db2 db2Var = (db2) entry.getValue();
                            t17 t17Var = vp7Var.a().W;
                            t17Var.getClass();
                            rk0Var.getClass();
                            sk0 sk0Var = (sk0) t17Var.V.get(rk0Var);
                            if (sk0Var != null) {
                                linkedHashMap.put(db2Var, new u17(sk0Var.a));
                            }
                        }
                        return xl4.j(linkedHashMap);
                }
            }
        });
        final int i2 = 1;
        this.f = new g77(new x83(this) { // from class: up7
            public final /* synthetic */ vp7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                vp7 vp7Var = this.V;
                switch (i3) {
                    case 0:
                        return (ci0) vp7Var.a.get();
                    default:
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((Map) vp7Var.d.get()).entrySet()) {
                            rk0 rk0Var = (rk0) entry.getKey();
                            db2 db2Var = (db2) entry.getValue();
                            t17 t17Var = vp7Var.a().W;
                            t17Var.getClass();
                            rk0Var.getClass();
                            sk0 sk0Var = (sk0) t17Var.V.get(rk0Var);
                            if (sk0Var != null) {
                                linkedHashMap.put(db2Var, new u17(sk0Var.a));
                            }
                        }
                        return xl4.j(linkedHashMap);
                }
            }
        });
    }

    public final ci0 a() {
        Object value = this.e.getValue();
        value.getClass();
        return (ci0) value;
    }

    public final LinkedHashSet b(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u17 u17Var = (u17) ((Map) this.f.getValue()).get((db2) it.next());
            if (u17Var != null) {
                linkedHashSet.add(new u17(u17Var.a));
            }
        }
        return linkedHashSet;
    }
}

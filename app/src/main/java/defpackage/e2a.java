package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e2a {
    public static final gc2 a(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        g63 g63VarA = h63.a(f);
        if (g63VarA == null) {
            g63VarA = new dd4(f);
        }
        return new gc2(f2, f, g63VarA);
    }

    public static final void b(pg1 pg1Var, int i, qx0 qx0Var, ed0 ed0Var, ra3 ra3Var, int i2) {
        pg1Var.getClass();
        ra3Var.c0(642584803);
        int i3 = (ra3Var.f(pg1Var) ? 4 : 2) | i2 | (ra3Var.d(i) ? 32 : 16) | (ra3Var.h(qx0Var) ? 256 : 128) | (ra3Var.h(ed0Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            e39.b(new gx5[]{xq7.a.a(pg1Var), xq7.b.a(qx0Var), xq7.c.a(ed0Var)}, i29.c(-1328491101, new z61(i, 6), ra3Var), ra3Var, 48);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(pg1Var, i, qx0Var, ed0Var, i2);
        }
    }

    public static final void c(pg1 pg1Var, int i, qx0 qx0Var, ed0 ed0Var, x83 x83Var, ra3 ra3Var, int i2) {
        pg1Var.getClass();
        x83Var.getClass();
        ra3Var.c0(-603800537);
        int i3 = (ra3Var.f(pg1Var) ? 4 : 2) | i2 | (ra3Var.d(i) ? 32 : 16) | (ra3Var.h(qx0Var) ? 256 : 128) | (ra3Var.h(ed0Var) ? 2048 : 1024) | (ra3Var.h(x83Var) ? 16384 : 8192);
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            e39.b(new gx5[]{xq7.a.a(pg1Var), xq7.b.a(qx0Var), xq7.c.a(ed0Var)}, i29.c(-314220313, new ge3(i, x83Var), ra3Var), ra3Var, 48);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(pg1Var, i, qx0Var, ed0Var, x83Var, i2);
        }
    }

    public static final p34 d(pb1 pb1Var, ArrayList arrayList, x83 x83Var) {
        p34 ssVar;
        p34 l26Var;
        p34 jj7Var;
        pb1Var.getClass();
        if (pb1Var.equals(m26.a(Collection.class)) || pb1Var.equals(m26.a(List.class)) || pb1Var.equals(m26.a(List.class)) || pb1Var.equals(m26.a(ArrayList.class))) {
            ssVar = new ss((p34) arrayList.get(0), 0);
        } else if (pb1Var.equals(m26.a(HashSet.class))) {
            ssVar = new ss((p34) arrayList.get(0), 1);
        } else if (pb1Var.equals(m26.a(Set.class)) || pb1Var.equals(m26.a(Set.class)) || pb1Var.equals(m26.a(LinkedHashSet.class))) {
            ssVar = new ss((p34) arrayList.get(0), 2);
        } else if (pb1Var.equals(m26.a(HashMap.class))) {
            ssVar = new aj3((p34) arrayList.get(0), (p34) arrayList.get(1), 0);
        } else if (pb1Var.equals(m26.a(Map.class)) || pb1Var.equals(m26.a(Map.class)) || pb1Var.equals(m26.a(LinkedHashMap.class))) {
            ssVar = new aj3((p34) arrayList.get(0), (p34) arrayList.get(1), 1);
        } else {
            if (pb1Var.equals(m26.a(Map.Entry.class))) {
                p34 p34Var = (p34) arrayList.get(0);
                p34 p34Var2 = (p34) arrayList.get(1);
                p34Var.getClass();
                p34Var2.getClass();
                l26Var = new pl4(p34Var, p34Var2, 0);
            } else {
                if (pb1Var.equals(m26.a(ch5.class))) {
                    p34 p34Var3 = (p34) arrayList.get(0);
                    p34 p34Var4 = (p34) arrayList.get(1);
                    p34Var3.getClass();
                    p34Var4.getClass();
                    jj7Var = new pl4(p34Var3, p34Var4, 1);
                } else if (pb1Var.equals(m26.a(ij7.class))) {
                    p34 p34Var5 = (p34) arrayList.get(0);
                    p34 p34Var6 = (p34) arrayList.get(1);
                    p34 p34Var7 = (p34) arrayList.get(2);
                    p34Var5.getClass();
                    p34Var6.getClass();
                    p34Var7.getClass();
                    jj7Var = new jj7(p34Var5, p34Var6, p34Var7);
                } else if (a7a.b(pb1Var).isArray()) {
                    Object objC = x83Var.c();
                    objC.getClass();
                    p34 p34Var8 = (p34) arrayList.get(0);
                    p34Var8.getClass();
                    l26Var = new l26((pb1) objC, p34Var8);
                } else {
                    ssVar = null;
                }
                ssVar = jj7Var;
            }
            ssVar = l26Var;
        }
        if (ssVar != null) {
            return ssVar;
        }
        p34[] p34VarArr = (p34[]) arrayList.toArray(new p34[0]);
        return kc9.b(pb1Var, (p34[]) Arrays.copyOf(p34VarArr, p34VarArr.length));
    }

    public static final p34 e(pb1 pb1Var) {
        pb1Var.getClass();
        p34 p34VarF = f(pb1Var);
        if (p34VarF != null) {
            return p34VarF;
        }
        hg9.e(pb1Var);
        throw null;
    }

    public static final p34 f(pb1 pb1Var) {
        pb1Var.getClass();
        p34 p34VarB = kc9.b(pb1Var, new p34[0]);
        return p34VarB == null ? (p34) lu5.a.get(pb1Var) : p34VarB;
    }

    public static final ArrayList g(sv4 sv4Var, List list, boolean z) {
        sv4Var.getClass();
        list.getClass();
        if (z) {
            ArrayList arrayList = new ArrayList(ye1.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                q34 q34Var = (q34) it.next();
                q34Var.getClass();
                p34 p34VarD = f2a.d(sv4Var, q34Var, true);
                if (p34VarD == null) {
                    hg9.e(hg9.d(q34Var));
                    throw null;
                }
                arrayList.add(p34VarD);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(ye1.r(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            q34 q34Var2 = (q34) it2.next();
            sv4Var.getClass();
            q34Var2.getClass();
            p34 p34VarD2 = f2a.d(sv4Var, q34Var2, false);
            if (p34VarD2 == null) {
                return null;
            }
            arrayList2.add(p34VarD2);
        }
        return arrayList2;
    }
}

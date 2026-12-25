package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xl4 {
    public static final v2 a = new v2("RESUME_TOKEN", 2);

    public static final void a(k21 k21Var, lu4 lu4Var, ra3 ra3Var, int i) {
        k21Var.getClass();
        lu4Var.getClass();
        ra3Var.c0(1892364567);
        int i2 = 4;
        int i3 = (ra3Var.h(k21Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            boolean zD = j89.d(ra3Var);
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            float f = ((ed0) ra3Var.j(xq7.c)).s;
            boolean zH = ra3Var.h(qx0Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zH || objO == obj) {
                objO = new oz(qx0Var, 3);
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean zH2 = ra3Var.h(qx0Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new oz(qx0Var, i2);
                ra3Var.k0(objO2);
            }
            g77 g77Var = k21.h1;
            g58.a(lu4Var, f, zD, k21Var, x83Var, (x83) objO2, ra3Var, ((i3 << 9) & 7168) | ((i3 >> 3) & 14) | 4096);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t91(k21Var, lu4Var, i, i4);
        }
    }

    public static final void b(aq6 aq6Var, q05 q05Var, ra3 ra3Var, int i) {
        int i2;
        aq6Var.getClass();
        q05Var.getClass();
        ra3Var.c0(735095583);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(aq6Var) : ra3Var.h(aq6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(q05Var) ? 32 : 16;
        }
        int i3 = 0;
        boolean z = true;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            i07 i07Var = id.b;
            Context context = (Context) ra3Var.j(i07Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new dt7(context, true);
                ra3Var.k0(objO);
            }
            dt7 dt7Var = (dt7) objO;
            Context applicationContext = ((Context) ra3Var.j(i07Var)).getApplicationContext();
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !ra3Var.h(aq6Var))) {
                z = false;
            }
            boolean zH = ra3Var.h(q05Var) | z | ra3Var.h(applicationContext) | ra3Var.h(dt7Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                hf hfVar = new hf(aq6Var, q05Var, applicationContext, dt7Var, null, 29);
                ra3Var.k0(hfVar);
                objO2 = hfVar;
            }
            f79.c((n93) objO2, ra3Var, mm7.a);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xl7(aq6Var, q05Var, i, i3);
        }
    }

    public static Object c(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int d(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map e(ch5... ch5VarArr) {
        if (ch5VarArr.length <= 0) {
            return lr2.U;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(d(ch5VarArr.length));
        g(linkedHashMap, ch5VarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap f(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void g(HashMap map, ch5[] ch5VarArr) {
        for (ch5 ch5Var : ch5VarArr) {
            map.put(ch5Var.U, ch5Var.V);
        }
    }

    public static void h(LinkedHashMap linkedHashMap, ArrayList arrayList) {
        linkedHashMap.getClass();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ch5 ch5Var = (ch5) obj;
            linkedHashMap.put(ch5Var.U, ch5Var.V);
        }
    }

    public static Map i(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return lr2.U;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(d(arrayList.size()));
            h(linkedHashMap, arrayList);
            return linkedHashMap;
        }
        ch5 ch5Var = (ch5) arrayList.get(0);
        ch5Var.getClass();
        Map mapSingletonMap = Collections.singletonMap(ch5Var.U, ch5Var.V);
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map j(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return lr2.U;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap k(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o19 {
    public static final ij1 a = new ij1(1996366777, false, new sj1(2));
    public static kt3 b;

    public static final Object a(rp1 rp1Var, u13 u13Var, x83 x83Var, o93 o93Var, t13[] t13VarArr) {
        mh1 mh1Var = new mh1(null, u13Var, x83Var, o93Var, t13VarArr);
        w13 w13Var = new w13(rp1Var, rp1Var.i());
        Object objB = f58.B(w13Var, true, w13Var, mh1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 6.5f);
        bj5VarI.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        bj5VarI.e(0.0f, 0.51f, -0.1f, 1.0f, -0.24f, 1.46f);
        bj5VarI.i(3.06f, 3.06f);
        bj5VarI.e(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        bj5VarI.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        bj5VarI.e(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        bj5VarI.i(2.17f, 2.17f);
        bj5VarI.e(0.47f, -0.14f, 0.96f, -0.24f, 1.47f, -0.24f);
        bj5VarI.c();
        bj5VarI.j(2.71f, 3.16f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.i(1.97f, 1.97f);
        bj5VarI.d(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        bj5VarI.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        bj5VarI.e(1.52f, 0.0f, 2.97f, -0.3f, 4.31f, -0.82f);
        bj5VarI.i(2.72f, 2.72f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(4.13f, 3.16f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 16.5f);
        bj5VarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        bj5VarI.e(0.0f, -0.77f, 0.18f, -1.5f, 0.49f, -2.14f);
        bj5VarI.i(1.57f, 1.57f);
        bj5VarI.e(-0.03f, 0.18f, -0.06f, 0.37f, -0.06f, 0.57f);
        bj5VarI.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.e(0.2f, 0.0f, 0.38f, -0.03f, 0.57f, -0.07f);
        bj5VarI.h(14.14f, 16.0f);
        bj5VarI.e(-0.65f, 0.32f, -1.37f, 0.5f, -2.14f, 0.5f);
        bj5VarI.c();
        bj5VarI.j(14.97f, 11.17f);
        bj5VarI.e(-0.15f, -1.4f, -1.25f, -2.49f, -2.64f, -2.64f);
        bj5VarI.i(2.64f, 2.64f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final ArrayList c(Map map, z83 z83Var) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            sz4 sz4Var = (sz4) entry.getValue();
            Boolean bool = sz4Var != null ? Boolean.FALSE : null;
            bool.getClass();
            if (!bool.booleanValue() && !sz4Var.b) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) z83Var.n((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}

package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eba {
    public static kt3 a;

    public static final jl4 a(Map map, t17 t17Var) {
        jl4 jl4Var = new jl4();
        ArrayList arrayList = t17Var.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sk0 sk0Var = (sk0) obj;
            Surface surface = (Surface) map.get(new u17(sk0Var.a));
            if (surface != null) {
                ArrayList arrayList2 = sk0Var.b;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    jl4Var.put(new je5(((s17) obj2).a), surface);
                }
            }
        }
        return jl4Var.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final fe5 b(uh0 uh0Var, t17 t17Var, Map map) {
        LinkedHashMap linkedHashMap;
        Object obj;
        vs3 vs3Var;
        sk0 sk0VarG;
        uh0Var.getClass();
        String str = uh0Var.a;
        LinkedHashMap linkedHashMap2 = t17Var.X;
        map.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        Iterator it = ((kl4) t17Var.Y.entrySet()).iterator();
        do {
            int i = 1;
            fe5 fe5Var = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = t17Var.a0;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    fe5Var = fe5Var;
                    sk0 sk0Var = (sk0) obj2;
                    ArrayList arrayList3 = sk0Var.b;
                    int i3 = sk0Var.a;
                    arrayList2 = arrayList2;
                    if (arrayList3.size() == i) {
                        Surface surface = (Surface) map.get(new u17(i3));
                        if (surface != null) {
                            linkedHashMap4.put(new je5(((s17) df1.d0(arrayList3)).a), surface);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList3.get(i4);
                            i4++;
                            int i5 = size2;
                            s17 s17Var = (s17) obj3;
                            Object obj4 = linkedHashMap2.get(s17Var);
                            if (obj4 == null) {
                                ev2.r("Required value was null.");
                                return fe5Var;
                            }
                            LinkedHashMap linkedHashMap6 = linkedHashMap2;
                            OutputConfiguration outputConfiguration = (OutputConfiguration) linkedHashMap5.get((r17) obj4);
                            Surface surface2 = outputConfiguration != null ? outputConfiguration.getSurface() : (Surface) map.get(new u17(i3));
                            if (surface2 != null) {
                                linkedHashMap4.put(new je5(s17Var.a), surface2);
                                size = size;
                            }
                            size2 = i5;
                            linkedHashMap2 = linkedHashMap6;
                        }
                        i = 1;
                    }
                }
                fe5 fe5Var2 = fe5Var;
                Iterator it2 = t17Var.W.iterator();
                Object obj5 = fe5Var2;
                while (it2.hasNext()) {
                    r17 r17Var = (r17) it2.next();
                    ArrayList arrayList4 = r17Var.l;
                    ArrayList arrayList5 = r17Var.l;
                    List list = r17Var.k;
                    fa6 fa6Var = r17Var.f;
                    Integer num = r17Var.e;
                    it2 = it2;
                    String str2 = r17Var.d;
                    ArrayList arrayList6 = new ArrayList();
                    int size3 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj6 = arrayList4.get(i6);
                        int i7 = i6 + 1;
                        int i8 = size3;
                        Surface surface3 = (Surface) map.get(new u17(((sk0) obj6).a));
                        if (surface3 != null) {
                            arrayList6.add(surface3);
                        }
                        i6 = i7;
                        size3 = i8;
                    }
                    OutputConfiguration outputConfiguration2 = (OutputConfiguration) linkedHashMap5.get(r17Var);
                    linkedHashMap5 = linkedHashMap5;
                    if (outputConfiguration2 == null) {
                        if (fa6Var != null) {
                            linkedHashMap = linkedHashMap4;
                            obj = obj5;
                            if (arrayList6.size() != arrayList4.size()) {
                                pf pfVarD = ro3.d(null, null, fa6Var, r17Var.g, r17Var.h, r17Var.i, list, r17Var.b, arrayList5.size() > 1, num != null ? num.intValue() : -1, !oz3.d(str2, str) ? str2 : fe5Var2, 2);
                                if (pfVarD == null) {
                                    Log.w("CXCP", "Failed to create AndroidOutputConfiguration for " + r17Var);
                                } else {
                                    arrayList.add(pfVarD);
                                    int size4 = arrayList4.size();
                                    int i9 = 0;
                                    while (i9 < size4) {
                                        Object obj7 = arrayList4.get(i9);
                                        i9++;
                                        linkedHashMap3.put(new u17(((sk0) obj7).a), pfVarD);
                                    }
                                }
                            }
                        } else {
                            linkedHashMap = linkedHashMap4;
                            obj = obj5;
                        }
                        if (arrayList6.size() != arrayList4.size()) {
                            ArrayList arrayList7 = new ArrayList();
                            int size5 = arrayList4.size();
                            int i10 = 0;
                            while (i10 < size5) {
                                Object obj8 = arrayList4.get(i10);
                                i10++;
                                if (!map.containsKey(new u17(((sk0) obj8).a))) {
                                    arrayList7.add(obj8);
                                }
                            }
                            throw new IllegalStateException(("Surfaces are not yet available for " + r17Var + "! Missing surfaces for " + arrayList7 + '!').toString());
                        }
                        pf pfVarD2 = ro3.d((Surface) df1.F(arrayList6), null, null, r17Var.g, r17Var.h, r17Var.i, list, r17Var.b, arrayList5.size() > 1, num != null ? num.intValue() : -1, !oz3.d(str2, str) ? str2 : fe5Var2, 6);
                        if (pfVarD2 == null) {
                            Log.w("CXCP", "Failed to create AndroidOutputConfiguration for " + r17Var);
                        } else {
                            for (Surface surface4 : df1.A(arrayList6, 1)) {
                                surface4.getClass();
                                pfVarD2.U.addSurface(surface4);
                            }
                            rk0 rk0Var = uh0Var.e;
                            if (rk0Var != null) {
                                sk0 sk0Var2 = (sk0) t17Var.V.get(rk0Var);
                                if (sk0Var2 == null) {
                                    ev2.r("Postview Stream in StreamGraph cannot be null for reprocessing request");
                                    return fe5Var2;
                                }
                                if (obj == null && arrayList4.contains(sk0Var2)) {
                                    obj5 = pfVarD2;
                                    linkedHashMap4 = linkedHashMap;
                                } else {
                                    arrayList.add(pfVarD2);
                                }
                            } else {
                                arrayList.add(pfVarD2);
                            }
                            linkedHashMap4 = linkedHashMap;
                            obj5 = obj;
                        }
                    } else {
                        if (arrayList6.size() != arrayList4.size()) {
                            ArrayList arrayList8 = new ArrayList();
                            int size6 = arrayList4.size();
                            int i11 = 0;
                            while (i11 < size6) {
                                Object obj9 = arrayList4.get(i11);
                                i11++;
                                if (!map.containsKey(new u17(((sk0) obj9).a))) {
                                    arrayList8.add(obj9);
                                }
                            }
                            throw new IllegalStateException(("Surfaces are not yet available for " + r17Var + "! Missing surfaces for " + arrayList8 + '!').toString());
                        }
                        arrayList.add(new pf(outputConfiguration2));
                        linkedHashMap = linkedHashMap4;
                        obj = obj5;
                    }
                    linkedHashMap4 = linkedHashMap;
                    obj5 = obj;
                }
                return new fe5(arrayList, linkedHashMap3, obj5, linkedHashMap4);
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i12 = ((u17) entry.getKey()).a;
            vs3Var = (vs3) entry.getValue();
            sk0VarG = t17Var.g(i12);
            if (sk0VarG == null) {
                ev2.r("Required value was null.");
                return null;
            }
        } while (sk0VarG.b.size() == 1);
        m26.a(of.class);
        vs3Var.getClass();
        throw null;
    }

    public static void c(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    public static void d(String str, String str2, Exception exc) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Timelapse", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(16.24f, 7.76f);
        bj5VarI.d(15.07f, 6.59f, 13.54f, 6.0f, 12.0f, 6.0f);
        bj5VarI.o(6.0f);
        bj5VarI.i(-4.24f, 4.24f);
        bj5VarI.e(2.34f, 2.34f, 6.14f, 2.34f, 8.49f, 0.0f);
        bj5VarI.e(2.34f, -2.34f, 2.34f, -6.14f, -0.01f, -8.48f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}

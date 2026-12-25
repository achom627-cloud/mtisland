package defpackage;

import android.os.Build;
import android.util.LongSparseArray;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2a {
    public static void a(md mdVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        uk6 uk6Var;
        sk6 sk6Var;
        z83 z83Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (uk6Var = (uk6) mdVar.c().b((int) jKeyAt)) != null && (sk6Var = uk6Var.a) != null) {
                Object objG = sk6Var.d.U.g(mk6.l);
                if (objG == null) {
                    objG = null;
                }
                l1 l1Var = (l1) objG;
                if (l1Var != null && (z83Var = (z83) l1Var.b) != null) {
                }
            }
        }
    }

    public static final p34 b(Collection collection, sv4 sv4Var) {
        Collection collection2 = collection;
        ArrayList arrayListD = df1.D(collection2);
        ArrayList arrayList = new ArrayList(ye1.r(arrayListD, 10));
        int size = arrayListD.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListD.get(i2);
            i2++;
            arrayList.add(d(obj, sv4Var));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (hashSet.add(((p34) obj2).c().b())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() > 1) {
            StringBuilder sb = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
            int size3 = arrayList2.size();
            while (i < size3) {
                Object obj3 = arrayList2.get(i);
                i++;
                arrayList3.add(((p34) obj3).c().b());
            }
            sb.append(arrayList3);
            throw new IllegalStateException(sb.toString().toString());
        }
        p34 p34Var = (p34) df1.e0(arrayList2);
        if (p34Var == null) {
            p34Var = l27.a;
        }
        if (!p34Var.c().h() && (!(collection2 instanceof Collection) || !collection2.isEmpty())) {
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    return u7a.b(p34Var);
                }
            }
        }
        return p34Var;
    }

    public static lu4 c(lu4 lu4Var, int i) {
        final float f = (i & 1) != 0 ? 0.45f : 0.1f;
        final long j = ef1.j;
        lu4Var.getClass();
        return f <= 0.0f ? lu4Var : x29.a(lu4Var, new o93() { // from class: ud3
            @Override // defpackage.o93
            public final Object h(Object obj, Object obj2, Object obj3) {
                ra3 ra3Var = (ra3) obj2;
                ((Integer) obj3).getClass();
                ((lu4) obj).getClass();
                ra3Var.a0(-947649527);
                Object objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = Build.VERSION.SDK_INT >= 33 ? new yc0((String) ok7.w.getValue()) : null;
                    ra3Var.k0(objO);
                }
                final yc0 yc0Var = (yc0) objO;
                final float f2 = f;
                boolean zC = ra3Var.c(f2) | ra3Var.h(yc0Var);
                final long j2 = j;
                boolean zE = ra3Var.e(j2) | zC;
                Object objO2 = ra3Var.O();
                if (zE || objO2 == lo8Var) {
                    objO2 = new z83() { // from class: td3
                        @Override // defpackage.z83
                        public final Object n(Object obj4) {
                            yc0 yc0Var2;
                            v66 v66Var = (v66) obj4;
                            v66Var.getClass();
                            float fB = xu9.b(f2, 0.0f, 1.0f);
                            if (Build.VERSION.SDK_INT < 33 || (yc0Var2 = yc0Var) == null) {
                                v66Var.j(1);
                            } else {
                                v66Var.k(yc0Var2.a(Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)), fB, j2, Float.NaN, false));
                            }
                            return mm7.a;
                        }
                    };
                    ra3Var.k0(objO2);
                }
                lu4 lu4VarB = j89.b(iu4.b, (z83) objO2);
                boolean zC2 = ra3Var.c(f2) | ra3Var.e(j2);
                Object objO3 = ra3Var.O();
                if (zC2 || objO3 == lo8Var) {
                    objO3 = new n41(f2, j2, 6);
                    ra3Var.k0(objO3);
                }
                lu4 lu4VarC = d79.c(lu4VarB, (z83) objO3);
                ra3Var.p(false);
                return lu4VarC;
            }
        });
    }

    public static final p34 d(Object obj, sv4 sv4Var) {
        sv4Var.getClass();
        if (obj == null) {
            return u7a.b(l27.a);
        }
        if (obj instanceof List) {
            return new ss(b((Collection) obj, sv4Var), 0);
        }
        if (obj instanceof Object[]) {
            Object objX = bt.x((Object[]) obj);
            return objX != null ? d(objX, sv4Var) : new ss(l27.a, 0);
        }
        if (obj instanceof Set) {
            return new ss(b((Collection) obj, sv4Var), 2);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            return new aj3(b(map.keySet(), sv4Var), b(map.values(), sv4Var), 1);
        }
        m26.a(obj.getClass());
        return e2a.e(m26.a(obj.getClass()));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    public static final p34 e(sv4 sv4Var, pj7 pj7Var) {
        p34 p34VarE;
        sv4Var.getClass();
        pj7Var.getClass();
        pb1 pb1Var = pj7Var.a;
        q34 q34Var = pj7Var.c;
        if (q34Var != null) {
            p34VarE = null;
            if (!q34Var.a().isEmpty()) {
                p34 p34VarD = f2a.d(sv4Var, q34Var, false);
                if (p34VarD == null) {
                    List listA = q34Var.a();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        try {
                            q34 q34Var2 = ((s34) it.next()).b;
                            if (q34Var2 == null || f2a.d(sv4Var, q34Var2, false) != null) {
                                q34Var2 = null;
                            }
                            if (q34Var2 != null) {
                                arrayList.add(q34Var2);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        String strO = df1.O(arrayList, null, null, null, new ri6(7), 31);
                        ch5 ch5Var = arrayList.size() == 1 ? new ch5("", "is") : new ch5("s", "are");
                        String str = (String) ch5Var.U;
                        String str2 = (String) ch5Var.V;
                        StringBuilder sb = new StringBuilder("Serializer for type argument");
                        sb.append(str);
                        sb.append(' ');
                        sb.append(strO);
                        sb.append(' ');
                        sb.append(str2);
                        sb.append(" not found for '");
                        sb.append(pb1Var.d());
                        sb.append("'. Ensure that the listed type");
                        sb.append(str);
                        sb.append(' ');
                        throw new xl6(kq5.q(sb, str2, " marked as '@Serializable'."));
                    }
                } else {
                    p34VarE = p34VarD;
                }
            }
            if (p34VarE == null) {
                p34VarE = e2a.e(pb1Var);
            }
        } else {
            p34VarE = e2a.e(pb1Var);
        }
        return pj7Var.b ? u7a.b(p34VarE) : p34VarE;
    }
}

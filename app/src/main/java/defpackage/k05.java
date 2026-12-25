package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k05 {
    public final s15 a;
    public final String b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final LinkedHashMap e = new LinkedHashMap();

    public k05(s15 s15Var, String str) {
        this.a = s15Var;
        this.b = str;
    }

    public j05 a() {
        j05 j05VarB = b();
        j05VarB.getClass();
        xn xnVar = j05VarB.V;
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            sz4 sz4Var = (sz4) entry.getValue();
            str.getClass();
            sz4Var.getClass();
            xnVar.getClass();
            ((LinkedHashMap) xnVar.d).put(str, sz4Var);
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        final int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            final h05 h05Var = (h05) obj;
            h05Var.getClass();
            xnVar.getClass();
            ArrayList arrayListC = o19.c((LinkedHashMap) xnVar.d, new z83() { // from class: l05
                @Override // defpackage.z83
                public final Object n(Object obj2) {
                    boolean zContains;
                    int i3 = i;
                    h05 h05Var2 = h05Var;
                    String str2 = (String) obj2;
                    switch (i3) {
                        case 0:
                            str2.getClass();
                            zContains = h05Var2.c().contains(str2);
                            break;
                        default:
                            str2.getClass();
                            zContains = h05Var2.c().contains(str2);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListC.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + h05Var.a + " can't be used to open destination " + ((j05) xnVar.b) + ".\nFollowing required arguments are missing: " + arrayListC).toString());
            }
            ((ArrayList) xnVar.c).add(h05Var);
        }
        Iterator it = this.e.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            ((Number) entry2.getKey()).intValue();
            entry2.getValue().getClass();
            e83.s();
            return null;
        }
        String str2 = this.b;
        if (str2 != null) {
            xnVar.getClass();
            if (r27.G(str2)) {
                ev2.o("Cannot have an empty route");
                return null;
            }
            String strConcat = "android-app://androidx.navigation/".concat(str2);
            final h05 h05Var2 = new h05(strConcat);
            final int i3 = 1;
            ArrayList arrayListC2 = o19.c((LinkedHashMap) xnVar.d, new z83() { // from class: l05
                @Override // defpackage.z83
                public final Object n(Object obj2) {
                    boolean zContains;
                    int i4 = i3;
                    h05 h05Var3 = h05Var2;
                    String str3 = (String) obj2;
                    switch (i4) {
                        case 0:
                            str3.getClass();
                            zContains = h05Var3.c().contains(str3);
                            break;
                        default:
                            str3.getClass();
                            zContains = h05Var3.c().contains(str3);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListC2.isEmpty()) {
                StringBuilder sbN = uq1.n("Cannot set route \"", str2, "\" for destination ");
                sbN.append((j05) xnVar.b);
                sbN.append(". Following required arguments are missing: ");
                sbN.append(arrayListC2);
                throw new IllegalArgumentException(sbN.toString().toString());
            }
            xnVar.f = new g77(new k54(strConcat, 2));
            xnVar.a = strConcat.hashCode();
            xnVar.e = str2;
        }
        return j05VarB;
    }

    public j05 b() {
        return this.a.a();
    }
}

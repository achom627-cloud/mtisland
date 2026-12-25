package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0a {
    public static final /* synthetic */ int a = 0;

    public static final oy4 a(nx4 nx4Var, ra3 ra3Var, int i) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        boolean z = (((i & 14) ^ 6) > 4 && ra3Var.f(nx4Var)) || (i & 6) == 4;
        Object objO2 = ra3Var.O();
        if (z || objO2 == lo8Var) {
            objO2 = new g43(nx4Var, oy4Var, null, 0);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, nx4Var);
        return oy4Var;
    }

    public static final List b(s96 s96Var) {
        int iC = hz9.c(s96Var, "id");
        int iC2 = hz9.c(s96Var, "seq");
        int iC3 = hz9.c(s96Var, "from");
        int iC4 = hz9.c(s96Var, "to");
        pd4 pd4VarG = qz8.g();
        while (s96Var.m0()) {
            pd4VarG.add(new r63((int) s96Var.getLong(iC), (int) s96Var.getLong(iC2), s96Var.t(iC3), s96Var.t(iC4)));
        }
        return df1.f0(qz8.f(pd4VarG));
    }

    public static final s77 c(l96 l96Var, String str, boolean z) {
        s96 s96VarR0 = l96Var.r0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iC = hz9.c(s96VarR0, "seqno");
            int iC2 = hz9.c(s96VarR0, "cid");
            int iC3 = hz9.c(s96VarR0, "name");
            int iC4 = hz9.c(s96VarR0, "desc");
            if (iC != -1 && iC2 != -1 && iC3 != -1 && iC4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (s96VarR0.m0()) {
                    if (((int) s96VarR0.getLong(iC2)) >= 0) {
                        int i = (int) s96VarR0.getLong(iC);
                        String strT = s96VarR0.t(iC3);
                        String str2 = s96VarR0.getLong(iC4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strT);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listG0 = df1.g0(linkedHashMap.entrySet(), new x06(1));
                ArrayList arrayList = new ArrayList(ye1.r(listG0, 10));
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM0 = df1.m0(arrayList);
                List listG1 = df1.g0(linkedHashMap2.entrySet(), new x06(2));
                ArrayList arrayList2 = new ArrayList(ye1.r(listG1, 10));
                Iterator it2 = listG1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                s77 s77Var = new s77(str, z, listM0, df1.m0(arrayList2));
                q4a.c(s96VarR0, null);
                return s77Var;
            }
            q4a.c(s96VarR0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }
}

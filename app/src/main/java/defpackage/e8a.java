package defpackage;

import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e8a {
    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public static final Object a(jc0 jc0Var, sp1 sp1Var) throws Throwable {
        Object objF;
        jc0Var.getClass();
        Throwable thB = jc0Var.b();
        if (thB != null) {
            throw thB;
        }
        if (jc0Var.i()) {
            objF = jc0Var.f(sp1Var);
            if (objF == hr1.U) {
                return objF;
            }
        } else {
            d90 d90VarC = jc0Var.c();
            d90VarC.getClass();
            d90VarC.d();
            if (((int) d90VarC.W) >= 1048576) {
                objF = jc0Var.f(sp1Var);
                if (objF == hr1.U) {
                    return objF;
                }
            }
        }
        return mm7.a;
    }

    public static final int b(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i || lineEnd == i) {
            if (lineStart == i) {
                if (z) {
                    return lineForOffset - 1;
                }
            } else if (!z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static t77 c(l96 l96Var, String str) {
        long j;
        Map mapB;
        sm6 sm6Var;
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0("PRAGMA table_info(`" + str + "`)");
        try {
            long j2 = 0;
            if (s96VarR0.m0()) {
                int iC = hz9.c(s96VarR0, "name");
                int iC2 = hz9.c(s96VarR0, "type");
                int iC3 = hz9.c(s96VarR0, "notnull");
                int iC4 = hz9.c(s96VarR0, "pk");
                int iC5 = hz9.c(s96VarR0, "dflt_value");
                jl4 jl4Var = new jl4();
                while (true) {
                    String strT = s96VarR0.t(iC);
                    j = j2;
                    jl4Var.put(strT, new q77(strT, s96VarR0.t(iC2), s96VarR0.getLong(iC3) != j2, (int) s96VarR0.getLong(iC4), s96VarR0.isNull(iC5) ? null : s96VarR0.t(iC5), 2));
                    if (!s96VarR0.m0()) {
                        break;
                    }
                    j2 = j;
                }
                mapB = jl4Var.b();
                q4a.c(s96VarR0, null);
            } else {
                mapB = lr2.U;
                q4a.c(s96VarR0, null);
                j = 0;
            }
            s96 s96VarR1 = l96Var.r0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iC6 = hz9.c(s96VarR1, "id");
                int iC7 = hz9.c(s96VarR1, "seq");
                int iC8 = hz9.c(s96VarR1, "table");
                int iC9 = hz9.c(s96VarR1, "on_delete");
                int iC10 = hz9.c(s96VarR1, "on_update");
                List listB = j0a.b(s96VarR1);
                s96VarR1.reset();
                sm6 sm6Var2 = new sm6();
                while (s96VarR1.m0()) {
                    if (s96VarR1.getLong(iC7) == j) {
                        int i = (int) s96VarR1.getLong(iC6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = iC6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listB) {
                            int i3 = iC7;
                            List list = listB;
                            if (((r63) obj).U == i) {
                                arrayList3.add(obj);
                            }
                            iC7 = i3;
                            listB = list;
                        }
                        int i4 = iC7;
                        List list2 = listB;
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = arrayList3.get(i5);
                            i5++;
                            r63 r63Var = (r63) obj2;
                            arrayList.add(r63Var.W);
                            arrayList2.add(r63Var.X);
                            arrayList3 = arrayList3;
                        }
                        sm6Var2.add(new r77(s96VarR1.t(iC8), s96VarR1.t(iC9), s96VarR1.t(iC10), arrayList, arrayList2));
                        iC6 = i2;
                        iC7 = i4;
                        listB = list2;
                    }
                }
                sm6 sm6VarA = wm6.a(sm6Var2);
                q4a.c(s96VarR1, null);
                s96 s96VarR2 = l96Var.r0("PRAGMA index_list(`" + str + "`)");
                try {
                    int iC11 = hz9.c(s96VarR2, "name");
                    int iC12 = hz9.c(s96VarR2, "origin");
                    int iC13 = hz9.c(s96VarR2, "unique");
                    if (iC11 == -1 || iC12 == -1 || iC13 == -1) {
                        q4a.c(s96VarR2, null);
                        sm6Var = null;
                    } else {
                        sm6 sm6Var3 = new sm6();
                        while (s96VarR2.m0()) {
                            if ("c".equals(s96VarR2.t(iC12))) {
                                s77 s77VarC = j0a.c(l96Var, s96VarR2.t(iC11), s96VarR2.getLong(iC13) == 1);
                                if (s77VarC == null) {
                                    q4a.c(s96VarR2, null);
                                    sm6Var = null;
                                } else {
                                    sm6Var3.add(s77VarC);
                                }
                            }
                        }
                        sm6 sm6VarA2 = wm6.a(sm6Var3);
                        q4a.c(s96VarR2, null);
                        sm6Var = sm6VarA2;
                    }
                    return new t77(str, mapB, sm6VarA, sm6Var);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        q4a.c(s96VarR2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    q4a.c(s96VarR1, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                q4a.c(s96VarR0, th5);
                throw th6;
            }
        }
    }
}

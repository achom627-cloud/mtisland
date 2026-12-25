package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo1 {
    public static final Map a;
    public static final eg4 b;
    public static final Set c;
    public static final pu d;
    public static final ic1 e;

    static {
        sj7 sj7VarD;
        ch5 ch5Var = new ch5(cp1.a, "json");
        ch5 ch5Var2 = new ch5(cp1.c, "xml");
        kr2 kr2Var = kr2.U;
        a = xl4.e(ch5Var, ch5Var2, new ch5(new gp1("application", "fastinfoset", kr2Var), "fastinfoset"), new ch5(new gp1("application", "vnd.wap.wbxml", kr2Var), "wbxml"), new ch5(cp1.d, "zip"));
        b = m54.a("io.ktor.client.plugins.contentnegotiation.ContentNegotiation");
        c = bt.K(new pb1[]{m26.a(byte[].class), m26.a(String.class), m26.a(ip3.class), m26.a(ob0.class), m26.a(be5.class), m26.a(lc1.class), m26.a(mc1.class)});
        pb1 pb1VarA = m26.a(List.class);
        try {
            s34 s34Var = s34.c;
            sj7VarD = m26.d(List.class, c7a.b(m26.c(gp1.class)));
        } catch (Throwable unused) {
            sj7VarD = null;
        }
        d = new pu("ExcludedContentTypesAttr", new pj7(pb1VarA, false, sj7VarD));
        e = new ic1("ContentNegotiation", po1.b0, new ta1(12));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0277  */
    /* JADX WARN: Code duplicated, block: B:102:0x0279  */
    /* JADX WARN: Code duplicated, block: B:105:0x0292 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0293  */
    /* JADX WARN: Code duplicated, block: B:109:0x029c  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0310  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0250  */
    /* JADX WARN: Code duplicated, block: B:98:0x025e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0293 -> B:107:0x0298). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object a(java.util.List r18, defpackage.hc1 r19, java.util.Set r20, defpackage.no3 r21, java.lang.Object r22, defpackage.sp1 r23) {
        /*
            Method dump skipped, instruction units count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo1.a(java.util.List, hc1, java.util.Set, no3, java.lang.Object, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Set set, List list, no7 no7Var, pj7 pj7Var, Object obj, gp1 gp1Var, Charset charset, sp1 sp1Var) {
        to1 to1Var;
        if (sp1Var instanceof to1) {
            to1Var = (to1) sp1Var;
            int i = to1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                to1Var.Z = i - Integer.MIN_VALUE;
            } else {
                to1Var = new to1(sp1Var);
            }
        } else {
            to1Var = new to1(sp1Var);
        }
        Object objB = to1Var.Y;
        int i2 = to1Var.Z;
        eg4 eg4Var = b;
        if (i2 == 0) {
            fy9.e(objB);
            if (obj instanceof ob0) {
                if (!set.contains(pj7Var.a)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((no1) obj2).c.f(gp1Var)) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        arrayList2.add(((no1) obj3).a);
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        to1Var.X = no7Var;
                        to1Var.Z = 1;
                        objB = m49.b(arrayList2, (ob0) obj, pj7Var, charset, to1Var);
                        hr1 hr1Var = hr1.U;
                        if (objB == hr1Var) {
                            return hr1Var;
                        }
                    } else if (dba.a(eg4Var)) {
                        eg4Var.f("None of the registered converters match response with Content-Type=" + gp1Var + ". Skipping ContentNegotiation for " + no7Var + '.');
                    }
                } else if (dba.a(eg4Var)) {
                    eg4Var.f("Response body type " + pj7Var.a + " is in ignored types. Skipping ContentNegotiation for " + no7Var + '.');
                    return null;
                }
            } else if (dba.a(eg4Var)) {
                eg4Var.f("Response body is already transformed. Skipping ContentNegotiation for " + no7Var + '.');
                return null;
            }
            return null;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        no7Var = to1Var.X;
        fy9.e(objB);
        if (eg4Var.j() && !(objB instanceof ob0)) {
            eg4Var.f("Response body was converted to " + m26.a(objB.getClass()) + " for " + no7Var + '.');
        }
        return objB;
    }
}

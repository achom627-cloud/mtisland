package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class np2 {
    public static final List a = qz8.l(1, 2);

    public static final void a(String str, boolean z, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        str.getClass();
        x83Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(431716717);
        int i2 = i | (ra3Var2.f(str) ? 4 : 2) | (ra3Var2.g(z) ? 32 : 16) | (ra3Var2.h(x83Var) ? 256 : 128) | (ra3Var2.h(z83Var) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i3 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
            boolean z2 = (i2 & 896) == 256;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new xs1(7, x83Var);
                ra3Var2.k0(objO);
            }
            kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var2, 0);
            nc7.b(str, nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2), p58.f(ra3Var2).q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, p58.g(ra3Var2).g, ra3Var, (i2 & 14) | 1572864, 24960, 110520);
            ra3Var2 = ra3Var;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_sun_scaled);
                r67 r67Var = r67.V;
                objO2 = qz8.l(new p67(numValueOf, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var, null, null, null, 502));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarE2 = nt6.e(nt6.n(ze9.l(iu4Var, 8.0f, 0.0f, 24.0f, 0.0f), 80.0f), 40.0f);
            ra4 ra4Var = new ra4(new ef1(p58.f(ra3Var2).b), new ef1(p58.f(ra3Var2).q), new ef1(p58.f(ra3Var2).a), new ef1(p58.f(ra3Var2).H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
            boolean z3 = (i2 & 7168) == 2048;
            Object objO3 = ra3Var2.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new u4(24, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE2, list, z ? 1 : 0, ra4Var, false, false, false, (z83) objO3, ra3Var2, 0, 112);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g71(str, z, x83Var, z83Var, i, 2);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r2v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v21 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v19 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void b(defpackage.ln2 r32, defpackage.q05 r33, defpackage.ra3 r34, int r35) {
        /*
            Method dump skipped, instruction units count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np2.b(ln2, q05, ra3, int):void");
    }
}

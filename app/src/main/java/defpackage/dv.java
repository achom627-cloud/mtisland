package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv {
    public static final List a = qz8.l(new tu(150.0f, 1, 1, 1.0f, 0.85f, 0.0f, 0.0f), new tu(110.0f, -1, -1, 0.78f, 0.85f, 2.1f, 0.5f), new tu(80.0f, 2, 1, 0.55f, 0.9f, 4.2f, 1.0f));

    public static final void a(final lu4 lu4Var, final boolean z, final long j, final long j2, final long j3, final float f, final be1 be1Var, final z83 z83Var, final x83 x83Var, final boolean z2, ra3 ra3Var, final int i) {
        int i2;
        lu4Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var.c0(-472554251);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.e(j3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.c(f) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(be1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.h(z83Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= ra3Var.h(x83Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= ra3Var.g(z2) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 306783379) != 306783378)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            bv6 bv6Var = (bv6) oy4Var.getValue();
            boolean zD = bv6Var != null ? bv6Var.d() : false;
            float f2 = 15.0f;
            if (z2) {
                if (!zD) {
                    f2 = 12.0f;
                }
            } else if (zD) {
                f2 = 18.0f;
            }
            final qz6 qz6VarA = wj.a(f2, null, null, ra3Var, 0, 14);
            final qz6 qz6VarB = wj.b((!z || zD) ? 0.0f : 1.0f, u2a.f(700, 0, nm2.a, 2), null, ra3Var, 0, 28);
            boolean z3 = z && !zD;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = j33.g(0.0f, ra3Var);
            }
            final fi5 fi5Var = (fi5) objO2;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zG = ra3Var.g(z3);
            Object objO3 = ra3Var.O();
            if (zG || objO3 == lo8Var) {
                objO3 = new on(z3, fi5Var, null);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, boolValueOf);
            ru6.b(f, z83Var, ze9.k(lu4Var, 8.0f, 0.0f, 2), false, x83Var, null, null, be1Var, 0, i29.c(-1095135208, new o93() { // from class: vu
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((bv6) obj).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        t59.b(i29.c(-1754125219, new zu(z2, j, qz6VarA), ra3Var2), ra3Var2, 6);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), i29.c(1295426646, new o93() { // from class: wu
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    bv6 bv6Var2 = (bv6) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    bv6Var2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ra3Var2.f(bv6Var2) : ra3Var2.h(bv6Var2) ? 4 : 2;
                    }
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        oy4Var.setValue(bv6Var2);
                        float f3 = ((ch2) qz6VarA.getValue()).U;
                        qz6 qz6Var = qz6VarB;
                        boolean zF = ra3Var2.f(qz6Var);
                        Object objO4 = ra3Var2.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zF || objO4 == lo8Var2) {
                            objO4 = new yu(qz6Var, 0);
                            ra3Var2.k0(objO4);
                        }
                        x83 x83Var2 = (x83) objO4;
                        fi5 fi5Var2 = fi5Var;
                        boolean zF2 = ra3Var2.f(fi5Var2);
                        Object objO5 = ra3Var2.O();
                        if (zF2 || objO5 == lo8Var2) {
                            objO5 = new dj(fi5Var2, 2);
                            ra3Var2.k0(objO5);
                        }
                        dv.b(bv6Var2, j, j2, j3, f3, x83Var2, (x83) objO5, ra3Var2, 8 | (iIntValue & 14));
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, ((i3 >> 15) & 14) | 805306368 | ((i3 >> 18) & 112) | ((i3 >> 12) & 57344) | ((i3 << 3) & 29360128), 360);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: xu
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    dv.a(lu4Var, z, j, j2, j3, f, be1Var, z83Var, x83Var, z2, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final bv6 bv6Var, final long j, final long j2, final long j3, float f, final x83 x83Var, final x83 x83Var2, ra3 ra3Var, int i) {
        int i2;
        float f2;
        ra3Var.c0(33409372);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f2 = f;
            i2 |= ra3Var.c(f2) ? 16384 : 8192;
        } else {
            f2 = f;
        }
        if ((i & 196608) == 0) {
            i2 |= ra3Var.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i2 |= ra3Var.h(x83Var2) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (i2 & 599187) != 599186)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = bg.a();
                ra3Var.k0(objO);
            }
            final zf zfVar = (zf) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new uu();
                ra3Var.k0(objO2);
            }
            final uu uuVar = (uu) objO2;
            lu4 lu4VarE = nt6.e(nt6.c(iu4.b, 1.0f), 5.0f);
            boolean zH = ((57344 & i2) == 16384) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && ra3Var.h(bv6Var))) | ((i2 & 896) == 256) | ((458752 & i2) == 131072) | ra3Var.h(zfVar) | ra3Var.h(uuVar) | ((i2 & 7168) == 2048) | ((i2 & 112) == 32) | ((i2 & 3670016) == 1048576);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                final float f3 = f2;
                Object obj2 = new z83() { // from class: av
                    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: long
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: long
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
                    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: long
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
                    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: long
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
                    /* JADX WARN: Failed to calculate best type for var: r6v2 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v2 ??, new type: long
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
                    /* JADX WARN: Failed to calculate best type for var: r6v3 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v3 ??, new type: long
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
                        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: long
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
                    @Override // defpackage.z83
                    public final java.lang.Object n(java.lang.Object r42) {
                        /*
                            Method dump skipped, instruction units count: 629
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.av.n(java.lang.Object):java.lang.Object");
                    }
                };
                ra3Var.k0(obj2);
                objO3 = obj2;
            }
            naa.a(lu4VarE, (z83) objO3, ra3Var, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new bv(bv6Var, j, j2, j3, f, x83Var, x83Var2, i);
        }
    }

    public static final float c(float f) {
        float fB = xu9.b(f, 0.0f, 1.0f);
        return ((((6.0f * fB) - 15.0f) * fB) + 10.0f) * fB * fB * fB;
    }
}

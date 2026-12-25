package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository_Impl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gj7 {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public final MIRepository_Impl a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final boolean d;
    public final p e;
    public final String[] g;
    public final i95 h;
    public final oz1 i;
    public final AtomicBoolean j = new AtomicBoolean(false);
    public x83 k = new cm6(16);
    public final LinkedHashMap f = new LinkedHashMap();

    public gj7(MIRepository_Impl mIRepository_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, p pVar) {
        String lowerCase;
        this.a = mIRepository_Impl;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = z;
        this.e = pVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = this.f;
                linkedHashMap3.put(lowerCase4, xl4.c(lowerCase3, linkedHashMap3));
            }
        }
        this.h = new i95(this.g.length);
        this.i = new oz1(this.g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(gj7 gj7Var, dr5 dr5Var, sp1 sp1Var) {
        yi7 yi7Var;
        if (sp1Var instanceof yi7) {
            yi7Var = (yi7) sp1Var;
            int i = yi7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yi7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                yi7Var = new yi7(gj7Var, sp1Var);
            }
        } else {
            yi7Var = new yi7(gj7Var, sp1Var);
        }
        Object objB = yi7Var.Y;
        int i2 = yi7Var.a0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objB);
            wa7 wa7Var = new wa7(8);
            yi7Var.X = dr5Var;
            yi7Var.a0 = 1;
            objB = dr5Var.b("SELECT * FROM room_table_modification_log WHERE invalidated = 1", wa7Var, yi7Var);
            if (objB != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) yi7Var.X;
            fy9.e(objB);
            return set;
        }
        dr5Var = (dr5) yi7Var.X;
        fy9.e(objB);
        Set set2 = (Set) objB;
        if (!set2.isEmpty()) {
            yi7Var.X = set2;
            yi7Var.a0 = 2;
            if (rv4.c(dr5Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", yi7Var) == hr1Var) {
                return hr1Var;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object b(gj7 gj7Var, sp1 sp1Var) throws Throwable {
        aj7 aj7Var;
        ic1 ic1Var;
        Object value;
        int[] iArr;
        MIRepository_Impl mIRepository_Impl = gj7Var.a;
        if (sp1Var instanceof aj7) {
            aj7Var = (aj7) sp1Var;
            int i = aj7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                aj7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                aj7Var = new aj7(gj7Var, sp1Var);
            }
        } else {
            aj7Var = new aj7(gj7Var, sp1Var);
        }
        Object obj = aj7Var.Y;
        int i2 = aj7Var.a0;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(obj);
            ic1 ic1Var2 = mIRepository_Impl.g;
            boolean zI = ic1Var2.i();
            qr2 qr2Var = qr2.U;
            if (!zI) {
                return qr2Var;
            }
            try {
                if (!gj7Var.j.compareAndSet(true, false)) {
                    ic1Var2.I();
                    return qr2Var;
                }
                if (!((Boolean) gj7Var.k.c()).booleanValue()) {
                    ic1Var2.I();
                    return qr2Var;
                }
                bj7 bj7Var = new bj7(gj7Var, rp1Var, i3);
                aj7Var.X = ic1Var2;
                aj7Var.a0 = 1;
                Object objK = mIRepository_Impl.k(false, bj7Var, aj7Var);
                hr1 hr1Var = hr1.U;
                if (objK == hr1Var) {
                    return hr1Var;
                }
                ic1Var = ic1Var2;
                obj = objK;
            } catch (Throwable th) {
                th = th;
                ic1Var = ic1Var2;
                ic1Var.I();
                throw th;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ic1Var = aj7Var.X;
            try {
                fy9.e(obj);
            } catch (Throwable th2) {
                th = th2;
                ic1Var.I();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            oz1 oz1Var = gj7Var.i;
            oz1Var.getClass();
            set.getClass();
            if (!set.isEmpty()) {
                tz6 tz6Var = oz1Var.a;
                do {
                    value = tz6Var.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i4 = 0; i4 < length; i4++) {
                        iArr[i4] = set.contains(Integer.valueOf(i4)) ? iArr2[i4] + 1 : iArr2[i4];
                    }
                } while (!tz6Var.j(value, iArr));
            }
            gj7Var.e.n(set);
        }
        ic1Var.I();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        if (defpackage.rv4.c(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d8, code lost:
    
        if (defpackage.rv4.c(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00da, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d8 -> B:28:0x00db). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.gj7 r17, defpackage.mh7 r18, int r19, defpackage.sp1 r20) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.c(gj7, mh7, int, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0081 -> B:19:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(defpackage.gj7 r7, defpackage.mh7 r8, int r9, defpackage.sp1 r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof defpackage.dj7
            if (r0 == 0) goto L16
            r0 = r10
            dj7 r0 = (defpackage.dj7) r0
            int r1 = r0.e0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.e0 = r1
            goto L1b
        L16:
            dj7 r0 = new dj7
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.c0
            int r1 = r0.e0
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L34
            int r7 = r0.b0
            int r8 = r0.a0
            java.lang.String[] r9 = r0.Z
            java.lang.String r1 = r0.Y
            dr5 r3 = r0.X
            defpackage.fy9.e(r10)
            r10 = r9
            r9 = r3
            goto L84
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L3b:
            defpackage.fy9.e(r10)
            java.lang.String[] r7 = r7.g
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.gj7.l
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4d:
            if (r8 >= r7) goto L86
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = defpackage.uq1.i(r5, r4, r3)
            r0.X = r9
            r0.Y = r1
            r0.Z = r10
            r0.a0 = r8
            r0.b0 = r7
            r0.e0 = r2
            java.lang.Object r3 = defpackage.rv4.c(r9, r3, r0)
            hr1 r4 = defpackage.hr1.U
            if (r3 != r4) goto L84
            return r4
        L84:
            int r8 = r8 + r2
            goto L4d
        L86:
            mm7 r7 = defpackage.mm7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.d(gj7, mh7, int, sp1):java.lang.Object");
    }

    public final void e(x83 x83Var, x83 x83Var2) {
        x83Var.getClass();
        x83Var2.getClass();
        if (this.j.compareAndSet(false, true)) {
            x83Var.c();
            lc0 lc0Var = this.a.a;
            rp1 rp1Var = null;
            if (lc0Var != null) {
                t7a.e(lc0Var, new cr1("Room Invalidation Tracker Refresh"), null, new xi5(this, x83Var2, rp1Var, 20), 2);
            } else {
                oz3.i("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(sp1 sp1Var) throws Throwable {
        ej7 ej7Var;
        ic1 ic1Var;
        if (sp1Var instanceof ej7) {
            ej7Var = (ej7) sp1Var;
            int i = ej7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ej7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ej7Var = new ej7(this, sp1Var);
            }
        } else {
            ej7Var = new ej7(this, sp1Var);
        }
        Object obj = ej7Var.Y;
        int i2 = ej7Var.a0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            MIRepository_Impl mIRepository_Impl = this.a;
            ic1 ic1Var2 = mIRepository_Impl.g;
            if (ic1Var2.i()) {
                try {
                    zx5 zx5Var = new zx5(this, rp1Var, 19);
                    ej7Var.X = ic1Var2;
                    ej7Var.a0 = 1;
                    Object objK = mIRepository_Impl.k(false, zx5Var, ej7Var);
                    hr1 hr1Var = hr1.U;
                    if (objK == hr1Var) {
                        return hr1Var;
                    }
                    ic1Var = ic1Var2;
                    ic1Var.I();
                } catch (Throwable th) {
                    th = th;
                    ic1Var = ic1Var2;
                    ic1Var.I();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ic1Var = ej7Var.X;
            try {
                fy9.e(obj);
                ic1Var.I();
            } catch (Throwable th2) {
                th = th2;
                ic1Var.I();
                throw th;
            }
        }
        return mm7.a;
    }
}

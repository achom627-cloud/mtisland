package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r59 {
    public static final ij1 a = new ij1(1324739337, false, new yj1(0));

    public static final void a(final boolean z, final a75 a75Var, final List list, final b75 b75Var, final float f, final z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i) {
        int i2;
        list.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var.c0(-416449271);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(a75Var) : ra3Var.h(a75Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(list) : ra3Var.h(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(b75Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.c(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.c(16.0f) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(z83Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.h(x83Var) ? 8388608 : 4194304;
        }
        if (ra3Var.R(i2 & 1, (4793491 & i2) != 4793490)) {
            ch5 ch5Var = new ch5(a75Var, list);
            lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new i35(25);
                ra3Var.k0(objO);
            }
            ln4.b(ch5Var, lu4VarP, (z83) objO, null, null, null, i29.c(274621308, new c75(z, f, b75Var, z83Var, x83Var), ra3Var), ra3Var, 1573296, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: d75
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r59.a(z, a75Var, list, b75Var, f, z83Var, x83Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static int b(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    public static long c(String str, int i) {
        int iB = b(str, 0, i, false);
        Matcher matcher = up1.n.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iE = -1;
        int i5 = -1;
        int i6 = -1;
        while (iB < i) {
            int iB2 = b(str, iB + 1, i, true);
            matcher.region(iB, iB2);
            if (i3 == -1 && matcher.usePattern(up1.n).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i5 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i6 = Integer.parseInt(strGroup3);
            } else if (i4 == -1 && matcher.usePattern(up1.m).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i4 = Integer.parseInt(strGroup4);
            } else if (iE == -1) {
                Pattern pattern = up1.l;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strGroup5.toLowerCase(locale);
                    lowerCase.getClass();
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iE = r27.E(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(up1.k).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i2 = Integer.parseInt(strGroup6);
                }
            } else if (i2 != -1) {
            }
            iB = b(str, iB2 + 1, i, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            ev2.o("Failed requirement.");
            return 0L;
        }
        if (iE == -1) {
            ev2.o("Failed requirement.");
            return 0L;
        }
        if (1 > i4 || i4 >= 32) {
            ev2.o("Failed requirement.");
            return 0L;
        }
        if (i3 < 0 || i3 >= 24) {
            ev2.o("Failed requirement.");
            return 0L;
        }
        if (i5 < 0 || i5 >= 60) {
            ev2.o("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            ev2.o("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(n18.a);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iE - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object d(sp1 sp1Var) {
        Object obj;
        xq1 xq1VarI = sp1Var.i();
        u6a.c(xq1VarI);
        rp1 rp1VarC = o6a.c(sp1Var);
        ue2 ue2Var = rp1VarC instanceof ue2 ? (ue2) rp1VarC : null;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        if (ue2Var == null) {
            obj = mm7Var;
        } else {
            zq1 zq1Var = ue2Var.X;
            if (s69.e(zq1Var, xq1VarI)) {
                ue2Var.Z = mm7Var;
                ue2Var.W = 1;
                zq1Var.o0(xq1VarI, ue2Var);
            } else {
                r08 r08Var = new r08(r08.W);
                xq1 xq1VarF = xq1VarI.F(r08Var);
                ue2Var.Z = mm7Var;
                ue2Var.W = 1;
                zq1Var.o0(xq1VarF, ue2Var);
                if (r08Var.V) {
                    gv2 gv2VarA = ae7.a();
                    rs rsVar = gv2VarA.Y;
                    if (!(rsVar != null ? rsVar.isEmpty() : true)) {
                        if (gv2VarA.W >= 4294967296L) {
                            ue2Var.Z = mm7Var;
                            ue2Var.W = 1;
                            gv2VarA.w0(ue2Var);
                        } else {
                            gv2VarA.x0(true);
                            try {
                                ue2Var.run();
                                do {
                                } while (gv2VarA.z0());
                            } catch (Throwable th) {
                                try {
                                    ue2Var.h(th);
                                } catch (Throwable th2) {
                                    gv2VarA.v0(true);
                                    throw th2;
                                }
                            }
                            gv2VarA.v0(true);
                        }
                    }
                    obj = mm7Var;
                }
            }
            obj = hr1Var;
        }
        return obj == hr1Var ? obj : mm7Var;
    }
}

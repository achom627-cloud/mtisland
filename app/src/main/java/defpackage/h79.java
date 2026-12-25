package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h79 {
    public static final ut3 a = new ut3(false);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(boolean z, z83 z83Var, ra3 ra3Var, int i) {
        z83Var.getClass();
        ra3Var.c0(1568779849);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            int i4 = i2 & 112;
            Object[] objArr = i4 == 32;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objArr != false || objO == lo8Var) {
                objO = new pr0(6, z83Var);
                ra3Var.k0(objO);
            }
            wf7.a(lu4VarM, R.string.icon_cross_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var, 0, 24);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = qz8.l(d(jq3.W), d(jq3.V));
                ra3Var.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            ra4 ra4VarC = s7a.c(0, ra3Var, true);
            Object[] objArr2 = i4 == 32;
            Object objO3 = ra3Var.O();
            if (objArr2 != false || objO3 == lo8Var) {
                objO3 = new u4(17, z83Var);
                ra3Var.k0(objO3);
            }
            gt9.b(lu4VarE, list, z ? 1 : 0, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xo0(i, i3, z83Var, z);
        }
    }

    public static final void b(dm1 dm1Var, jq3 jq3Var, z83 z83Var, ra3 ra3Var, int i) {
        jq3Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-370130746);
        int i2 = (ra3Var.f(dm1Var) ? 32 : 16) | i | (ra3Var.d(jq3Var.ordinal()) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = q39.a(dm1Var);
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            jq3 jq3VarK = q39.k(dm1Var, jq3Var);
            jq3 jq3VarB = q39.b(dm1Var);
            o58.a(ih1.a, list.size() > 1, null, i29.c(-1401259006, new z65(jq3VarK, jq3VarB, z83Var, list, dm1Var), ra3Var), ra3Var, 3078);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 20, dm1Var, jq3Var, z83Var);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final re7 c(ku4 ku4Var, z83 z83Var) {
        u64 u64VarH = x99.h(ku4Var);
        int i = u64VarH.V;
        z16 rectManager = ((uc) x64.a(u64VarH)).getRectManager();
        se7 se7Var = rectManager.d;
        se7Var.getClass();
        lx4 lx4Var = se7Var.a;
        re7 re7Var = new re7(se7Var, i, ku4Var, z83Var);
        Object objB = lx4Var.b(i);
        if (objB == null) {
            lx4Var.i(i, re7Var);
            objB = re7Var;
        }
        re7 re7Var2 = (re7) objB;
        if (re7Var2 != re7Var) {
            while (true) {
                re7 re7Var3 = re7Var2.d;
                if (re7Var3 == null) {
                    break;
                }
                re7Var2 = re7Var3;
            }
            re7Var2.d = re7Var;
        }
        u64 u64VarH2 = x99.h(ku4Var.U);
        if (z16.d(u64VarH2)) {
            cf cfVar = rectManager.c;
            int iE = rectManager.e(u64VarH2);
            long[] jArr = (long[]) cfVar.W;
            int i2 = iE + 2;
            jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
        }
        rectManager.f = true;
        rectManager.k();
        return re7Var;
    }

    public static final p67 d(jq3 jq3Var) {
        int iOrdinal = jq3Var.ordinal();
        r67 r67Var = r67.U;
        if (iOrdinal == 0 || iOrdinal == 1) {
            return new p67(Integer.valueOf(R.drawable.ic_icon_anim_normal), Integer.valueOf(R.string.icon_anim_static), null, r67Var, null, null, null, 500);
        }
        if (iOrdinal == 2) {
            return new p67(Integer.valueOf(R.drawable.ic_icon_anim_animated), Integer.valueOf(R.string.icon_anim_animated), null, r67Var, null, null, null, 500);
        }
        if (iOrdinal == 3) {
            return new p67(Integer.valueOf(R.drawable.ic_icon_anim_crossed), Integer.valueOf(R.string.icon_cross_crossed), null, r67Var, null, null, null, 500);
        }
        ev2.m();
        return null;
    }

    public static String e(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(f(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(f(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String f(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String strL = hi0.l(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strL), (Throwable) e);
            return j33.o("<", strL, " threw ", e.getClass().getName(), ">");
        }
    }
}

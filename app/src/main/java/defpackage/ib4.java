package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib4 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ ib4(int i) {
        this.U = i;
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
    @Override // defpackage.z83
    public final Object n(Object obj) {
        gl3 gl3Var;
        String strValueOf;
        int i = this.U;
        Context context = null;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return mm7Var;
            case 1:
                qk5 qk5Var = (qk5) obj;
                i07 i07Var = id.b;
                qk5Var.getClass();
                for (Context baseContext = (Context) h39.c(qk5Var, i07Var); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof Activity) {
                        context = baseContext;
                        return (Activity) context;
                    }
                }
                return (Activity) context;
            case 2:
                vl5 vl5Var = (vl5) obj;
                if (vl5Var.D()) {
                    ah4 ah4Var = vl5Var.V;
                    if (!ah4Var.i0) {
                        z83 z83VarF = vl5Var.U.f();
                        if (vl5Var.U.e() != null) {
                            ah4Var.T0();
                        } else if (z83VarF == null) {
                            ah4Var.b0 = null;
                            ah4Var.c0 = null;
                            ah4Var.a0 = null;
                            ah4Var.T0();
                        } else {
                            ah4Var.b0 = null;
                            ah4Var.c0 = null;
                            ah4Var.y0(vl5Var, 9223372034707292159L, 0L);
                            ah4Var.a0 = z83VarF;
                        }
                    }
                }
                return mm7Var;
            case 3:
                vl5 vl5Var2 = (vl5) obj;
                if (vl5Var2.D() && (gl3Var = vl5Var2.W) != null) {
                    ah4 ah4Var2 = vl5Var2.V;
                    hy4 hy4Var = ah4Var2.l0;
                    iy4 iy4Var = hy4Var != null ? (iy4) hy4Var.g(gl3Var) : null;
                    if (iy4Var != null) {
                        xn xnVar = ah4Var2.k0;
                        if (xnVar != null) {
                            xnVar.h(gl3Var);
                        }
                        ah4Var2.R0(iy4Var);
                        iy4Var.b();
                    }
                }
                return mm7Var;
            case 4:
                nj4 nj4Var = (nj4) obj;
                nj4Var.getClass();
                return v48.d(nj4Var.a);
            case 5:
                ((Long) obj).getClass();
                return mm7Var;
            case 6:
                ((zk6) obj).getClass();
                return mm7Var;
            case 7:
                ((zk6) obj).getClass();
                return mm7Var;
            case 8:
                ((zk6) obj).getClass();
                return mm7Var;
            case 9:
                nk4 nk4Var = (nk4) obj;
                nk4Var.getClass();
                return nk4Var.U;
            case 10:
                ((k21) obj).getClass();
                return kr2.U;
            case 11:
                ((Integer) obj).getClass();
                return mm7Var;
            case 12:
                return Boolean.TRUE;
            case 13:
                return Boolean.TRUE;
            case 14:
                xk6.n((zk6) obj);
                return mm7Var;
            case 15:
                o34[] o34VarArr = xk6.a;
                ((zk6) obj).b(wk6.y, mm7Var);
                return mm7Var;
            case 16:
                uh5 uh5Var = (uh5) obj;
                return kq5.k(uh5Var.b, uh5Var.c, "[", ", ", ")");
            case 17:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                if (value instanceof byte[]) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int i2 = 0;
                    for (byte b : (byte[]) value) {
                        i2++;
                        if (i2 > 1) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) String.valueOf((int) b));
                    }
                    sb.append((CharSequence) "]");
                    strValueOf = sb.toString();
                } else {
                    strValueOf = String.valueOf(entry.getValue());
                }
                return kq5.r(new StringBuilder("  "), ((bs5) entry.getKey()).a, " = ", strValueOf);
            case 18:
                cs1 cs1Var = (cs1) obj;
                cs1Var.getClass();
                return new vz4(oj9.c(cs1Var));
            case 19:
                return new qy(oj9.c((cs1) obj));
            case 20:
                Context context2 = (Context) obj;
                context2.getClass();
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            case 21:
                j05 j05Var = (j05) obj;
                j05Var.getClass();
                m05 m05Var = j05Var.W;
                if (m05Var == null || m05Var.Z.c != j05Var.V.a) {
                    return null;
                }
                return m05Var;
            case 22:
                j05 j05Var2 = (j05) obj;
                j05Var2.getClass();
                m05 m05Var2 = j05Var2.W;
                if (m05Var2 == null || m05Var2.Z.c != j05Var2.V.a) {
                    return null;
                }
                return m05Var2;
            case 23:
                j05 j05Var3 = (j05) obj;
                j05Var3.getClass();
                return Integer.valueOf(j05Var3.V.a);
            case 24:
                ((cs1) obj).getClass();
                return new c05();
            case 25:
                j05 j05Var4 = (j05) obj;
                j05Var4.getClass();
                return j05Var4.W;
            case 26:
                j05 j05Var5 = (j05) obj;
                j05Var5.getClass();
                if (!(j05Var5 instanceof m05)) {
                    return null;
                }
                p01 p01Var = ((m05) j05Var5).Z;
                return p01Var.h(p01Var.c);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return ((uz4) obj).Z;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                j05 j05Var6 = ((uz4) ((mk) obj).d()).V;
                j05Var6.getClass();
                int i3 = j05.Y;
                for (j05 j05Var7 : x19.c((dk1) j05Var6)) {
                }
                return null;
            default:
                ((zk6) obj).getClass();
                return mm7Var;
        }
    }
}

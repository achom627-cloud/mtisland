package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b31 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x6 V;

    public /* synthetic */ b31(x6 x6Var, int i) {
        this.U = i;
        this.V = x6Var;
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
        int i = this.U;
        int i2 = 6;
        int i3 = 4;
        int i4 = 2;
        int i5 = 5;
        int i6 = 3;
        ft2 ft2Var = pq3.f0;
        int i7 = 0;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        rp1 rp1Var = null;
        x6 x6Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                x6Var.v(((Integer) obj).intValue());
                return mm7Var;
            case 1:
                pq3 pq3Var = (pq3) ft2Var.get(((Integer) obj).intValue());
                x6Var.getClass();
                pq3Var.getClass();
                xq7.I(x6Var, new v6(x6Var, pq3Var, rp1Var, i3));
                return mm7Var;
            case 2:
                cn5 cn5Var = (cn5) cn5.Z.get(((Integer) obj).intValue());
                x6Var.getClass();
                cn5Var.getClass();
                xq7.I(x6Var, new o(x6Var, cn5Var, rp1Var, i6));
                return mm7Var;
            case 3:
                long jLongValue = ((Long) obj).longValue();
                x6 x6Var2 = this.V;
                x6Var2.getClass();
                xq7.I(x6Var2, new i6(x6Var2, jLongValue, null, 6));
                return mm7Var;
            case 4:
                gp5 gp5Var = (gp5) gp5.e0.get(((Integer) obj).intValue());
                x6Var.getClass();
                gp5Var.getClass();
                xq7.I(x6Var, new o(gp5Var, x6Var, rp1Var, i2));
                return mm7Var;
            case 5:
                pq3 pq3Var2 = (pq3) ft2Var.get(((Integer) obj).intValue());
                x6Var.getClass();
                pq3Var2.getClass();
                xq7.I(x6Var, new v6(x6Var, pq3Var2, rp1Var, i6));
                return mm7Var;
            case 6:
                xo5 xo5Var = (xo5) obj;
                xo5Var.getClass();
                x6Var.getClass();
                xq7.I(x6Var, new p5(xo5Var, x6Var, rp1Var, i5));
                return mm7Var;
            case 7:
                zm5 zm5Var = (zm5) zm5.e0.get(((Integer) obj).intValue());
                x6Var.getClass();
                zm5Var.getClass();
                xq7.I(x6Var, new p5(x6Var, zm5Var, rp1Var, i2));
                return mm7Var;
            case 8:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                x6Var.t(er3Var);
                return mm7Var;
            case 9:
                er3 er3Var2 = (er3) obj;
                er3Var2.getClass();
                x6Var.t(er3Var2);
                return mm7Var;
            case 10:
                fp5 fp5Var = (fp5) obj;
                fp5Var.getClass();
                x6Var.getClass();
                xq7.I(x6Var, new o(x6Var, fp5Var, rp1Var, i5));
                return mm7Var;
            case 11:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                x6Var.getClass();
                xq7.I(x6Var, new u6(x6Var, zBooleanValue, rp1Var, i6));
                return mm7Var;
            case 12:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                x6Var.getClass();
                xq7.I(x6Var, new u6(x6Var, zBooleanValue2, rp1Var, i3));
                return mm7Var;
            case 13:
                er3 er3Var3 = (er3) obj;
                er3Var3.getClass();
                x6Var.u(er3Var3);
                return mm7Var;
            case 14:
                er3 er3Var4 = (er3) obj;
                er3Var4.getClass();
                x6Var.u(er3Var4);
                return mm7Var;
            case 15:
                ((Boolean) obj).getClass();
                x6Var.getClass();
                xq7.I(x6Var, new s6(x6Var, rp1Var, c == true ? 1 : 0));
                return mm7Var;
            case 16:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                x6Var.getClass();
                xq7.I(x6Var, new u6(x6Var, zBooleanValue3, rp1Var, c2 == true ? 1 : 0));
                return mm7Var;
            case 17:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                x6Var.getClass();
                xq7.I(x6Var, new u6(x6Var, zBooleanValue4, rp1Var, i7));
                return mm7Var;
            case 18:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                x6Var.getClass();
                xq7.I(x6Var, new u6(x6Var, zBooleanValue5, rp1Var, i4));
                return mm7Var;
            case 19:
                float fFloatValue = ((Float) obj).floatValue();
                x6Var.getClass();
                xq7.I(x6Var, new w6(x6Var, fFloatValue, rp1Var, i7));
                return mm7Var;
            case 20:
                float fFloatValue2 = ((Float) obj).floatValue();
                x6Var.getClass();
                xq7.I(x6Var, new w6(x6Var, fFloatValue2, rp1Var, c3 == true ? 1 : 0));
                return mm7Var;
            case 21:
                pq3 pq3Var3 = (pq3) ft2Var.get(((Integer) obj).intValue());
                x6Var.getClass();
                pq3Var3.getClass();
                xq7.I(x6Var, new v6(x6Var, pq3Var3, rp1Var, i7));
                return mm7Var;
            case 22:
                pq3 pq3Var4 = (pq3) ft2Var.get(((Integer) obj).intValue());
                x6Var.getClass();
                pq3Var4.getClass();
                xq7.I(x6Var, new v6(x6Var, pq3Var4, rp1Var, i4));
                return mm7Var;
            case 23:
                pq3 pq3Var5 = (pq3) ft2Var.get(((Integer) obj).intValue());
                x6Var.getClass();
                pq3Var5.getClass();
                xq7.I(x6Var, new v6(x6Var, pq3Var5, rp1Var, c4 == true ? 1 : 0));
                return mm7Var;
            case 24:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-1180385494, true, new g8(16, x6Var)), 3);
                return mm7Var;
            case 25:
                x6Var.w(((Boolean) obj).booleanValue());
                return mm7Var;
            case 26:
                k21 k21Var = (k21) obj;
                k21Var.getClass();
                x6Var.getClass();
                x6Var.y.getClass();
                ft2 ft2Var2 = xo5.X;
                ArrayList arrayList = new ArrayList(ye1.r(ft2Var2, 10));
                Iterator it = ft2Var2.iterator();
                while (it.hasNext()) {
                    arrayList.add(k21.a(k21Var, 0, null, 0L, er3.Z, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, pr1.W, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, (xo5) it.next(), null, null, null, null, -1, -65, -513, 32766));
                }
                return arrayList;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                k21 k21Var2 = (k21) obj;
                k21Var2.getClass();
                x6Var.getClass();
                xq7.I(x6Var, new i10(x6Var, k21Var2, rp1Var, i7));
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                k21 k21Var3 = (k21) obj;
                k21Var3.getClass();
                x6Var.getClass();
                to5 to5Var = x6Var.z;
                boolean z = Build.VERSION.SDK_INT >= 33;
                to5Var.getClass();
                while (i7 < 5) {
                    k21 k21VarA = to5Var.a(k21Var3, z);
                    if (!qz8.l(k21VarA.F0, k21VarA.G0, k21VarA.U0, k21VarA.V0, Long.valueOf(k21VarA.J0), Long.valueOf(k21VarA.K0)).equals(qz8.l(k21Var3.F0, k21Var3.G0, k21Var3.U0, k21Var3.V0, Long.valueOf(k21Var3.J0), Long.valueOf(k21Var3.K0)))) {
                        return k21VarA;
                    }
                    i7++;
                }
                return to5Var.a(k21Var3, z);
            default:
                long jLongValue2 = ((Long) obj).longValue();
                x6 x6Var3 = this.V;
                x6Var3.getClass();
                xq7.I(x6Var3, new i6(x6Var3, jLongValue2, null, 1));
                return mm7Var;
        }
    }
}

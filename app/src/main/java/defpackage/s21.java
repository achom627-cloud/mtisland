package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s21 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ m85 V;

    public /* synthetic */ s21(m85 m85Var, int i) {
        this.U = i;
        this.V = m85Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        int i2 = 27;
        int i3 = 18;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        m85 m85Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                p11 p11Var = (p11) obj;
                p11Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, p11Var, objArr == true ? 1 : 0, 21));
                break;
            case 1:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, er3Var, objArr2 == true ? 1 : 0, i2));
                break;
            case 2:
                er3 er3Var2 = (er3) obj;
                er3Var2.getClass();
                xq7.I(m85Var, new hn3(m85Var, er3Var2, objArr3 == true ? 1 : 0, i2));
                break;
            case 3:
                xq7.I(m85Var, new j85(m85Var, ((Boolean) obj).booleanValue(), null, 4));
                break;
            case 4:
                long jLongValue = ((Long) obj).longValue();
                m85 m85Var2 = this.V;
                xq7.I(m85Var2, new i85(m85Var2, jLongValue, null, 1));
                break;
            case 5:
                h21 h21Var = (h21) obj;
                h21Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, h21Var, objArr4 == true ? 1 : 0, 22));
                break;
            case 6:
                xq7.I(m85Var, new e10(m85Var, ((Integer) obj).intValue(), (rp1) null, 11));
                break;
            case 7:
                m85Var.n.i(((Integer) obj).intValue());
                m85Var.o.setValue(null);
                break;
            case 8:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                ji5 ji5Var = m85Var.o;
                Integer num2 = (Integer) ji5Var.getValue();
                ji5Var.setValue((num2 == null || num2.intValue() != iIntValue) ? num : null);
                break;
            case 9:
                m85Var.m.i(((Integer) obj).intValue());
                m85Var.o.setValue(null);
                break;
            case 10:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, ff1Var, objArr5 == true ? 1 : 0, i3));
                break;
            case 11:
                xr0 xr0Var = (xr0) xr0.g0.get(((Integer) obj).intValue());
                xr0Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, xr0Var, objArr6 == true ? 1 : 0, 23));
                break;
            case 12:
                ff1 ff1Var2 = (ff1) obj;
                ff1Var2.getClass();
                xq7.I(m85Var, new hn3(m85Var, ff1Var2, objArr7 == true ? 1 : 0, i3));
                break;
            case 13:
                ur0 ur0Var = (ur0) obj;
                ur0Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, ur0Var, objArr8 == true ? 1 : 0, 24));
                break;
            case 14:
                xq7.I(m85Var, new j85(m85Var, ((Boolean) obj).booleanValue(), null, 2));
                break;
            case 15:
                xq7.I(m85Var, new j85(m85Var, ((Boolean) obj).booleanValue(), null, 3));
                break;
            case 16:
                xq7.I(m85Var, new j85(m85Var, ((Boolean) obj).booleanValue(), null, 5));
                break;
            case 17:
                xq7.I(m85Var, new j85(m85Var, ((Boolean) obj).booleanValue(), null, 0));
                break;
            case 18:
                c85 c85Var = (c85) obj;
                c85Var.getClass();
                m85 m85Var3 = this.V;
                xq7.I(m85Var3, new hn3(m85Var3, c85Var, null, 25));
                xq7.I(m85Var3, new i85(m85Var3, 3000L, null, 0));
                break;
            case 19:
                long jLongValue2 = ((Long) obj).longValue();
                m85 m85Var4 = this.V;
                xq7.I(m85Var4, new i85(m85Var4, jLongValue2, null, 0));
                break;
            case 20:
                long jLongValue3 = ((Long) obj).longValue();
                m85 m85Var5 = this.V;
                xq7.I(m85Var5, new i85(m85Var5, jLongValue3, null, 0));
                break;
            case 21:
                j21 j21Var = (j21) obj;
                j21Var.getClass();
                xq7.I(m85Var, new hn3(m85Var, j21Var, objArr9 == true ? 1 : 0, 26));
                break;
            default:
                Integer num3 = (Integer) obj;
                num3.intValue();
                m85Var.j.setValue(num3);
                break;
        }
        return mm7Var;
    }
}

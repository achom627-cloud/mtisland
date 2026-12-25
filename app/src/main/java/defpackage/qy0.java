package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qy0 extends e67 implements n93 {
    public f26 Y;
    public wm0 Z;
    public int a0;
    public final /* synthetic */ bn0 b0;
    public final /* synthetic */ an0 c0;
    public final /* synthetic */ x83 d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ ed0 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ xy6 h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ xy6 j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ xy6 m0;
    public final /* synthetic */ float n0;
    public final /* synthetic */ xy6 o0;
    public final /* synthetic */ float p0;
    public final /* synthetic */ xy6 q0;
    public final /* synthetic */ z83 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy0(bn0 bn0Var, an0 an0Var, x83 x83Var, float f, ed0 ed0Var, float f2, xy6 xy6Var, float f3, xy6 xy6Var2, float f4, float f5, xy6 xy6Var3, float f6, xy6 xy6Var4, float f7, xy6 xy6Var5, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = bn0Var;
        this.c0 = an0Var;
        this.d0 = x83Var;
        this.e0 = f;
        this.f0 = ed0Var;
        this.g0 = f2;
        this.h0 = xy6Var;
        this.i0 = f3;
        this.j0 = xy6Var2;
        this.k0 = f4;
        this.l0 = f5;
        this.m0 = xy6Var3;
        this.n0 = f6;
        this.o0 = xy6Var4;
        this.p0 = f7;
        this.q0 = xy6Var5;
        this.r0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((qy0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new qy0(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, rp1Var);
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
    @Override // defpackage.u00
    public final Object x(Object obj) {
        f26 f26Var;
        Object objD;
        int i = this.a0;
        an0 an0Var = this.c0;
        try {
            if (i == 0) {
                fy9.e(obj);
                f26 f26Var2 = new f26();
                bn0 bn0Var = this.b0;
                wm0 wm0Var = new wm0(bn0Var.f + bn0Var.j);
                an0Var.l.setValue(wm0Var);
                py0 py0Var = new py0(this.e0, this.c0, this.f0, this.g0, this.b0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, f26Var2, this.r0, null);
                f26Var = f26Var2;
                this.Y = f26Var;
                this.Z = wm0Var;
                this.a0 = 1;
                objD = l69.d(py0Var, this);
                hr1 hr1Var = hr1.U;
                i = wm0Var;
                if (objD == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wm0 wm0Var2 = this.Z;
                f26Var = this.Y;
                fy9.e(obj);
                objD = obj;
                i = wm0Var2;
            }
            if (((wm0) an0Var.l.getValue()) == i) {
                an0Var.l.setValue(null);
            }
            if (!f26Var.U) {
                f26Var.U = true;
                z83 z83Var = this.r0;
                if (z83Var != null) {
                    z83Var.n(et7.Y);
                }
            }
            this.d0.c();
            return mm7.a;
        } catch (Throwable th) {
            if (((wm0) an0Var.l.getValue()) == i) {
                an0Var.l.setValue(null);
            }
            throw th;
        }
    }
}

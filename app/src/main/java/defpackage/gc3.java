package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gc3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qc3 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc3(qc3 qc3Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = qc3Var;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return ((gc3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qc3 qc3Var = this.a0;
        switch (i) {
            case 0:
                return new gc3(qc3Var, this.b0, rp1Var, 0);
            case 1:
                return new gc3(qc3Var, this.b0, rp1Var, 1);
            case 2:
                return new gc3(qc3Var, this.b0, rp1Var, 2);
            case 3:
                return new gc3(qc3Var, this.b0, rp1Var, 3);
            case 4:
                return new gc3(qc3Var, this.b0, rp1Var, 4);
            case 5:
                return new gc3(qc3Var, this.b0, rp1Var, 5);
            case 6:
                return new gc3(qc3Var, rp1Var);
            case 7:
                return new gc3(qc3Var, this.b0, rp1Var, 7);
            default:
                return new gc3(qc3Var, this.b0, rp1Var, 8);
        }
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
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        int i2 = this.Y;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i2) {
            case 0:
                h72 h72Var = qc3Var.b;
                g06 g06Var = qc3Var.i;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    if (((xc3) g06Var.U.getValue()).b()) {
                        xc3 xc3VarA = xc3.a((xc3) g06Var.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108607);
                        this.Z = 1;
                        if (h72Var.h(xc3VarA, this) != hr1Var) {
                        }
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                xc3 xc3VarA2 = xc3.a((xc3) g06Var.U.getValue(), this.b0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108859);
                this.Z = 2;
                if (h72Var.h(xc3VarA2, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 1:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var2 = qc3Var.b;
                xc3 xc3VarA3 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, this.b0, 0, null, null, null, 0L, null, 0L, 66846719);
                this.Z = 1;
                return h72Var2.h(xc3VarA3, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var3 = qc3Var.b;
                xc3 xc3VarA4 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, this.b0, null, null, null, 0L, null, 0L, 66584575);
                this.Z = 1;
                return h72Var3.h(xc3VarA4, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var4 = qc3Var.b;
                xc3 xc3VarA5 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, this.b0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67076095);
                this.Z = 1;
                return h72Var4.h(xc3VarA5, this) == hr1Var ? hr1Var : mm7Var;
            case 4:
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var5 = qc3Var.b;
                xc3 xc3VarA6 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, this.b0, 0, 0, null, null, null, 0L, null, 0L, 66977791);
                this.Z = 1;
                return h72Var5.h(xc3VarA6, this) == hr1Var ? hr1Var : mm7Var;
            case 5:
                int i8 = this.Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var6 = qc3Var.b;
                xc3 xc3VarA7 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, this.b0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67100671);
                this.Z = 1;
                return h72Var6.h(xc3VarA7, this) == hr1Var ? hr1Var : mm7Var;
            case 6:
                h72 h72Var7 = qc3Var.b;
                g06 g06Var2 = qc3Var.i;
                int i9 = this.b0;
                if (i9 == 0) {
                    fy9.e(obj);
                    boolean z = !((xc3) g06Var2.U.getValue()).a;
                    j21 j21Var = qc3Var.h;
                    this.Z = z ? 1 : 0;
                    this.b0 = 1;
                    if (h72Var7.g(j21Var, z, this) != hr1Var) {
                        i = z ? 1 : 0;
                    }
                    return hr1Var;
                }
                if (i9 != 1) {
                    if (i9 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.Z;
                fy9.e(obj);
                if (i != 0 || !((xc3) g06Var2.U.getValue()).b()) {
                    return mm7Var;
                }
                xc3 xc3VarA8 = xc3.a((xc3) g06Var2.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108607);
                this.Z = i;
                this.b0 = 2;
                if (h72Var7.h(xc3VarA8, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 7:
                int i10 = this.Z;
                if (i10 != 0) {
                    if (i10 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var8 = qc3Var.b;
                xc3 xc3VarA9 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, this.b0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67107839);
                this.Z = 1;
                return h72Var8.h(xc3VarA9, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i11 = this.Z;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var9 = qc3Var.b;
                xc3 xc3VarA10 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, this.b0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108351);
                this.Z = 1;
                return h72Var9.h(xc3VarA10, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc3(qc3 qc3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 6;
        this.a0 = qc3Var;
    }
}

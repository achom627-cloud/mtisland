package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oq6 implements y15 {
    public final /* synthetic */ sq6 U;
    public final /* synthetic */ v03 V;

    public oq6(sq6 sq6Var, y60 y60Var) {
        this.U = sq6Var;
        this.V = y60Var;
    }

    @Override // defpackage.y15
    public final long S(int i, long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & j2));
        if (i != 1 || fIntBitsToFloat == 0.0f) {
            return 0L;
        }
        gb gbVar = this.U.e;
        float fK = gbVar.k(fIntBitsToFloat);
        float fM = fK - gbVar.m();
        ((cb) gbVar.k).a(fK, 0.0f);
        return a(fM);
    }

    public final long a(float f) {
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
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
    @Override // defpackage.y15
    public final Object j0(long j, rp1 rp1Var) {
        nq6 nq6Var;
        sq6 sq6Var = this.U;
        gb gbVar = sq6Var.e;
        if (rp1Var instanceof nq6) {
            nq6Var = (nq6) rp1Var;
            int i = nq6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nq6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                nq6Var = new nq6(this, (sp1) rp1Var);
            }
        } else {
            nq6Var = new nq6(this, (sp1) rp1Var);
        }
        Object obj = nq6Var.Y;
        int i2 = nq6Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            float fC = ns7.c(j);
            float fM = gbVar.m();
            float fE = gbVar.g().e();
            if (fC >= 0.0f || fM <= fE) {
                j = 0;
            } else {
                nq6Var.X = j;
                nq6Var.a0 = 1;
                Object objA = sq6Var.a(this.V, fC, nq6Var);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
                    return hr1Var;
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = nq6Var.X;
            fy9.e(obj);
        }
        return new ns7(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y15
    public final Object l0(long j, long j2, rp1 rp1Var) {
        mq6 mq6Var;
        if (rp1Var instanceof mq6) {
            mq6Var = (mq6) rp1Var;
            int i = mq6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mq6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                mq6Var = new mq6(this, (sp1) rp1Var);
            }
        } else {
            mq6Var = new mq6(this, (sp1) rp1Var);
        }
        Object objA = mq6Var.Y;
        int i2 = mq6Var.a0;
        if (i2 == 0) {
            fy9.e(objA);
            float fC = ns7.c(j2);
            mq6Var.X = j;
            mq6Var.a0 = 1;
            objA = this.U.a(this.V, fC, mq6Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = mq6Var.X;
            fy9.e(objA);
        }
        return new ns7(po8.d(ns7.b(j), ((Number) objA).floatValue()));
    }

    @Override // defpackage.y15
    public final long u0(int i, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        gb gbVar = this.U.e;
        float fK = gbVar.k(fIntBitsToFloat);
        float fM = fK - gbVar.m();
        ((cb) gbVar.k).a(fK, 0.0f);
        return a(fM);
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ou1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public Object Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou1(boolean z, boolean z2, lj ljVar, yp2 yp2Var, lj ljVar2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.c0 = z;
        this.d0 = z2;
        this.Z = ljVar;
        this.e0 = yp2Var;
        this.f0 = ljVar2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((ou1) v((rp1) obj2, (mh7) obj)).x(mm7Var);
            case 1:
                return ((ou1) v((rp1) obj2, (mh7) obj)).x(mm7Var);
            default:
                return ((ou1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.f0;
        Object obj3 = this.e0;
        switch (i) {
            case 0:
                ou1 ou1Var = new ou1(this.c0, this.d0, (c86) obj3, rp1Var, (z83) obj2, 0);
                ou1Var.b0 = obj;
                return ou1Var;
            case 1:
                ou1 ou1Var2 = new ou1(this.c0, this.d0, (c86) obj3, rp1Var, (z83) obj2, 1);
                ou1Var2.b0 = obj;
                return ou1Var2;
            default:
                ou1 ou1Var3 = new ou1(this.c0, this.d0, (lj) this.Z, (yp2) obj3, (lj) obj2, rp1Var);
                ou1Var3.b0 = obj;
                return ou1Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0225  */
    /* JADX WARN: Code duplicated, block: B:107:0x0238  */
    /* JADX WARN: Code duplicated, block: B:108:0x0242  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0136  */
    /* JADX WARN: Code duplicated, block: B:58:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0152  */
    /* JADX WARN: Code duplicated, block: B:62:0x015c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0211  */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        mh7 mh7Var;
        Object objD;
        mh7 mh7Var2;
        lh7 lh7Var;
        int i;
        Object objA;
        Object objD2;
        Object obj2;
        f04 f04VarD;
        mh7 mh7Var3;
        Object objD3;
        mh7 mh7Var4;
        lh7 lh7Var2;
        Object objA2;
        Object objD4;
        Object obj3;
        f04 f04VarD2;
        int i2 = this.Y;
        lh7 lh7Var3 = lh7.V;
        lh7 lh7Var4 = lh7.U;
        int i3 = 5;
        Object obj4 = mm7.a;
        boolean z = this.d0;
        Object obj5 = this.e0;
        boolean z2 = this.c0;
        hr1 hr1Var = hr1.U;
        Object obj6 = this.f0;
        rp1 rp1Var = null;
        switch (i2) {
            case 0:
                z83 z83Var = (z83) obj6;
                c86 c86Var = (c86) obj5;
                int i4 = this.a0;
                if (i4 == 0) {
                    fy9.e(obj);
                    mh7Var = (mh7) this.b0;
                    if (!z2) {
                        mh7Var.getClass();
                        return z83Var.n(((sz5) mh7Var).c());
                    }
                    if (z) {
                        lh7Var3 = lh7Var4;
                    }
                    if (!z) {
                        this.b0 = mh7Var;
                        this.Z = lh7Var3;
                        this.a0 = 1;
                        objD = mh7Var.d(this);
                        if (objD == hr1Var) {
                            return hr1Var;
                        }
                        lh7 lh7Var5 = lh7Var3;
                        mh7Var2 = mh7Var;
                        lh7Var = lh7Var5;
                    }
                    i = 4;
                    sz szVar = new sz((rp1) null, z83Var, 4);
                    this.b0 = mh7Var;
                    this.Z = null;
                    this.a0 = 3;
                    objA = mh7Var.a(lh7Var3, szVar, this);
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                    if (!z) {
                        return objA;
                    }
                    this.b0 = objA;
                    this.a0 = i;
                    objD2 = mh7Var.d(this);
                    if (objD2 == hr1Var) {
                        return hr1Var;
                    }
                    obj2 = objA;
                    if (((Boolean) objD2).booleanValue()) {
                        return obj2;
                    }
                    f04VarD = c86Var.d();
                    if (((AtomicBoolean) f04VarD.a.g.X).get()) {
                        return obj2;
                    }
                    f04VarD.b.e(f04VarD.f, f04VarD.g);
                    return obj2;
                }
                if (i4 == 1) {
                    lh7Var = (lh7) this.Z;
                    mh7Var2 = (mh7) this.b0;
                    fy9.e(obj);
                    objD = obj;
                } else if (i4 == 2) {
                    lh7Var = (lh7) this.Z;
                    mh7Var2 = (mh7) this.b0;
                    fy9.e(obj);
                    mh7 mh7Var5 = mh7Var2;
                    lh7Var3 = lh7Var;
                    mh7Var = mh7Var5;
                    i = 4;
                    sz szVar2 = new sz((rp1) null, z83Var, 4);
                    this.b0 = mh7Var;
                    this.Z = null;
                    this.a0 = 3;
                    objA = mh7Var.a(lh7Var3, szVar2, this);
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                    if (!z) {
                        return objA;
                    }
                    this.b0 = objA;
                    this.a0 = i;
                    objD2 = mh7Var.d(this);
                    if (objD2 == hr1Var) {
                        return hr1Var;
                    }
                    obj2 = objA;
                } else if (i4 == 3) {
                    mh7Var = (mh7) this.b0;
                    fy9.e(obj);
                    objA = obj;
                    i = 4;
                    if (!z) {
                        return objA;
                    }
                    this.b0 = objA;
                    this.a0 = i;
                    objD2 = mh7Var.d(this);
                    if (objD2 == hr1Var) {
                        return hr1Var;
                    }
                    obj2 = objA;
                } else {
                    if (i4 != 4) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj7 = this.b0;
                    fy9.e(obj);
                    obj2 = obj7;
                    objD2 = obj;
                }
                if (((Boolean) objD2).booleanValue()) {
                    return obj2;
                }
                f04VarD = c86Var.d();
                if (((AtomicBoolean) f04VarD.a.g.X).get()) {
                    return obj2;
                }
                f04VarD.b.e(f04VarD.f, f04VarD.g);
                return obj2;
                if (!((Boolean) objD).booleanValue()) {
                    f04 f04VarD3 = c86Var.d();
                    this.b0 = mh7Var2;
                    this.Z = lh7Var;
                    this.a0 = 2;
                    ly9.G(f04VarD3.a);
                    Object objF = f04VarD3.b.f(this);
                    if (objF == hr1Var) {
                        obj4 = objF;
                    }
                    if (obj4 == hr1Var) {
                        return hr1Var;
                    }
                }
                mh7 mh7Var6 = mh7Var2;
                lh7Var3 = lh7Var;
                mh7Var = mh7Var6;
                i = 4;
                sz szVar3 = new sz((rp1) null, z83Var, 4);
                this.b0 = mh7Var;
                this.Z = null;
                this.a0 = 3;
                objA = mh7Var.a(lh7Var3, szVar3, this);
                if (objA == hr1Var) {
                    return hr1Var;
                }
                if (!z) {
                    return objA;
                }
                this.b0 = objA;
                this.a0 = i;
                objD2 = mh7Var.d(this);
                if (objD2 == hr1Var) {
                    return hr1Var;
                }
                obj2 = objA;
                if (((Boolean) objD2).booleanValue()) {
                    return obj2;
                }
                f04VarD = c86Var.d();
                if (((AtomicBoolean) f04VarD.a.g.X).get()) {
                    return obj2;
                }
                f04VarD.b.e(f04VarD.f, f04VarD.g);
                return obj2;
            case 1:
                z83 z83Var2 = (z83) obj6;
                c86 c86Var2 = (c86) obj5;
                int i5 = this.a0;
                if (i5 == 0) {
                    fy9.e(obj);
                    mh7Var3 = (mh7) this.b0;
                    if (!z2) {
                        mh7Var3.getClass();
                        return z83Var2.n(((sz5) mh7Var3).c());
                    }
                    if (z) {
                        lh7Var3 = lh7Var4;
                    }
                    if (!z) {
                        this.b0 = mh7Var3;
                        this.Z = lh7Var3;
                        this.a0 = 1;
                        objD3 = mh7Var3.d(this);
                        if (objD3 == hr1Var) {
                            return hr1Var;
                        }
                        lh7 lh7Var6 = lh7Var3;
                        mh7Var4 = mh7Var3;
                        lh7Var2 = lh7Var6;
                    }
                    sz szVar4 = new sz((rp1) null, z83Var2, 5);
                    this.b0 = mh7Var3;
                    this.Z = null;
                    this.a0 = 3;
                    objA2 = mh7Var3.a(lh7Var3, szVar4, this);
                    if (objA2 == hr1Var) {
                        return hr1Var;
                    }
                    if (!z) {
                        return objA2;
                    }
                    this.b0 = objA2;
                    this.a0 = 4;
                    objD4 = mh7Var3.d(this);
                    if (objD4 == hr1Var) {
                        return hr1Var;
                    }
                    obj3 = objA2;
                    if (((Boolean) objD4).booleanValue()) {
                        return obj3;
                    }
                    f04VarD2 = c86Var2.d();
                    if (((AtomicBoolean) f04VarD2.a.g.X).get()) {
                        return obj3;
                    }
                    f04VarD2.b.e(f04VarD2.f, f04VarD2.g);
                    return obj3;
                }
                if (i5 == 1) {
                    lh7Var2 = (lh7) this.Z;
                    mh7Var4 = (mh7) this.b0;
                    fy9.e(obj);
                    objD3 = obj;
                } else if (i5 == 2) {
                    lh7Var2 = (lh7) this.Z;
                    mh7Var4 = (mh7) this.b0;
                    fy9.e(obj);
                    mh7 mh7Var7 = mh7Var4;
                    lh7Var3 = lh7Var2;
                    mh7Var3 = mh7Var7;
                    sz szVar5 = new sz((rp1) null, z83Var2, 5);
                    this.b0 = mh7Var3;
                    this.Z = null;
                    this.a0 = 3;
                    objA2 = mh7Var3.a(lh7Var3, szVar5, this);
                    if (objA2 == hr1Var) {
                        return hr1Var;
                    }
                    if (!z) {
                        return objA2;
                    }
                    this.b0 = objA2;
                    this.a0 = 4;
                    objD4 = mh7Var3.d(this);
                    if (objD4 == hr1Var) {
                        return hr1Var;
                    }
                    obj3 = objA2;
                } else if (i5 == 3) {
                    mh7Var3 = (mh7) this.b0;
                    fy9.e(obj);
                    objA2 = obj;
                    if (!z) {
                        return objA2;
                    }
                    this.b0 = objA2;
                    this.a0 = 4;
                    objD4 = mh7Var3.d(this);
                    if (objD4 == hr1Var) {
                        return hr1Var;
                    }
                    obj3 = objA2;
                } else {
                    if (i5 != 4) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj8 = this.b0;
                    fy9.e(obj);
                    obj3 = obj8;
                    objD4 = obj;
                }
                if (((Boolean) objD4).booleanValue()) {
                    return obj3;
                }
                f04VarD2 = c86Var2.d();
                if (((AtomicBoolean) f04VarD2.a.g.X).get()) {
                    return obj3;
                }
                f04VarD2.b.e(f04VarD2.f, f04VarD2.g);
                return obj3;
                if (!((Boolean) objD3).booleanValue()) {
                    f04 f04VarD4 = c86Var2.d();
                    this.b0 = mh7Var4;
                    this.Z = lh7Var2;
                    this.a0 = 2;
                    ly9.G(f04VarD4.a);
                    Object objF2 = f04VarD4.b.f(this);
                    if (objF2 == hr1Var) {
                        obj4 = objF2;
                    }
                    if (obj4 == hr1Var) {
                        return hr1Var;
                    }
                }
                mh7 mh7Var8 = mh7Var4;
                lh7Var3 = lh7Var2;
                mh7Var3 = mh7Var8;
                sz szVar6 = new sz((rp1) null, z83Var2, 5);
                this.b0 = mh7Var3;
                this.Z = null;
                this.a0 = 3;
                objA2 = mh7Var3.a(lh7Var3, szVar6, this);
                if (objA2 == hr1Var) {
                    return hr1Var;
                }
                if (!z) {
                    return objA2;
                }
                this.b0 = objA2;
                this.a0 = 4;
                objD4 = mh7Var3.d(this);
                if (objD4 == hr1Var) {
                    return hr1Var;
                }
                obj3 = objA2;
                if (((Boolean) objD4).booleanValue()) {
                    return obj3;
                }
                f04VarD2 = c86Var2.d();
                if (((AtomicBoolean) f04VarD2.a.g.X).get()) {
                    return obj3;
                }
                f04VarD2.b.e(f04VarD2.f, f04VarD2.g);
                return obj3;
            default:
                lj ljVar = (lj) obj6;
                lj ljVar2 = (lj) this.Z;
                gr1 gr1Var = (gr1) this.b0;
                int i6 = this.a0;
                int i7 = 6;
                if (i6 == 0) {
                    fy9.e(obj);
                    if (z2) {
                        t7a.e(gr1Var, null, null, new dr(ljVar2, rp1Var, i3), 3);
                        t7a.e(gr1Var, null, null, new jn2((yp2) obj5, ljVar, rp1Var, i7), 3);
                        return obj4;
                    }
                    if (!z) {
                        t7a.e(gr1Var, null, null, new dr(ljVar2, rp1Var, 8), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar, rp1Var, 9), 3);
                        return obj4;
                    }
                    this.b0 = gr1Var;
                    this.a0 = 1;
                    if (u99.b(220L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i6 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                t7a.e(gr1Var, null, null, new dr(ljVar2, rp1Var, i7), 3);
                t7a.e(gr1Var, null, null, new dr(ljVar, rp1Var, 7), 3);
                return obj4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou1(boolean z, boolean z2, c86 c86Var, rp1 rp1Var, z83 z83Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = z;
        this.d0 = z2;
        this.e0 = c86Var;
        this.f0 = z83Var;
    }
}

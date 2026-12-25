package defpackage;

import android.graphics.Bitmap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a00 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public int a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(tx3 tx3Var, int i, int i2, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.b0 = tx3Var;
        this.Z = i;
        this.a0 = i2;
        this.c0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((a00) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((a00) v(rp1Var, gr1Var)).x(mm7Var);
            case 2:
                return ((a00) v(rp1Var, gr1Var)).x(mm7Var);
            case 3:
                return ((a00) v(rp1Var, gr1Var)).x(mm7Var);
            case 4:
                return ((a00) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                return ((a00) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        switch (i) {
            case 0:
                return new a00((tx3) obj3, this.Z, this.a0, (oy4) obj2, rp1Var);
            case 1:
                return new a00((ea0) obj3, this.a0, (da0) obj2, rp1Var, 1);
            case 2:
                return new a00((xl) obj3, this.a0, (km2) obj2, rp1Var, 2);
            case 3:
                return new a00(this.a0, (ns1) obj3, (z83) obj2, rp1Var);
            case 4:
                return new a00((cw2) obj3, (rv2) obj2, rp1Var);
            default:
                return new a00((qc3) obj3, this.a0, (ex7) obj2, rp1Var, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0112  */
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
        Object objC;
        int i;
        Object objK;
        int iIntValue;
        Object[] objArr;
        boolean z;
        Object value;
        int i2 = this.Y;
        float f = 1.0f;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.b0;
        Object obj3 = this.c0;
        switch (i2) {
            case 0:
                oy4 oy4Var = (oy4) obj3;
                fy9.e(obj);
                long j = ((tx3) obj2).a;
                try {
                    c40 c40VarL = new hu4(19).l((int) (j >> 32), (int) (j & 4294967295L), uz.Y, "12");
                    c40VarL.getClass();
                    int i3 = c40VarL.V;
                    int i4 = c40VarL.U;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i3, Bitmap.Config.RGB_565);
                    bitmapCreateBitmap.getClass();
                    int[] iArr = new int[i4 * i3];
                    int i5 = 0;
                    while (true) {
                        int i6 = c40VarL.U;
                        if (i5 >= i3) {
                            bitmapCreateBitmap.setPixels(iArr, 0, i6, 0, 0, i6, c40VarL.V);
                            oy4Var.setValue(new ye(bitmapCreateBitmap));
                            break;
                        } else {
                            int i7 = i5 * i6;
                            for (int i8 = 0; i8 < i6; i8++) {
                                iArr[i7 + i8] = c40VarL.a(i8, i5) ? this.Z : this.a0;
                            }
                            i5++;
                        }
                        return mm7Var;
                    }
                } catch (Exception unused) {
                    oy4Var.setValue(null);
                }
                break;
            case 1:
                ea0 ea0Var = (ea0) obj2;
                int i9 = this.Z;
                if (i9 == 0) {
                    fy9.e(obj);
                    lj ljVar = ea0Var.d;
                    Float f2 = new Float(1.0f);
                    lj7 lj7VarF = u2a.f(this.a0, 0, nm2.d, 2);
                    this.Z = 1;
                    if (lj.c(ljVar, f2, lj7VarF, null, null, this, 12) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i9 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ((da0) obj3).b.remove(ea0Var);
                return mm7Var;
            case 2:
                int i10 = this.Z;
                if (i10 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (ro0.b(((an0) ((xl) obj2).X).j, 0.0f, this.a0, (km2) obj3, 0, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i10 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 3:
                int i11 = this.Z;
                if (i11 == 0) {
                    fy9.e(obj);
                    float f3 = this.a0;
                    ns1 ns1Var = (ns1) obj2;
                    WeakHashMap weakHashMap = ro0.a;
                    float f4 = Float.NEGATIVE_INFINITY;
                    for (int i12 = 0; i12 < 201; i12++) {
                        float f5 = i12 / 200.0f;
                        float fA = ns1Var.a(f5);
                        if (fA > f4) {
                            f = f5;
                            f4 = fA;
                        }
                    }
                    long jI = ln4.i(f3 * f);
                    this.Z = 1;
                    if (u99.b(jI, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i11 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                z83 z83Var = (z83) obj3;
                if (z83Var != null) {
                    z83Var.n(et7.Y);
                }
                return mm7Var;
            case 4:
                rv2 rv2Var = (rv2) obj3;
                cw2 cw2Var = (cw2) obj2;
                s62 s62Var = cw2Var.b;
                int i13 = this.a0;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj);
                        objC = obj;
                    } else if (i13 == 2) {
                        i = this.Z;
                        fy9.e(obj);
                        objK = obj;
                        iIntValue = ((Number) objK).intValue();
                        if (oz3.d(cw2Var.c.U.getValue(), Boolean.TRUE)) {
                            objArr = true;
                        } else {
                            float f6 = gn1.a;
                            if (iIntValue < 2) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                        }
                        if (i != 0 || objArr == true) {
                            z = i != 0;
                            this.Z = i;
                            this.a0 = 4;
                            if (s62Var.x(z, rv2Var, this) == hr1Var) {
                                return hr1Var;
                            }
                        } else {
                            dq6 dq6Var = cw2Var.M;
                            jl7 jl7Var = new jl7("unlock_pro/");
                            this.Z = i;
                            this.a0 = 3;
                            if (dq6Var.b(jl7Var, this) == hr1Var) {
                                return hr1Var;
                            }
                        }
                    } else {
                        if (i13 != 3 && i13 != 4) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    return mm7Var;
                }
                fy9.e(obj);
                this.a0 = 1;
                objC = s62Var.c(rv2Var, this);
                if (objC == hr1Var) {
                    return hr1Var;
                }
                i = !((nv2) objC).a ? 1 : 0;
                t13 t13VarD = s62Var.d();
                this.Z = i;
                this.a0 = 2;
                objK = pz9.k(t13VarD, this);
                if (objK == hr1Var) {
                    return hr1Var;
                }
                iIntValue = ((Number) objK).intValue();
                if (oz3.d(cw2Var.c.U.getValue(), Boolean.TRUE)) {
                    float f7 = gn1.a;
                    if (iIntValue < 2) {
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                } else {
                    objArr = true;
                }
                if (i != 0) {
                    if (i != 0) {
                    }
                    this.Z = i;
                    this.a0 = 4;
                    if (s62Var.x(z, rv2Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i != 0) {
                    }
                    this.Z = i;
                    this.a0 = 4;
                    if (s62Var.x(z, rv2Var, this) == hr1Var) {
                        return hr1Var;
                    }
                }
                return mm7Var;
            default:
                ex7 ex7Var = (ex7) obj3;
                qc3 qc3Var = (qc3) obj2;
                int i14 = this.Z;
                if (i14 == 0) {
                    fy9.e(obj);
                    tz6 tz6Var = qc3Var.f;
                    do {
                        value = tz6Var.getValue();
                    } while (!tz6Var.j(value, ex7Var));
                    h72 h72Var = qc3Var.b;
                    xc3 xc3VarA = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, this.a0, ex7Var.c, ex7Var.d, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67107071);
                    this.Z = 1;
                    if (h72Var.h(xc3VarA, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i14 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(cw2 cw2Var, rv2 rv2Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 4;
        this.b0 = cw2Var;
        this.c0 = rv2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(int i, ns1 ns1Var, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.a0 = i;
        this.b0 = ns1Var;
        this.c0 = z83Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a00(Object obj, int i, Object obj2, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.b0 = obj;
        this.a0 = i;
        this.c0 = obj2;
    }
}

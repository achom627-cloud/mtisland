package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gk3 {
    public final c64 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final yx4 f = new yx4();
    public final e45 g = new e45();
    public final qx4 h = new qx4(10);

    public gk3(c64 c64Var) {
        this.a = c64Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    public final void a(long j, List list, boolean z) {
        qx4 qx4Var;
        long[] jArr;
        u35 u35Var;
        Object objD;
        Object obj;
        int size = list.size();
        e45 e45Var = this.g;
        e45 e45Var2 = e45Var;
        boolean z2 = true;
        int i = 0;
        while (true) {
            qx4Var = this.h;
            if (i >= size) {
                break;
            }
            ku4 ku4Var = (ku4) list.get(i);
            if (ku4Var.h0) {
                ku4Var.g0 = new zy2(6, this, ku4Var);
                if (z2) {
                    ty4 ty4Var = e45Var2.a;
                    Object[] objArr = ty4Var.U;
                    int i2 = ty4Var.W;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (oz3.d(((u35) obj).c, ku4Var)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    u35Var = (u35) obj;
                    if (u35Var != null) {
                        u35Var.i = true;
                        u35Var.d.a(j);
                        if (z) {
                            Object objD2 = qx4Var.d(j);
                            if (objD2 == null) {
                                objD2 = new yx4();
                                qx4Var.g(j, objD2);
                            }
                            ((yx4) objD2).a(u35Var);
                        }
                    } else {
                        z2 = false;
                        u35Var = new u35(ku4Var);
                        u35Var.d.a(j);
                        if (z) {
                            objD = qx4Var.d(j);
                            if (objD == null) {
                                objD = new yx4();
                                qx4Var.g(j, objD);
                            }
                            ((yx4) objD).a(u35Var);
                        }
                        e45Var2.a.c(u35Var);
                    }
                } else {
                    u35Var = new u35(ku4Var);
                    u35Var.d.a(j);
                    if (z) {
                        objD = qx4Var.d(j);
                        if (objD == null) {
                            objD = new yx4();
                            qx4Var.g(j, objD);
                        }
                        ((yx4) objD).a(u35Var);
                    }
                    e45Var2.a.c(u35Var);
                }
                e45Var2 = u35Var;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = qx4Var.b;
            Object[] objArr2 = qx4Var.c;
            long[] jArr3 = qx4Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                yx4 yx4Var = (yx4) objArr2[i8];
                                ty4 ty4Var2 = e45Var.a;
                                Object[] objArr3 = ty4Var2.U;
                                int i9 = ty4Var2.W;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((u35) objArr3[i10]).f(j3, yx4Var);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        qx4Var.a();
    }

    public final boolean b(x8a x8aVar, boolean z) {
        wg4 wg4Var = (wg4) x8aVar.W;
        c64 c64Var = this.a;
        e45 e45Var = this.g;
        boolean zA = e45Var.a(wg4Var, c64Var, x8aVar, z);
        ty4 ty4Var = e45Var.a;
        if (!zA) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((u35) objArr[i2]).e(x8aVar, z) || z3;
        }
        Object[] objArr2 = ty4Var.U;
        int i3 = ty4Var.W;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((u35) objArr2[i4]).d(x8aVar) || z4;
        }
        e45Var.b(x8aVar);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            yx4 yx4Var = this.f;
            int i5 = yx4Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((ku4) yx4Var.g(i6));
            }
            yx4Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            e45Var.a.j();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        e45 e45Var = this.g;
        ty4 ty4Var = e45Var.a;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u35) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            e45Var.a.j();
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
    public final void d(ku4 ku4Var) {
        if (this.b) {
            this.e = true;
            this.f.a(ku4Var);
            return;
        }
        e45 e45Var = this.g;
        yx4 yx4Var = e45Var.b;
        yx4Var.d();
        yx4Var.a(e45Var);
        while (yx4Var.j()) {
            e45 e45Var2 = (e45) yx4Var.l(yx4Var.b - 1);
            int i = 0;
            while (true) {
                ty4 ty4Var = e45Var2.a;
                if (i < ty4Var.W) {
                    u35 u35Var = (u35) ty4Var.U[i];
                    if (oz3.d(u35Var.c, ku4Var)) {
                        e45Var2.a.m(u35Var);
                        u35Var.c();
                    } else {
                        yx4Var.a(u35Var);
                        i++;
                    }
                }
            }
        }
    }
}

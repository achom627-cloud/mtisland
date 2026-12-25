package defpackage;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i74 implements fk1 {
    public final u64 U;
    public dl1 V;
    public p37 W;
    public int X;
    public int Y;
    public final hy4 Z;
    public final hy4 a0;
    public final c74 b0;
    public final z64 c0;
    public final hy4 d0;
    public final o37 e0;
    public final hy4 f0;
    public final ty4 g0;
    public int h0;
    public int i0;
    public final String j0;

    public i74(u64 u64Var, p37 p37Var) {
        this.U = u64Var;
        this.W = p37Var;
        long[] jArr = rb6.a;
        this.Z = new hy4();
        this.a0 = new hy4();
        this.b0 = new c74(this);
        this.c0 = new z64(this);
        this.d0 = new hy4();
        this.e0 = new o37();
        this.f0 = new hy4();
        this.g0 = new ty4(new Object[16]);
        this.j0 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static final void a(i74 i74Var, Object obj) {
        u64 u64Var = i74Var.U;
        i74Var.h();
        u64 u64Var2 = (u64) i74Var.d0.k(obj);
        if (u64Var2 != null) {
            if (i74Var.i0 <= 0) {
                vv3.b("No pre-composed items to dispose");
            }
            int iL = ((ty4) ((wx4) u64Var.o()).V).l(u64Var2);
            if (iL < ((ty4) ((wx4) u64Var.o()).V).W - i74Var.i0) {
                vv3.b("Item is not in pre-composed item range");
            }
            i74Var.h0++;
            i74Var.i0--;
            a74 a74Var = (a74) i74Var.Z.g(u64Var2);
            if (a74Var != null) {
                c(a74Var);
            }
            int i = (((ty4) ((wx4) u64Var.o()).V).W - i74Var.i0) - i74Var.h0;
            i74Var.j(iL, i);
            i74Var.f(i);
        }
        if (i74Var.g0.k(obj)) {
            u64.W(u64Var, true, 6);
        }
    }

    public static void c(a74 a74Var) {
        iy4 iy4Var;
        fk5 fk5Var = a74Var.f;
        if (fk5Var != null) {
            fk5Var.h.set(hk5.V);
            ev1 ev1Var = fk5Var.k;
            if (((iy4) ev1Var.d).h()) {
                iy4Var = (iy4) ev1Var.d;
                iy4 iy4Var2 = sb6.a;
                ev1Var.d = new iy4();
                ((ty4) ev1Var.c).j();
            } else {
                iy4Var = null;
            }
            ev1Var.b();
            il1 il1Var = fk5Var.a;
            il1Var.k0 = null;
            if (iy4Var != null) {
                il1Var.o0.k = iy4Var;
                il1Var.q0 = 2;
            }
            a74Var.f = null;
            il1 il1Var2 = a74Var.c;
            if (il1Var2 != null) {
                il1Var2.m();
            }
            a74Var.c = null;
        }
    }

    public final void b(a74 a74Var, boolean z) {
        fk5 fk5Var = a74Var.f;
        if (fk5Var != null) {
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                u64 u64Var = this.U;
                u64Var.k0 = true;
                if (z) {
                    while (!fk5Var.c()) {
                        try {
                            fk5Var.e(new e83());
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                fk5Var.a();
                a74Var.f = null;
                u64Var.k0 = false;
                x4a.g(dw6VarD, dw6VarE, z83VarE);
            } catch (Throwable th2) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th2;
            }
        }
    }

    public final l37 d(Object obj) {
        return !this.U.I() ? new f74() : new g74(this, obj);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // defpackage.fk1
    public final void e() {
        il1 il1Var;
        u64 u64Var = this.U;
        u64Var.k0 = true;
        hy4 hy4Var = this.Z;
        Object[] objArr = hy4Var.c;
        long[] jArr = hy4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (il1Var = ((a74) objArr[(i << 3) + i3]).c) != null) {
                            il1Var.m();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        u64Var.Q();
        u64Var.k0 = false;
        hy4Var.a();
        this.a0.a();
        this.i0 = 0;
        this.h0 = 0;
        this.d0.a();
        h();
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.h0 = 0;
        List listO = this.U.o();
        wx4 wx4Var = (wx4) listO;
        int i2 = (((ty4) wx4Var.V).W - this.i0) - 1;
        if (i <= i2) {
            this.e0.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.Z.g((u64) wx4Var.get(i3));
                    objG.getClass();
                    ((ay4) this.e0.V).a(((a74) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.W.h(this.e0);
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            z = false;
            while (i2 >= i) {
                try {
                    u64 u64Var = (u64) ((wx4) listO).get(i2);
                    Object objG2 = this.Z.g(u64Var);
                    objG2.getClass();
                    a74 a74Var = (a74) objG2;
                    Object obj = a74Var.a;
                    if (((ay4) this.e0.V).c(obj)) {
                        this.h0++;
                        if (((Boolean) a74Var.g.getValue()).booleanValue()) {
                            y64 y64Var = u64Var.A0;
                            rn4 rn4Var = y64Var.p;
                            s64 s64Var = s64.W;
                            rn4Var.f0 = s64Var;
                            gh4 gh4Var = y64Var.q;
                            if (gh4Var != null) {
                                gh4Var.d0 = s64Var;
                            }
                            l(a74Var, false);
                            if (a74Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        u64 u64Var2 = this.U;
                        u64Var2.k0 = true;
                        this.Z.k(u64Var);
                        il1 il1Var = a74Var.c;
                        if (il1Var != null) {
                            il1Var.m();
                        }
                        this.U.R(i2, 1);
                        u64Var2.k0 = false;
                    }
                    this.a0.k(obj);
                    i2--;
                } catch (Throwable th) {
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    throw th;
                }
            }
            x4a.g(dw6VarD, dw6VarE, z83VarE);
        } else {
            z = false;
        }
        if (z) {
            synchronized (iw6.c) {
                iy4 iy4Var = iw6.j.h;
                if (iy4Var != null && iy4Var.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                iw6.a();
            }
        }
        h();
    }

    @Override // defpackage.fk1
    public final void g() {
        i(true);
    }

    public final void h() {
        int i = ((ty4) ((wx4) this.U.o()).V).W;
        int i2 = this.Z.e;
        if (i2 != i) {
            vv3.a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.h0;
        int i4 = this.i0;
        if ((i - i3) - i4 < 0) {
            StringBuilder sbN = hi0.n(i, i3, "Incorrect state. Total children ", ". Reusable children ", ". Precomposed children ");
            sbN.append(i4);
            vv3.a(sbN.toString());
        }
        int i5 = this.d0.e;
        int i6 = this.i0;
        if (i5 == i6) {
            return;
        }
        vv3.a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    public final void i(boolean z) {
        this.i0 = 0;
        this.d0.a();
        List listO = this.U.o();
        int i = ((ty4) ((wx4) listO).V).W;
        if (this.h0 != i) {
            this.h0 = i;
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    u64 u64Var = (u64) ((wx4) listO).get(i2);
                    a74 a74Var = (a74) this.Z.g(u64Var);
                    if (a74Var != null && ((Boolean) a74Var.g.getValue()).booleanValue()) {
                        y64 y64Var = u64Var.A0;
                        rn4 rn4Var = y64Var.p;
                        s64 s64Var = s64.W;
                        rn4Var.f0 = s64Var;
                        gh4 gh4Var = y64Var.q;
                        if (gh4Var != null) {
                            gh4Var.d0 = s64Var;
                        }
                        l(a74Var, z);
                        a74Var.a = at9.a;
                    }
                } catch (Throwable th) {
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    throw th;
                }
            }
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            this.a0.a();
        }
        h();
    }

    public final void j(int i, int i2) {
        u64 u64Var = this.U;
        u64Var.k0 = true;
        u64Var.M(i, i2, 1);
        u64Var.k0 = false;
    }

    public final void k(Object obj, n93 n93Var, boolean z) {
        u64 u64Var = this.U;
        if (u64Var.I()) {
            h();
            if (this.a0.c(obj)) {
                return;
            }
            this.f0.k(obj);
            hy4 hy4Var = this.d0;
            Object objG = hy4Var.g(obj);
            if (objG == null) {
                objG = n(obj);
                if (objG != null) {
                    j(((ty4) ((wx4) u64Var.o()).V).l(objG), ((ty4) ((wx4) u64Var.o()).V).W);
                    this.i0++;
                } else {
                    int i = ((ty4) ((wx4) u64Var.o()).V).W;
                    u64 u64Var2 = new u64(2);
                    u64Var.k0 = true;
                    u64Var.B(i, u64Var2);
                    u64Var.k0 = false;
                    this.i0++;
                    objG = u64Var2;
                }
                hy4Var.m(obj, objG);
            }
            m((u64) objG, obj, z, n93Var);
        }
    }

    public final void l(a74 a74Var, boolean z) {
        il1 il1Var;
        if (z || !a74Var.h) {
            a74Var.g = a5a.k(Boolean.FALSE);
        } else {
            a74Var.g.setValue(Boolean.FALSE);
        }
        if (a74Var.f != null) {
            c(a74Var);
            return;
        }
        if (z) {
            il1 il1Var2 = a74Var.c;
            if (il1Var2 != null) {
                il1Var2.l();
                return;
            }
            return;
        }
        zd5 zd5VarM23getOutOfFrameExecutor = ((uc) x64.a(this.U)).m23getOutOfFrameExecutor();
        if (zd5VarM23getOutOfFrameExecutor != null) {
            ((uc) zd5VarM23getOutOfFrameExecutor).D(new nz2(15, a74Var));
        } else {
            if (a74Var.h || (il1Var = a74Var.c) == null) {
                return;
            }
            il1Var.l();
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d5, B:66:0x00d9, B:78:0x011d, B:67:0x00e6, B:68:0x00f1, B:70:0x00f5, B:72:0x010a, B:76:0x0114, B:75:0x010f, B:77:0x011a, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:81:0x0127, B:82:0x0131), top: B:85:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d5, B:66:0x00d9, B:78:0x011d, B:67:0x00e6, B:68:0x00f1, B:70:0x00f5, B:72:0x010a, B:76:0x0114, B:75:0x010f, B:77:0x011a, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:81:0x0127, B:82:0x0131), top: B:85:0x0076 }] */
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
    public final void m(u64 u64Var, Object obj, boolean z, n93 n93Var) {
        boolean z2;
        il1 il1Var;
        hy4 hy4Var = this.Z;
        Object objG = hy4Var.g(u64Var);
        Object obj2 = objG;
        if (objG == null) {
            ij1 ij1Var = g59.a;
            a74 a74Var = new a74();
            a74Var.a = obj;
            a74Var.b = ij1Var;
            a74Var.c = null;
            a74Var.g = a5a.k(Boolean.TRUE);
            hy4Var.m(u64Var, a74Var);
            obj2 = a74Var;
        }
        a74 a74Var2 = (a74) obj2;
        boolean z3 = a74Var2.b != n93Var;
        if (a74Var2.f != null) {
            if (z3) {
                c(a74Var2);
            } else if (z) {
                return;
            } else {
                b(a74Var2, true);
            }
        }
        il1 il1Var2 = a74Var2.c;
        if (il1Var2 != null) {
            synchronized (il1Var2.X) {
                z2 = il1Var2.h0.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || a74Var2.d) {
            a74Var2.b = n93Var;
            if (a74Var2.f != null) {
                vv3.a("new subcompose call while paused composition is still active");
            }
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                u64 u64Var2 = this.U;
                u64Var2.k0 = true;
                il1 il1Var3 = a74Var2.c;
                dl1 dl1Var = this.V;
                if (dl1Var == null) {
                    vv3.c("parent composition reference not set");
                    throw new ii1();
                }
                if (il1Var3 == null) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = i08.a;
                        il1Var = new il1(dl1Var, new il7(u64Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = i08.a;
                        il1Var = new il1(dl1Var, new il7(u64Var));
                    }
                    il1Var3 = il1Var;
                } else {
                    if (il1Var3.q0 == 3) {
                        if (z) {
                            ViewGroup.LayoutParams layoutParams3 = i08.a;
                            il1Var = new il1(dl1Var, new il7(u64Var));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = i08.a;
                            il1Var = new il1(dl1Var, new il7(u64Var));
                        }
                        il1Var3 = il1Var;
                    }
                }
                a74Var2.c = il1Var3;
                n93 ij1Var2 = a74Var2.b;
                if (((uc) x64.a(this.U)).m23getOutOfFrameExecutor() != null) {
                    a74Var2.h = false;
                } else {
                    a74Var2.h = true;
                    ij1Var2 = new ij1(1524156494, true, new yn2(20, a74Var2, ij1Var2));
                }
                if (z) {
                    if (a74Var2.e) {
                        il1Var3.i();
                        il1Var3.q();
                        a74Var2.f = il1Var3.k(true, ij1Var2);
                    } else {
                        a74Var2.f = il1Var3.k(il1Var3.i(), ij1Var2);
                    }
                } else if (a74Var2.e) {
                    il1Var3.i();
                    il1Var3.q();
                    ra3 ra3Var = il1Var3.p0;
                    ra3Var.z = 0;
                    ra3Var.y = true;
                    il1Var3.U.a(il1Var3, ij1Var2);
                    if (ra3Var.F || ra3Var.z != 0) {
                        wr5.a("Cannot disable reuse from root if it was caused by other groups");
                    }
                    ra3Var.z = -1;
                    ra3Var.y = false;
                } else {
                    il1Var3.A(ij1Var2);
                }
                a74Var2.e = false;
                u64Var2.k0 = false;
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                a74Var2.d = false;
            } catch (Throwable th) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th;
            }
        }
    }

    public final u64 n(Object obj) {
        hy4 hy4Var;
        int i;
        if (this.h0 == 0) {
            return null;
        }
        wx4 wx4Var = (wx4) this.U.o();
        int i2 = ((ty4) wx4Var.V).W - this.i0;
        int i3 = i2 - this.h0;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            hy4Var = this.Z;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = hy4Var.g((u64) wx4Var.get(i5));
            objG.getClass();
            if (oz3.d(((a74) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = hy4Var.g((u64) wx4Var.get(i4));
                objG2.getClass();
                a74 a74Var = (a74) objG2;
                Object obj2 = a74Var.a;
                if (obj2 == at9.a || this.W.o(obj, obj2)) {
                    a74Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            j(i5, i3);
        }
        this.h0--;
        u64 u64Var = (u64) wx4Var.get(i3);
        Object objG3 = hy4Var.g(u64Var);
        objG3.getClass();
        a74 a74Var2 = (a74) objG3;
        a74Var2.g = a5a.k(Boolean.TRUE);
        a74Var2.e = true;
        a74Var2.d = true;
        return u64Var;
    }
}

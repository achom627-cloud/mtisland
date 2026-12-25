package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra5 implements k17 {
    public final tz2 a;
    public final aj5 b;
    public final zm4 c;
    public final ys6 d;
    public final na5 e;
    public final i86 f;
    public final ez4 g;

    public ra5(tz2 tz2Var, aj5 aj5Var, zm4 zm4Var, ys6 ys6Var, na5 na5Var) {
        tz2Var.getClass();
        aj5Var.getClass();
        ys6Var.getClass();
        this.a = tz2Var;
        this.b = aj5Var;
        this.c = zm4Var;
        this.d = ys6Var;
        this.e = na5Var;
        this.f = new i86(9);
        this.g = new ez4();
    }

    @Override // defpackage.k17
    public final ys6 a() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:34:0x0077, B:43:0x0088, B:42:0x0085, B:39:0x0080), top: B:52:0x0020, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [ra5] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [az1] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    @Override // defpackage.k17
    public final Object c(az1 az1Var, sp1 sp1Var) throws Throwable {
        pa5 pa5Var;
        ?? F;
        Throwable th;
        ma5 ma5Var;
        ?? r7;
        if (sp1Var instanceof pa5) {
            pa5Var = (pa5) sp1Var;
            int i = pa5Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pa5Var.b0 = i - Integer.MIN_VALUE;
            } else {
                pa5Var = new pa5(this, sp1Var);
            }
        } else {
            pa5Var = new pa5(this, sp1Var);
        }
        Object obj = pa5Var.Z;
        int i2 = pa5Var.b0;
        ez4 ez4Var = this.g;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = pa5Var.X;
                ma5Var = pa5Var.Y;
                try {
                    fy9.e(obj);
                    r7 = this;
                    try {
                        ma5Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r7 != 0) {
                        ez4Var.g(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        ma5Var.close();
                    } catch (Throwable th4) {
                        fv9.a(th, th4);
                    }
                    throw th;
                }
            }
            fy9.e(obj);
            if (((AtomicBoolean) this.f.V).get()) {
                ev2.r("StorageConnection has already been disposed.");
                return null;
            }
            F = ez4Var.f();
            try {
                ma5 ma5Var2 = new ma5(this.a, this.b, this.c);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) F);
                    pa5Var.Y = ma5Var2;
                    pa5Var.X = F;
                    pa5Var.b0 = 1;
                    Object objH = az1Var.h(ma5Var2, boolValueOf, pa5Var);
                    hr1 hr1Var = hr1.U;
                    if (objH == hr1Var) {
                        return hr1Var;
                    }
                    obj = objH;
                    r7 = F == true ? 1 : 0;
                    ma5Var = ma5Var2;
                    ma5Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r7 != 0) {
                        ez4Var.g(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = F == true ? 1 : 0;
                    ma5Var = ma5Var2;
                    ma5Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (F != 0) {
                    ez4Var.g(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            F = this;
            if (F != 0) {
                ez4Var.g(null);
            }
            throw th;
        }
    }

    @Override // defpackage.yd1
    public final void close() {
        ((AtomicBoolean) this.f.V).set(true);
        this.e.c();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ae A[Catch: all -> 0x00b8, IOException -> 0x00bb, TRY_ENTER, TryCatch #9 {IOException -> 0x00bb, all -> 0x00b8, blocks: (B:37:0x00ae, B:39:0x00b4, B:47:0x00c5, B:54:0x00d3, B:53:0x00d0, B:50:0x00cb), top: B:69:0x0027, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[Catch: all -> 0x00b8, IOException -> 0x00bb, TRY_LEAVE, TryCatch #9 {IOException -> 0x00bb, all -> 0x00b8, blocks: (B:37:0x00ae, B:39:0x00b4, B:47:0x00c5, B:54:0x00d3, B:53:0x00d0, B:50:0x00cb), top: B:69:0x0027, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[Catch: all -> 0x00b8, IOException -> 0x00bb, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x00bb, all -> 0x00b8, blocks: (B:37:0x00ae, B:39:0x00b4, B:47:0x00c5, B:54:0x00d3, B:53:0x00d0, B:50:0x00cb), top: B:69:0x0027, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [cz4] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [aj5] */
    /* JADX WARN: Type inference failed for: r0v6, types: [aj5] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, mz1] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [aj5] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3, types: [n93] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [aj5] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [cz4] */
    /* JADX WARN: Type inference failed for: r6v0, types: [tz2] */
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
    @Override // defpackage.k17
    public final Object e(mz1 mz1Var, sp1 sp1Var) throws Throwable {
        qa5 qa5Var;
        ?? E;
        aj5 aj5VarC;
        cz4 cz4Var;
        ?? r10;
        ta5 ta5Var;
        Throwable th;
        yd1 yd1Var;
        ?? r11;
        ?? r0;
        Object obj = ".tmp";
        if (sp1Var instanceof qa5) {
            qa5Var = (qa5) sp1Var;
            int i = qa5Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qa5Var.c0 = i - Integer.MIN_VALUE;
            } else {
                qa5Var = new qa5(this, sp1Var);
            }
        } else {
            qa5Var = new qa5(this, sp1Var);
        }
        ?? r12 = qa5Var.a0;
        int i2 = qa5Var.c0;
        aj5 aj5Var = this.b;
        ?? r6 = this.a;
        hr1 hr1Var = hr1.U;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            fy9.e(r12);
                            if (((AtomicBoolean) this.f.V).get()) {
                                ev2.r("StorageConnection has already been disposed.");
                                return null;
                            }
                            aj5VarC = aj5Var.c();
                            if (aj5VarC == null) {
                                ev2.r("must have a parent path");
                                return null;
                            }
                            r6.m(aj5VarC);
                            qa5Var.X = mz1Var;
                            qa5Var.Y = aj5VarC;
                            cz4Var = this.g;
                            qa5Var.Z = cz4Var;
                            qa5Var.c0 = 1;
                            r10 = mz1Var;
                            if (cz4Var.h(qa5Var) != hr1Var) {
                            }
                            return hr1Var;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                ev2.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yd1Var = (yd1) qa5Var.Z;
                            mz1Var = qa5Var.Y;
                            obj = (cz4) qa5Var.X;
                            try {
                                fy9.e(r12);
                                r0 = obj;
                                r11 = mz1Var;
                                try {
                                    yd1Var.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (r6.z(r11)) {
                                    r6.h(r11, aj5Var);
                                }
                                r0.g(null);
                                return mm7.a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    yd1Var.close();
                                } catch (Throwable th4) {
                                    fv9.a(th, th4);
                                }
                                throw th;
                            }
                        }
                        cz4 cz4Var2 = (cz4) qa5Var.Z;
                        aj5VarC = qa5Var.Y;
                        n93 n93Var = (n93) qa5Var.X;
                        fy9.e(r12);
                        cz4Var = cz4Var2;
                        r10 = n93Var;
                        qa5Var.X = cz4Var;
                        qa5Var.Y = E;
                        qa5Var.Z = ta5Var;
                        qa5Var.c0 = 2;
                        if (r10.k(ta5Var, qa5Var) != hr1Var) {
                            r11 = E;
                            yd1Var = ta5Var;
                            r0 = cz4Var;
                            yd1Var.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (r6.z(r11)) {
                                r6.h(r11, aj5Var);
                            }
                            r0.g(null);
                            return mm7.a;
                        }
                        return hr1Var;
                    } catch (Throwable th5) {
                        mz1Var = E;
                        obj = cz4Var;
                        th = th5;
                        yd1Var = ta5Var;
                        yd1Var.close();
                        throw th;
                    }
                    r6.v(E);
                    ta5Var = new ta5(r6, E, this.c);
                } catch (IOException e) {
                    e = e;
                    if (r6.z(E)) {
                        try {
                            r6.v(E);
                        } catch (IOException unused) {
                        }
                    }
                    throw e;
                }
                E = aj5VarC.e(aj5Var.b().concat(".tmp"));
            } catch (Throwable th6) {
                th = th6;
                r12.g(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            E = mz1Var;
            if (r6.z(E)) {
                r6.v(E);
            }
            throw e;
        } catch (Throwable th7) {
            th = th7;
            r12 = obj;
            r12.g(null);
            throw th;
        }
    }
}

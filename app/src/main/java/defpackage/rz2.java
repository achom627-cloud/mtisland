package defpackage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rz2 implements k17 {
    public final File a;
    public final ys6 b;
    public final nz2 c;
    public final AtomicBoolean d;
    public final ez4 e;

    public rz2(File file, ys6 ys6Var, nz2 nz2Var) {
        ys6Var.getClass();
        this.a = file;
        this.b = ys6Var;
        this.c = nz2Var;
        this.d = new AtomicBoolean(false);
        this.e = new ez4();
    }

    @Override // defpackage.k17
    public final ys6 a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:34:0x006f, B:43:0x0080, B:42:0x007d, B:39:0x0078), top: B:50:0x0020, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [rz2] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [az1] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    @Override // defpackage.k17
    public final Object c(az1 az1Var, sp1 sp1Var) throws Throwable {
        pz2 pz2Var;
        ?? F;
        Throwable th;
        mz2 mz2Var;
        ?? r5;
        if (sp1Var instanceof pz2) {
            pz2Var = (pz2) sp1Var;
            int i = pz2Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pz2Var.b0 = i - Integer.MIN_VALUE;
            } else {
                pz2Var = new pz2(this, sp1Var);
            }
        } else {
            pz2Var = new pz2(this, sp1Var);
        }
        Object obj = pz2Var.Z;
        int i2 = pz2Var.b0;
        ez4 ez4Var = this.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = pz2Var.X;
                mz2Var = pz2Var.Y;
                try {
                    fy9.e(obj);
                    r5 = this;
                    try {
                        mz2Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        ez4Var.g(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        mz2Var.close();
                    } catch (Throwable th4) {
                        fv9.a(th, th4);
                    }
                    throw th;
                }
            }
            fy9.e(obj);
            if (this.d.get()) {
                ev2.r("StorageConnection has already been disposed.");
                return null;
            }
            F = ez4Var.f();
            try {
                mz2 mz2Var2 = new mz2(this.a);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) F);
                    pz2Var.Y = mz2Var2;
                    pz2Var.X = F;
                    pz2Var.b0 = 1;
                    Object objH = az1Var.h(mz2Var2, boolValueOf, pz2Var);
                    hr1 hr1Var = hr1.U;
                    if (objH == hr1Var) {
                        return hr1Var;
                    }
                    obj = objH;
                    r5 = F == true ? 1 : 0;
                    mz2Var = mz2Var2;
                    mz2Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        ez4Var.g(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = F == true ? 1 : 0;
                    mz2Var = mz2Var2;
                    mz2Var.close();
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
        }
    }

    @Override // defpackage.yd1
    public final void close() {
        this.d.set(true);
        this.c.c();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bc A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x00ff, B:66:0x0116, B:68:0x011c, B:69:0x011f, B:61:0x010e, B:60:0x010b), top: B:78:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x00ff, B:66:0x0116, B:68:0x011c, B:69:0x011f, B:61:0x010e, B:60:0x010b), top: B:78:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [n93] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, qz2, rp1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [cz4] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [cz4] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v6, types: [ez4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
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
        ?? qz2Var;
        ?? r11;
        ?? r10;
        ?? r9;
        File file;
        uz2 uz2Var;
        Throwable th;
        uz2 uz2Var2;
        ?? r1;
        File file2;
        if (sp1Var instanceof qz2) {
            qz2 qz2Var2 = (qz2) sp1Var;
            int i = qz2Var2.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qz2Var2.c0 = i - Integer.MIN_VALUE;
                qz2Var = qz2Var2;
            } else {
                qz2Var = new qz2(this, sp1Var);
            }
        } else {
            qz2Var = new qz2(this, sp1Var);
        }
        Object obj = qz2Var.a0;
        int i2 = qz2Var.c0;
        File file3 = this.a;
        hr1 hr1Var = hr1.U;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                fy9.e(obj);
                                if (this.d.get()) {
                                    ev2.r("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        b66.k(file3, "Unable to create parent directories of ");
                                        return null;
                                    }
                                }
                                qz2Var.X = mz1Var;
                                ?? r12 = this.e;
                                qz2Var.Y = r12;
                                qz2Var.c0 = 1;
                                Object objH = r12.h(qz2Var);
                                r9 = r12;
                                r10 = mz1Var;
                                if (objH != hr1Var) {
                                }
                                return hr1Var;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                uz2Var2 = qz2Var.Z;
                                File file4 = (File) qz2Var.Y;
                                cz4 cz4Var = (cz4) qz2Var.X;
                                try {
                                    fy9.e(obj);
                                    r1 = cz4Var;
                                    file2 = file4;
                                    try {
                                        uz2Var2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        try {
                                            Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    r1.g(null);
                                    return mm7.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        uz2Var2.close();
                                    } catch (Throwable th4) {
                                        fv9.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            cz4 cz4Var2 = (cz4) qz2Var.Y;
                            n93 n93Var = (n93) qz2Var.X;
                            fy9.e(obj);
                            r9 = cz4Var2;
                            r10 = n93Var;
                            qz2Var.X = r9;
                            qz2Var.Y = file;
                            qz2Var.Z = uz2Var;
                            qz2Var.c0 = 2;
                            if (r10.k(uz2Var, qz2Var) != hr1Var) {
                                r1 = r9;
                                file2 = file;
                                uz2Var2 = uz2Var;
                                uz2Var2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                }
                                r1.g(null);
                                return mm7.a;
                            }
                            return hr1Var;
                        } catch (Throwable th5) {
                            th = th5;
                            uz2Var2 = uz2Var;
                            uz2Var2.close();
                            throw th;
                        }
                        uz2Var = new uz2(file);
                    } catch (IOException e) {
                        e = e;
                        r11 = file;
                        if (!r11.exists()) {
                            throw e;
                        }
                        r11.delete();
                        throw e;
                    }
                    file = new File(file3.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    qz2Var = r9;
                    th = th6;
                    qz2Var.g(null);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e2) {
            e = e2;
            r11 = mz1Var;
        }
    }
}

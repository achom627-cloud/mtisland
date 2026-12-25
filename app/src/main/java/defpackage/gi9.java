package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import com.pryshedko.mtisland.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gi9 {
    public static final ro3 a = new ro3(21);
    public static kt3 b;

    public static final void a(vr4 vr4Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1411099419);
        int i2 = (ra3Var2.d(vr4Var.ordinal()) ? 32 : 16) | i | (ra3Var2.h(z83Var) ? 256 : 128);
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.mini_capsule_alignment, kr2.U, null, null, ra3Var2, 384, 24);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.string.mini_capsule_alignment_center);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(null, numValueOf, null, r67Var, null, null, null, 501), new p67(null, Integer.valueOf(R.string.mini_capsule_alignment_left), null, r67Var, null, null, null, 501), new p67(null, Integer.valueOf(R.string.mini_capsule_alignment_right), null, r67Var, null, null, null, 501));
                ra3Var2.k0(objO);
            }
            List list = (List) objO;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i3 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            int iOrdinal = vr4Var.ordinal();
            ra4 ra4Var = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            boolean z = (i2 & 896) == 256;
            Object objO2 = ra3Var2.O();
            if (z || objO2 == lo8Var) {
                objO2 = new u4(20, z83Var);
                ra3Var2.k0(objO2);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4Var, false, false, false, (z83) objO2, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, vr4Var, z83Var, 26);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PowerSettingsNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 3.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(8.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(13.0f, 4.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.c();
        bj5VarI.j(17.14f, 5.86f);
        bj5VarI.e(-0.39f, 0.39f, -0.38f, 1.0f, -0.01f, 1.39f);
        bj5VarI.e(1.13f, 1.2f, 1.83f, 2.8f, 1.87f, 4.57f);
        bj5VarI.e(0.09f, 3.83f, -3.08f, 7.13f, -6.91f, 7.17f);
        bj5VarI.d(8.18f, 19.05f, 5.0f, 15.9f, 5.0f, 12.0f);
        bj5VarI.e(0.0f, -1.84f, 0.71f, -3.51f, 1.87f, -4.76f);
        bj5VarI.e(0.37f, -0.39f, 0.37f, -1.0f, -0.01f, -1.38f);
        bj5VarI.e(-0.4f, -0.4f, -1.05f, -0.39f, -1.43f, 0.02f);
        bj5VarI.d(3.98f, 7.42f, 3.07f, 9.47f, 3.0f, 11.74f);
        bj5VarI.e(-0.14f, 4.88f, 3.83f, 9.1f, 8.71f, 9.25f);
        bj5VarI.e(5.1f, 0.16f, 9.29f, -3.93f, 9.29f, -9.0f);
        bj5VarI.e(0.0f, -2.37f, -0.92f, -4.51f, -2.42f, -6.11f);
        bj5VarI.e(-0.38f, -0.41f, -1.04f, -0.42f, -1.44f, -0.02f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static void c(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0184 A[Catch: IllegalStateException -> 0x016a, IOException -> 0x016c, FileNotFoundException -> 0x016e, TRY_LEAVE, TryCatch #34 {FileNotFoundException -> 0x016e, IOException -> 0x016c, IllegalStateException -> 0x016a, blocks: (B:81:0x0147, B:86:0x0165, B:104:0x0184, B:102:0x0181, B:101:0x017e), top: B:284:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x019a  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #25 {all -> 0x01cb, blocks: (B:117:0x01b1, B:119:0x01bd, B:128:0x01ce), top: B:267:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ce A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #25 {all -> 0x01cb, blocks: (B:117:0x01b1, B:119:0x01bd, B:128:0x01ce), top: B:267:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:153:0x021b A[Catch: all -> 0x0259, TryCatch #35 {all -> 0x0259, blocks: (B:151:0x0215, B:153:0x021b, B:154:0x021f, B:156:0x0225), top: B:276:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0225 A[Catch: all -> 0x0259, TRY_LEAVE, TryCatch #35 {all -> 0x0259, blocks: (B:151:0x0215, B:153:0x021b, B:154:0x021f, B:156:0x0225), top: B:276:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:250:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x022a A[EDGE_INSN: B:287:0x022a->B:158:0x022a BREAK  A[LOOP:0: B:154:0x021f->B:288:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x0115, IllegalStateException -> 0x0118, IOException -> 0x011a, TRY_LEAVE, TryCatch #35 {IOException -> 0x011a, IllegalStateException -> 0x0118, blocks: (B:50:0x00f6, B:52:0x0100, B:63:0x011c, B:64:0x0121), top: B:283:0x00f6, outer: #33 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011c A[Catch: all -> 0x0115, IllegalStateException -> 0x0118, IOException -> 0x011a, TRY_ENTER, TryCatch #35 {IOException -> 0x011a, IllegalStateException -> 0x0118, blocks: (B:50:0x00f6, B:52:0x0100, B:63:0x011c, B:64:0x0121), top: B:283:0x00f6, outer: #33 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x015b A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #8 {all -> 0x0170, blocks: (B:83:0x014f, B:85:0x015b, B:96:0x0173, B:97:0x0178), top: B:250:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0173 A[Catch: all -> 0x0170, TRY_ENTER, TryCatch #8 {all -> 0x0170, blocks: (B:83:0x014f, B:85:0x015b, B:96:0x0173, B:97:0x0178), top: B:250:0x014f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v71, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    public static void d(Context context, Executor executor, lv5 lv5Var, boolean z) {
        boolean z2;
        ?? A;
        byte[] bArr;
        zc2[] zc2VarArrM;
        zc2[] zc2VarArr;
        byte[] bArr2;
        tc2 tc2Var;
        ?? r7;
        String str;
        FileInputStream fileInputStreamA;
        boolean zEquals;
        lv5 lv5Var2;
        zc2[] zc2VarArr2;
        byte[] bArr3;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i;
        ?? r9;
        boolean z4;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r10;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                lv5Var.n(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    aw5.b(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            tc2 tc2Var2 = new tc2(assets, executor, lv5Var, name, file2);
            if (!file2.exists()) {
                try {
                    if (file2.createNewFile()) {
                        tc2Var2.a = true;
                        A = tc2Var2.a(assets, "dexopt/baseline.prof");
                        bArr = ki9.a;
                        if (A != 0) {
                            if (Arrays.equals(bArr, ms9.g(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            zc2VarArrM = ki9.m(A, ms9.g(A, 4), (String) tc2Var2.e);
                            A.close();
                            tc2Var2.f = zc2VarArrM;
                        }
                        zc2VarArr = (zc2[]) tc2Var2.f;
                        bArr2 = ni9.a;
                        if (zc2VarArr != null) {
                            str = "dexopt/baseline.profm";
                            fileInputStreamA = tc2Var2.a(assets, "dexopt/baseline.profm");
                            r7 = str;
                            if (fileInputStreamA != null) {
                                zEquals = Arrays.equals(ki9.b, ms9.g(fileInputStreamA, 4));
                                if (zEquals) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                tc2Var2.f = ki9.j(fileInputStreamA, ms9.g(fileInputStreamA, 4), bArr2, zc2VarArr);
                                fileInputStreamA.close();
                                tc2Var = tc2Var2;
                                A = zEquals;
                            } else {
                                if (fileInputStreamA != null) {
                                    fileInputStreamA.close();
                                    r7 = str;
                                }
                                tc2Var = null;
                                A = r7;
                            }
                            if (tc2Var != null) {
                                tc2Var2 = tc2Var;
                            }
                        }
                        lv5Var2 = (lv5) tc2Var2.c;
                        zc2VarArr2 = (zc2[]) tc2Var2.f;
                        if (zc2VarArr2 != null) {
                            if (tc2Var2.a) {
                                ev2.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr);
                            byteArrayOutputStream.write(bArr2);
                            if (ki9.o(byteArrayOutputStream, bArr2, zc2VarArr2)) {
                                tc2Var2.g = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                tc2Var2.f = null;
                            } else {
                                lv5Var2.n(5, null);
                                tc2Var2.f = null;
                                byteArrayOutputStream.close();
                            }
                        }
                        bArr3 = (byte[]) tc2Var2.g;
                        if (bArr3 != null) {
                            if (tc2Var2.a) {
                                ev2.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr3);
                            fileOutputStream = new FileOutputStream((File) tc2Var2.d);
                            channel = fileOutputStream.getChannel();
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                if (fileLockTryLock.isValid()) {
                                    bArr4 = new byte[512];
                                    while (true) {
                                        i = byteArrayInputStream.read(bArr4);
                                        if (i > 0) {
                                            break;
                                            break;
                                        }
                                        fileOutputStream.write(bArr4, 0, i);
                                    }
                                    r9 = 1;
                                    tc2Var2.b(1, null);
                                    fileLockTryLock.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    tc2Var2.g = null;
                                    tc2Var2.f = null;
                                    z3 = true;
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        z3 = false;
                        r9 = 1;
                        if (z3) {
                            c(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r10 = r9;
                    } else {
                        tc2Var2.b(4, null);
                        z2 = true;
                        z4 = false;
                        r10 = z2;
                    }
                } catch (IOException unused2) {
                    z2 = true;
                    tc2Var2.b(4, null);
                }
            } else if (file2.canWrite()) {
                tc2Var2.a = true;
                try {
                    A = tc2Var2.a(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e) {
                    lv5Var.n(6, e);
                    A = 0;
                } catch (IOException e2) {
                    lv5Var.n(7, e2);
                    A = 0;
                }
                bArr = ki9.a;
                try {
                    if (A != 0) {
                        try {
                            if (Arrays.equals(bArr, ms9.g(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            zc2VarArrM = ki9.m(A, ms9.g(A, 4), (String) tc2Var2.e);
                            try {
                                A.close();
                            } catch (IOException e3) {
                                lv5Var.n(7, e3);
                            }
                            tc2Var2.f = zc2VarArrM;
                        } catch (IOException e4) {
                            lv5Var.n(7, e4);
                            try {
                                A.close();
                            } catch (IOException e5) {
                                lv5Var.n(7, e5);
                            }
                            zc2VarArrM = null;
                        } catch (IllegalStateException e6) {
                            lv5Var.n(8, e6);
                            A.close();
                            zc2VarArrM = null;
                        }
                    }
                    zc2VarArr = (zc2[]) tc2Var2.f;
                    bArr2 = ni9.a;
                    if (zc2VarArr != null) {
                        try {
                            str = "dexopt/baseline.profm";
                            fileInputStreamA = tc2Var2.a(assets, "dexopt/baseline.profm");
                            r7 = str;
                            if (fileInputStreamA != null) {
                                try {
                                    zEquals = Arrays.equals(ki9.b, ms9.g(fileInputStreamA, 4));
                                    if (zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    tc2Var2.f = ki9.j(fileInputStreamA, ms9.g(fileInputStreamA, 4), bArr2, zc2VarArr);
                                    fileInputStreamA.close();
                                    tc2Var = tc2Var2;
                                    A = zEquals;
                                } catch (Throwable th5) {
                                    try {
                                        fileInputStreamA.close();
                                        throw th5;
                                    } catch (Throwable th6) {
                                        th5.addSuppressed(th6);
                                        throw th5;
                                    }
                                }
                            } else {
                                if (fileInputStreamA != null) {
                                    fileInputStreamA.close();
                                    r7 = str;
                                }
                                tc2Var = null;
                                A = r7;
                            }
                        } catch (FileNotFoundException e7) {
                            lv5Var.n(9, e7);
                            r7 = A;
                        } catch (IOException e8) {
                            lv5Var.n(7, e8);
                            r7 = A;
                        } catch (IllegalStateException e9) {
                            tc2Var2.f = null;
                            lv5Var.n(8, e9);
                            r7 = A;
                        }
                        if (tc2Var != null) {
                            tc2Var2 = tc2Var;
                        }
                    }
                    lv5Var2 = (lv5) tc2Var2.c;
                    zc2VarArr2 = (zc2[]) tc2Var2.f;
                    if (zc2VarArr2 != null) {
                        if (tc2Var2.a) {
                            ev2.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            return;
                        }
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (ki9.o(byteArrayOutputStream, bArr2, zc2VarArr2)) {
                                    lv5Var2.n(5, null);
                                    tc2Var2.f = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    tc2Var2.g = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    tc2Var2.f = null;
                                }
                            } catch (Throwable th7) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th7;
                                } catch (Throwable th8) {
                                    th7.addSuppressed(th8);
                                    throw th7;
                                }
                            }
                        } catch (IOException e10) {
                            lv5Var2.n(7, e10);
                        } catch (IllegalStateException e11) {
                            lv5Var2.n(8, e11);
                        }
                    }
                    bArr3 = (byte[]) tc2Var2.g;
                    if (bArr3 != null) {
                        z3 = false;
                        r9 = 1;
                    } else {
                        try {
                            if (tc2Var2.a) {
                                ev2.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                try {
                                    byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream((File) tc2Var2.d);
                                            try {
                                                try {
                                                    channel = fileOutputStream.getChannel();
                                                    try {
                                                        fileLockTryLock = channel.tryLock();
                                                        try {
                                                            try {
                                                                if (fileLockTryLock != null) {
                                                                    try {
                                                                        if (fileLockTryLock.isValid()) {
                                                                            bArr4 = new byte[512];
                                                                            while (true) {
                                                                                i = byteArrayInputStream.read(bArr4);
                                                                                if (i > 0) {
                                                                                    break;
                                                                                } else {
                                                                                    fileOutputStream.write(bArr4, 0, i);
                                                                                }
                                                                            }
                                                                            r9 = 1;
                                                                            tc2Var2.b(1, null);
                                                                            fileLockTryLock.close();
                                                                            channel.close();
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            tc2Var2.g = null;
                                                                            tc2Var2.f = null;
                                                                            z3 = true;
                                                                        }
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        Throwable th10 = th;
                                                                        if (fileLockTryLock == null) {
                                                                            throw th10;
                                                                        }
                                                                        try {
                                                                            fileLockTryLock.close();
                                                                            throw th10;
                                                                        } catch (Throwable th11) {
                                                                            th10.addSuppressed(th11);
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                }
                                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                Throwable th13 = th;
                                                                if (channel == null) {
                                                                    throw th13;
                                                                }
                                                                try {
                                                                    channel.close();
                                                                    throw th13;
                                                                } catch (Throwable th14) {
                                                                    th13.addSuppressed(th14);
                                                                    throw th13;
                                                                }
                                                            }
                                                        } catch (Throwable th15) {
                                                            th = th15;
                                                        }
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                    }
                                                } catch (Throwable th17) {
                                                    th = th17;
                                                    th2 = th;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th2;
                                                    } catch (Throwable th18) {
                                                        th2.addSuppressed(th18);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                th2 = th;
                                                fileOutputStream.close();
                                                throw th2;
                                            }
                                        } catch (Throwable th20) {
                                            th = th20;
                                            th = th;
                                            try {
                                                byteArrayInputStream.close();
                                                throw th;
                                            } catch (Throwable th21) {
                                                th.addSuppressed(th21);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th22) {
                                        th = th22;
                                        th = th;
                                        byteArrayInputStream.close();
                                        throw th;
                                    }
                                } catch (FileNotFoundException e12) {
                                    e = e12;
                                    A = 1;
                                    tc2Var2.b(6, e);
                                    r8 = A;
                                    tc2Var2.g = null;
                                    tc2Var2.f = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e13) {
                                    e = e13;
                                    A = 1;
                                    tc2Var2.b(7, e);
                                    r8 = A;
                                    tc2Var2.g = null;
                                    tc2Var2.f = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (FileNotFoundException e14) {
                                e = e14;
                                tc2Var2.b(6, e);
                                r8 = A;
                                tc2Var2.g = null;
                                tc2Var2.f = null;
                                z3 = false;
                                r9 = r8;
                            } catch (IOException e15) {
                                e = e15;
                                tc2Var2.b(7, e);
                                r8 = A;
                                tc2Var2.g = null;
                                tc2Var2.f = null;
                                z3 = false;
                                r9 = r8;
                            }
                        } catch (Throwable th23) {
                            tc2Var2.g = null;
                            tc2Var2.f = null;
                            throw th23;
                        }
                    }
                    if (z3) {
                        c(packageInfo, filesDir);
                    }
                    z4 = z3;
                    r10 = r9;
                } catch (Throwable th24) {
                    try {
                        A.close();
                        throw th24;
                    } catch (IOException e16) {
                        lv5Var.n(7, e16);
                        throw th24;
                    }
                }
            } else {
                tc2Var2.b(4, null);
                z2 = true;
                z4 = false;
                r10 = z2;
            }
            aw5.b(context, (z4 && z) ? r10 : 0);
        } catch (PackageManager.NameNotFoundException e17) {
            lv5Var.n(7, e17);
            aw5.b(context, false);
        }
    }
}

package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tb implements nh0 {
    public final vi0 U;
    public final CameraDevice V;
    public final String W;
    public final zf0 X;
    public final fw3 Y;
    public final he7 Z;
    public final ju a0;
    public final ou b0;

    public tb(vi0 vi0Var, CameraDevice cameraDevice, String str, zf0 zf0Var, fw3 fw3Var, he7 he7Var) {
        vi0Var.getClass();
        str.getClass();
        zf0Var.getClass();
        he7Var.getClass();
        this.U = vi0Var;
        this.V = cameraDevice;
        this.W = str;
        this.X = zf0Var;
        this.Y = fw3Var;
        this.Z = he7Var;
        this.a0 = f4a.a(false);
        this.b0 = f4a.c(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v0, types: [he7] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    @Override // defpackage.nh0
    public final boolean E(InputConfiguration inputConfiguration, ArrayList arrayList, m11 m11Var) throws Throwable {
        String str;
        ?? r9;
        String str2;
        String str3;
        rm6 rm6Var;
        boolean z;
        boolean z2;
        mm7 mm7Var;
        ?? r10;
        ?? r11 = this.Z;
        CameraDevice cameraDevice = this.V;
        m11Var.getClass();
        ch5 ch5VarA = a(m11Var);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var2 = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var2 != null) {
            b(rm6Var2);
        }
        String str4 = this.W;
        String strK = hi0.k("CXCP#createReprocessableCaptureSession-", str4);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(strK);
                zf0 zf0Var = this.X;
                try {
                    rm6Var = rm6Var2;
                    try {
                        zf0 zf0Var2 = this.X;
                        fw3 fw3Var = this.Y;
                        try {
                            Handler handlerA = r11.a();
                            str3 = strK;
                            z = true;
                            try {
                                cameraDevice.createReprocessableCaptureSession(inputConfiguration, arrayList, new bc(this, m11Var, rm6Var, zf0Var2, fw3Var, handlerA), r11.a());
                                mm7Var = mm7.a;
                                z2 = false;
                                r10 = z;
                            } catch (Exception e) {
                                e = e;
                                if (e instanceof CameraAccessException) {
                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                                    int reason = cameraAccessException.getReason();
                                    int i = 3;
                                    if (reason != z) {
                                        if (reason == 2) {
                                            i = 6;
                                        } else if (reason == 3) {
                                            i = 0;
                                        } else if (reason == 4) {
                                            i = z ? 1 : 0;
                                        } else if (reason != 5) {
                                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                            i = 11;
                                        } else {
                                            i = 2;
                                        }
                                    }
                                    zf0Var.a(i, str4, z);
                                } else {
                                    if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z2 = false;
                                        zf0Var.a(9, str4, false);
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                    }
                                    mm7Var = null;
                                    r10 = z;
                                }
                                z2 = false;
                                mm7Var = null;
                                r10 = z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str3 = strK;
                            z = true;
                        } catch (Throwable th) {
                            th = th;
                            str2 = strK;
                            r11 = 1;
                            str = str2;
                            r9 = r11;
                            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(str, " - ")));
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                        str3 = strK;
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = 1;
                        str2 = strK;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str3 = strK;
                    rm6Var = rm6Var2;
                    z = true;
                } catch (Throwable th3) {
                    th = th3;
                    str2 = strK;
                    r11 = 1;
                }
                Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r10, null, "%.3f ms", uq1.m(str3, " - ")));
                if (mm7Var == null) {
                    Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                    if (rm6Var != null) {
                        c(rm6Var);
                    }
                }
                return mm7Var != null ? r10 : z2;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            str = strK;
            r9 = 1;
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(str, " - ")));
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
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
    @Override // defpackage.nh0
    public final boolean F(List list, m11 m11Var) throws Throwable {
        String str;
        ?? r9;
        String str2;
        boolean z;
        rm6 rm6Var;
        boolean z2;
        mm7 mm7Var;
        ?? r10;
        he7 he7Var = this.Z;
        CameraDevice cameraDevice = this.V;
        m11Var.getClass();
        ch5 ch5VarA = a(m11Var);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var2 = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var2 != null) {
            b(rm6Var2);
        }
        String str3 = this.W;
        String strK = hi0.k("CXCP#createCaptureSession-", str3);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strK);
            zf0 zf0Var = this.X;
            try {
                rm6Var = rm6Var2;
                try {
                    zf0 zf0Var2 = this.X;
                    fw3 fw3Var = this.Y;
                    try {
                        Handler handlerA = he7Var.a();
                        str2 = strK;
                        z = true;
                        try {
                            try {
                                cameraDevice.createCaptureSession(list, new bc(this, m11Var, rm6Var, zf0Var2, fw3Var, handlerA), he7Var.a());
                                mm7Var = mm7.a;
                                z2 = false;
                                r10 = z;
                            } catch (Exception e) {
                                e = e;
                                if (e instanceof CameraAccessException) {
                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                                    int reason = cameraAccessException.getReason();
                                    int i = 3;
                                    if (reason != z) {
                                        if (reason == 2) {
                                            i = 6;
                                        } else if (reason == 3) {
                                            i = 0;
                                        } else if (reason == 4) {
                                            i = z ? 1 : 0;
                                        } else if (reason != 5) {
                                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                            i = 11;
                                        } else {
                                            i = 2;
                                        }
                                    }
                                    zf0Var.a(i, str3, z);
                                } else {
                                    if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z2 = false;
                                        zf0Var.a(9, str3, false);
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                    }
                                    mm7Var = null;
                                    r10 = z;
                                }
                                z2 = false;
                                mm7Var = null;
                                r10 = z;
                            }
                        } catch (Throwable th) {
                            th = th;
                            str = str2;
                            r9 = z;
                            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(str, " - ")));
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = strK;
                        z = true;
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = strK;
                        z = true;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    str2 = strK;
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    str2 = strK;
                }
            } catch (Exception e4) {
                e = e4;
                str2 = strK;
                rm6Var = rm6Var2;
                z = true;
            } catch (Throwable th4) {
                th = th4;
                str2 = strK;
                z = true;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r10, null, "%.3f ms", uq1.m(str2, " - ")));
            if (mm7Var == null) {
                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                if (rm6Var != null) {
                    c(rm6Var);
                }
            }
            return mm7Var != null ? r10 : z2;
        } catch (Throwable th5) {
            th = th5;
            str = strK;
            r9 = 1;
        }
    }

    @Override // defpackage.nh0
    public final void G() {
        if (!this.a0.b()) {
            ev2.r("Check failed.");
            return;
        }
        ou ouVar = this.b0;
        ouVar.getClass();
        rm6 rm6Var = (rm6) ou.b.getAndSet(ouVar, null);
        if (rm6Var != null) {
            c(rm6Var);
        }
    }

    @Override // defpackage.nh0
    public final void I(int i) {
        try {
            Trace.beginSection("setCameraAudioRestriction");
            String str = this.W;
            zf0 zf0Var = this.X;
            try {
                this.V.setCameraAudioRestriction(i);
            } catch (Exception e) {
                int i2 = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i2 = 3;
                    } else if (reason == 2) {
                        i2 = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
                            i2 = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i2 = 11;
                        } else {
                            i2 = 2;
                        }
                    }
                    zf0Var.a(i2, str, true);
                } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    zf0Var.a(9, str, false);
                } else {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // defpackage.nh0
    public final void R() {
        rm6 rm6Var;
        if (!this.a0.a() || (rm6Var = (rm6) this.b0.a) == null) {
            return;
        }
        b(rm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00de A[Catch: all -> 0x00b8, TryCatch #2 {all -> 0x00b8, blocks: (B:25:0x0096, B:27:0x00a2, B:29:0x00a8, B:31:0x00b4, B:36:0x00be, B:37:0x00c5, B:38:0x00c6, B:46:0x00da, B:48:0x00de, B:57:0x010b, B:63:0x012a, B:66:0x0130, B:68:0x0134, B:70:0x0138, B:72:0x013c, B:75:0x0141, B:77:0x0145, B:78:0x014b, B:79:0x014c), top: B:95:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b A[Catch: all -> 0x00b8, TryCatch #2 {all -> 0x00b8, blocks: (B:25:0x0096, B:27:0x00a2, B:29:0x00a8, B:31:0x00b4, B:36:0x00be, B:37:0x00c5, B:38:0x00c6, B:46:0x00da, B:48:0x00de, B:57:0x010b, B:63:0x012a, B:66:0x0130, B:68:0x0134, B:70:0x0138, B:72:0x013c, B:75:0x0141, B:77:0x0145, B:78:0x014b, B:79:0x014c), top: B:95:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0130 A[Catch: all -> 0x00b8, TryCatch #2 {all -> 0x00b8, blocks: (B:25:0x0096, B:27:0x00a2, B:29:0x00a8, B:31:0x00b4, B:36:0x00be, B:37:0x00c5, B:38:0x00c6, B:46:0x00da, B:48:0x00de, B:57:0x010b, B:63:0x012a, B:66:0x0130, B:68:0x0134, B:70:0x0138, B:72:0x013c, B:75:0x0141, B:77:0x0145, B:78:0x014b, B:79:0x014c), top: B:95:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:83:0x018b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00de, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x010b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x018b, please report this as an issue */
    @Override // defpackage.nh0
    public final boolean V(ux2 ux2Var) throws Throwable {
        String str;
        long j;
        String str2;
        boolean z;
        mm7 mm7Var;
        CameraAccessException cameraAccessException;
        int reason;
        int i;
        boolean z2;
        xj3 xj3Var = ux2Var.b;
        CameraDevice cameraDevice = this.V;
        Integer num = ux2Var.f;
        vx2 vx2Var = ux2Var.g;
        ch5 ch5VarA = a(vx2Var);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var != null) {
            b(rm6Var);
        }
        String str3 = this.W;
        String strK = hi0.k("CXCP#createExtensionSession-", str3);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(strK);
                zf0 zf0Var = this.X;
                try {
                    int iIntValue = num.intValue();
                    ArrayList arrayList = ux2Var.a;
                    j = jElapsedRealtimeNanos;
                    try {
                        try {
                            ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                try {
                                    Object obj = arrayList.get(i2);
                                    int i3 = i2 + 1;
                                    pf pfVar = (pf) obj;
                                    vx2 vx2Var2 = vx2Var;
                                    arrayList2.add((OutputConfiguration) pfVar.r(m26.a(OutputConfiguration.class)));
                                    vx2Var = vx2Var2;
                                    i2 = i3;
                                } catch (Throwable th) {
                                    th = th;
                                    str = "%.3f ms";
                                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str, uq1.m(strK, " - ")));
                                    throw th;
                                }
                            }
                            str2 = "%.3f ms";
                            try {
                                ExtensionSessionConfiguration extensionSessionConfiguration = new ExtensionSessionConfiguration(iIntValue, arrayList2, xj3Var, new me(this, vx2Var, rm6Var, this.X, this.Y, xj3Var));
                                pf pfVar2 = ux2Var.h;
                                if (pfVar2 != null && Build.VERSION.SDK_INT >= 34) {
                                    OutputConfiguration outputConfiguration = (OutputConfiguration) pfVar2.r(m26.a(OutputConfiguration.class));
                                    if (outputConfiguration == null) {
                                        throw new IllegalStateException("Failed to unwrap Postview OutputConfiguration");
                                    }
                                    extensionSessionConfiguration.setPostviewOutputConfiguration(outputConfiguration);
                                }
                                cameraDevice.createExtensionSession(extensionSessionConfiguration);
                                mm7Var = mm7.a;
                                z = false;
                            } catch (Exception e) {
                                e = e;
                                if (!(e instanceof CameraAccessException)) {
                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    cameraAccessException = (CameraAccessException) e;
                                    reason = cameraAccessException.getReason();
                                    i = 3;
                                    z2 = true;
                                    if (reason != 1) {
                                        if (reason != 2) {
                                            i = 6;
                                        } else if (reason != 3) {
                                            z2 = true;
                                            i = 0;
                                        } else if (reason != 4) {
                                            z2 = true;
                                            i = 1;
                                        } else if (reason != 5) {
                                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                            i = 11;
                                        } else {
                                            i = 2;
                                        }
                                        z2 = true;
                                    }
                                    zf0Var.a(i, str3, z2);
                                } else {
                                    if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z = false;
                                        zf0Var.a(9, str3, false);
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                    }
                                    mm7Var = null;
                                }
                                z = false;
                                mm7Var = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str2 = "%.3f ms";
                            if (!(e instanceof CameraAccessException)) {
                                if (e instanceof IllegalArgumentException) {
                                }
                                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                z = false;
                                zf0Var.a(9, str3, false);
                                mm7Var = null;
                                Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                                if (mm7Var == null) {
                                    Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                                    if (rm6Var != null) {
                                        c(rm6Var);
                                    }
                                }
                                if (mm7Var != null) {
                                    return true;
                                }
                                return z;
                            }
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            cameraAccessException = (CameraAccessException) e;
                            reason = cameraAccessException.getReason();
                            i = 3;
                            z2 = true;
                            if (reason != 1) {
                                if (reason != 2) {
                                    i = 6;
                                } else if (reason != 3) {
                                    z2 = true;
                                    i = 0;
                                } else if (reason != 4) {
                                    z2 = true;
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                                z2 = true;
                            }
                            zf0Var.a(i, str3, z2);
                            z = false;
                            mm7Var = null;
                            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                            if (mm7Var == null) {
                                Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                                if (rm6Var != null) {
                                    c(rm6Var);
                                }
                            }
                            if (mm7Var != null) {
                                return true;
                            }
                            return z;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = "%.3f ms";
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str, uq1.m(strK, " - ")));
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    j = jElapsedRealtimeNanos;
                } catch (Throwable th3) {
                    th = th3;
                    j = jElapsedRealtimeNanos;
                }
                Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                if (mm7Var == null) {
                    Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                    if (rm6Var != null) {
                        c(rm6Var);
                    }
                }
                if (mm7Var != null) {
                    return true;
                }
                return z;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            str = "%.3f ms";
            j = jElapsedRealtimeNanos;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0225  */
    /* JADX WARN: Code duplicated, block: B:106:0x023d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0242 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0244  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171 A[Catch: all -> 0x00b7, TryCatch #7 {all -> 0x00b7, blocks: (B:27:0x00a0, B:29:0x00af, B:36:0x00c9, B:37:0x00ec, B:39:0x00f2, B:40:0x0100, B:41:0x010a, B:43:0x0110, B:45:0x0122, B:47:0x012f, B:48:0x0133, B:50:0x0145, B:53:0x014f, B:54:0x0152, B:56:0x0154, B:57:0x0157, B:66:0x016d, B:68:0x0171, B:77:0x019e, B:85:0x01c3, B:87:0x01c8, B:89:0x01ce, B:91:0x01d2, B:93:0x01d6, B:96:0x01db, B:98:0x01df, B:99:0x01e5, B:100:0x01e6), top: B:124:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x019b  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e A[Catch: all -> 0x00b7, TryCatch #7 {all -> 0x00b7, blocks: (B:27:0x00a0, B:29:0x00af, B:36:0x00c9, B:37:0x00ec, B:39:0x00f2, B:40:0x0100, B:41:0x010a, B:43:0x0110, B:45:0x0122, B:47:0x012f, B:48:0x0133, B:50:0x0145, B:53:0x014f, B:54:0x0152, B:56:0x0154, B:57:0x0157, B:66:0x016d, B:68:0x0171, B:77:0x019e, B:85:0x01c3, B:87:0x01c8, B:89:0x01ce, B:91:0x01d2, B:93:0x01d6, B:96:0x01db, B:98:0x01df, B:99:0x01e5, B:100:0x01e6), top: B:124:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8 A[Catch: all -> 0x00b7, TryCatch #7 {all -> 0x00b7, blocks: (B:27:0x00a0, B:29:0x00af, B:36:0x00c9, B:37:0x00ec, B:39:0x00f2, B:40:0x0100, B:41:0x010a, B:43:0x0110, B:45:0x0122, B:47:0x012f, B:48:0x0133, B:50:0x0145, B:53:0x014f, B:54:0x0152, B:56:0x0154, B:57:0x0157, B:66:0x016d, B:68:0x0171, B:77:0x019e, B:85:0x01c3, B:87:0x01c8, B:89:0x01ce, B:91:0x01d2, B:93:0x01d6, B:96:0x01db, B:98:0x01df, B:99:0x01e5, B:100:0x01e6), top: B:124:0x0039 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0225, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0171, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x019e, please report this as an issue */
    @Override // defpackage.nh0
    public final boolean Z(mm6 mm6Var) throws Throwable {
        String str;
        long j;
        zf0 zf0Var;
        String str2;
        boolean z;
        mm7 mm7Var;
        CameraAccessException cameraAccessException;
        int reason;
        int i;
        boolean z2;
        CameraDevice cameraDevice = this.V;
        ch5 ch5VarA = a(mm6Var.e);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var != null) {
            b(rm6Var);
        }
        String str3 = this.W;
        String strK = hi0.k("CXCP#createCaptureSession-", str3);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(strK);
                zf0 zf0Var2 = this.X;
                try {
                    int i2 = mm6Var.a;
                    ArrayList arrayList = mm6Var.c;
                    j = jElapsedRealtimeNanos;
                    try {
                        try {
                            ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                try {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    int i4 = i2;
                                    arrayList2.add((OutputConfiguration) ((pf) obj).r(m26.a(OutputConfiguration.class)));
                                    i2 = i4;
                                } catch (Throwable th) {
                                    th = th;
                                    str = "%.3f ms";
                                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str, uq1.m(strK, " - ")));
                                    throw th;
                                }
                            }
                            int i5 = i2;
                            Executor executor = mm6Var.d;
                            try {
                                zf0Var = zf0Var2;
                                str2 = "%.3f ms";
                                try {
                                    bc bcVar = new bc(this, mm6Var.e, rm6Var, this.X, this.Y, this.Z.a());
                                    executor.getClass();
                                    SessionConfiguration sessionConfiguration = new SessionConfiguration(i5, arrayList2, executor, bcVar);
                                    List list = mm6Var.b;
                                    if (list != null) {
                                        sessionConfiguration.setInputConfiguration(x2a.a(str3, list));
                                    }
                                    try {
                                        Trace.beginSection("createCaptureRequest");
                                        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(mm6Var.f);
                                        Trace.endSection();
                                        builderCreateCaptureRequest.getClass();
                                        Set set = (Set) ((if0) this.U).b0.getValue();
                                        ArrayList arrayList3 = new ArrayList(ye1.r(set, 10));
                                        Iterator it = set.iterator();
                                        while (it.hasNext()) {
                                            arrayList3.add(((CaptureRequest.Key) it.next()).getName());
                                        }
                                        for (Map.Entry entry : mm6Var.g.entrySet()) {
                                            Object key = entry.getKey();
                                            Object value = entry.getValue();
                                            if ((key instanceof CaptureRequest.Key) && arrayList3.contains(((CaptureRequest.Key) key).getName())) {
                                                by9.c(builderCreateCaptureRequest, key, value);
                                            }
                                        }
                                        CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
                                        captureRequestBuild.getClass();
                                        sessionConfiguration.setSessionParameters(captureRequestBuild);
                                        try {
                                            Trace.beginSection("Api28Compat.createCaptureSession");
                                            cameraDevice.createCaptureSession(sessionConfiguration);
                                            Trace.endSection();
                                            mm7Var = mm7.a;
                                        } catch (Throwable th2) {
                                            Trace.endSection();
                                            throw th2;
                                        }
                                    } catch (Throwable th3) {
                                        Trace.endSection();
                                        throw th3;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    if (e instanceof CameraAccessException) {
                                        zf0 zf0Var3 = zf0Var;
                                        if (e instanceof IllegalArgumentException) {
                                        }
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z = false;
                                        zf0Var3.a(9, str3, false);
                                        mm7Var = null;
                                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                                        if (mm7Var == null) {
                                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                            if (rm6Var != null) {
                                                c(rm6Var);
                                            }
                                        }
                                        if (mm7Var != null) {
                                            return true;
                                        }
                                        return z;
                                    }
                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    cameraAccessException = (CameraAccessException) e;
                                    reason = cameraAccessException.getReason();
                                    i = 3;
                                    z2 = true;
                                    if (reason != 1) {
                                        if (reason != 2) {
                                            if (reason != 3) {
                                                i = 0;
                                            } else if (reason != 4) {
                                                i = 1;
                                            } else if (reason != 5) {
                                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                                i = 11;
                                            } else {
                                                i = 2;
                                            }
                                            z2 = true;
                                        } else {
                                            i = 6;
                                        }
                                        z2 = true;
                                    } else {
                                        zf0Var = zf0Var;
                                    }
                                    zf0Var.a(i, str3, z2);
                                    mm7Var = null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                zf0Var = zf0Var2;
                                str2 = "%.3f ms";
                                if (e instanceof CameraAccessException) {
                                    zf0 zf0Var4 = zf0Var;
                                    if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z = false;
                                        zf0Var4.a(9, str3, false);
                                        mm7Var = null;
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                    }
                                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                                    if (mm7Var == null) {
                                        Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                        if (rm6Var != null) {
                                            c(rm6Var);
                                        }
                                    }
                                    if (mm7Var != null) {
                                        return true;
                                    }
                                    return z;
                                }
                                Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                cameraAccessException = (CameraAccessException) e;
                                reason = cameraAccessException.getReason();
                                i = 3;
                                z2 = true;
                                if (reason != 1) {
                                    if (reason != 2) {
                                        if (reason != 3) {
                                            i = 0;
                                        } else if (reason != 4) {
                                            i = 1;
                                        } else if (reason != 5) {
                                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                            i = 11;
                                        } else {
                                            i = 2;
                                        }
                                        z2 = true;
                                    } else {
                                        i = 6;
                                    }
                                    z2 = true;
                                } else {
                                    zf0Var = zf0Var;
                                }
                                zf0Var.a(i, str3, z2);
                                mm7Var = null;
                                z = false;
                                Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                                if (mm7Var == null) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                    if (rm6Var != null) {
                                        c(rm6Var);
                                    }
                                }
                                if (mm7Var != null) {
                                    return true;
                                }
                                return z;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            zf0Var = zf0Var2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str = "%.3f ms";
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str, uq1.m(strK, " - ")));
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    zf0Var = zf0Var2;
                    j = jElapsedRealtimeNanos;
                } catch (Throwable th5) {
                    th = th5;
                    j = jElapsedRealtimeNanos;
                }
                z = false;
                Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, str2, uq1.m(strK, " - ")));
                if (mm7Var == null) {
                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                    if (rm6Var != null) {
                        c(rm6Var);
                    }
                }
                if (mm7Var != null) {
                    return true;
                }
                return z;
            } catch (Throwable th6) {
                th = th6;
                str = "%.3f ms";
                j = jElapsedRealtimeNanos;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final ch5 a(rm6 rm6Var) {
        if (this.a0.b()) {
            c(rm6Var);
            return new ch5(Boolean.FALSE, null);
        }
        Boolean bool = Boolean.TRUE;
        ou ouVar = this.b0;
        ouVar.getClass();
        return new ch5(bool, ou.b.getAndSet(ouVar, rm6Var));
    }

    public final void b(rm6 rm6Var) {
        try {
            Trace.beginSection(this + "#onSessionDisconnected");
            rm6Var.b();
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.nh0
    public final CaptureRequest.Builder b0(int i) throws Throwable {
        double d;
        CaptureRequest.Builder builderCreateCaptureRequest;
        StringBuilder sb = new StringBuilder("CXCP#createCaptureRequest-");
        String str = this.W;
        sb.append(str);
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            zf0 zf0Var = this.X;
            try {
                builderCreateCaptureRequest = this.V.createCaptureRequest(i);
                d = 1000000.0d;
            } catch (Exception e) {
                d = 1000000.0d;
                int i2 = 0;
                try {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        if (reason == 1) {
                            i2 = 3;
                        } else if (reason == 2) {
                            i2 = 6;
                        } else if (reason != 3) {
                            if (reason == 4) {
                                i2 = 1;
                            } else if (reason != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                i2 = 11;
                            } else {
                                i2 = 2;
                            }
                        }
                        zf0Var.a(i2, str, true);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        zf0Var.a(9, str, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    builderCreateCaptureRequest = null;
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return builderCreateCaptureRequest;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            throw th;
        }
    }

    public final void c(rm6 rm6Var) {
        try {
            Trace.beginSection(this + "#onSessionFinalized");
            rm6Var.a();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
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
    @Override // defpackage.nh0
    public final boolean g0(ArrayList arrayList, m11 m11Var) throws Throwable {
        String str;
        ?? r9;
        String str2;
        boolean z;
        rm6 rm6Var;
        boolean z2;
        mm7 mm7Var;
        ?? r10;
        he7 he7Var = this.Z;
        CameraDevice cameraDevice = this.V;
        m11Var.getClass();
        ch5 ch5VarA = a(m11Var);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var2 = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var2 != null) {
            b(rm6Var2);
        }
        String str3 = this.W;
        String strK = hi0.k("CXCP#createConstrainedHighSpeedCaptureSession-", str3);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strK);
            zf0 zf0Var = this.X;
            try {
                rm6Var = rm6Var2;
                try {
                    zf0 zf0Var2 = this.X;
                    fw3 fw3Var = this.Y;
                    try {
                        Handler handlerA = he7Var.a();
                        str2 = strK;
                        z = true;
                        try {
                            try {
                                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, new bc(this, m11Var, rm6Var, zf0Var2, fw3Var, handlerA), he7Var.a());
                                mm7Var = mm7.a;
                                z2 = false;
                                r10 = z;
                            } catch (Exception e) {
                                e = e;
                                if (e instanceof CameraAccessException) {
                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                                    int reason = cameraAccessException.getReason();
                                    int i = 3;
                                    if (reason != z) {
                                        if (reason == 2) {
                                            i = 6;
                                        } else if (reason == 3) {
                                            i = 0;
                                        } else if (reason == 4) {
                                            i = z ? 1 : 0;
                                        } else if (reason != 5) {
                                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                            i = 11;
                                        } else {
                                            i = 2;
                                        }
                                    }
                                    zf0Var.a(i, str3, z);
                                } else {
                                    if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z2 = false;
                                        zf0Var.a(9, str3, false);
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                    }
                                    mm7Var = null;
                                    r10 = z;
                                }
                                z2 = false;
                                mm7Var = null;
                                r10 = z;
                            }
                        } catch (Throwable th) {
                            th = th;
                            str = str2;
                            r9 = z;
                            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(str, " - ")));
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = strK;
                        z = true;
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = strK;
                        z = true;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    str2 = strK;
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    str2 = strK;
                }
            } catch (Exception e4) {
                e = e4;
                str2 = strK;
                rm6Var = rm6Var2;
                z = true;
            } catch (Throwable th4) {
                th = th4;
                str2 = strK;
                z = true;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r10, null, "%.3f ms", uq1.m(str2, " - ")));
            if (mm7Var == null) {
                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                if (rm6Var != null) {
                    c(rm6Var);
                }
            }
            return mm7Var != null ? r10 : z2;
        } catch (Throwable th5) {
            th = th5;
            str = strK;
            r9 = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[Catch: all -> 0x00ab, TryCatch #4 {all -> 0x00ab, blocks: (B:22:0x009c, B:30:0x00b2, B:32:0x00b6, B:41:0x00e3, B:47:0x0102, B:50:0x0108, B:52:0x010c, B:54:0x0110, B:56:0x0114, B:59:0x0119, B:61:0x011d, B:62:0x0123, B:63:0x0124), top: B:79:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e3 A[Catch: all -> 0x00ab, TryCatch #4 {all -> 0x00ab, blocks: (B:22:0x009c, B:30:0x00b2, B:32:0x00b6, B:41:0x00e3, B:47:0x0102, B:50:0x0108, B:52:0x010c, B:54:0x0110, B:56:0x0114, B:59:0x0119, B:61:0x011d, B:62:0x0123, B:63:0x0124), top: B:79:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0108 A[Catch: all -> 0x00ab, TryCatch #4 {all -> 0x00ab, blocks: (B:22:0x009c, B:30:0x00b2, B:32:0x00b6, B:41:0x00e3, B:47:0x0102, B:50:0x0108, B:52:0x010c, B:54:0x0110, B:56:0x0114, B:59:0x0119, B:61:0x011d, B:62:0x0123, B:63:0x0124), top: B:79:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0161  */
    /* JADX WARN: Code duplicated, block: B:69:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x017e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0180  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00b6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0161, please report this as an issue */
    @Override // defpackage.nh0
    public final boolean h(dw3 dw3Var, ArrayList arrayList, m11 m11Var) throws Throwable {
        long j;
        rm6 rm6Var;
        boolean z;
        mm7 mm7Var;
        CameraAccessException cameraAccessException;
        int reason;
        int i;
        boolean z2;
        ArrayList arrayList2 = arrayList;
        he7 he7Var = this.Z;
        CameraDevice cameraDevice = this.V;
        m11Var.getClass();
        ch5 ch5VarA = a(m11Var);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var2 = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var2 != null) {
            b(rm6Var2);
        }
        String str = this.W;
        String strK = hi0.k("CXCP#createReprocessableCaptureSessionByConfigurations-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strK);
            zf0 zf0Var = this.X;
            try {
                InputConfiguration inputConfiguration = new InputConfiguration(dw3Var.a, dw3Var.b, dw3Var.c);
                ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    arrayList3.add((OutputConfiguration) ((pf) obj).r(m26.a(OutputConfiguration.class)));
                    arrayList2 = arrayList;
                }
                rm6Var = rm6Var2;
                try {
                    j = jElapsedRealtimeNanos;
                    try {
                        try {
                            cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, arrayList3, new bc(this, m11Var, rm6Var, this.X, this.Y, he7Var.a()), he7Var.a());
                            mm7Var = mm7.a;
                            z = false;
                        } catch (Exception e) {
                            e = e;
                            if (!(e instanceof CameraAccessException)) {
                                Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                cameraAccessException = (CameraAccessException) e;
                                reason = cameraAccessException.getReason();
                                i = 3;
                                z2 = true;
                                if (reason != 1) {
                                    if (reason != 2) {
                                        i = 6;
                                    } else if (reason != 3) {
                                        z2 = true;
                                        i = 0;
                                    } else if (reason != 4) {
                                        z2 = true;
                                        i = 1;
                                    } else if (reason != 5) {
                                        Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                        i = 11;
                                    } else {
                                        i = 2;
                                    }
                                    z2 = true;
                                }
                                zf0Var.a(i, str, z2);
                            } else {
                                if (e instanceof IllegalArgumentException) {
                                }
                                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                z = false;
                                zf0Var.a(9, str, false);
                                mm7Var = null;
                            }
                            z = false;
                            mm7Var = null;
                        }
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, "%.3f ms", uq1.m(strK, " - ")));
                        if (mm7Var == null) {
                            Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                            if (rm6Var != null) {
                                c(rm6Var);
                            }
                        }
                        if (mm7Var != null) {
                            return true;
                        }
                        return z;
                    } catch (Throwable th) {
                        th = th;
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, "%.3f ms", uq1.m(strK, " - ")));
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    j = jElapsedRealtimeNanos;
                    if (!(e instanceof CameraAccessException)) {
                        if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            z = false;
                            zf0Var.a(9, str, false);
                        } else {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        mm7Var = null;
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, "%.3f ms", uq1.m(strK, " - ")));
                        if (mm7Var == null) {
                            Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                            if (rm6Var != null) {
                                c(rm6Var);
                            }
                        }
                        if (mm7Var != null) {
                            return true;
                        }
                        return z;
                    }
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    cameraAccessException = (CameraAccessException) e;
                    reason = cameraAccessException.getReason();
                    i = 3;
                    z2 = true;
                    if (reason != 1) {
                        if (reason != 2) {
                            i = 6;
                        } else if (reason != 3) {
                            z2 = true;
                            i = 0;
                        } else if (reason != 4) {
                            z2 = true;
                            i = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i = 11;
                        } else {
                            i = 2;
                        }
                        z2 = true;
                    }
                    zf0Var.a(i, str, z2);
                    z = false;
                    mm7Var = null;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(j) / 1000000.0d)}, 1, null, "%.3f ms", uq1.m(strK, " - ")));
                    if (mm7Var == null) {
                        Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                        if (rm6Var != null) {
                            c(rm6Var);
                        }
                    }
                    if (mm7Var != null) {
                        return true;
                    }
                    return z;
                }
            } catch (Exception e3) {
                e = e3;
                rm6Var = rm6Var2;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jElapsedRealtimeNanos;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00aa A[Catch: all -> 0x009d, TryCatch #3 {all -> 0x009d, blocks: (B:21:0x008d, B:30:0x00a6, B:32:0x00aa, B:41:0x00d6, B:47:0x00f6, B:49:0x00fb, B:51:0x0101, B:53:0x0105, B:55:0x0109, B:58:0x010e, B:60:0x0112, B:61:0x0118, B:62:0x0119), top: B:75:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6 A[Catch: all -> 0x009d, TryCatch #3 {all -> 0x009d, blocks: (B:21:0x008d, B:30:0x00a6, B:32:0x00aa, B:41:0x00d6, B:47:0x00f6, B:49:0x00fb, B:51:0x0101, B:53:0x0105, B:55:0x0109, B:58:0x010e, B:60:0x0112, B:61:0x0118, B:62:0x0119), top: B:75:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9 A[PHI: r5
      0x00e9: PHI (r5v2 int) = (r5v1 int), (r5v4 int), (r5v7 int), (r5v9 int), (r5v10 int) binds: [B:33:0x00c9, B:46:0x00f4, B:44:0x00ee, B:43:0x00ec, B:41:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb A[Catch: all -> 0x009d, TryCatch #3 {all -> 0x009d, blocks: (B:21:0x008d, B:30:0x00a6, B:32:0x00aa, B:41:0x00d6, B:47:0x00f6, B:49:0x00fb, B:51:0x0101, B:53:0x0105, B:55:0x0109, B:58:0x010e, B:60:0x0112, B:61:0x0118, B:62:0x0119), top: B:75:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0172  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00aa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00d6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0155, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    @Override // defpackage.nh0
    public final boolean m(ArrayList arrayList, m11 m11Var) throws Throwable {
        int i;
        zf0 zf0Var;
        boolean z;
        boolean z2;
        mm7 mm7Var;
        CameraAccessException cameraAccessException;
        int reason;
        int i2;
        ?? r9;
        boolean z3;
        ArrayList arrayList2 = arrayList;
        he7 he7Var = this.Z;
        CameraDevice cameraDevice = this.V;
        m11Var.getClass();
        ch5 ch5VarA = a(m11Var);
        boolean zBooleanValue = ((Boolean) ch5VarA.U).booleanValue();
        rm6 rm6Var = (rm6) ch5VarA.V;
        if (!zBooleanValue) {
            return false;
        }
        if (rm6Var != null) {
            b(rm6Var);
        }
        String str = this.W;
        String strK = hi0.k("CXCP#createCaptureSessionByOutputConfigurations-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strK);
            zf0 zf0Var2 = this.X;
            try {
                ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    arrayList3.add((OutputConfiguration) ((pf) obj).r(m26.a(OutputConfiguration.class)));
                    arrayList2 = arrayList;
                }
                zf0 zf0Var3 = this.X;
                fw3 fw3Var = this.Y;
                try {
                    Handler handlerA = he7Var.a();
                    zf0Var = zf0Var2;
                    i = 1;
                    z3 = true;
                    z = true;
                    try {
                        try {
                            cameraDevice.createCaptureSessionByOutputConfigurations(arrayList3, new bc(this, m11Var, rm6Var, zf0Var3, fw3Var, handlerA), he7Var.a());
                            mm7Var = mm7.a;
                        } catch (Exception e) {
                            e = e;
                            if (e instanceof CameraAccessException) {
                                zf0 zf0Var4 = zf0Var;
                                if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                    z2 = false;
                                    zf0Var4.a(9, str, false);
                                    mm7Var = null;
                                    r9 = z;
                                } else {
                                    if (!(e instanceof IllegalStateException)) {
                                        throw e;
                                    }
                                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                }
                                Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(strK, " - ")));
                                if (mm7Var == null) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                    if (rm6Var != null) {
                                        c(rm6Var);
                                    }
                                }
                                return mm7Var != null ? r9 : z2;
                            }
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            cameraAccessException = (CameraAccessException) e;
                            reason = cameraAccessException.getReason();
                            i2 = 3;
                            if (reason == z) {
                                if (reason != 2) {
                                    i2 = 6;
                                } else if (reason != 3) {
                                    i2 = 0;
                                } else if (reason != 4) {
                                    i2 = z ? 1 : 0;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i2 = 11;
                                } else {
                                    i2 = 2;
                                }
                            }
                            zf0Var.a(i2, str, z);
                            mm7Var = null;
                            z3 = z;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, i, null, "%.3f ms", uq1.m(strK, " - ")));
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    zf0Var = zf0Var2;
                    z = true;
                    if (e instanceof CameraAccessException) {
                        zf0 zf0Var5 = zf0Var;
                        if (e instanceof IllegalArgumentException) {
                        }
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        z2 = false;
                        zf0Var5.a(9, str, false);
                        mm7Var = null;
                        r9 = z;
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(strK, " - ")));
                        if (mm7Var == null) {
                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                            if (rm6Var != null) {
                                c(rm6Var);
                            }
                        }
                        if (mm7Var != null) {
                        }
                    }
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    cameraAccessException = (CameraAccessException) e;
                    reason = cameraAccessException.getReason();
                    i2 = 3;
                    if (reason == z) {
                        if (reason != 2) {
                            i2 = 6;
                        } else if (reason != 3) {
                            i2 = 0;
                        } else if (reason != 4) {
                            i2 = z ? 1 : 0;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i2 = 11;
                        } else {
                            i2 = 2;
                        }
                    }
                    zf0Var.a(i2, str, z);
                    mm7Var = null;
                    z3 = z;
                    z2 = false;
                    r9 = z3;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(strK, " - ")));
                    if (mm7Var == null) {
                        Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                        if (rm6Var != null) {
                            c(rm6Var);
                        }
                    }
                    if (mm7Var != null) {
                    }
                }
            } catch (Exception e3) {
                e = e3;
                zf0Var = zf0Var2;
            }
            z2 = false;
            r9 = z3;
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, r9, null, "%.3f ms", uq1.m(strK, " - ")));
            if (mm7Var == null) {
                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                if (rm6Var != null) {
                    c(rm6Var);
                }
            }
            if (mm7Var != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            i = 1;
        }
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(CameraDevice.class))) {
            return this.V;
        }
        return null;
    }

    public final String toString() {
        return "AndroidCameraDevice(camera=" + ((Object) ii0.b(this.W)) + ')';
    }

    @Override // defpackage.nh0
    public final String v() {
        return this.W;
    }

    @Override // defpackage.nh0
    public final CaptureRequest.Builder z(TotalCaptureResult totalCaptureResult) throws Throwable {
        double d;
        CaptureRequest.Builder builderCreateReprocessCaptureRequest;
        StringBuilder sb = new StringBuilder("CXCP#createReprocessCaptureRequest-");
        String str = this.W;
        sb.append(str);
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            zf0 zf0Var = this.X;
            try {
                builderCreateReprocessCaptureRequest = this.V.createReprocessCaptureRequest(totalCaptureResult);
                d = 1000000.0d;
            } catch (Exception e) {
                d = 1000000.0d;
                int i = 0;
                try {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        if (reason == 1) {
                            i = 3;
                        } else if (reason == 2) {
                            i = 6;
                        } else if (reason != 3) {
                            if (reason == 4) {
                                i = 1;
                            } else if (reason != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                i = 11;
                            } else {
                                i = 2;
                            }
                        }
                        zf0Var.a(i, str, true);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        zf0Var.a(9, str, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    builderCreateReprocessCaptureRequest = null;
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return builderCreateReprocessCaptureRequest;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            throw th;
        }
    }
}

package defpackage;

import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class le implements h11 {
    public final he7 a;
    public final uh0 b;
    public final t17 c;
    public final cg0 d;
    public final h27 e;

    public le(he7 he7Var, uh0 uh0Var, t17 t17Var, cg0 cg0Var, h27 h27Var) {
        he7Var.getClass();
        uh0Var.getClass();
        cg0Var.getClass();
        h27Var.getClass();
        this.a = he7Var;
        this.b = uh0Var;
        this.c = t17Var;
        this.d = cg0Var;
        this.e = h27Var;
    }

    @Override // defpackage.h11
    public final g11 a(nh0 nh0Var, Map map, m11 m11Var) throws Exception {
        ff0 ff0VarA;
        nh0Var.getClass();
        map.getClass();
        m11Var.getClass();
        uh0 uh0Var = this.b;
        if (uh0Var.h != 2) {
            throw new IllegalArgumentException("Unsupported session mode: " + ((Object) y9a.d(this.b.h)) + " for Extension CameraGraph");
        }
        Object obj = uh0Var.g.get(dj0.a);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num == null) {
            ev2.r("The CameraPipeKeys.camera2ExtensionMode must be set in the sessionParameters of the CameraGraph.Config when creating an Extension CameraGraph.");
            return null;
        }
        int iIntValue = num.intValue();
        if (this.b.d != null) {
            ev2.r("Reprocessing is not supported for Extensions");
            return null;
        }
        if0 if0Var = (if0) this.d.d(nh0Var.v());
        Set set = (Set) if0Var.a0.getValue();
        h27 h27Var = this.e;
        if (!set.contains(Integer.valueOf(iIntValue))) {
            h27Var.getClass();
            Log.w("CXCP", nh0Var + " does not support extension mode " + iIntValue + ". Supported extensions are " + set);
        }
        if (this.b.e != null) {
            synchronized (if0Var.Z) {
                ff0VarA = (ff0) if0Var.Z.get(Integer.valueOf(iIntValue));
            }
            if (ff0VarA == null) {
                cg0 cg0Var = if0Var.W;
                String str = if0Var.U;
                str.getClass();
                try {
                    Trace.beginSection(((Object) ii0.b(str)) + "#awaitExtensionMetadata");
                    synchronized (cg0Var.g) {
                        ff0 ff0VarA2 = (ff0) cg0Var.g.get(str);
                        if (ff0VarA2 != null) {
                            ff0VarA = ff0VarA2;
                        } else if (cg0.c(cg0Var)) {
                            ff0VarA = cg0.a(cg0Var, str, true, iIntValue);
                        } else {
                            ff0VarA2 = cg0.a(cg0Var, str, false, iIntValue);
                            cg0Var.g.put(str, ff0VarA2);
                            ff0VarA = ff0VarA2;
                        }
                    }
                    Trace.endSection();
                    synchronized (if0Var.Z) {
                        if0Var.Z.put(Integer.valueOf(iIntValue), ff0VarA);
                    }
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            h27 h27Var2 = this.e;
            if (!((Boolean) ff0VarA.X.getValue()).booleanValue()) {
                h27Var2.getClass();
                Log.w("CXCP", nh0Var + " does not support Postview streams");
            }
            if (this.b.e.a.size() != 1) {
                ev2.r("Postview streams can only have one OutputStream.config object");
                return null;
            }
        }
        fe5 fe5VarB = eba.b(this.b, this.c, map);
        if (fe5VarB.a.isEmpty()) {
            Log.w("CXCP", "Failed to create OutputConfigurations for " + this.b);
            m11Var.a();
            return tm9.W;
        }
        if (!fe5VarB.b.isEmpty()) {
            ev2.r("Deferred output is not supported for Extensions");
            return null;
        }
        vx2 vx2Var = new vx2(m11Var);
        ArrayList arrayList = fe5VarB.a;
        xj3 xj3Var = new xj3(this.a.a());
        uh0 uh0Var2 = this.b;
        if (nh0Var.V(new ux2(arrayList, xj3Var, m11Var, uh0Var2.f, uh0Var2.g, Integer.valueOf(iIntValue), vx2Var, fe5VarB.c))) {
            return new f11(fe5VarB.b, fe5VarB.d);
        }
        Log.w("CXCP", "Failed to create ExtensionCaptureSession from " + nh0Var + " for " + m11Var + '!');
        m11Var.a();
        return tm9.W;
    }
}

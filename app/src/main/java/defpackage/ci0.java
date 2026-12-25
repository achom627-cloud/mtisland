package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ci0 implements AutoCloseable, kh0 {
    public final gg3 U;
    public final gg3 V;
    public final t17 W;
    public final h57 X;
    public final cf0 Y;
    public final f83 Z;
    public final d83 a0;
    public final qu b0;
    public final ai0 c0;
    public final di0 d0;
    public final ei0 e0;
    public final jg3 f0;
    public final gr1 g0;
    public final tp1 h0;
    public final ju i0;

    public ci0(uh0 uh0Var, vi0 vi0Var, gg3 gg3Var, gg3 gg3Var2, t17 t17Var, h57 h57Var, cf0 cf0Var, f83 f83Var, d83 d83Var, qu quVar, ai0 ai0Var, di0 di0Var, ei0 ei0Var, jg3 jg3Var, gr1 gr1Var, tp1 tp1Var) {
        String strA;
        uh0Var.getClass();
        int i = uh0Var.h;
        vi0Var.getClass();
        gg3Var.getClass();
        gg3Var2.getClass();
        t17Var.getClass();
        List list = t17Var.Z;
        h57Var.getClass();
        cf0Var.getClass();
        f83Var.getClass();
        d83Var.getClass();
        quVar.getClass();
        di0Var.getClass();
        ei0Var.getClass();
        jg3Var.getClass();
        gr1Var.getClass();
        tp1Var.getClass();
        this.U = gg3Var;
        this.V = gg3Var2;
        this.W = t17Var;
        this.X = h57Var;
        this.Y = cf0Var;
        this.Z = f83Var;
        this.a0 = d83Var;
        this.b0 = quVar;
        this.c0 = ai0Var;
        this.d0 = di0Var;
        this.e0 = ei0Var;
        this.f0 = jg3Var;
        this.g0 = gr1Var;
        this.h0 = tp1Var;
        this.i0 = f4a.a(false);
        String str = uh0Var.a;
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        if0 if0Var = (if0) vi0Var;
        Integer num = (Integer) if0Var.c(key);
        String str2 = "External";
        String str3 = "Unknown";
        int i2 = 1;
        String str4 = (num != null && num.intValue() == 0) ? "Front" : (num != null && num.intValue() == 1) ? "Back" : (num != null && num.intValue() == 2) ? "External" : "Unknown";
        CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key2.getClass();
        Integer num2 = (Integer) if0Var.c(key2);
        if (num2 != null && num2.intValue() == 0) {
            str2 = "Limited";
        } else if (num2 != null && num2.intValue() == 1) {
            str2 = "Full";
        } else if (num2 != null && num2.intValue() == 2) {
            str2 = "Legacy";
        } else if (num2 != null && num2.intValue() == 3) {
            str2 = "Level 3";
        } else if (num2 == null || num2.intValue() != 4) {
            str2 = "Unknown";
        }
        if (i == 1) {
            str3 = "High Speed";
        } else if (i == 0) {
            str3 = "Normal";
        } else if (i == 2) {
            str3 = "Extension";
        }
        CameraCharacteristics.Key key3 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key3.getClass();
        int[] iArr = (int[]) if0Var.c(key3);
        String str5 = (iArr == null || !bt.e(iArr, 11)) ? "Physical" : "Logical";
        StringBuilder sb = new StringBuilder();
        sb.append(this + " (Camera " + str + ")\n");
        StringBuilder sbO = uq1.o("  Facing:    ", str4, " (", str5, ", ");
        sbO.append(str2);
        sbO.append(")\n");
        sb.append(sbO.toString());
        sb.append("  Mode:      " + str3 + '\n');
        sb.append("Outputs:\n");
        ArrayList arrayList = t17Var.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            int i4 = 12;
            if (i3 >= size) {
                List<q17> list2 = list;
                int i5 = i2;
                if (!list2.isEmpty()) {
                    sb.append("Inputs:\n");
                    for (q17 q17Var : list2) {
                        sb.append(" ");
                        sb.append(r27.L("Input-" + q17Var.a, 12));
                        sb.append(r27.L(p17.b(q17Var.b), 12));
                        sb.append(r27.L(String.valueOf(i5), 12));
                        sb.append("\n");
                    }
                }
                sb.append("Session Template: " + c56.a(uh0Var.f) + '\n');
                x89.b(sb, "Session Parameters", uh0Var.g);
                sb.append("Default Template: " + c56.a(uh0Var.i) + '\n');
                x89.b(sb, "Default Parameters", uh0Var.j);
                x89.b(sb, "Required Parameters", uh0Var.m);
                Log.i("CXCP", sb.toString());
                if (i == i5) {
                    if (this.W.b0.isEmpty()) {
                        ev2.o("Cannot create a HIGH_SPEED CameraGraph without outputs.");
                        throw null;
                    }
                    int size2 = this.W.b0.size();
                    t17 t17Var2 = this.W;
                    if (size2 > 2) {
                        e83.v(t17Var2.b0, "Cannot create a HIGH_SPEED CameraGraph with more than two outputs. Configured outputs are ");
                        throw null;
                    }
                    ArrayList arrayList2 = t17Var2.b0;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        int size3 = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj = arrayList2.get(i6);
                            i6++;
                            if (!((s17) obj).a()) {
                                e83.v(this.W.b0, "HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are ");
                                throw null;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = uh0Var.d;
                if (arrayList3 != null && arrayList3.isEmpty()) {
                    ev2.o("At least one InputConfiguration is required for reprocessing");
                    throw null;
                }
                if (this.W.Y.isEmpty()) {
                    return;
                }
                this.X.g();
                return;
            }
            Object obj2 = arrayList.get(i3);
            i3++;
            ArrayList arrayList4 = ((sk0) obj2).b;
            int size4 = arrayList4.size();
            int i7 = 0;
            int i8 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList4.get(i7);
                int i9 = i7 + 1;
                int i10 = i8 + 1;
                if (i8 < 0) {
                    qz8.q();
                    throw null;
                }
                int i11 = i2;
                s17 s17Var = (s17) obj3;
                sb.append("  ");
                if (i8 == 0) {
                    sk0 sk0Var = s17Var.j;
                    if (sk0Var == null) {
                        oz3.i("stream");
                        throw null;
                    }
                    strA = u17.a(sk0Var.a);
                } else {
                    strA = "";
                }
                sb.append(r27.L(strA, i4));
                int i12 = s17Var.a;
                String str6 = s17Var.d;
                ArrayList arrayList5 = arrayList;
                List list3 = list;
                sb.append(r27.L("Output-" + i12, 12));
                String string = s17Var.b.toString();
                string.getClass();
                sb.append(r27.L(string, 12));
                sb.append(r27.L(p17.a(s17Var.c), 16));
                te5 te5Var = s17Var.e;
                if (te5Var != null) {
                    sb.append(" [" + ((Object) te5.a(te5Var.a)) + ']');
                }
                se5 se5Var = s17Var.f;
                int i13 = size;
                if (se5Var != null) {
                    sb.append(" [" + ((Object) se5.a(se5Var.a)) + ']');
                }
                ue5 ue5Var = s17Var.g;
                if (ue5Var != null) {
                    long j = ue5Var.a;
                    StringBuilder sb2 = new StringBuilder(" [");
                    sb2.append((Object) ("StreamUseCase(value=" + j + ')'));
                    sb2.append(']');
                    sb.append(sb2.toString());
                }
                ve5 ve5Var = s17Var.i;
                if (ve5Var != null) {
                    long j2 = ve5Var.a;
                    StringBuilder sb3 = new StringBuilder(" [");
                    sb3.append((Object) ("StreamUseHint(value=" + j2 + ')'));
                    sb3.append(']');
                    sb.append(sb3.toString());
                }
                if (!oz3.d(str6, str)) {
                    sb.append(" [");
                    sb.append(new ii0(str6));
                    sb.append("]");
                }
                sb.append("\n");
                i2 = i11;
                size = i13;
                i3 = i3;
                i7 = i9;
                arrayList = arrayList5;
                list = list3;
                i8 = i10;
                i4 = 12;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        rp1 rp1Var;
        if (this.i0.a()) {
            Trace.beginSection(this + "#close");
            StringBuilder sb = new StringBuilder("Closing ");
            sb.append(this);
            Log.i("CXCP", sb.toString());
            this.U.b.close();
            cf0 cf0Var = this.Y;
            synchronized (cf0Var.q) {
                try {
                    rp1Var = null;
                    if (!cf0Var.e()) {
                        cf0Var.s = ih0.c;
                        Log.d("CXCP", "Closed " + cf0Var);
                        cv7 cv7Var = cf0Var.y;
                        m11 m11Var = cf0Var.z;
                        cf0Var.y = null;
                        cf0Var.z = null;
                        dz6 dz6Var = cf0Var.w;
                        if (dz6Var != null) {
                            dz6Var.m(null);
                        }
                        dz6 dz6Var2 = cf0Var.B;
                        if (dz6Var2 != null) {
                            dz6Var2.m(null);
                        }
                        cf0Var.B = null;
                        t04 t04Var = cf0Var.C;
                        if (t04Var != null) {
                            t04Var.m(null);
                        }
                        cf0Var.C = null;
                        t04 t04Var2 = cf0Var.D;
                        if (t04Var2 != null) {
                            t04Var2.m(null);
                        }
                        cf0Var.D = null;
                        uq1.u(cf0Var.g);
                        cf0Var.d(m11Var, cv7Var);
                        uh0 uh0Var = cf0Var.d;
                        if (uh0Var.o.e || cf0Var.l.a(uh0Var.a)) {
                            Log.d("CXCP", "Quirk: Closing " + ((Object) ii0.b(cf0Var.d.a)) + " during " + cf0Var + "#close");
                            cf0Var.j.a(cf0Var.d.a);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.Z.close();
            this.a0.close();
            this.X.close();
            this.W.close();
            qu quVar = this.b0;
            quVar.getClass();
            synchronized (quVar.c) {
                ru ruVarA = quVar.a();
                quVar.d.remove(this);
                ru ruVarA2 = quVar.a();
                if (ruVarA2 != null && !ruVarA2.equals(ruVarA)) {
                    i36 i36Var = quVar.b;
                    lc0 lc0Var = quVar.a;
                    p5 p5Var = new p5(quVar, ruVarA2, rp1Var, 20);
                    i36Var.getClass();
                    lc0Var.getClass();
                    t7a.e(lc0Var, null, jr1.X, new hf(i36Var, p5Var, rp1Var, 16), 1);
                }
            }
            l69.c(this.g0, null);
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(sp1 sp1Var) {
        bi0 bi0Var;
        if (sp1Var instanceof bi0) {
            bi0Var = (bi0) sp1Var;
            int i = bi0Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bi0Var.Z = i - Integer.MIN_VALUE;
            } else {
                bi0Var = new bi0(this, sp1Var);
            }
        } else {
            bi0Var = new bi0(this, sp1Var);
        }
        Object objA = bi0Var.X;
        int i2 = bi0Var.Z;
        if (i2 == 0) {
            fy9.e(objA);
            bi0Var.Z = 1;
            objA = this.f0.a(bi0Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objA);
        }
        return new fi0((fz4) objA, this.U, this.h0, this.a0, this.d0, this.e0);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0133  */
    public final void m(int i, Surface surface) throws Exception {
        String str;
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        Trace.beginSection(((Object) u17.a(i)) + "#setSurface");
        if (surface != null && !surface.isValid()) {
            Log.w("CXCP", this + "#setSurface: " + surface + " is invalid");
        }
        h57 h57Var = this.X;
        if (h57Var.X.keySet().contains(new u17(i))) {
            StringBuilder sb = new StringBuilder("Cannot configure surface for ");
            sb.append((Object) u17.a(i));
            ev2.l(sb, ", it is permanently assigned to ", h57Var.X.get(new u17(i)));
            return;
        }
        synchronized (h57Var.Y) {
            if (!h57Var.c0) {
                if (surface != null) {
                    str = "Configured " + ((Object) u17.a(i)) + " with " + surface;
                } else {
                    str = "Removed surface for " + ((Object) u17.a(i));
                }
                Log.i("CXCP", str);
                LinkedHashMap linkedHashMap = h57Var.Z;
                if (surface == null) {
                    Surface surface2 = (Surface) linkedHashMap.remove(new u17(i));
                    if (!h57Var.b0 || surface2 == null) {
                        autoCloseable = null;
                    } else {
                        autoCloseable = (AutoCloseable) h57Var.a0.remove(surface2);
                    }
                } else {
                    Surface surface3 = (Surface) linkedHashMap.get(new u17(i));
                    h57Var.Z.put(new u17(i), surface);
                    if (!h57Var.b0 || oz3.d(surface3, surface)) {
                        autoCloseable = null;
                    } else {
                        if (h57Var.a0.containsKey(surface)) {
                            throw new IllegalStateException(("Surface (" + surface + ") is already in use!").toString());
                        }
                        autoCloseable = (AutoCloseable) qj7.e(h57Var.a0).remove(surface3);
                        h57Var.a0.put(surface, h57Var.W.a(surface));
                    }
                }
                h57Var.g();
                if (autoCloseable != null) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else {
                        if (!(autoCloseable instanceof ExecutorService)) {
                            b66.j();
                            return;
                        }
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            } else if (surface != null) {
                Log.w("CXCP", "Refusing to configure " + ((Object) u17.a(i)) + " with " + surface + " after close!");
            }
        }
        Trace.endSection();
    }

    public final String toString() {
        return this.c0.a;
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.security.advancedprotection.AdvancedProtectionManager;
import android.util.Log;
import com.pryshedko.mtisland.AppActivity;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xd implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ xd(k21 k21Var, dt7 dt7Var, x83 x83Var, x83 x83Var2) {
        this.U = 6;
        this.V = k21Var;
        this.X = dt7Var;
        this.W = x83Var;
        this.Y = x83Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x83
    public final Object c() {
        String str;
        x83 x83Var;
        int i = this.U;
        int i2 = 2;
        int i3 = 0;
        z = false;
        z = false;
        boolean z = false;
        i3 = 0;
        int i4 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        mm7 mm7Var = mm7.a;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                ((de2) obj4).h((x83) obj3, (qd2) obj2, (d64) obj);
                return mm7Var;
            case 1:
                AppActivity appActivity = (AppActivity) obj4;
                Context context = (Context) obj2;
                oy4 oy4Var = (oy4) obj;
                int i5 = AppActivity.z0;
                xj4 xj4VarX = appActivity.x();
                j05 j05VarH = ((q05) obj3).b.h();
                if (j05VarH == null || (str = (String) j05VarH.V.e) == null) {
                    str = "";
                }
                xq7.I(xj4VarX, new hn3(xj4VarX, str, objArr2 == true ? 1 : 0, 4));
                xj4 xj4VarX2 = appActivity.x();
                xq7.I(xj4VarX2, new c6((Object) xj4VarX2, (rp1) (objArr == true ? 1 : 0), 9));
                if (Build.VERSION.SDK_INT >= 37) {
                    AdvancedProtectionManager advancedProtectionManagerE = t90.e(context.getSystemService(t90.j()));
                    if (advancedProtectionManagerE != null && advancedProtectionManagerE.isAdvancedProtectionEnabled()) {
                        i3 = 1;
                    }
                    i4 = 1 ^ i3;
                }
                if (i4 == 0 && !xq7.F(context)) {
                    oy4Var.setValue(Boolean.TRUE);
                }
                return mm7Var;
            case 2:
                sq6 sq6Var = (sq6) obj4;
                gr1 gr1Var = (gr1) obj2;
                lj ljVar = (lj) obj;
                x83 x83Var2 = (x83) obj3;
                if (sq6Var.c() == tq6.V && sq6Var.e.g().c(tq6.W)) {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, objArr5 == true ? 1 : 0, i3), 3);
                    t7a.e(gr1Var, null, null, new dr(ljVar, objArr4 == true ? 1 : 0, i4), 3);
                } else {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, objArr3 == true ? 1 : 0, i4), 3).b0(new p60(sq6Var, x83Var2, 1));
                }
                return mm7Var;
            case 3:
                gb gbVar = (gb) obj2;
                fw3 fw3Var = (fw3) obj;
                Trace.beginSection("CameraFactoryAdapter#appComponent");
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                cj0 cj0Var = (cj0) ((g77) gbVar.b).getValue();
                lh0 lh0Var = (lh0) gbVar.f;
                ol0 ol0Var = (ol0) gbVar.e;
                cj0Var.getClass();
                fw3Var.getClass();
                lh0Var.getClass();
                xo xoVar = new xo();
                xoVar.a = (Context) obj4;
                xoVar.b = (cw) obj3;
                xoVar.c = cj0Var;
                xoVar.d = fw3Var;
                xoVar.e = lh0Var;
                xoVar.f = ol0Var;
                av1 av1Var = new av1(xoVar);
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Created CameraFactoryAdapter in ".concat(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d)}, 1))));
                }
                Trace.endSection();
                return av1Var;
            case 4:
                th0 th0Var = (th0) obj4;
                Context context2 = (Context) obj3;
                cw cwVar = (cw) obj2;
                uk2 uk2Var = (uk2) obj;
                try {
                    Trace.beginSection("Create CameraPipe");
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                    Context contextA = qp1.a(context2);
                    contextA.getClass();
                    aj0 aj0Var = new aj0(new ql6(cwVar.a), 119);
                    fw3 fw3Var2 = th0Var.a;
                    cj0 cj0VarA = ej0.a(new yi0(contextA, aj0Var, new xi0((ti0) fw3Var2.V, (fw3) fw3Var2.W, uk2Var)));
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "Created CameraPipe in ".concat(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos2) / 1000000.0d)}, 1))));
                        break;
                    }
                    return cj0VarA;
                } finally {
                    Trace.endSection();
                }
            case 5:
                return Float.valueOf(f58.d((qz6) obj3, (dc2) obj2, (qz6) obj, (g21) ((oy4) obj4).getValue()));
            case 6:
                dt7 dt7Var = (dt7) obj2;
                x83 x83Var3 = (x83) obj3;
                x83 x83Var4 = (x83) obj;
                if (((k21) obj4).d0) {
                    dt7Var.i(et7.V);
                }
                x83Var3.c();
                x83Var4.c();
                return mm7Var;
            case 7:
                ((oy4) obj3).setValue(Boolean.FALSE);
                t7a.e((gr1) obj4, null, null, new vp2((lj) obj2, (xy6) obj, objArr6 == true ? 1 : 0, i2), 3);
                return mm7Var;
            case 8:
                Float f = (Float) obj4;
                jv3 jv3Var = (jv3) obj3;
                Float f2 = (Float) obj2;
                iv3 iv3Var = (iv3) obj;
                if (!f.equals(jv3Var.U) || !f2.equals(jv3Var.V)) {
                    jv3Var.U = f;
                    jv3Var.V = f2;
                    jv3Var.X = new l87(iv3Var, hv9.a, f, f2, null);
                    jv3Var.b0.b.setValue(Boolean.TRUE);
                    jv3Var.Y = false;
                    jv3Var.Z = true;
                }
                return mm7Var;
            case 9:
                ((dz6) obj4).m(null);
                da2 da2Var = af2.a;
                t7a.e((cv5) obj3, yj4.a.Z, null, new bb1((MediaSessionManager) obj2, (go4) obj, objArr7 == true ? 1 : 0, 18), 2);
                return mm7Var;
            case 10:
                ((a75) obj4).a((Context) obj2, (String) ((oy4) obj).getValue());
                ((x83) obj3).c();
                return mm7Var;
            case 11:
                dt7 dt7Var2 = (dt7) obj3;
                z83 z83Var = (z83) obj2;
                tm5 tm5Var = (tm5) obj;
                if (((k21) obj4).d0) {
                    dt7Var2.i(et7.W);
                }
                z83Var.n(ob6.W);
                if (tm5Var != null && (x83Var = tm5Var.c) != null) {
                    x83Var.c();
                }
                return mm7Var;
            case 12:
                uz4 uz4Var = (uz4) obj3;
                q05 q05Var = (q05) obj2;
                qz6 qz6Var = (qz6) obj;
                if (((lk) obj4).a.a().d.getValue() == js2.W) {
                    float f3 = pd6.a;
                    uz4 uz4Var2 = (uz4) qz6Var.getValue();
                    if (!oz3.d(uz4Var2 != null ? uz4Var2.Z : null, uz4Var.Z)) {
                        uz4 uz4VarA = q05Var.a();
                        if (!oz3.d(uz4VarA != null ? uz4VarA.Z : null, uz4Var.Z)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                Activity activity = (Activity) obj3;
                en7 en7Var = (en7) obj2;
                String str2 = (String) obj;
                om7 om7Var = (om7) ((qz6) obj4).getValue();
                if (om7Var == null) {
                    str2.getClass();
                    xq7.I(en7Var, new xi5((Object) en7Var, (Object) str2, (rp1) (objArr8 == true ? 1 : 0), 21));
                } else if (activity != null) {
                    en7Var.b.l(activity, om7Var);
                }
                return mm7Var;
        }
    }

    public /* synthetic */ xd(Object obj, Object obj2, Object obj3, x83 x83Var, int i) {
        this.U = i;
        this.V = obj;
        this.X = obj2;
        this.Y = obj3;
        this.W = x83Var;
    }

    public /* synthetic */ xd(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }
}

package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zu4 implements yu4 {
    public final Context U;
    public lc0 V;
    public final fi5 W = new fi5(1.0f);
    public dz6 X;

    public zu4(Context context) {
        this.U = context;
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        return e69.f(this, wq1Var);
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        return e69.g(this, wq1Var);
    }

    @Override // defpackage.yu4
    public final float g0() {
        int i;
        rp1 rp1Var;
        rz6 rz6Var;
        if (this.X == null) {
            Context context = this.U;
            hy4 hy4Var = sz7.a;
            synchronized (hy4Var) {
                try {
                    Object objG = hy4Var.g(context);
                    i = 9;
                    rp1Var = null;
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        o90 o90VarA = d58.a(-1, null, null, 6);
                        tw0 tw0Var = new tw0(9, new dr0(contentResolver, uriFor, new v70(o90VarA, Handler.createAsync(Looper.getMainLooper()), 4), o90VarA, context, null));
                        y37 y37VarA = e7a.a();
                        da2 da2Var = af2.a;
                        objG = pz9.s(tw0Var, new lc0(e69.h(y37VarA, yj4.a)), new lz6(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        hy4Var.m(context, objG);
                    }
                    rz6Var = (rz6) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.W.k(((Number) rz6Var.getValue()).floatValue());
            lc0 lc0Var = this.V;
            if (lc0Var == null) {
                ev2.r("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.X = t7a.e(lc0Var, null, null, new hn3(rz6Var, this, rp1Var, i), 3);
        }
        return this.W.i();
    }
}

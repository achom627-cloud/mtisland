package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vk0 implements AutoCloseable {
    public final Surface U;
    public final int V;
    public final ju W;
    public final /* synthetic */ wk0 X;

    public vk0(wk0 wk0Var, Surface surface) {
        surface.getClass();
        this.X = wk0Var;
        this.U = surface;
        lu luVar = wk0.d;
        luVar.getClass();
        this.V = lu.b.incrementAndGet(luVar);
        this.W = f4a.a(false);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Surface surface;
        List<bq7> listM0;
        if (this.W.a()) {
            wk0 wk0Var = this.X;
            synchronized (wk0Var.a) {
                surface = this.U;
                Integer num = (Integer) wk0Var.b.get(surface);
                if (num == null) {
                    throw new IllegalStateException(("Surface " + surface + " (" + this + ") has no use count").toString());
                }
                int iIntValue = num.intValue() - 1;
                wk0Var.b.put(surface, Integer.valueOf(iIntValue));
                if (iIntValue == 0) {
                    listM0 = df1.m0(wk0Var.c);
                    wk0Var.b.remove(surface);
                } else {
                    listM0 = null;
                }
            }
            if (listM0 != null) {
                for (bq7 bq7Var : listM0) {
                    bq7Var.getClass();
                    surface.getClass();
                    synchronized (bq7Var.e) {
                        try {
                            db2 db2Var = (db2) bq7Var.g.remove(surface);
                            if (db2Var != null) {
                                if (cba.f("CXCP", 3)) {
                                    Log.d("CXCP", "SurfaceInactive " + db2Var + " in " + bq7Var);
                                }
                                bq7Var.c.e(db2Var);
                                try {
                                    db2Var.b();
                                } catch (IllegalStateException e) {
                                    if (cba.f("CXCP", 5)) {
                                        Log.w("CXCP", "Error when " + surface + " going to decrease the use count.", e);
                                    }
                                }
                                bq7Var.e();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        return "SurfaceToken-" + this.V;
    }
}

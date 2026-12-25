package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x53 implements hq2 {
    public final Context U;
    public final w53 V;
    public final wd1 W;
    public final Object X = new Object();
    public Handler Y;
    public ThreadPoolExecutor Z;
    public ThreadPoolExecutor a0;
    public cs9 b0;

    public x53(Context context, w53 w53Var) {
        bj9.e(context, "Context cannot be null");
        this.U = context.getApplicationContext();
        this.V = w53Var;
        this.W = y53.d;
    }

    public final void a() {
        synchronized (this.X) {
            try {
                this.b0 = null;
                Handler handler = this.Y;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.Y = null;
                ThreadPoolExecutor threadPoolExecutor = this.a0;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.Z = null;
                this.a0 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.hq2
    public final void b(cs9 cs9Var) {
        synchronized (this.X) {
            this.b0 = cs9Var;
        }
        synchronized (this.X) {
            try {
                if (this.b0 == null) {
                    return;
                }
                if (this.Z == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new sl1("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.a0 = threadPoolExecutor;
                    this.Z = threadPoolExecutor;
                }
                this.Z.execute(new b0(16, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final p63 c() {
        try {
            wd1 wd1Var = this.W;
            Context context = this.U;
            w53 w53Var = this.V;
            wd1Var.getClass();
            ts8 ts8VarA = v53.a(context, List.of(w53Var));
            int i = ts8VarA.b;
            if (i != 0) {
                throw new RuntimeException(j33.m(i, "fetchFonts failed (", ")"));
            }
            p63[] p63VarArr = (p63[]) ((List) ts8VarA.c).get(0);
            if (p63VarArr == null || p63VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return p63VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            e83.p("provider not found", e);
            return null;
        }
    }
}

package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ir6 {
    public static final g77 f = new g77(new cm6(7));
    public final Context a;
    public final tz6 b;
    public final g06 c;
    public final Handler d;
    public int e;

    public ir6(Context context) {
        this.a = context;
        tz6 tz6VarA = ws9.a(a());
        this.b = tz6VarA;
        this.c = pz9.b(tz6VarA);
        fr6 fr6Var = new fr6(this);
        gr6 gr6Var = new gr6(this);
        hr6 hr6Var = new hr6(this);
        if (zq6.g) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                fr6Var.a();
            } else {
                zq6.m.post(new b0(24, fr6Var));
            }
        }
        ArrayList arrayList = zq6.j;
        synchronized (arrayList) {
            arrayList.add(new xq6(fr6Var));
        }
        synchronized (arrayList) {
            zq6.k.add(new xq6(gr6Var));
        }
        synchronized (arrayList) {
            zq6.l.add(new xq6(hr6Var));
        }
        this.d = new Handler(Looper.getMainLooper());
        this.e = 3;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    public final er6 a() {
        Object g66Var;
        er6 er6Var;
        er6 er6Var2 = er6.V;
        boolean z = false;
        try {
            try {
                g66Var = this.a.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", 0);
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            if (g66Var instanceof g66) {
                er6Var = er6.U;
            } else {
                IBinder iBinder = zq6.a;
                if (iBinder != null && iBinder.pingBinder()) {
                    z = true;
                }
                if (z) {
                    boolean z2 = zq6.f;
                    er6 er6Var3 = er6.W;
                    if (z2) {
                        er6Var = er6Var3;
                    } else {
                        if (!zq6.d) {
                            try {
                                boolean zB = ((fq3) zq6.f()).b();
                                zq6.d = zB;
                                if (!zB) {
                                    er6Var = er6Var3;
                                }
                            } catch (RemoteException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        er6Var = er6.X;
                    }
                } else {
                    er6Var = er6Var2;
                }
            }
            this.e = 3;
            return er6Var;
        } catch (RuntimeException e2) {
            Log.w("ShizukuUtil", "status check failed", e2);
            int i = this.e;
            if (i <= 0) {
                return er6Var2;
            }
            this.e = i - 1;
            this.d.postDelayed(new b0(28, this), 1000L);
            return er6Var2;
        }
    }

    public final Object b(String str, sp1 sp1Var) {
        da2 da2Var = af2.a;
        return t7a.g(o92.W, new wc3(this, str, null, 11), sp1Var);
    }

    public final void c() {
        Context context = this.a;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("moe.shizuku.privileged.api");
        if (launchIntentForPackage == null) {
            d();
        } else {
            context.startActivity(launchIntentForPackage.addFlags(268435456));
        }
    }

    public final void d() {
        Object g66Var;
        Context context = this.a;
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=moe.shizuku.privileged.api")).addFlags(268435456);
        intentAddFlags.getClass();
        try {
            context.startActivity(intentAddFlags);
            g66Var = mm7.a;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (j66.a(g66Var) != null) {
            Intent intentAddFlags2 = new Intent("android.intent.action.VIEW", Uri.parse("https://shizuku.rikka.app/download/")).addFlags(268435456);
            intentAddFlags2.getClass();
            try {
                context.startActivity(intentAddFlags2);
            } catch (Throwable unused) {
            }
        }
    }

    public final void e() {
        er6 er6VarA = a();
        tz6 tz6Var = this.b;
        tz6Var.getClass();
        tz6Var.l(null, er6VarA);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x004e A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0018, B:15:0x001c, B:24:0x0036, B:33:0x0051, B:27:0x0041, B:28:0x0046, B:18:0x0022, B:21:0x0027, B:30:0x0048, B:31:0x004d, B:32:0x004e), top: B:46:0x0018, inners: #0, #2 }] */
    public final void f() {
        Object g66Var;
        int iOrdinal = a().ordinal();
        if (iOrdinal != 0) {
            boolean zH = true;
            if (iOrdinal == 1) {
                c();
            } else if (iOrdinal == 2) {
                try {
                    if (zq6.f) {
                        c();
                    } else {
                        if (zq6.d) {
                            zH = false;
                        } else if (!zq6.e) {
                            try {
                                zH = ((fq3) zq6.f()).h();
                                zq6.e = zH;
                            } catch (RemoteException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        if (zH) {
                            c();
                        } else {
                            try {
                                ((fq3) zq6.f()).g();
                            } catch (RemoteException e2) {
                                throw new RuntimeException(e2);
                            }
                        }
                    }
                    g66Var = mm7.a;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (j66.a(g66Var) != null) {
                    c();
                }
            } else if (iOrdinal != 3) {
                ev2.m();
                return;
            }
        } else {
            d();
        }
        e();
    }
}

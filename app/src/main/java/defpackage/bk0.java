package defpackage;

import android.os.Looper;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bk0 {
    public final Object a = new Object();
    public final ic1 b = new ic1(25);
    public final ox4 c = new ox4();
    public ci0 d;
    public ni0 e;
    public bw f;
    public boolean g;
    public final LinkedHashMap h;

    public bk0() {
        ni0 ni0Var = ni0.W;
        this.e = ni0Var;
        this.h = new LinkedHashMap();
        c(ni0Var, null);
    }

    public final void a(ci0 ci0Var, pg3 pg3Var) {
        lg3 lg3Var = lg3.c;
        lg3 lg3Var2 = lg3.b;
        if (ci0Var != this.d) {
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "Ignored stale transition " + pg3Var + " for " + ci0Var);
                return;
            }
            return;
        }
        ni0 ni0Var = this.e;
        ni0Var.getClass();
        pg3Var.getClass();
        int iOrdinal = ni0Var.ordinal();
        ni0 ni0Var2 = ni0.a0;
        ni0 ni0Var3 = ni0.Z;
        ak0 ak0Var = null;
        if (iOrdinal != 2) {
            ni0 ni0Var4 = ni0.X;
            ni0 ni0Var5 = ni0.W;
            if (iOrdinal != 3) {
                mg3 mg3Var = mg3.b;
                ni0 ni0Var6 = ni0.Y;
                if (iOrdinal != 4) {
                    ng3 ng3Var = ng3.b;
                    if (iOrdinal != 5) {
                        if (iOrdinal == 6) {
                            if (pg3Var.equals(ng3Var)) {
                                ak0Var = new ak0(ni0Var6);
                            } else if (pg3Var.equals(mg3Var)) {
                                ak0Var = new ak0(ni0Var5);
                            } else if (pg3Var instanceof kg3) {
                                int i = ((kg3) pg3Var).b;
                                ak0Var = eaa.d(i) ? new ak0(ni0Var4, eaa.e(i)) : new ak0(ni0Var5, eaa.e(i));
                            }
                        }
                    } else if (pg3Var.equals(lg3Var2)) {
                        ak0Var = new ak0(ni0Var2);
                    } else if (pg3Var instanceof kg3) {
                        kg3 kg3Var = (kg3) pg3Var;
                        int i2 = kg3Var.b;
                        if (kg3Var.c) {
                            ak0Var = new ak0(ni0Var3, eaa.e(i2));
                        } else {
                            ak0Var = eaa.d(i2) ? new ak0(ni0Var4, eaa.e(i2)) : new ak0(ni0Var6, eaa.e(i2));
                        }
                    } else if (pg3Var.equals(ng3Var)) {
                        ak0Var = new ak0(ni0Var6);
                    } else if (pg3Var.equals(mg3Var)) {
                        ak0Var = new ak0(ni0Var5);
                    }
                } else if (pg3Var.equals(mg3Var)) {
                    ak0Var = new ak0(ni0Var5);
                } else if (pg3Var.equals(lg3Var)) {
                    ak0Var = new ak0(ni0Var3);
                } else if (pg3Var instanceof kg3) {
                    ak0Var = new ak0(ni0Var6, eaa.e(((kg3) pg3Var).b));
                }
            } else if (pg3Var.equals(lg3Var)) {
                ak0Var = new ak0(ni0Var3);
            } else if (pg3Var.equals(lg3Var2)) {
                ak0Var = new ak0(ni0Var2);
            } else if (pg3Var instanceof kg3) {
                int i3 = ((kg3) pg3Var).b;
                ak0Var = eaa.d(i3) ? new ak0(ni0Var4, eaa.e(i3)) : new ak0(ni0Var5, eaa.e(i3));
            }
        } else if (pg3Var.equals(lg3Var)) {
            ak0Var = new ak0(ni0Var3);
        } else if (pg3Var.equals(lg3Var2)) {
            ak0Var = new ak0(ni0Var2);
        }
        if (ak0Var == null) {
            if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "Impermissible state transition: current camera internal state: " + this.e + ", received graph state: " + pg3Var);
                return;
            }
            return;
        }
        this.e = ak0Var.a;
        this.f = ak0Var.b;
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Updated current camera internal state to " + ak0Var);
        }
        c(this.e, this.f);
    }

    public final void b(ci0 ci0Var, pg3 pg3Var) {
        pg3Var.getClass();
        synchronized (this.a) {
            if (this.g) {
                if (cba.f("CXCP", 5)) {
                    Log.w("CXCP", "Ignoring graph state update " + pg3Var + " on removed camera.");
                }
                return;
            }
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", ci0Var + " state updated to " + pg3Var);
            }
            a(ci0Var, pg3Var);
        }
    }

    public final void c(ni0 ni0Var, bw bwVar) {
        List<Map.Entry> listM0;
        ((ox4) this.b.V).g(new se4(ni0Var));
        ni0Var.getClass();
        int iOrdinal = ni0Var.ordinal();
        int i = 5;
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                i = 1;
            } else if (iOrdinal == 4) {
                i = 4;
            } else if (iOrdinal == 5) {
                i = 2;
            } else {
                if (iOrdinal != 6) {
                    e83.y(ni0Var, "Unexpected CameraInternal state: ");
                    return;
                }
                i = 3;
            }
        }
        aw awVar = new aw(i, bwVar);
        ox4 ox4Var = this.c;
        ox4Var.getClass();
        if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
            ox4Var.f(awVar);
        } else {
            ox4Var.g(awVar);
        }
        synchronized (this.a) {
            listM0 = df1.m0(this.h.entrySet());
        }
        for (Map.Entry entry : listM0) {
            ((Executor) entry.getValue()).execute(new kd(9, (on1) entry.getKey(), awVar));
        }
    }
}

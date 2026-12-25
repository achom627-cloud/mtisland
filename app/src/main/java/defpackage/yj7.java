package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yj7 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ yj7(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = 16;
        int i2 = 1;
        switch (this.U) {
            case 0:
                e26 e26Var = (e26) this.V;
                xj7 xj7Var = (xj7) this.W;
                bk7 bk7Var = (bk7) obj;
                synchronized (((lo8) e26Var.V)) {
                    try {
                        boolean zD = bk7Var.d();
                        ij4 ij4Var = (ij4) e26Var.W;
                        if (zD) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return mm7.a;
            case 1:
                xn7 xn7Var = (xn7) this.V;
                wn7 wn7Var = (wn7) this.W;
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                return Long.valueOf(xn7Var.b.f(l96Var, wn7Var));
            case 2:
                bo7 bo7Var = (bo7) this.V;
                z83 z83Var = (z83) this.W;
                ((Long) obj).getClass();
                float f = bo7Var.e;
                bo7Var.e = 0.0f;
                z83Var.n(Float.valueOf(f));
                return mm7.a;
            case 3:
                xp7 xp7Var = (xp7) this.V;
                f14 f14Var = (f14) this.W;
                synchronized (xp7Var.k) {
                    xp7Var.w.remove(f14Var);
                }
                return mm7.a;
            case 4:
                iq7 iq7Var = (iq7) this.V;
                gf1 gf1Var = (gf1) this.W;
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                iq7Var.e.e(l96Var2, gf1Var);
                return mm7.a;
            case 5:
                iq7 iq7Var2 = (iq7) this.V;
                hf1 hf1Var = (hf1) this.W;
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                iq7Var2.d.e(l96Var3, hf1Var);
                return mm7.a;
            case 6:
                iq7 iq7Var3 = (iq7) this.V;
                if1 if1Var = (if1) this.W;
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                return Long.valueOf(iq7Var3.c.f(l96Var4, if1Var));
            case 7:
                Context context = (Context) this.V;
                x83 x83Var = (x83) this.W;
                ((kf2) obj).getClass();
                IntentFilter intentFilter = new IntentFilter("ISLAND_ACTION_SERVICE_ENABLED");
                so soVar = new so(i2, x83Var);
                jz9.o(context, soVar, intentFilter, null);
                return new my(13, context, soVar);
            case 8:
                ContentResolver contentResolver = (ContentResolver) this.V;
                oy4 oy4Var = (oy4) this.W;
                ((kf2) obj).getClass();
                x70 x70Var = new x70(contentResolver, oy4Var);
                contentResolver.registerContentObserver(Settings.System.getUriFor("screen_brightness_mode"), false, x70Var);
                return new my(i, contentResolver, x70Var);
            case 9:
                Context context2 = (Context) this.V;
                gi5 gi5Var = (gi5) this.W;
                ((kf2) obj).getClass();
                IntentFilter intentFilter2 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                so soVar2 = new so(3, gi5Var);
                context2.registerReceiver(soVar2, intentFilter2);
                return new my(15, context2, soVar2);
            case 10:
                tl5 tl5Var = (tl5) this.V;
                kt7 kt7Var = (kt7) this.W;
                sl5 sl5Var = (sl5) obj;
                sl5Var.getClass();
                sl5.s(sl5Var, tl5Var, 0, 0, kt7Var.p0, 4);
                return mm7.a;
            case 11:
                cz7 cz7Var = (cz7) this.V;
                View view = (View) this.W;
                cz7Var.a(view);
                return new my(18, cz7Var, view);
            case 12:
                f08 f08Var = (f08) this.V;
                ij1 ij1Var = (ij1) this.W;
                uk1 uk1Var = (uk1) obj;
                if (!f08Var.W) {
                    fc4 fc4VarD = uk1Var.d();
                    View view2 = uk1Var.a;
                    ic4 ic4VarI = fc4VarD.i();
                    f08Var.Y = ij1Var;
                    if (f08Var.X == null) {
                        if (oz3.d(Looper.myLooper(), view2.getHandler().getLooper())) {
                            f08Var.X = ic4VarI;
                            ic4VarI.a(f08Var);
                        } else {
                            view2.post(new yc6(9, f08Var, ic4VarI));
                        }
                    } else if (ic4VarI.h.compareTo(sb4.W) >= 0) {
                        f08Var.V.A(new ij1(-1723985096, true, new n55(i, f08Var, uk1Var, ij1Var)));
                    }
                }
                return mm7.a;
            default:
                ((sl5) obj).i((tl5) this.V, 0, 0, ((v08) this.W).i0);
                return mm7.a;
        }
    }
}

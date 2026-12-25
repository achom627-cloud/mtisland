package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class io {
    public static final ho U = new ho(new ke2(2));
    public static final int V = -100;
    public static lf4 W = null;
    public static lf4 X = null;
    public static Boolean Y = null;
    public static boolean Z = false;
    public static final at a0 = new at(0);
    public static final Object b0 = new Object();
    public static final Object c0 = new Object();

    public static void a() {
        lf4 lf4Var;
        at atVar = a0;
        atVar.getClass();
        us usVar = new us(atVar);
        while (usVar.hasNext()) {
            io ioVar = (io) ((WeakReference) usVar.next()).get();
            if (ioVar != null) {
                vo voVar = (vo) ioVar;
                Context context = voVar.e0;
                int i = 1;
                if (e(context) && (lf4Var = W) != null && !lf4Var.equals(X)) {
                    U.execute(new eo(context, i));
                }
                voVar.r(true, true);
            }
        }
    }

    public static lf4 b() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objC = c();
            if (objC != null) {
                return new lf4(new mf4(go.a(objC)));
            }
        } else {
            lf4 lf4Var = W;
            if (lf4Var != null) {
                return lf4Var;
            }
        }
        return lf4.b;
    }

    public static Object c() {
        Context context;
        at atVar = a0;
        atVar.getClass();
        us usVar = new us(atVar);
        while (usVar.hasNext()) {
            io ioVar = (io) ((WeakReference) usVar.next()).get();
            if (ioVar != null && (context = ((vo) ioVar).e0) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static boolean e(Context context) {
        if (Y == null) {
            try {
                int i = AppLocalesMetadataHolderService.U;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), sq.a() | 128).metaData;
                if (bundle != null) {
                    Y = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                Y = Boolean.FALSE;
            }
        }
        return Y.booleanValue();
    }

    public static void i(vo voVar) {
        synchronized (b0) {
            try {
                at atVar = a0;
                atVar.getClass();
                us usVar = new us(atVar);
                while (usVar.hasNext()) {
                    io ioVar = (io) ((WeakReference) usVar.next()).get();
                    if (ioVar == voVar || ioVar == null) {
                        usVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void l(lf4 lf4Var) {
        Objects.requireNonNull(lf4Var);
        if (Build.VERSION.SDK_INT >= 33) {
            Object objC = c();
            if (objC != null) {
                go.b(objC, fo.a(lf4Var.d()));
                return;
            }
            return;
        }
        if (lf4Var.equals(W)) {
            return;
        }
        synchronized (b0) {
            W = lf4Var;
            a();
        }
    }

    public static void q(Context context) {
        if (e(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (Z) {
                    return;
                }
                U.execute(new eo(context, 0));
                return;
            }
            synchronized (c0) {
                try {
                    lf4 lf4Var = W;
                    if (lf4Var == null) {
                        if (X == null) {
                            X = lf4.a(hz4.e(context));
                        }
                        if (X.a.a.isEmpty()) {
                        } else {
                            W = X;
                        }
                    } else if (!lf4Var.equals(X)) {
                        lf4 lf4Var2 = W;
                        X = lf4Var2;
                        hz4.d(context, lf4Var2.d());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void d();

    public abstract void g();

    public abstract void h();

    public abstract boolean k(int i);

    public abstract void m(int i);

    public abstract void n(View view);

    public abstract void o(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void p(CharSequence charSequence);
}

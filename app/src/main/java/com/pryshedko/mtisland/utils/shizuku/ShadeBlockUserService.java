package com.pryshedko.mtisland.utils.shizuku;

import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import defpackage.cm6;
import defpackage.dq3;
import defpackage.eo6;
import defpackage.g66;
import defpackage.g77;
import defpackage.j66;
import defpackage.m74;
import defpackage.x83;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ShadeBlockUserService extends dq3 {
    public static final int $stable = 8;
    private static final eo6 Companion = new eo6();

    @Deprecated
    public static final int DISABLE_EXPAND = 65536;

    @Deprecated
    public static final String PACKAGE = "com.android.shell";

    @Deprecated
    public static final String TAG = "ShadeBlockService";
    private final m74 collapseMethod$delegate;
    private final m74 disableMethod$delegate;
    private final m74 statusBar$delegate;
    private final m74 statusBarClass$delegate;
    private final IBinder token;

    public ShadeBlockUserService() {
        attachInterface(this, "com.pryshedko.mtisland.utils.shizuku.IShadeBlocker");
        this.token = new Binder();
        this.statusBarClass$delegate = new g77(new cm6(3));
        final int i = 0;
        this.statusBar$delegate = new g77(new x83(this) { // from class: do6
            public final /* synthetic */ ShadeBlockUserService V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                ShadeBlockUserService shadeBlockUserService = this.V;
                switch (i2) {
                    case 0:
                        return ShadeBlockUserService.statusBar_delegate$lambda$0(shadeBlockUserService);
                    case 1:
                        return ShadeBlockUserService.disableMethod_delegate$lambda$0(shadeBlockUserService);
                    default:
                        return ShadeBlockUserService.collapseMethod_delegate$lambda$0(shadeBlockUserService);
                }
            }
        });
        final int i2 = 1;
        this.disableMethod$delegate = new g77(new x83(this) { // from class: do6
            public final /* synthetic */ ShadeBlockUserService V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                ShadeBlockUserService shadeBlockUserService = this.V;
                switch (i3) {
                    case 0:
                        return ShadeBlockUserService.statusBar_delegate$lambda$0(shadeBlockUserService);
                    case 1:
                        return ShadeBlockUserService.disableMethod_delegate$lambda$0(shadeBlockUserService);
                    default:
                        return ShadeBlockUserService.collapseMethod_delegate$lambda$0(shadeBlockUserService);
                }
            }
        });
        final int i3 = 2;
        this.collapseMethod$delegate = new g77(new x83(this) { // from class: do6
            public final /* synthetic */ ShadeBlockUserService V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                ShadeBlockUserService shadeBlockUserService = this.V;
                switch (i4) {
                    case 0:
                        return ShadeBlockUserService.statusBar_delegate$lambda$0(shadeBlockUserService);
                    case 1:
                        return ShadeBlockUserService.disableMethod_delegate$lambda$0(shadeBlockUserService);
                    default:
                        return ShadeBlockUserService.collapseMethod_delegate$lambda$0(shadeBlockUserService);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method collapseMethod_delegate$lambda$0(ShadeBlockUserService shadeBlockUserService) {
        Object g66Var;
        try {
            g66Var = shadeBlockUserService.getStatusBarClass().getMethod("collapsePanels", null);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        return (Method) (g66Var instanceof g66 ? null : g66Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method disableMethod_delegate$lambda$0(ShadeBlockUserService shadeBlockUserService) {
        Object g66Var;
        try {
            g66Var = shadeBlockUserService.getStatusBarClass().getMethod("disable", Integer.TYPE, IBinder.class, String.class);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
        return (Method) g66Var;
    }

    private final Method getCollapseMethod() {
        return (Method) this.collapseMethod$delegate.getValue();
    }

    private final Method getDisableMethod() {
        return (Method) this.disableMethod$delegate.getValue();
    }

    private final Object getStatusBar() {
        return this.statusBar$delegate.getValue();
    }

    private final Class<?> getStatusBarClass() {
        return (Class) this.statusBarClass$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class statusBarClass_delegate$lambda$0() {
        return Class.forName("com.android.internal.statusbar.IStatusBarService");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object statusBar_delegate$lambda$0(ShadeBlockUserService shadeBlockUserService) {
        Object g66Var;
        try {
            Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "statusbar");
            objInvoke.getClass();
            g66Var = Class.forName("com.android.internal.statusbar.IStatusBarService$Stub").getMethod("asInterface", IBinder.class).invoke(null, (IBinder) objInvoke);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            return null;
        }
        return g66Var;
    }

    @Override // defpackage.eq3
    public void collapse() {
        Object g66Var;
        try {
            Method collapseMethod = getCollapseMethod();
            g66Var = null;
            if (collapseMethod != null) {
                g66Var = collapseMethod.invoke(getStatusBar(), null);
            }
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Throwable thA = j66.a(g66Var);
        if (thA != null) {
            Log.w(TAG, "collapse failed", thA);
        }
    }

    @Override // defpackage.eq3
    public void destroy() {
        setExpandDisabled(false);
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    @Override // defpackage.eq3
    public void setExpandDisabled(boolean z) {
        Object g66Var;
        Method disableMethod = getDisableMethod();
        Object statusBar = getStatusBar();
        if (disableMethod == null || statusBar == null) {
            Log.w(TAG, "setExpandDisabled(" + z + "): statusBar=" + (statusBar != null) + " disable=" + (disableMethod != null));
            return;
        }
        try {
            g66Var = disableMethod.invoke(statusBar, Integer.valueOf(z ? DISABLE_EXPAND : 0), this.token, PACKAGE);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (!(g66Var instanceof g66)) {
            Log.i(TAG, "setExpandDisabled(" + z + ") ok");
        }
        Throwable thA = j66.a(g66Var);
        if (thA != null) {
            Log.w(TAG, "setExpandDisabled(" + z + ") failed", thA);
        }
    }
}

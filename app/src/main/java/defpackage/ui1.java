package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ui1 extends Activity implements ju7, yi3, ab6, fb5, h15, k4, fc4, y34 {
    public final ic4 U;
    public final hf3 V;
    public final ic1 W;
    public final e26 X;
    public iu7 Y;
    public final si1 Z;
    public final g77 a0;
    public final AtomicInteger b0;
    public final ti1 c0;
    public final CopyOnWriteArrayList d0;
    public final CopyOnWriteArrayList e0;
    public final CopyOnWriteArrayList f0;
    public final CopyOnWriteArrayList g0;
    public final CopyOnWriteArrayList h0;
    public final CopyOnWriteArrayList i0;
    public final CopyOnWriteArrayList j0;
    public boolean k0;
    public boolean l0;
    public final g77 m0;
    public final g77 n0;
    public final g77 o0;

    public ui1() {
        ic4 ic4Var = new ic4(this, true);
        this.U = ic4Var;
        this.V = new hf3();
        this.W = new ic1(new li1(this, 1));
        e26 e26Var = new e26(new za6(this, new fa5(13, this)), 3);
        this.X = e26Var;
        this.Z = new si1(this);
        this.a0 = new g77(new mi1(this, 1));
        this.b0 = new AtomicInteger();
        this.c0 = new ti1(this);
        this.d0 = new CopyOnWriteArrayList();
        this.e0 = new CopyOnWriteArrayList();
        this.f0 = new CopyOnWriteArrayList();
        this.g0 = new CopyOnWriteArrayList();
        this.h0 = new CopyOnWriteArrayList();
        this.i0 = new CopyOnWriteArrayList();
        this.j0 = new CopyOnWriteArrayList();
        this.m0 = new g77(new mi1(this, 2));
        final int i = 0;
        ic4Var.a(new cc4(this) { // from class: oi1
            public final /* synthetic */ ui1 V;

            {
                this.V = this;
            }

            @Override // defpackage.cc4
            public final void r(fc4 fc4Var, rb4 rb4Var) {
                Window window;
                View viewPeekDecorView;
                int i2 = i;
                ui1 ui1Var = this.V;
                switch (i2) {
                    case 0:
                        if (rb4Var == rb4.ON_STOP && (window = ui1Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (rb4Var == rb4.ON_DESTROY) {
                            ui1Var.V.b = null;
                            if (!ui1Var.isChangingConfigurations()) {
                                ui1Var.h().a();
                            }
                            si1 si1Var = ui1Var.Z;
                            ui1 ui1Var2 = si1Var.X;
                            ui1Var2.getWindow().getDecorView().removeCallbacks(si1Var);
                            ui1Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(si1Var);
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        ic4Var.a(new cc4(this) { // from class: oi1
            public final /* synthetic */ ui1 V;

            {
                this.V = this;
            }

            @Override // defpackage.cc4
            public final void r(fc4 fc4Var, rb4 rb4Var) {
                Window window;
                View viewPeekDecorView;
                int i3 = i2;
                ui1 ui1Var = this.V;
                switch (i3) {
                    case 0:
                        if (rb4Var == rb4.ON_STOP && (window = ui1Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (rb4Var == rb4.ON_DESTROY) {
                            ui1Var.V.b = null;
                            if (!ui1Var.isChangingConfigurations()) {
                                ui1Var.h().a();
                            }
                            si1 si1Var = ui1Var.Z;
                            ui1 ui1Var2 = si1Var.X;
                            ui1Var2.getWindow().getDecorView().removeCallbacks(si1Var);
                            ui1Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(si1Var);
                        }
                        break;
                }
            }
        });
        ic4Var.a(new w16(i2, this));
        e26Var.n();
        oj9.d(this);
        ((e26) e26Var.W).s("android:support:activity-result", new pi1(0, this));
        k(new qi1(this, 0));
        this.n0 = new g77(new mi1(this, 3));
        this.o0 = new g77(new mi1(this, 4));
    }

    public static void j(ui1 ui1Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!oz3.d(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!oz3.d(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // defpackage.h15
    public final gh5 a() {
        return b().b().c;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.Z.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.fb5
    public final eb5 b() {
        return (eb5) this.o0.getValue();
    }

    @Override // defpackage.ab6
    public final e26 c() {
        return (e26) this.X.W;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        getWindow().getDecorView().getClass();
        WeakHashMap weakHashMap = vt7.a;
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        getWindow().getDecorView().getClass();
        WeakHashMap weakHashMap = vt7.a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public gu7 e() {
        return (gu7) this.n0.getValue();
    }

    @Override // defpackage.yi3
    public final gx4 f() {
        gx4 gx4Var = new gx4(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = gx4Var.a;
        if (application != null) {
            linkedHashMap.put(fu7.d, getApplication());
        }
        linkedHashMap.put(oj9.a, this);
        linkedHashMap.put(oj9.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(oj9.c, extras);
        }
        return gx4Var;
    }

    @Override // defpackage.k4
    public final ti1 g() {
        return this.c0;
    }

    @Override // defpackage.ju7
    public final iu7 h() {
        if (getApplication() == null) {
            ev2.r("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this.Y == null) {
            ri1 ri1Var = (ri1) getLastNonConfigurationInstance();
            if (ri1Var != null) {
                this.Y = ri1Var.a;
            }
            if (this.Y == null) {
                this.Y = new iu7();
            }
        }
        iu7 iu7Var = this.Y;
        iu7Var.getClass();
        return iu7Var;
    }

    @Override // defpackage.fc4
    public final ic4 i() {
        return this.U;
    }

    public final void k(ib5 ib5Var) {
        hf3 hf3Var = this.V;
        hf3Var.getClass();
        ui1 ui1Var = (ui1) hf3Var.b;
        if (ui1Var != null) {
            ib5Var.a(ui1Var);
        }
        ((CopyOnWriteArraySet) hf3Var.a).add(ib5Var);
    }

    public final void l() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    public final void m(Bundle bundle) {
        super.onCreate(bundle);
        int i = i46.U;
        g46.b(this);
    }

    public final void n(Bundle bundle) {
        bundle.getClass();
        this.U.g(sb4.W);
        super.onSaveInstanceState(bundle);
    }

    public final h4 o(final b4 b4Var, final a4 a4Var) {
        final ti1 ti1Var = this.c0;
        ti1Var.getClass();
        final String str = "activity_rq#" + this.b0.getAndIncrement();
        LinkedHashMap linkedHashMap = ti1Var.c;
        ic4 ic4Var = this.U;
        if (ic4Var.h.compareTo(sb4.X) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            sb4 sb4Var = ic4Var.h;
            sb.append(" is attempting to register while current state is ");
            sb.append(sb4Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        ti1Var.d(str);
        g4 g4Var = (g4) linkedHashMap.get(str);
        if (g4Var == null) {
            g4Var = new g4(ic4Var);
        }
        cc4 cc4Var = new cc4() { // from class: d4
            @Override // defpackage.cc4
            public final void r(fc4 fc4Var, rb4 rb4Var) {
                rb4 rb4Var2 = rb4.ON_START;
                ti1 ti1Var2 = ti1Var;
                String str2 = str;
                if (rb4Var2 != rb4Var) {
                    if (rb4.ON_STOP == rb4Var) {
                        ti1Var2.e.remove(str2);
                        return;
                    } else {
                        if (rb4.ON_DESTROY == rb4Var) {
                            ti1Var2.e(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = ti1Var2.e;
                Bundle bundle = ti1Var2.g;
                LinkedHashMap linkedHashMap3 = ti1Var2.f;
                a4 a4Var2 = a4Var;
                linkedHashMap2.put(str2, new f4(a4Var2, b4Var));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    a4Var2.a(obj);
                }
                z3 z3Var = (z3) v7a.b(str2, bundle);
                if (z3Var != null) {
                    bundle.remove(str2);
                    a4Var2.a(new z3(z3Var.V, z3Var.U));
                }
            }
        };
        g4Var.a.a(cc4Var);
        g4Var.b.add(cc4Var);
        linkedHashMap.put(str, g4Var);
        return new h4(ti1Var, str, b4Var, 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.c0.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((le2) this.m0.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.d0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((on1) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.X.o(bundle);
        hf3 hf3Var = this.V;
        hf3Var.getClass();
        hf3Var.b = this;
        Iterator it = ((CopyOnWriteArraySet) hf3Var.a).iterator();
        while (it.hasNext()) {
            ((ib5) it.next()).a(this);
        }
        m(bundle);
        int i = i46.U;
        g46.b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.W.W).iterator();
        while (it.hasNext()) {
            ((l73) it.next()).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.W.W).iterator();
            while (it.hasNext()) {
                if (((l73) it.next()).a.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.k0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.k0 = false;
            Iterator it = this.g0.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((on1) it.next()).accept(new gw4(z));
            }
        } catch (Throwable th) {
            this.k0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.f0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((on1) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.W.W).iterator();
        while (it.hasNext()) {
            ((l73) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.l0 = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.l0 = false;
            Iterator it = this.h0.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((on1) it.next()).accept(new gl5(z));
            }
        } catch (Throwable th) {
            this.l0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        lo8 lo8Var;
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        int i = 20;
        if (Build.VERSION.SDK_INT >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            lo8Var = new lo8(i);
        } else {
            pictureInPictureUiState.isStashed();
            lo8Var = new lo8(i);
        }
        Iterator it = this.i0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((on1) it.next()).accept(lo8Var);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.W.W).iterator();
        while (it.hasNext()) {
            ((l73) it.next()).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.c0.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        ri1 ri1Var;
        iu7 iu7Var = this.Y;
        if (iu7Var == null && (ri1Var = (ri1) getLastNonConfigurationInstance()) != null) {
            iu7Var = ri1Var.a;
        }
        if (iu7Var == null) {
            return null;
        }
        ri1 ri1Var2 = new ri1();
        ri1Var2.a = iu7Var;
        return ri1Var2;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        ic4 ic4Var = this.U;
        if (ic4Var != null) {
            ic4Var.getClass();
            ic4Var.g(sb4.W);
        }
        n(bundle);
        this.X.r(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.e0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((on1) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.j0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                ln4.e("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            w83 w83Var = (w83) this.a0.getValue();
            synchronized (w83Var.a) {
                try {
                    w83Var.b = true;
                    ArrayList arrayList = w83Var.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((x83) obj).c();
                    }
                    w83Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        l();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.Z.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        l();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.Z.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.Z.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.k0) {
            return;
        }
        Iterator it = this.g0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((on1) it.next()).accept(new gw4(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.l0) {
            return;
        }
        Iterator it = this.h0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((on1) it.next()).accept(new gl5(z));
        }
    }
}

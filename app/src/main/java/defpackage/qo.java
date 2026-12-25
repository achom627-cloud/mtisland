package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qo implements Window.Callback {
    public final Window.Callback U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final /* synthetic */ vo Y;

    public qo(vo voVar, Window.Callback callback) {
        this.Y = voVar;
        if (callback != null) {
            this.U = callback;
        } else {
            ev2.o("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.V = true;
            callback.onContentChanged();
        } finally {
            this.V = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.U.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.U.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        yx7.a(this.U, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.U.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.W;
        Window.Callback callback = this.U;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.Y.y(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        uo uoVar;
        boolean zJ;
        wp4 wp4Var;
        boolean zPerformShortcut;
        if (!this.U.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            vo voVar = this.Y;
            voVar.E();
            cy7 cy7Var = voVar.h0;
            if (cy7Var == null) {
                uoVar = voVar.F0;
                if (uoVar != null || !voVar.J(uoVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (voVar.F0 == null) {
                        uo uoVarD = voVar.D(0);
                        voVar.K(uoVarD, keyEvent);
                        zJ = voVar.J(uoVarD, keyEvent.getKeyCode(), keyEvent);
                        uoVarD.k = false;
                        if (zJ) {
                        }
                    }
                    return false;
                }
                uo uoVar2 = voVar.F0;
                if (uoVar2 != null) {
                    uoVar2.l = true;
                    return true;
                }
            } else {
                by7 by7Var = cy7Var.i;
                if (by7Var == null || (wp4Var = by7Var.X) == null) {
                    zPerformShortcut = false;
                } else {
                    wp4Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = wp4Var.performShortcut(keyCode, keyEvent, 0);
                }
                if (!zPerformShortcut) {
                    uoVar = voVar.F0;
                    if (uoVar != null) {
                        if (voVar.F0 == null) {
                            uo uoVarD2 = voVar.D(0);
                            voVar.K(uoVarD2, keyEvent);
                            zJ = voVar.J(uoVarD2, keyEvent.getKeyCode(), keyEvent);
                            uoVarD2.k = false;
                            if (zJ) {
                            }
                        }
                        return false;
                    }
                    if (voVar.F0 == null) {
                        uo uoVarD3 = voVar.D(0);
                        voVar.K(uoVarD3, keyEvent);
                        zJ = voVar.J(uoVarD3, keyEvent.getKeyCode(), keyEvent);
                        uoVarD3.k = false;
                        if (zJ) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.U.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.U.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.U.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.U.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.U.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.U.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.V) {
            this.U.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof wp4)) {
            return this.U.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.U.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.U.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.U.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            vo voVar = this.Y;
            voVar.E();
            cy7 cy7Var = voVar.h0;
            if (cy7Var != null) {
                ArrayList arrayList = cy7Var.m;
                if (true != cy7Var.l) {
                    cy7Var.l = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        e83.s();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.X) {
            this.U.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        vo voVar = this.Y;
        if (i != 108) {
            if (i == 0) {
                uo uoVarD = voVar.D(i);
                if (uoVarD.m) {
                    voVar.w(uoVarD, false);
                    return;
                }
                return;
            }
            return;
        }
        voVar.E();
        cy7 cy7Var = voVar.h0;
        if (cy7Var != null) {
            ArrayList arrayList = cy7Var.m;
            if (cy7Var.l) {
                cy7Var.l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                e83.s();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        zx7.a(this.U, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        wp4 wp4Var = menu instanceof wp4 ? (wp4) menu : null;
        if (i == 0 && wp4Var == null) {
            return false;
        }
        if (wp4Var != null) {
            wp4Var.x = true;
        }
        boolean zOnPreparePanel = this.U.onPreparePanel(i, view, menu);
        if (wp4Var != null) {
            wp4Var.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        wp4 wp4Var = this.Y.D(0).h;
        if (wp4Var != null) {
            d(list, wp4Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return xx7.a(this.U, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.U.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.U.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        vo voVar = this.Y;
        Context context = voVar.e0;
        if (i != 0) {
            return xx7.b(this.U, callback, i);
        }
        gh5 gh5Var = new gh5(context, callback);
        n3 n3Var = voVar.n0;
        if (n3Var != null) {
            n3Var.a();
        }
        fw3 fw3Var = new fw3(voVar, gh5Var, false, 10);
        voVar.E();
        cy7 cy7Var = voVar.h0;
        int i2 = 1;
        if (cy7Var != null) {
            by7 by7Var = cy7Var.i;
            if (by7Var != null) {
                by7Var.a();
            }
            cy7Var.c.setHideOnContentScrollEnabled(false);
            cy7Var.f.e();
            by7 by7Var2 = new by7(cy7Var, cy7Var.f.getContext(), fw3Var);
            wp4 wp4Var = by7Var2.X;
            wp4Var.w();
            try {
                boolean zF = ((gh5) by7Var2.Y.V).F(by7Var2, wp4Var);
                wp4Var.v();
                if (zF) {
                    cy7Var.i = by7Var2;
                    by7Var2.h();
                    cy7Var.f.c(by7Var2);
                    cy7Var.a(true);
                } else {
                    by7Var2 = null;
                }
                voVar.n0 = by7Var2;
            } catch (Throwable th) {
                wp4Var.v();
                throw th;
            }
        }
        if (voVar.n0 == null) {
            mu7 mu7Var = voVar.r0;
            if (mu7Var != null) {
                mu7Var.b();
            }
            n3 n3Var2 = voVar.n0;
            if (n3Var2 != null) {
                n3Var2.a();
            }
            if (voVar.o0 == null) {
                if (voVar.B0) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        pp1 pp1Var = new pp1(context, 0);
                        pp1Var.getTheme().setTo(themeNewTheme);
                        context = pp1Var;
                    }
                    voVar.o0 = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    voVar.p0 = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    voVar.p0.setContentView(voVar.o0);
                    voVar.p0.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    voVar.o0.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    voVar.p0.setHeight(-2);
                    voVar.q0 = new jo(voVar, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) voVar.t0.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        voVar.E();
                        cy7 cy7Var2 = voVar.h0;
                        Context contextB = cy7Var2 != null ? cy7Var2.b() : null;
                        if (contextB != null) {
                            context = contextB;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        voVar.o0 = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (voVar.o0 != null) {
                mu7 mu7Var2 = voVar.r0;
                if (mu7Var2 != null) {
                    mu7Var2.b();
                }
                voVar.o0.e();
                Context context2 = voVar.o0.getContext();
                ActionBarContextView actionBarContextView = voVar.o0;
                cz6 cz6Var = new cz6();
                cz6Var.W = context2;
                cz6Var.X = actionBarContextView;
                cz6Var.Y = fw3Var;
                wp4 wp4Var2 = new wp4(actionBarContextView.getContext());
                wp4Var2.l = 1;
                cz6Var.b0 = wp4Var2;
                wp4Var2.e = cz6Var;
                if (((gh5) fw3Var.V).F(cz6Var, wp4Var2)) {
                    cz6Var.h();
                    voVar.o0.c(cz6Var);
                    voVar.n0 = cz6Var;
                    boolean z = voVar.s0 && (viewGroup = voVar.t0) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = voVar.o0;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        mu7 mu7VarA = vt7.a(voVar.o0);
                        mu7VarA.a(1.0f);
                        voVar.r0 = mu7VarA;
                        mu7VarA.d(new mo(i2, voVar));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        voVar.o0.setVisibility(0);
                        if (voVar.o0.getParent() instanceof View) {
                            View view = (View) voVar.o0.getParent();
                            WeakHashMap weakHashMap = vt7.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (voVar.p0 != null) {
                        voVar.f0.getDecorView().post(voVar.q0);
                    }
                } else {
                    voVar.n0 = null;
                }
            }
            voVar.M();
            voVar.n0 = voVar.n0;
        }
        voVar.M();
        n3 n3Var3 = voVar.n0;
        if (n3Var3 != null) {
            return gh5Var.w(n3Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.U.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}

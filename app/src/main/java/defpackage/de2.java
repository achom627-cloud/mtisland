package defpackage;

import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.pryshedko.mtisland.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class de2 extends yi1 {
    public x83 Y;
    public qd2 Z;
    public final View a0;
    public final md2 b0;
    public boolean c0;

    public de2(x83 x83Var, qd2 qd2Var, View view, d64 d64Var, dc2 dc2Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), qd2Var.e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.Y = x83Var;
        this.Z = qd2Var;
        this.a0 = view;
        Window window = getWindow();
        if (window == null) {
            ev2.r("Dialog has no window");
            throw null;
        }
        qd2 qd2Var2 = this.Z;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = qd2Var2.g;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        b59.c(window, this.Z.e);
        window.setGravity(17);
        if (!this.Z.e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            tm.a.a(attributes2);
            um umVar = um.a;
            umVar.b(attributes2, 0);
            umVar.c(attributes2, 0);
            window.setAttributes(attributes2);
        }
        md2 md2Var = new md2(getContext(), window);
        setTitle(this.Z.f);
        md2Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        md2Var.setClipChildren(false);
        md2Var.setElevation(dc2Var.C(8.0f));
        md2Var.setOutlineProvider(new ce2(0));
        this.b0 = md2Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            g(viewGroup);
        }
        setContentView(md2Var);
        md2Var.setTag(R.id.view_tree_lifecycle_owner, b19.b(view));
        md2Var.setTag(R.id.view_tree_view_model_store_owner, g19.a(view));
        md2Var.setTag(R.id.view_tree_saved_state_registry_owner, d19.f(view));
        h(this.Y, this.Z, d64Var);
        eb5 eb5VarB = b();
        wd wdVar = new wd(this, 1);
        eb5VarB.getClass();
        eb5VarB.a(this, new gy(wdVar));
    }

    public static final void g(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof md2) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                g(viewGroup2);
            }
        }
    }

    public final void h(x83 x83Var, qd2 qd2Var, d64 d64Var) {
        int i;
        this.Y = x83Var;
        this.Z = qd2Var;
        ag6 ag6Var = qd2Var.c;
        boolean zB = pg.b(this.a0);
        int iOrdinal = ag6Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zB = true;
            } else {
                if (iOrdinal != 2) {
                    ev2.m();
                    return;
                }
                zB = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal2 = d64Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else {
            if (iOrdinal2 != 1) {
                ev2.m();
                return;
            }
            i = 1;
        }
        md2 md2Var = this.b0;
        md2Var.setLayoutDirection(i);
        boolean z = qd2Var.e;
        boolean z2 = qd2Var.d;
        Window window2 = md2Var.g0;
        boolean z3 = (md2Var.k0 && z2 == md2Var.i0 && z == md2Var.j0) ? false : true;
        md2Var.i0 = z2;
        md2Var.j0 = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i2 = z2 ? -2 : -1;
            if (i2 != attributes.width || !md2Var.k0) {
                window2.setLayout(i2, -2);
                md2Var.k0 = true;
            }
        }
        setCanceledOnTouchOutside(qd2Var.b);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(z ? 0 : 48);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.Z.a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.Y.c();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int i;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.Z.b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.c0 = false;
            return zOnTouchEvent;
        }
        md2 md2Var = this.b0;
        md2Var.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = md2Var.getChildAt(0)) != null) {
            int left = childAt.getLeft() + md2Var.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + md2Var.getTop();
            int height = childAt.getHeight() + top;
            int i2 = ln4.i(motionEvent.getX());
            if (left <= i2 && i2 <= width && top <= (i = ln4.i(motionEvent.getY())) && i <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.c0 = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.c0 = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.c0 = false;
                return zOnTouchEvent;
            }
        } else if (this.c0) {
            this.Y.c();
            this.c0 = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}

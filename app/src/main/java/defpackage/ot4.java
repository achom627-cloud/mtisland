package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.pryshedko.mtisland.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ot4 extends yi1 {
    public x83 Y;
    public au4 Z;
    public long a0;
    public final View b0;
    public final nt4 c0;

    public ot4(x83 x83Var, au4 au4Var, long j, View view, d64 d64Var, dc2 dc2Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.Y = x83Var;
        this.Z = au4Var;
        this.a0 = j;
        this.b0 = view;
        Window window = getWindow();
        if (window == null) {
            ev2.r("Dialog has no window");
            throw null;
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        b59.c(window, false);
        nt4 nt4Var = new nt4(getContext(), window);
        nt4Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        nt4Var.setClipChildren(false);
        nt4Var.setElevation(dc2Var.C(8.0f));
        nt4Var.setOutlineProvider(new ce2(1));
        this.c0 = nt4Var;
        setContentView(nt4Var);
        nt4Var.setTag(R.id.view_tree_lifecycle_owner, b19.b(view));
        nt4Var.setTag(R.id.view_tree_view_model_store_owner, g19.a(view));
        nt4Var.setTag(R.id.view_tree_saved_state_registry_owner, d19.f(view));
        g(this.Y, this.Z, this.a0, d64Var);
    }

    public final void g(x83 x83Var, au4 au4Var, long j, d64 d64Var) {
        int i;
        this.Y = x83Var;
        this.Z = au4Var;
        this.a0 = j;
        ag6 ag6Var = au4Var.a;
        ViewGroup.LayoutParams layoutParams = this.b0.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        boolean z = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        int iOrdinal = ag6Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                z = true;
            } else {
                if (iOrdinal != 2) {
                    ev2.m();
                    return;
                }
                z = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(z ? 8192 : -8193, 8192);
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
        this.c0.setLayoutDirection(i);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(48);
        }
        Window window4 = getWindow();
        window4.getClass();
        Window window5 = getWindow();
        window5.getClass();
        window5.getDecorView();
        e26 bz7Var = Build.VERSION.SDK_INT >= 35 ? new bz7(window4) : new e26(window4);
        long j2 = ef1.i;
        bz7Var.x(!ef1.d(j, j2) && ((double) hw4.i(j)) <= 0.5d);
        bz7Var.w(!ef1.d(j, j2) && ((double) hw4.i(j)) <= 0.5d);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.Y.c();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}

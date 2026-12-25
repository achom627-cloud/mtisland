package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ay7 extends qz8 {
    public final /* synthetic */ int c;
    public final /* synthetic */ cy7 d;

    public /* synthetic */ ay7(cy7 cy7Var, int i) {
        this.c = i;
        this.d = cy7Var;
    }

    @Override // defpackage.ou7
    public final void a() {
        View view;
        int i = this.c;
        cy7 cy7Var = this.d;
        switch (i) {
            case 0:
                if (cy7Var.o && (view = cy7Var.g) != null) {
                    view.setTranslationY(0.0f);
                    cy7Var.d.setTranslationY(0.0f);
                }
                cy7Var.d.setVisibility(8);
                cy7Var.d.setTransitioning(false);
                cy7Var.s = null;
                fw3 fw3Var = cy7Var.k;
                if (fw3Var != null) {
                    fw3Var.v(cy7Var.j);
                    cy7Var.j = null;
                    cy7Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = cy7Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = vt7.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                cy7Var.s = null;
                cy7Var.d.requestLayout();
                break;
        }
    }
}

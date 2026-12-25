package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.focus.FocusRingDrawable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public y2(ou7 ou7Var, View view) {
        this.a = 3;
        this.b = ou7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.t0 = null;
                actionBarOverlayLayout.g0 = false;
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                super.onAnimationCancel(animator);
                FocusRingDrawable focusRingDrawable = (FocusRingDrawable) obj;
                focusRingDrawable.e0 = 1.0f;
                focusRingDrawable.invalidateSelf();
                break;
            case 3:
                ((ou7) obj).b();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.t0 = null;
                actionBarOverlayLayout.g0 = false;
                break;
            case 1:
                el elVar = (el) obj;
                ArrayList arrayList = new ArrayList(elVar.Y);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((qm4) arrayList.get(i2)).b.l0;
                    if (colorStateList != null) {
                        elVar.setTintList(colorStateList);
                    }
                }
                break;
            case 2:
            default:
                super.onAnimationEnd(animator);
                break;
            case 3:
                ((ou7) obj).a();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                el elVar = (el) obj;
                ArrayList arrayList = new ArrayList(elVar.Y);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sm4 sm4Var = ((qm4) arrayList.get(i2)).b;
                    ColorStateList colorStateList = sm4Var.l0;
                    if (colorStateList != null) {
                        elVar.setTint(colorStateList.getColorForState(sm4Var.p0, colorStateList.getDefaultColor()));
                    }
                }
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                ((ou7) obj).c();
                break;
        }
    }

    public /* synthetic */ y2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}

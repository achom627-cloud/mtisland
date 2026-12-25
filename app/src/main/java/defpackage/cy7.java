package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cy7 implements a3 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public x82 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public by7 i;
    public by7 j;
    public fw3 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public nu7 s;
    public boolean t;
    public boolean u;
    public final ay7 v;
    public final ay7 w;
    public final th7 x;

    public cy7(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new ay7(this, 0);
        this.w = new ay7(this, 1);
        this.x = new th7(6, this);
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z2) {
        mu7 mu7VarI;
        mu7 mu7VarI2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                f(false);
            }
        } else if (z3) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            f(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        x82 x82Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((og7) x82Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((og7) x82Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            og7 og7Var = (og7) x82Var;
            mu7VarI = vt7.a(og7Var.a);
            mu7VarI.a(0.0f);
            mu7VarI.c(100L);
            mu7VarI.d(new ng7(og7Var, 4));
            mu7VarI2 = this.f.i(0, 200L);
        } else {
            og7 og7Var2 = (og7) x82Var;
            mu7 mu7VarA = vt7.a(og7Var2.a);
            mu7VarA.a(1.0f);
            mu7VarA.c(200L);
            mu7VarA.d(new ng7(og7Var2, 0));
            mu7VarI = this.f.i(8, 100L);
            mu7VarI2 = mu7VarA;
        }
        nu7 nu7Var = new nu7();
        ArrayList arrayList = nu7Var.a;
        arrayList.add(mu7VarI);
        View view = (View) mu7VarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) mu7VarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(mu7VarI2);
        nu7Var.b();
    }

    public final Context b() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(com.pryshedko.mtisland.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    public final void c(View view) {
        x82 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.pryshedko.mtisland.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.pryshedko.mtisland.R.id.action_bar);
        if (callbackFindViewById instanceof x82) {
            wrapper = (x82) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.pryshedko.mtisland.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.pryshedko.mtisland.R.id.action_bar_container);
        this.d = actionBarContainer;
        x82 x82Var = this.e;
        if (x82Var == null || this.f == null || actionBarContainer == null) {
            ev2.r(cy7.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((og7) x82Var).a.getContext();
        this.a = context;
        if ((((og7) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        e(context.getResources().getBoolean(com.pryshedko.mtisland.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, iz5.a, com.pryshedko.mtisland.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.d0) {
                ev2.r("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = vt7.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        og7 og7Var = (og7) this.e;
        int i2 = og7Var.b;
        this.h = true;
        og7Var.a((i & 4) | (i2 & (-5)));
    }

    public final void e(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((og7) this.e).getClass();
        } else {
            ((og7) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((og7) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void f(boolean z2) {
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        th7 th7Var = this.x;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.r = false;
                nu7 nu7Var = this.s;
                if (nu7Var != null) {
                    nu7Var.a();
                }
                int i = this.n;
                ay7 ay7Var = this.v;
                if (i != 0 || (!this.t && !z2)) {
                    ay7Var.a();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                nu7 nu7Var2 = new nu7();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                mu7 mu7VarA = vt7.a(this.d);
                mu7VarA.e(f);
                View view2 = (View) mu7VarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(th7Var != null ? new oi4(th7Var, view2) : null);
                }
                boolean z5 = nu7Var2.e;
                ArrayList arrayList = nu7Var2.a;
                if (!z5) {
                    arrayList.add(mu7VarA);
                }
                if (this.o && view != null) {
                    mu7 mu7VarA2 = vt7.a(view);
                    mu7VarA2.e(f);
                    if (!nu7Var2.e) {
                        arrayList.add(mu7VarA2);
                    }
                }
                boolean z6 = nu7Var2.e;
                if (!z6) {
                    nu7Var2.c = y;
                }
                if (!z6) {
                    nu7Var2.b = 250L;
                }
                if (!z6) {
                    nu7Var2.d = ay7Var;
                }
                this.s = nu7Var2;
                nu7Var2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        nu7 nu7Var3 = this.s;
        if (nu7Var3 != null) {
            nu7Var3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        ay7 ay7Var2 = this.w;
        if (i2 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            nu7 nu7Var4 = new nu7();
            mu7 mu7VarA3 = vt7.a(this.d);
            mu7VarA3.e(0.0f);
            View view3 = (View) mu7VarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(th7Var != null ? new oi4(th7Var, view3) : null);
            }
            boolean z7 = nu7Var4.e;
            ArrayList arrayList2 = nu7Var4.a;
            if (!z7) {
                arrayList2.add(mu7VarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                mu7 mu7VarA4 = vt7.a(view);
                mu7VarA4.e(0.0f);
                if (!nu7Var4.e) {
                    arrayList2.add(mu7VarA4);
                }
            }
            boolean z8 = nu7Var4.e;
            if (!z8) {
                nu7Var4.c = z;
            }
            if (!z8) {
                nu7Var4.b = 250L;
            }
            if (!z8) {
                nu7Var4.d = ay7Var2;
            }
            this.s = nu7Var4;
            nu7Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            ay7Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = vt7.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public cy7(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new ay7(this, 0);
        this.w = new ay7(this, 1);
        this.x = new th7(6, this);
        c(dialog.getWindow().getDecorView());
    }
}

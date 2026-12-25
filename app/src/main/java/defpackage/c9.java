package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.pryshedko.mtisland.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c9 extends yi1 implements DialogInterface, zn {
    public vo Y;
    public final wo Z;
    public final b9 a0;

    public c9(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int iJ = j(contextThemeWrapper, i);
        if (iJ == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iJ;
        }
        super(contextThemeWrapper, i2);
        this.Z = new wo(this);
        io ioVarG = g();
        if (iJ == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iJ = typedValue2.resourceId;
        }
        ((vo) ioVarG).M0 = iJ;
        ioVarG.g();
        this.a0 = new b9(getContext(), this, getWindow());
    }

    public static int j(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.yi1, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        vo voVar = (vo) g();
        voVar.A();
        ((ViewGroup) voVar.t0.findViewById(android.R.id.content)).addView(view, layoutParams);
        voVar.g0.a(voVar.f0.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        g().h();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        wo woVar = this.Z;
        if (woVar == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        vo voVar = (vo) g();
        voVar.A();
        return voVar.f0.findViewById(i);
    }

    public final io g() {
        if (this.Y == null) {
            ho hoVar = io.U;
            this.Y = new vo(getContext(), getWindow(), this, this);
        }
        return this.Y;
    }

    public final void h(Bundle bundle) {
        g().d();
        super.onCreate(bundle);
        g().g();
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        vo voVar = (vo) g();
        if (voVar.h0 != null) {
            voVar.E();
            voVar.h0.getClass();
            voVar.F(0);
        }
    }

    public final void k(CharSequence charSequence) {
        super.setTitle(charSequence);
        g().p(charSequence);
    }

    @Override // defpackage.yi1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        h(bundle);
        b9 b9Var = this.a0;
        b9Var.b.setContentView(b9Var.q);
        Context context = b9Var.a;
        Window window = b9Var.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupA = b9.a(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupA2 = b9.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA3 = b9.a(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        b9Var.i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        b9Var.i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(android.R.id.message);
        b9Var.m = textView;
        if (textView != null) {
            textView.setVisibility(8);
            b9Var.i.removeView(b9Var.m);
            if (b9Var.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) b9Var.i.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(b9Var.i);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(b9Var.e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupA2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupA3.findViewById(android.R.id.button1);
        b9Var.f = button;
        x2 x2Var = b9Var.w;
        button.setOnClickListener(x2Var);
        boolean zIsEmpty = TextUtils.isEmpty(null);
        Button button2 = b9Var.f;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText((CharSequence) null);
            b9Var.f.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupA3.findViewById(android.R.id.button2);
        b9Var.g = button3;
        button3.setOnClickListener(x2Var);
        boolean zIsEmpty2 = TextUtils.isEmpty(null);
        Button button4 = b9Var.g;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText((CharSequence) null);
            b9Var.g.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupA3.findViewById(android.R.id.button3);
        b9Var.h = button5;
        button5.setOnClickListener(x2Var);
        boolean zIsEmpty3 = TextUtils.isEmpty(null);
        Button button6 = b9Var.h;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText((CharSequence) null);
            b9Var.h.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = b9Var.f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = b9Var.g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = b9Var.h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupA3.setVisibility(8);
        }
        if (b9Var.n != null) {
            viewGroupA.addView(b9Var.n, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            b9Var.k = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(b9Var.d) || !b9Var.u) {
                window.findViewById(R.id.title_template).setVisibility(8);
                b9Var.k.setVisibility(8);
                viewGroupA.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                b9Var.l = textView2;
                textView2.setText(b9Var.d);
                Drawable drawable = b9Var.j;
                if (drawable != null) {
                    b9Var.k.setImageDrawable(drawable);
                } else {
                    b9Var.l.setPadding(b9Var.k.getPaddingLeft(), b9Var.k.getPaddingTop(), b9Var.k.getPaddingRight(), b9Var.k.getPaddingBottom());
                    b9Var.k.setVisibility(8);
                }
            }
        }
        boolean z = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z2 = viewGroupA3.getVisibility() != 8;
        if (!z2 && (viewFindViewById = viewGroupA2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = b9Var.i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = b9Var.e != null ? viewGroupA.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupA2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = b9Var.e;
        if (alertController$RecycleListView != null && (!z2 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.U, alertController$RecycleListView.getPaddingRight(), z2 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.V);
        }
        if (!z) {
            View view = b9Var.e;
            if (view == null) {
                view = b9Var.i;
            }
            if (view != null) {
                int i3 = z2 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = vt7.a;
                view.setScrollIndicators(i2 | i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupA2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupA2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = b9Var.e;
        if (alertController$RecycleListView2 == null || (listAdapter = b9Var.o) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = b9Var.p;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.a0.i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.a0.i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.yi1, android.app.Dialog
    public final void onStop() {
        super.onStop();
        vo voVar = (vo) g();
        voVar.E();
        cy7 cy7Var = voVar.h0;
        if (cy7Var != null) {
            cy7Var.t = false;
            nu7 nu7Var = cy7Var.s;
            if (nu7Var != null) {
                nu7Var.a();
            }
        }
    }

    @Override // defpackage.yi1, android.app.Dialog
    public final void setContentView(int i) {
        f();
        g().m(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        g().p(getContext().getString(i));
    }

    @Override // defpackage.yi1, android.app.Dialog
    public final void setContentView(View view) {
        f();
        g().n(view);
    }

    @Override // defpackage.yi1, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        g().o(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        k(charSequence);
        b9 b9Var = this.a0;
        b9Var.d = charSequence;
        TextView textView = b9Var.l;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}

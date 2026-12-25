package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class yi1 extends Dialog implements fc4, fb5, h15, ab6 {
    public ic4 U;
    public final e26 V;
    public final g77 W;
    public final g77 X;

    public yi1(Context context, int i) {
        super(context, i);
        this.V = new e26(new za6(this, new fa5(13, this)), 3);
        final int i2 = 0;
        this.W = new g77(new x83(this) { // from class: xi1
            public final /* synthetic */ yi1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                yi1 yi1Var = this.V;
                switch (i3) {
                    case 0:
                        le2 le2Var = new le2();
                        yi1Var.a().g(le2Var);
                        return le2Var;
                    default:
                        return new eb5(new b0(11, yi1Var));
                }
            }
        });
        final int i3 = 1;
        this.X = new g77(new x83(this) { // from class: xi1
            public final /* synthetic */ yi1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                yi1 yi1Var = this.V;
                switch (i4) {
                    case 0:
                        le2 le2Var = new le2();
                        yi1Var.a().g(le2Var);
                        return le2Var;
                    default:
                        return new eb5(new b0(11, yi1Var));
                }
            }
        });
    }

    public static void d(yi1 yi1Var) {
        super.onBackPressed();
    }

    @Override // defpackage.h15
    public final gh5 a() {
        return b().b().c;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        f();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.fb5
    public final eb5 b() {
        return (eb5) this.X.getValue();
    }

    @Override // defpackage.ab6
    public final e26 c() {
        return (e26) this.V.W;
    }

    public final ic4 e() {
        ic4 ic4Var = this.U;
        if (ic4Var != null) {
            return ic4Var;
        }
        ic4 ic4Var2 = new ic4(this, true);
        this.U = ic4Var2;
        return ic4Var2;
    }

    public final void f() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // defpackage.fc4
    public final ic4 i() {
        return e();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((le2) this.W.getValue()).a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            eb5 eb5VarB = b();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            eb5VarB.c(onBackInvokedDispatcher);
        }
        this.V.o(bundle);
        e().d(rb4.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.V.r(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        e().d(rb4.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        e().d(rb4.ON_DESTROY);
        this.U = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        f();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        f();
        super.setContentView(view, layoutParams);
    }
}

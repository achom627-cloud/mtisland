package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class jd2 extends e73 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public final fd2 M0;
    public final gd2 N0;
    public int O0;
    public int P0;
    public boolean Q0;
    public boolean R0;
    public int S0;
    public boolean T0;
    public final hd2 U0;
    public Dialog V0;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;

    public jd2() {
        new rc(3, this);
        this.M0 = new fd2(this);
        this.N0 = new gd2(this);
        this.O0 = 0;
        this.P0 = 0;
        this.Q0 = true;
        this.R0 = true;
        this.S0 = -1;
        this.U0 = new hd2(this);
        this.Z0 = false;
    }

    public Dialog C() {
        if (r73.F(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new yi1(A(), this.P0);
    }

    @Override // defpackage.e73
    public final d1a a() {
        return new id2(this, new id2(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.W0) {
            return;
        }
        if (r73.F(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.X0) {
            return;
        }
        this.X0 = true;
        this.Y0 = false;
        Dialog dialog = this.V0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.V0.dismiss();
        }
        this.W0 = true;
        if (this.S0 >= 0) {
            r73 r73VarK = k();
            int i = this.S0;
            if (i < 0) {
                ev2.o(kq5.n("Bad id: ", i));
                return;
            } else {
                r73VarK.w(new q73(r73VarK, i), true);
                this.S0 = -1;
                return;
            }
        }
        ry ryVar = new ry(k());
        ryVar.o = true;
        r73 r73Var = this.l0;
        if (r73Var == null || r73Var == ryVar.p) {
            ryVar.b(new a83(3, this));
            ryVar.d(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // defpackage.e73
    public final void p() {
        this.w0 = true;
    }

    @Override // defpackage.e73
    public final void r(Context context) {
        super.r(context);
        this.G0.d(this.U0);
        if (this.Y0) {
            return;
        }
        this.X0 = false;
    }

    @Override // defpackage.e73
    public final void s(Bundle bundle) {
        Parcelable parcelable;
        this.w0 = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.n0.Q(parcelable);
            r73 r73Var = this.n0;
            r73Var.E = false;
            r73Var.F = false;
            r73Var.L.g = false;
            r73Var.t(1);
        }
        r73 r73Var2 = this.n0;
        if (r73Var2.s < 1) {
            r73Var2.E = false;
            r73Var2.F = false;
            r73Var2.L.g = false;
            r73Var2.t(1);
        }
        new Handler();
        this.R0 = this.q0 == 0;
        if (bundle != null) {
            this.O0 = bundle.getInt("android:style", 0);
            this.P0 = bundle.getInt("android:theme", 0);
            this.Q0 = bundle.getBoolean("android:cancelable", true);
            this.R0 = bundle.getBoolean("android:showsDialog", this.R0);
            this.S0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.e73
    public final void t() {
        this.w0 = true;
        Dialog dialog = this.V0;
        if (dialog != null) {
            this.W0 = true;
            dialog.setOnDismissListener(null);
            this.V0.dismiss();
            if (!this.X0) {
                onDismiss(this.V0);
            }
            this.V0 = null;
            this.Z0 = false;
        }
    }

    @Override // defpackage.e73
    public final void u() {
        this.w0 = true;
        if (!this.Y0 && !this.X0) {
            this.X0 = true;
        }
        this.G0.e(this.U0);
    }

    @Override // defpackage.e73
    public final LayoutInflater v(Bundle bundle) {
        LayoutInflater layoutInflaterV = super.v(bundle);
        boolean z = this.R0;
        if (z && !this.T0) {
            if (z && !this.Z0) {
                try {
                    this.T0 = true;
                    Dialog dialogC = C();
                    this.V0 = dialogC;
                    vn vnVar = null;
                    if (this.R0) {
                        int i = this.O0;
                        if (i == 1 || i == 2) {
                            dialogC.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogC.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogC.requestWindowFeature(1);
                        }
                        g73 g73Var = this.m0;
                        if (g73Var != null) {
                            vnVar = g73Var.W;
                        }
                        if (vnVar != null) {
                            this.V0.setOwnerActivity(vnVar);
                        }
                        this.V0.setCancelable(this.Q0);
                        this.V0.setOnCancelListener(this.M0);
                        this.V0.setOnDismissListener(this.N0);
                        this.Z0 = true;
                    } else {
                        this.V0 = null;
                    }
                    this.T0 = false;
                } catch (Throwable th) {
                    this.T0 = false;
                    throw th;
                }
            }
            if (r73.F(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.V0;
            if (dialog != null) {
                return layoutInflaterV.cloneInContext(dialog.getContext());
            }
        } else if (r73.F(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.R0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterV;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterV;
    }

    @Override // defpackage.e73
    public final void w(Bundle bundle) {
        Dialog dialog = this.V0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.O0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.P0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.Q0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.R0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.S0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.e73
    public final void x() {
        this.w0 = true;
        Dialog dialog = this.V0;
        if (dialog != null) {
            this.W0 = false;
            dialog.show();
            View decorView = this.V0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // defpackage.e73
    public final void y() {
        this.w0 = true;
        Dialog dialog = this.V0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.e73
    public final void z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.z(layoutInflater, viewGroup, bundle);
        if (this.V0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.V0.onRestoreInstanceState(bundle2);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}

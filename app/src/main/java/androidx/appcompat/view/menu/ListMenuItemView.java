package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import defpackage.iz5;
import defpackage.nq4;
import defpackage.uu4;
import defpackage.wp4;
import defpackage.zp4;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements nq4, AbsListView.SelectionBoundsAdjuster {
    public zp4 U;
    public ImageView V;
    public RadioButton W;
    public TextView a0;
    public CheckBox b0;
    public TextView c0;
    public ImageView d0;
    public ImageView e0;
    public LinearLayout f0;
    public final Drawable g0;
    public final int h0;
    public final Context i0;
    public boolean j0;
    public final Drawable k0;
    public final boolean l0;
    public LayoutInflater m0;
    public boolean n0;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        uu4 uu4VarS = uu4.S(getContext(), attributeSet, iz5.r, i);
        this.g0 = uu4VarS.C(5);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        this.h0 = typedArray.getResourceId(1, -1);
        this.j0 = typedArray.getBoolean(7, false);
        this.i0 = context;
        this.k0 = uu4VarS.C(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, com.pryshedko.mtisland.R.attr.dropDownListViewStyle, 0);
        this.l0 = typedArrayObtainStyledAttributes.hasValue(0);
        uu4VarS.T();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.m0 == null) {
            this.m0 = LayoutInflater.from(getContext());
        }
        return this.m0;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.d0;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    @Override // defpackage.nq4
    public final void a(zp4 zp4Var) {
        boolean z;
        int i;
        String string;
        this.U = zp4Var;
        boolean zIsVisible = zp4Var.isVisible();
        wp4 wp4Var = zp4Var.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(zp4Var.e);
        setCheckable(zp4Var.isCheckable());
        if (wp4Var.o()) {
            if ((wp4Var.n() ? zp4Var.j : zp4Var.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        wp4Var.n();
        if (z) {
            zp4 zp4Var2 = this.U;
            wp4 wp4Var2 = zp4Var2.n;
            if (wp4Var2.o()) {
                i = (wp4Var2.n() ? zp4Var2.j : zp4Var2.h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.c0;
            zp4 zp4Var3 = this.U;
            wp4 wp4Var3 = zp4Var3.n;
            Context context = wp4Var3.a;
            char c = wp4Var3.n() ? zp4Var3.j : zp4Var3.h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(com.pryshedko.mtisland.R.string.abc_prepend_shortcut_label));
                }
                int i2 = wp4Var3.n() ? zp4Var3.k : zp4Var3.i;
                zp4.a(sb, i2, ShadeBlockUserService.DISABLE_EXPAND, resources.getString(com.pryshedko.mtisland.R.string.abc_menu_meta_shortcut_label));
                zp4.a(sb, i2, 4096, resources.getString(com.pryshedko.mtisland.R.string.abc_menu_ctrl_shortcut_label));
                zp4.a(sb, i2, 2, resources.getString(com.pryshedko.mtisland.R.string.abc_menu_alt_shortcut_label));
                zp4.a(sb, i2, 1, resources.getString(com.pryshedko.mtisland.R.string.abc_menu_shift_shortcut_label));
                zp4.a(sb, i2, 4, resources.getString(com.pryshedko.mtisland.R.string.abc_menu_sym_shortcut_label));
                zp4.a(sb, i2, 8, resources.getString(com.pryshedko.mtisland.R.string.abc_menu_function_shortcut_label));
                if (c == '\b') {
                    sb.append(resources.getString(com.pryshedko.mtisland.R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(com.pryshedko.mtisland.R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(com.pryshedko.mtisland.R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.c0.getVisibility() != i) {
            this.c0.setVisibility(i);
        }
        setIcon(zp4Var.getIcon());
        setEnabled(zp4Var.isEnabled());
        setSubMenuArrowVisible(zp4Var.hasSubMenu());
        setContentDescription(zp4Var.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.e0;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.e0.getLayoutParams();
        rect.top = this.e0.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.nq4
    public zp4 getItemData() {
        return this.U;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.g0);
        TextView textView = (TextView) findViewById(com.pryshedko.mtisland.R.id.title);
        this.a0 = textView;
        int i = this.h0;
        if (i != -1) {
            textView.setTextAppearance(this.i0, i);
        }
        this.c0 = (TextView) findViewById(com.pryshedko.mtisland.R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(com.pryshedko.mtisland.R.id.submenuarrow);
        this.d0 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.k0);
        }
        this.e0 = (ImageView) findViewById(com.pryshedko.mtisland.R.id.group_divider);
        this.f0 = (LinearLayout) findViewById(com.pryshedko.mtisland.R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.V != null && this.j0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.V.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.W == null && this.b0 == null) {
            return;
        }
        if ((this.U.x & 4) != 0) {
            if (this.W == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(com.pryshedko.mtisland.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.W = radioButton;
                LinearLayout linearLayout = this.f0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.W;
            view = this.b0;
        } else {
            if (this.b0 == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(com.pryshedko.mtisland.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.b0 = checkBox;
                LinearLayout linearLayout2 = this.f0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.b0;
            view = this.W;
        }
        if (z) {
            compoundButton.setChecked(this.U.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.b0;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.W;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.U.x & 4) != 0) {
            if (this.W == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(com.pryshedko.mtisland.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.W = radioButton;
                LinearLayout linearLayout = this.f0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.W;
        } else {
            if (this.b0 == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(com.pryshedko.mtisland.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.b0 = checkBox;
                LinearLayout linearLayout2 = this.f0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.b0;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.n0 = z;
        this.j0 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.e0;
        if (imageView != null) {
            imageView.setVisibility((this.l0 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        wp4 wp4Var = this.U.n;
        boolean z = this.n0;
        if (z || this.j0) {
            ImageView imageView = this.V;
            if (imageView == null && drawable == null && !this.j0) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(com.pryshedko.mtisland.R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.V = imageView2;
                LinearLayout linearLayout = this.f0;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.j0) {
                this.V.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.V;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.V.getVisibility() != 0) {
                this.V.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.a0;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.a0.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.a0.getVisibility() != 0) {
                this.a0.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.pryshedko.mtisland.R.attr.listMenuViewStyle);
    }
}

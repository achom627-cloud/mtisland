package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jq4 extends dk2 {
    public final int j0;
    public final int k0;
    public yp4 l0;
    public zp4 m0;

    public jq4(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.j0 = 21;
            this.k0 = 22;
        } else {
            this.j0 = 22;
            this.k0 = 21;
        }
    }

    @Override // defpackage.dk2, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        tp4 tp4Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.l0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                tp4Var = (tp4) headerViewListAdapter.getWrappedAdapter();
            } else {
                tp4Var = (tp4) adapter;
                headersCount = 0;
            }
            zp4 zp4VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= tp4Var.getCount()) ? null : tp4Var.getItem(i);
            zp4 zp4Var = this.m0;
            if (zp4Var != zp4VarB) {
                wp4 wp4Var = tp4Var.a;
                if (zp4Var != null) {
                    this.l0.e(wp4Var, zp4Var);
                }
                this.m0 = zp4VarB;
                if (zp4VarB != null) {
                    this.l0.i(wp4Var, zp4VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.j0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.k0) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (tp4) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (tp4) adapter).a.c(false);
        return true;
    }

    public void setHoverListener(yp4 yp4Var) {
        this.l0 = yp4Var;
    }

    @Override // defpackage.dk2, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}

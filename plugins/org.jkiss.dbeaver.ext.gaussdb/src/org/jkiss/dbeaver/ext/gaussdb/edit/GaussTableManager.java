/*
 * DBeaver - Universal Database Manager
 */
package org.jkiss.dbeaver.ext.gaussdb.edit;

import org.jkiss.code.NotNull;
import org.jkiss.dbeaver.ext.gaussdb.model.GaussDBTableColumn;
import org.jkiss.dbeaver.ext.gaussdb.model.GaussDBTable;
import org.jkiss.dbeaver.ext.postgresql.edit.PostgreTableManager;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreIndex;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTableColumn;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTableBase;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTableConstraint;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTableForeignKey;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTablePolicy;
import org.jkiss.dbeaver.model.runtime.DBRProgressMonitor;
import org.jkiss.dbeaver.model.struct.DBSObject;
import org.jkiss.utils.CommonUtils;

/**
 * Gauss table manager: override child types so that Create->Column uses GaussDBTableColumn
 */
public class GaussTableManager extends PostgreTableManager {

    @SuppressWarnings("unchecked")
    private static final Class<? extends DBSObject>[] GAUSS_CHILD_TYPES = CommonUtils.array(
        GaussDBTableColumn.class,
        PostgreTableConstraint.class,
        PostgreTableForeignKey.class,
        PostgreTablePolicy.class,
        PostgreIndex.class
    );

    @NotNull
    @Override
    public Class<? extends DBSObject>[] getChildTypes() {
        return GAUSS_CHILD_TYPES;
    }

}


